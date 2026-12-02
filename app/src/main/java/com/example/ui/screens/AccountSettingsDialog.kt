package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Landscape
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.NightsStay
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ui.theme.LocalSoraColors

@Immutable
data class PresetAvatarOption(
    val key: String,
    val label: String,
    val icon: ImageVector,
)

@Immutable
data class PresetAvatarPalette(
    val container: Color,
    val content: Color,
)

val PRESET_AVATAR_OPTIONS: List<PresetAvatarOption> = listOf(
    PresetAvatarOption(
        key = "preset:sakura",
        label = "Sakura",
        icon = Icons.Rounded.LocalFlorist,
    ),
    PresetAvatarOption(
        key = "preset:fuji",
        label = "Fuji",
        icon = Icons.Rounded.Landscape,
    ),
    PresetAvatarOption(
        key = "preset:tea",
        label = "Matcha",
        icon = Icons.Rounded.LocalCafe,
    ),
    PresetAvatarOption(
        key = "preset:hangul",
        label = "Aksara",
        icon = Icons.Rounded.Translate,
    ),
    PresetAvatarOption(
        key = "preset:star",
        label = "Bintang",
        icon = Icons.Rounded.AutoAwesome,
    ),
    PresetAvatarOption(
        key = "preset:moon",
        label = "Bulan",
        icon = Icons.Rounded.NightsStay,
    ),
)

fun findPresetAvatar(photoUrl: String?): PresetAvatarOption? {
    if (photoUrl.isNullOrBlank() || !photoUrl.startsWith("preset:")) return null
    return PRESET_AVATAR_OPTIONS.firstOrNull { it.key == photoUrl }
}

@Composable
fun presetAvatarPalette(key: String): PresetAvatarPalette {
    val scheme = MaterialTheme.colorScheme
    val sora = LocalSoraColors.current
    return when (key) {
        "preset:sakura" -> PresetAvatarPalette(
            container = scheme.secondaryContainer,
            content = scheme.secondary,
        )
        "preset:fuji" -> PresetAvatarPalette(
            container = scheme.primaryContainer,
            content = scheme.primary,
        )
        "preset:tea" -> PresetAvatarPalette(
            container = sora.successContainer,
            content = sora.success,
        )
        "preset:hangul" -> PresetAvatarPalette(
            container = scheme.tertiaryContainer,
            content = scheme.tertiary,
        )
        "preset:star" -> PresetAvatarPalette(
            container = sora.streakGoldContainer,
            content = sora.streakGold,
        )
        else -> PresetAvatarPalette(
            container = scheme.surfaceVariant,
            content = scheme.onSurfaceVariant,
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AccountSettingsDialog(
    currentDisplayName: String,
    currentPhotoUrl: String?,
    googleDefaultPhotoUrl: String?,
    isSaving: Boolean,
    onDismiss: () -> Unit,
    onSave: (displayName: String, selectedPhotoUrl: String?, pickedImageUri: Uri?) -> Unit,
) {
    var nameDraft by rememberSaveable(currentDisplayName) { mutableStateOf(currentDisplayName) }
    var selectedPhotoUrl by rememberSaveable(currentPhotoUrl) { mutableStateOf(currentPhotoUrl) }
    var pickedImageUri by remember { mutableStateOf<Uri?>(null) }
    var nameError by remember { mutableStateOf<String?>(null) }
    val focusManager = LocalFocusManager.current

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            pickedImageUri = uri
        }
    }

    fun launchGalleryPicker() {
        photoPickerLauncher.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        )
    }

    fun submitProfile() {
        val trimmed = nameDraft.trim()
        if (trimmed.isEmpty()) {
            nameError = "Nama tampilan tidak boleh kosong."
            return
        }
        nameError = null
        focusManager.clearFocus()
        onSave(trimmed, selectedPhotoUrl, pickedImageUri)
    }

    AlertDialog(
        onDismissRequest = { if (!isSaving) onDismiss() },
        modifier = Modifier.testTag("account_settings_dialog"),
        title = {
            Text(
                text = "Pengaturan Akun",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Avatar Preview + Tap to pick photo
                Box(
                    modifier = Modifier
                        .size(92.dp)
                        .semantics { contentDescription = "Pratinjau foto profil, ketuk untuk mengganti foto" }
                        .clickable(enabled = !isSaving, role = Role.Button) {
                            launchGalleryPicker()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    val previewUri = pickedImageUri
                    if (previewUri != null) {
                        Box(
                            modifier = Modifier
                                .size(86.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            AsyncImage(
                                model = previewUri,
                                contentDescription = "Pratinjau foto profil baru",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        }
                    } else {
                        UserAvatar(
                            displayName = nameDraft.ifBlank { currentDisplayName },
                            photoUrl = selectedPhotoUrl,
                            sizeDp = 86
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(30.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.PhotoCamera,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                Text(
                    text = if (pickedImageUri != null) {
                        "Foto galeri baru siap disimpan"
                    } else {
                        "Ketuk foto atau pilih avatar di bawah"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                // Gallery & Google photo action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = { launchGalleryPicker() },
                        enabled = !isSaving,
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("account_pick_photo_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PhotoLibrary,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text("Pilih Foto")
                    }

                    if (!googleDefaultPhotoUrl.isNullOrBlank()) {
                        OutlinedButton(
                            onClick = {
                                pickedImageUri = null
                                selectedPhotoUrl = googleDefaultPhotoUrl
                            },
                            enabled = !isSaving,
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("account_reset_google_photo_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AccountCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("Foto Google")
                        }
                    }
                }

                // Curated SoraLingo Avatar Presets
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Atau pilih ikon avatar SoraLingo:",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PRESET_AVATAR_OPTIONS.forEach { preset ->
                            val isSelected = pickedImageUri == null && selectedPhotoUrl == preset.key
                            val palette = presetAvatarPalette(preset.key)
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier
                                    .clip(MaterialTheme.shapes.small)
                                    .clickable(enabled = !isSaving) {
                                        pickedImageUri = null
                                        selectedPhotoUrl = preset.key
                                    }
                                    .padding(4.dp)
                                    .testTag("account_preset_${preset.key.removePrefix("preset:")}")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(palette.container)
                                        .then(
                                            if (isSelected) {
                                                Modifier.border(
                                                    width = 2.5.dp,
                                                    color = MaterialTheme.colorScheme.primary,
                                                    shape = CircleShape
                                                )
                                            } else {
                                                Modifier
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = preset.icon,
                                        contentDescription = preset.label,
                                        tint = palette.content,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    if (isSelected) {
                                        Surface(
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier
                                                .align(Alignment.BottomEnd)
                                                .size(18.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Check,
                                                    contentDescription = "Terpilih",
                                                    tint = MaterialTheme.colorScheme.onPrimary,
                                                    modifier = Modifier.size(12.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                                Text(
                                    text = preset.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }

                // Display Name Input
                OutlinedTextField(
                    value = nameDraft,
                    onValueChange = { updated ->
                        nameDraft = updated.take(80)
                        if (nameError != null && updated.isNotBlank()) {
                            nameError = null
                        }
                    },
                    label = { Text("Nama Tampilan") },
                    placeholder = { Text("Masukkan nama barumu") },
                    singleLine = true,
                    enabled = !isSaving,
                    isError = nameError != null,
                    supportingText = {
                        val err = nameError
                        if (err != null) {
                            Text(err)
                        } else {
                            Text("${nameDraft.trim().length}/80 karakter • Ditampilkan di papan peringkat")
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = { submitProfile() }
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("account_edit_name_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { submitProfile() },
                enabled = !isSaving,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("account_save_profile_btn")
            ) {
                if (isSaving) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Menyimpan...")
                } else {
                    Text("Simpan")
                }
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                enabled = !isSaving,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("account_cancel_profile_btn")
            ) {
                Text("Batal")
            }
        }
    )
}
