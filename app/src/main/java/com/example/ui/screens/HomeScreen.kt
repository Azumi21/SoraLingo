package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.ui.components.DailyGoalRing
import com.example.ui.components.LanguageSelectorPill
import com.example.ui.components.LevelProgressionStrip
import com.example.ui.components.OfflineReadyChip
import com.example.ui.components.StreakBadgePill
import com.example.ui.components.XpBadgePill
import com.example.ui.viewmodel.SoraLingoUiState
import java.util.Locale

@Composable
fun HomeScreen(
    uiState: SoraLingoUiState,
    onSelectLanguage: (LanguageTrack) -> Unit,
    onSelectLevel: (LevelProgressEntity) -> Unit,
    onStartPromotionExam: () -> Unit,
    onNavigateToCards: () -> Unit,
    onNavigateToGrammar: () -> Unit,
    onNavigateToQuiz: () -> Unit,
    onNavigateToProgress: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val language = uiState.preferences.selectedLanguage
    val activeLevel = uiState.activeLevel
    val activeLevelCode = activeLevel?.levelCode ?: uiState.preferences.activeLevelCode(language)
    val nextLevel = uiState.nextLevel
    val todayXp = uiState.todayProgress.xpEarned
    val goalXp = uiState.preferences.dailyGoalXp

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 620.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "SoraLingo",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(Modifier.height(4.dp))
                        OfflineReadyChip(
                            label = "Offline Siap • ${uiState.allFlashcardsCount} Kartu"
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StreakBadgePill(streak = uiState.currentStreak)
                        XpBadgePill(xp = uiState.totalXp)
                    }
                }
            }

            // Hero Artwork + Language Switcher
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_hero_learning),
                                contentDescription = "Ilustrasi belajar Bahasa Jepang dan Korea yang tenang",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Transparent,
                                                MaterialTheme.colorScheme.surface.copy(alpha = 0.88f)
                                            ),
                                            startY = 110f
                                        )
                                    )
                            )
                            Text(
                                text = "Jalur bertahap hingga tingkat mahir",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(horizontal = 16.dp, vertical = 12.dp)
                            )
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Pilih jalur bahasa aktif:",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            LanguageSelectorPill(
                                selected = language,
                                onSelect = onSelectLanguage
                            )
                        }
                    }
                }
            }

            // Sequential Level Progression Gate Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (language == LanguageTrack.JAPANESE) {
                                        "Jalur Tingkatan JLPT (N5 → N1)"
                                    } else {
                                        "Jalur Tingkatan TOPIK (1 → 6)"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Lulus ujian setiap tingkat (min. 70%) untuk membuka tingkat berikutnya",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.Rounded.School,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }

                        LevelProgressionStrip(
                            levels = uiState.levelsForLanguage,
                            activeLevelCode = activeLevelCode,
                            onSelectLevel = onSelectLevel
                        )

                        if (activeLevel != null) {
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "${activeLevel.title}: ${activeLevel.description}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (nextLevel != null && !activeLevel.isPassed) {
                                        Button(
                                            onClick = onStartPromotionExam,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .minimumInteractiveComponentSize()
                                                .testTag("home_btn_promotion_exam")
                                        ) {
                                            Text(
                                                text = "Tes Kenaikan ${activeLevel.levelCode} → Buka ${nextLevel.levelCode}",
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                        }
                                    } else if (nextLevel != null && activeLevel.isPassed) {
                                        OutlinedButton(
                                            onClick = onStartPromotionExam,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .minimumInteractiveComponentSize()
                                                .testTag("home_btn_retake_exam")
                                        ) {
                                            Text(
                                                text = "Lulus ${activeLevel.levelCode} (${activeLevel.bestExamScore}%) • Ulangi Tes",
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                        }
                                    } else {
                                        Button(
                                            onClick = onStartPromotionExam,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .minimumInteractiveComponentSize()
                                                .testTag("home_btn_final_exam")
                                        ) {
                                            Text(
                                                text = if (activeLevel.isPassed) {
                                                    "Lulus Tingkat Puncak ${activeLevel.levelCode} (${activeLevel.bestExamScore}%)"
                                                } else {
                                                    "Ikuti Ujian Akhir ${activeLevel.levelCode}"
                                                },
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Daily Goal Progress Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToProgress() }
                        .testTag("home_daily_goal_card"),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        DailyGoalRing(
                            xpEarned = todayXp,
                            goalXp = goalXp,
                            size = 86.dp
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (todayXp >= goalXp) {
                                    "Target Harian Tercapai!"
                                } else {
                                    "Progres Hari Ini"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "$todayXp / $goalXp XP • ${uiState.todayProgress.cardsReviewed} kartu • ${uiState.todayProgress.quizzesCompleted} kuis",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = if (uiState.preferences.reminderEnabled) {
                                    val timeStr = String.format(
                                        Locale.US,
                                        "%02d:%02d",
                                        uiState.preferences.reminderHour,
                                        uiState.preferences.reminderMinute
                                    )
                                    "Pengingat harian aktif pukul $timeStr"
                                } else {
                                    "Ketuk untuk atur pengingat & grafik mingguan"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Lihat detail progres",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Active Course Banner
            item {
                AnimatedContent(
                    targetState = language,
                    label = "course_banner_anim"
                ) { activeTrack ->
                    val bannerRes = if (activeTrack == LanguageTrack.JAPANESE) {
                        R.drawable.img_japan_accent
                    } else {
                        R.drawable.img_korea_accent
                    }
                    val accentContainer = if (activeTrack == LanguageTrack.JAPANESE) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        MaterialTheme.colorScheme.tertiaryContainer
                    }
                    val onAccentContainer = if (activeTrack == LanguageTrack.JAPANESE) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.onTertiaryContainer
                    }

                    val masteredCount = if (activeTrack == LanguageTrack.JAPANESE) {
                        uiState.masteredJp
                    } else {
                        uiState.masteredKr
                    }
                    val totalCards = if (activeTrack == LanguageTrack.JAPANESE) {
                        uiState.totalJpCards
                    } else {
                        uiState.totalKrCards
                    }
                    val grammarDone = if (activeTrack == LanguageTrack.JAPANESE) {
                        uiState.completedGrammarJp
                    } else {
                        uiState.completedGrammarKr
                    }
                    val totalGrammar = if (activeTrack == LanguageTrack.JAPANESE) {
                        uiState.totalGrammarJp
                    } else {
                        uiState.totalGrammarKr
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = accentContainer.copy(alpha = 0.65f)),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Image(
                                painter = painterResource(id = bannerRes),
                                contentDescription = activeTrack.displayName,
                                modifier = Modifier
                                    .size(76.dp)
                                    .clip(RoundedCornerShape(16.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "${activeTrack.displayName} • $activeLevelCode",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = onAccentContainer
                                )
                                Text(
                                    text = activeTrack.scriptSubtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = onAccentContainer.copy(alpha = 0.85f)
                                )
                                Text(
                                    text = "$masteredCount/$totalCards kosakata • $grammarDone/$totalGrammar tata bahasa",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = onAccentContainer
                                )
                            }
                        }
                    }
                }
            }

            // Learning Modules Section Header
            item {
                Text(
                    text = "Materi Tingkat $activeLevelCode",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Action Cards
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    QuickActionCard(
                        title = "Kuis & Tes Kenaikan ($activeLevelCode)",
                        subtitle = "Latihan harian atau ikuti ujian naik tingkat minimal 70%",
                        badgeText = "12–20 XP / soal",
                        icon = Icons.Rounded.Quiz,
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                        iconTint = MaterialTheme.colorScheme.primary,
                        testTag = "home_btn_quiz",
                        onClick = onNavigateToQuiz
                    )
                    QuickActionCard(
                        title = "Kartu Memori ($activeLevelCode)",
                        subtitle = "Balik kartu 3D, dengarkan audio & latih hafalan berkala",
                        badgeText = "${uiState.totalCardsInActiveLevel} kartu di tingkat $activeLevelCode",
                        icon = Icons.Rounded.Style,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                        iconTint = MaterialTheme.colorScheme.secondary,
                        testTag = "home_btn_cards",
                        onClick = onNavigateToCards
                    )
                    QuickActionCard(
                        title = "Tata Bahasa ($activeLevelCode)",
                        subtitle = "Pahami pola kalimat & kerjakan latihan khusus tingkat ini",
                        badgeText = "${uiState.grammarLessonsForLanguage.size} modul di tingkat $activeLevelCode",
                        icon = Icons.Rounded.AutoStories,
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                        iconTint = MaterialTheme.colorScheme.tertiary,
                        testTag = "home_btn_grammar",
                        onClick = onNavigateToGrammar
                    )
                }
            }

            // Reminder nudge if disabled
            if (!uiState.preferences.reminderEnabled) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.NotificationsActive,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Aktifkan Pengingat Harian",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Belajar 5 menit setiap hari membantu menjaga ingatan jangka panjang.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Button(
                                onClick = onNavigateToProgress,
                                modifier = Modifier.testTag("home_btn_setup_reminder")
                            ) {
                                Text("Atur")
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    subtitle: String,
    badgeText: String,
    icon: ImageVector,
    containerColor: Color,
    iconTint: Color,
    testTag: String,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.98f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "quick_card_scale"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(MaterialTheme.shapes.large)
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .testTag(testTag),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = containerColor,
                modifier = Modifier.size(54.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = badgeText,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = iconTint
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Buka $title",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
