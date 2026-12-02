package com.example.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import kotlin.math.max
import kotlin.math.min

object AvatarImageHelper {

    private const val DATA_URI_PREFIX = "data:image/jpeg;base64,"
    private const val MAX_BASE64_DATA_URI_LENGTH = 20_000

    fun isDataUri(value: String?): Boolean =
        value != null && value.startsWith("data:image/") && value.contains(";base64,")

    fun decodeDataUriBytes(value: String?): ByteArray? {
        if (value.isNullOrBlank() || !isDataUri(value)) return null
        val commaIndex = value.indexOf(',')
        if (commaIndex < 0 || commaIndex + 1 >= value.length) return null
        return runCatching {
            Base64.decode(value.substring(commaIndex + 1), Base64.DEFAULT)
        }.getOrNull()
    }

    suspend fun compressUriToDataUri(context: Context, uri: Uri): Result<String> =
        withContext(Dispatchers.IO) {
            runCatching {
                val resolver = context.applicationContext.contentResolver

                // 1. Read bounds only
                val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                resolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream, null, bounds)
                } ?: error("Tidak dapat membuka gambar yang dipilih.")

                val srcW = bounds.outWidth
                val srcH = bounds.outHeight
                if (srcW <= 0 || srcH <= 0) {
                    error("Format gambar tidak didukung.")
                }

                // 2. Downsample safely to avoid OOM on large photos
                var sampleSize = 1
                val targetMaxDecode = 256
                while ((srcW / sampleSize) > targetMaxDecode * 2 || (srcH / sampleSize) > targetMaxDecode * 2) {
                    sampleSize *= 2
                }

                val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
                val rawBitmap = resolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream, null, decodeOpts)
                } ?: error("Gagal membaca piksel gambar.")

                // 3. Apply EXIF orientation if present
                val orientation = runCatching {
                    resolver.openInputStream(uri)?.use { stream ->
                        ExifInterface(stream).getAttributeInt(
                            ExifInterface.TAG_ORIENTATION,
                            ExifInterface.ORIENTATION_NORMAL
                        )
                    } ?: ExifInterface.ORIENTATION_NORMAL
                }.getOrDefault(ExifInterface.ORIENTATION_NORMAL)

                val oriented = applyExifOrientation(rawBitmap, orientation)
                if (oriented !== rawBitmap) {
                    rawBitmap.recycle()
                }

                // 4. Center-crop square and scale down cleanly to fit Firestore size budget
                val side = min(oriented.width, oriented.height)
                val cropX = max(0, (oriented.width - side) / 2)
                val cropY = max(0, (oriented.height - side) / 2)
                val square = Bitmap.createBitmap(oriented, cropX, cropY, side, side)
                if (square !== oriented) {
                    oriented.recycle()
                }

                val sizes = listOf(128, 96, 80)
                val qualities = listOf(72, 58, 45, 35)
                var bestEncoded: String? = null

                outer@ for (dim in sizes) {
                    val scaled = if (square.width == dim && square.height == dim) {
                        square
                    } else {
                        Bitmap.createScaledBitmap(square, dim, dim, true)
                    }
                    try {
                        for (q in qualities) {
                            val baos = ByteArrayOutputStream()
                            scaled.compress(Bitmap.CompressFormat.JPEG, q, baos)
                            val b64 = Base64.encodeToString(baos.toByteArray(), Base64.NO_WRAP)
                            val candidate = "$DATA_URI_PREFIX$b64"
                            if (candidate.length <= MAX_BASE64_DATA_URI_LENGTH) {
                                bestEncoded = candidate
                                break@outer
                            }
                        }
                    } finally {
                        if (scaled !== square) {
                            scaled.recycle()
                        }
                    }
                }
                square.recycle()

                bestEncoded ?: error("Ukuran gambar masih terlalu besar setelah kompresi.")
            }
        }

    private fun applyExifOrientation(bitmap: Bitmap, orientation: Int): Bitmap {
        val matrix = Matrix()
        when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> matrix.postRotate(90f)
            ExifInterface.ORIENTATION_ROTATE_180 -> matrix.postRotate(180f)
            ExifInterface.ORIENTATION_ROTATE_270 -> matrix.postRotate(270f)
            ExifInterface.ORIENTATION_FLIP_HORIZONTAL -> matrix.preScale(-1f, 1f)
            ExifInterface.ORIENTATION_FLIP_VERTICAL -> matrix.preScale(1f, -1f)
            else -> return bitmap
        }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }
}
