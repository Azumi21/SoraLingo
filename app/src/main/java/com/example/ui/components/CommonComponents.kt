package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.data.model.LevelReadinessStatus
import com.example.ui.theme.LocalSoraColors
import com.example.ui.viewmodel.WeeklyDayStat

@Composable
fun LanguageSelectorPill(
    selected: LanguageTrack,
    onSelect: (LanguageTrack) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            LanguageTrack.entries.forEach { track ->
                val isSelected = track == selected
                val containerColor by animateColorAsState(
                    targetValue = when {
                        isSelected && track == LanguageTrack.JAPANESE ->
                            MaterialTheme.colorScheme.secondaryContainer
                        isSelected && track == LanguageTrack.KOREAN ->
                            MaterialTheme.colorScheme.tertiaryContainer
                        else -> Color.Transparent
                    },
                    animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                    label = "lang_pill_bg"
                )
                val contentColor by animateColorAsState(
                    targetValue = when {
                        isSelected && track == LanguageTrack.JAPANESE ->
                            MaterialTheme.colorScheme.onSecondaryContainer
                        isSelected && track == LanguageTrack.KOREAN ->
                            MaterialTheme.colorScheme.onTertiaryContainer
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    label = "lang_pill_fg"
                )

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onSelect(track) }
                        .testTag("lang_switch_${track.code}"),
                    shape = RoundedCornerShape(20.dp),
                    color = containerColor,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = track.nativeLabel,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = contentColor
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (track == LanguageTrack.JAPANESE) "Jepang" else "Korea",
                            style = MaterialTheme.typography.labelLarge,
                            color = contentColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun OfflineReadyChip(
    modifier: Modifier = Modifier,
    label: String = "Mode Offline Siap",
) {
    val soraColors = LocalSoraColors.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = soraColors.successContainer,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.OfflinePin,
                contentDescription = "Tersedia secara offline",
                tint = soraColors.onSuccessContainer,
                modifier = Modifier.size(15.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = soraColors.onSuccessContainer
            )
        }
    }
}

@Composable
fun StreakBadgePill(
    streak: Int,
    modifier: Modifier = Modifier,
) {
    val soraColors = LocalSoraColors.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = soraColors.streakGoldContainer,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.LocalFireDepartment,
                contentDescription = "Streak harian",
                tint = soraColors.streakGold,
                modifier = Modifier.size(17.dp)
            )
            Text(
                text = "$streak hari",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = soraColors.onStreakGoldContainer
            )
        }
    }
}

@Composable
fun XpBadgePill(
    xp: Int,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.primaryContainer,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = "Total XP",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = "$xp XP",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
fun DailyGoalRing(
    xpEarned: Int,
    goalXp: Int,
    modifier: Modifier = Modifier,
    size: Dp = 84.dp,
) {
    val targetFraction = if (goalXp <= 0) 0f else (xpEarned.toFloat() / goalXp.toFloat()).coerceIn(0f, 1f)
    val animatedSweep by animateFloatAsState(
        targetValue = targetFraction * 360f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "daily_ring_sweep"
    )

    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    val activeColor = if (xpEarned >= goalXp) LocalSoraColors.current.success else MaterialTheme.colorScheme.primary

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 9.dp.toPx()
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
            drawArc(
                color = activeColor,
                startAngle = -90f,
                sweepAngle = animatedSweep,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "${(targetFraction * 100).toInt()}%",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Harian",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun WeeklyXpBarChart(
    weeklyStats: List<WeeklyDayStat>,
    goalXp: Int,
    modifier: Modifier = Modifier,
) {
    val maxXp = maxOf(goalXp, weeklyStats.maxOfOrNull { it.xp } ?: 0, 50)
    val primaryColor = MaterialTheme.colorScheme.primary
    val successColor = LocalSoraColors.current.success
    val emptyTrack = MaterialTheme.colorScheme.surfaceVariant

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(140.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        weeklyStats.forEach { day ->
            val ratio = (day.xp.toFloat() / maxXp.toFloat()).coerceIn(0f, 1f)
            val animatedRatio by animateFloatAsState(
                targetValue = if (day.xp > 0) ratio.coerceAtLeast(0.1f) else 0.04f,
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                label = "bar_${day.dateKey}"
            )
            val barColor = when {
                day.xp >= goalXp -> successColor
                day.xp > 0 -> primaryColor
                else -> emptyTrack
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = if (day.xp > 0) "${day.xp}" else "",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Spacer(Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .width(20.dp)
                        .height(86.dp),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(8.dp))
                            .background(emptyTrack.copy(alpha = 0.45f))
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(animatedRatio)
                            .clip(RoundedCornerShape(8.dp))
                            .background(barColor)
                    )
                }
                Spacer(Modifier.height(6.dp))
                Surface(
                    shape = CircleShape,
                    color = if (day.isToday) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
                ) {
                    Text(
                        text = day.dayLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (day.isToday) FontWeight.Bold else FontWeight.Normal,
                        color = if (day.isToday) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun LevelProgressionStrip(
    levels: List<LevelProgressEntity>,
    activeLevelCode: String,
    onSelectLevel: (LevelProgressEntity) -> Unit,
    modifier: Modifier = Modifier,
) {
    val soraColors = LocalSoraColors.current
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(levels, key = { _, item -> item.levelId }) { _, level ->
            val isActive = level.levelCode == activeLevelCode
            val bgColor = when {
                isActive -> MaterialTheme.colorScheme.primaryContainer
                level.isPassed -> soraColors.successContainer.copy(alpha = 0.7f)
                level.isUnlocked -> MaterialTheme.colorScheme.surface
                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
            }
            val borderColor = when {
                isActive -> MaterialTheme.colorScheme.primary
                level.isPassed -> soraColors.success.copy(alpha = 0.55f)
                level.isUnlocked -> MaterialTheme.colorScheme.outline
                else -> MaterialTheme.colorScheme.outlineVariant
            }
            val textColor = when {
                isActive -> MaterialTheme.colorScheme.onPrimaryContainer
                level.isPassed -> soraColors.onSuccessContainer
                level.isUnlocked -> MaterialTheme.colorScheme.onSurface
                else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
            }

            Surface(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelectLevel(level) }
                    .testTag("level_chip_${level.levelId}"),
                shape = RoundedCornerShape(16.dp),
                color = bgColor,
                border = BorderStroke(if (isActive) 1.8.dp else 1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (!level.isUnlocked) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Tingkat ${level.levelCode} terkunci",
                            tint = textColor,
                            modifier = Modifier.size(15.dp)
                        )
                    } else if (level.isPassed) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Tingkat ${level.levelCode} lulus",
                            tint = soraColors.success,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = level.levelCode,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                    if (level.isPassed && level.bestExamScore > 0) {
                        Text(
                            text = "${level.bestExamScore}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = soraColors.success
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SpeakerIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
) {
    Surface(
        modifier = modifier.minimumInteractiveComponentSize(),
        shape = CircleShape,
        color = containerColor,
    ) {
        IconButton(onClick = onClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = "Putar pelafalan audio",
                tint = contentColor
            )
        }
    }
}

@Composable
fun LevelReadinessChecklist(
    readiness: LevelReadinessStatus,
    language: LanguageTrack,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = "Syarat Buka Ujian Resmi ${readiness.levelCode} (${readiness.examQuestionCount} soal • Min. ${readiness.passingPercent}%):",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        ReadinessRow(
            label = "Kosakata dikuasai (min. Lumayan)",
            progressText = "${readiness.masteredCards}/${readiness.requiredCards}",
            done = readiness.isVocabReady
        )
        ReadinessRow(
            label = "Modul tata bahasa dituntaskan",
            progressText = "${readiness.completedGrammar}/${readiness.requiredGrammar}",
            done = readiness.isGrammarReady
        )
        if (language == LanguageTrack.JAPANESE) {
            if (readiness.requiredHiragana > 0) {
                ReadinessRow(
                    label = "Aksara Hiragana dikuasai",
                    progressText = "${readiness.masteredHiragana}/${readiness.requiredHiragana}",
                    done = readiness.masteredHiragana >= readiness.requiredHiragana
                )
            }
            if (readiness.requiredKatakana > 0) {
                ReadinessRow(
                    label = "Aksara Katakana dikuasai",
                    progressText = "${readiness.masteredKatakana}/${readiness.requiredKatakana}",
                    done = readiness.masteredKatakana >= readiness.requiredKatakana
                )
            }
            if (readiness.requiredKanji > 0) {
                ReadinessRow(
                    label = "Kanji ${readiness.levelCode} dikuasai",
                    progressText = "${readiness.masteredKanji}/${readiness.requiredKanji}",
                    done = readiness.masteredKanji >= readiness.requiredKanji
                )
            }
        } else if (readiness.requiredHangul > 0) {
            ReadinessRow(
                label = "Aksara Hangul dasar dikuasai",
                progressText = "${readiness.masteredHangul}/${readiness.requiredHangul}",
                done = readiness.masteredHangul >= readiness.requiredHangul
            )
        }
    }
}

@Composable
private fun ReadinessRow(
    label: String,
    progressText: String,
    done: Boolean,
) {
    val soraColors = LocalSoraColors.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
            contentDescription = if (done) "Terpenuhi" else "Belum terpenuhi",
            tint = if (done) soraColors.success else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = if (done) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = progressText,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = if (done) soraColors.success else MaterialTheme.colorScheme.primary
        )
    }
}

