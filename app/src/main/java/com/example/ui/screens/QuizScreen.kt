package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import com.example.ui.components.LanguageSelectorPill
import com.example.ui.components.LevelProgressionStrip
import com.example.ui.components.LevelReadinessChecklist
import com.example.ui.components.SpeakerIconButton
import com.example.ui.components.XpBadgePill
import com.example.ui.theme.LocalSoraColors
import com.example.ui.viewmodel.QuizSessionState
import com.example.ui.viewmodel.SoraLingoUiState

@Composable
fun QuizScreen(
    uiState: SoraLingoUiState,
    quizState: QuizSessionState,
    onSelectLanguage: (LanguageTrack) -> Unit,
    onSelectLevel: (LevelProgressEntity) -> Unit,
    onStartQuiz: (QuizMode) -> Unit,
    onSelectOption: (Int) -> Unit,
    onToggleToken: (String) -> Unit,
    onRemoveTokenAt: (Int) -> Unit,
    onCheckAnswer: () -> Unit,
    onAdvanceQuiz: () -> Unit,
    onSwitchToUnlockedLevel: (String) -> Unit,
    onExitQuiz: () -> Unit,
    onSpeak: (String, LanguageTrack) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (quizState.mode == null) {
        QuizHubView(
            uiState = uiState,
            onSelectLanguage = onSelectLanguage,
            onSelectLevel = onSelectLevel,
            onStartQuiz = onStartQuiz,
            modifier = modifier
        )
    } else if (quizState.isFinished) {
        BackHandler { onExitQuiz() }
        QuizResultSummaryView(
            quizState = quizState,
            onReplay = { onStartQuiz(quizState.mode) },
            onSwitchToUnlockedLevel = onSwitchToUnlockedLevel,
            onBackToMenu = onExitQuiz,
            modifier = modifier
        )
    } else {
        BackHandler { onExitQuiz() }
        ActiveQuizView(
            quizState = quizState,
            showRomaji = uiState.preferences.showRomaji,
            onSelectOption = onSelectOption,
            onToggleToken = onToggleToken,
            onRemoveTokenAt = onRemoveTokenAt,
            onCheckAnswer = onCheckAnswer,
            onAdvanceQuiz = onAdvanceQuiz,
            onExitQuiz = onExitQuiz,
            onSpeak = onSpeak,
            modifier = modifier
        )
    }
}

@Composable
private fun QuizHubView(
    uiState: SoraLingoUiState,
    onSelectLanguage: (LanguageTrack) -> Unit,
    onSelectLevel: (LevelProgressEntity) -> Unit,
    onStartQuiz: (QuizMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    val activeLang = uiState.preferences.selectedLanguage
    val activeLevel = uiState.activeLevel
    val activeCode = activeLevel?.levelCode ?: uiState.preferences.activeLevelCode(activeLang)
    val nextLevel = uiState.nextLevel
    val soraColors = LocalSoraColors.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 620.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Kuis & Ujian Tingkat",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Penuhi syarat belajar lalu lulus Ujian Resmi tanpa Romaji (min. ${uiState.activeReadiness?.passingPercent ?: 80}%)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                LanguageSelectorPill(
                    selected = activeLang,
                    onSelect = onSelectLanguage
                )
            }

            item {
                LevelProgressionStrip(
                    levels = uiState.levelsForLanguage,
                    activeLevelCode = activeCode,
                    onSelectLevel = onSelectLevel
                )
            }

            // Highlighted Level Promotion Exam Card + Readiness Checklist
            item {
                val readiness = uiState.activeReadiness
                val examUnlocked = readiness?.isExamEligible == true
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.large)
                        .clickable { onStartQuiz(QuizMode.LEVEL_EXAM) }
                        .testTag("quiz_mode_level_exam"),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = when {
                            activeLevel?.isPassed == true -> soraColors.successContainer.copy(alpha = 0.7f)
                            examUnlocked -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f)
                            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                        }
                    ),
                    border = BorderStroke(
                        1.5.dp,
                        when {
                            activeLevel?.isPassed == true -> soraColors.success
                            examUnlocked -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier.size(54.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (examUnlocked || activeLevel?.isPassed == true) {
                                            Icons.Rounded.School
                                        } else {
                                            Icons.Rounded.Lock
                                        },
                                        contentDescription = null,
                                        tint = when {
                                            activeLevel?.isPassed == true -> soraColors.success
                                            examUnlocked -> MaterialTheme.colorScheme.primary
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = if (nextLevel != null) {
                                        "Ujian Resmi $activeCode → ${nextLevel.levelCode}"
                                    } else {
                                        "Ujian Akhir Tingkat Puncak $activeCode"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = when {
                                        activeLevel?.isPassed == true ->
                                            "Sudah lulus (${activeLevel.bestExamScore}%) • Ketuk untuk mengulang ujian"
                                        examUnlocked ->
                                            "${readiness?.examQuestionCount ?: 15} soal tanpa Romaji • Lulus min. ${readiness?.passingPercent ?: 80}% (+80 XP)"
                                        else ->
                                            "Terkunci — lengkapi syarat belajar di bawah ini terlebih dahulu"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Mulai tes kenaikan tingkat"
                            )
                        }

                        if (readiness != null && activeLevel?.isPassed != true) {
                            LevelReadinessChecklist(
                                readiness = readiness,
                                language = activeLang
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Latihan Tambahan ($activeCode)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            val practiceModes = QuizMode.entries.filter { it != QuizMode.LEVEL_EXAM }
            items(practiceModes) { mode ->
                val icon: ImageVector = when (mode) {
                    QuizMode.LEVEL_EXAM -> Icons.Rounded.School
                    QuizMode.MIXED -> Icons.Rounded.AutoAwesome
                    QuizMode.VOCABULARY -> Icons.Rounded.Translate
                    QuizMode.SCRIPT -> Icons.Rounded.Quiz
                    QuizMode.SENTENCE -> Icons.Rounded.ViewAgenda
                }
                val container = when (mode) {
                    QuizMode.LEVEL_EXAM -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    QuizMode.MIXED -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    QuizMode.VOCABULARY -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                    QuizMode.SCRIPT -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                    QuizMode.SENTENCE -> soraColors.streakGoldContainer.copy(alpha = 0.7f)
                }
                val tint = when (mode) {
                    QuizMode.LEVEL_EXAM -> MaterialTheme.colorScheme.primary
                    QuizMode.MIXED -> MaterialTheme.colorScheme.primary
                    QuizMode.VOCABULARY -> MaterialTheme.colorScheme.secondary
                    QuizMode.SCRIPT -> MaterialTheme.colorScheme.tertiary
                    QuizMode.SENTENCE -> soraColors.streakGold
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.large)
                        .clickable { onStartQuiz(mode) }
                        .testTag("quiz_mode_${mode.name.lowercase()}"),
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
                            color = container,
                            modifier = Modifier.size(54.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = tint,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = mode.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = mode.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "+${mode.xpRewardPerCorrect} XP per jawaban benar",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = tint
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Mulai ${mode.title}",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (uiState.recentQuizzes.isNotEmpty()) {
                item {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Riwayat Kuis Terakhir",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(uiState.recentQuizzes.take(4)) { result ->
                    val lang = LanguageTrack.fromCode(result.language)
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "${lang.displayName} (${result.levelCode}) • ${result.quizMode}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = if (result.passedExam) {
                                        "Skor ${result.score}/${result.totalQuestions} • Lulus Ujian!"
                                    } else {
                                        "Skor ${result.score}/${result.totalQuestions}"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            XpBadgePill(xp = result.xpEarned)
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ActiveQuizView(
    quizState: QuizSessionState,
    showRomaji: Boolean,
    onSelectOption: (Int) -> Unit,
    onToggleToken: (String) -> Unit,
    onRemoveTokenAt: (Int) -> Unit,
    onCheckAnswer: () -> Unit,
    onAdvanceQuiz: () -> Unit,
    onExitQuiz: () -> Unit,
    onSpeak: (String, LanguageTrack) -> Unit,
    modifier: Modifier = Modifier,
) {
    val question = quizState.currentQuestion ?: return
    val animatedProgress by animateFloatAsState(
        targetValue = quizState.progressFraction,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "quiz_progress"
    )
    val soraColors = LocalSoraColors.current

    val canCheck = when (question) {
        is QuizQuestion.MultipleChoice -> quizState.selectedOptionIndex != null
        is QuizQuestion.SentenceBuilder -> quizState.builtTokens.isNotEmpty()
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 620.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onExitQuiz,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("quiz_exit_btn")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Keluar dari kuis"
                    )
                }
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .weight(1f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(50)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
                if (quizState.comboCount >= 2) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = soraColors.streakGoldContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = "Kombo jawaban benar",
                                tint = soraColors.streakGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "${quizState.comboCount}x",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = soraColors.onStreakGoldContainer
                            )
                        }
                    }
                }
                XpBadgePill(xp = quizState.xpEarned)
            }

            AnimatedContent(
                targetState = question.id,
                label = "quiz_question_anim"
            ) { _ ->
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Text(
                                        text = "${question.categoryLabel} • ${quizState.currentIndex + 1}/${quizState.questions.size}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                question.speakableText?.let { speakText ->
                                    SpeakerIconButton(
                                        onClick = { onSpeak(speakText, question.language) }
                                    )
                                }
                            }

                            Text(
                                text = question.prompt,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            if (question is QuizQuestion.MultipleChoice && !question.passageText.isNullOrBlank()) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Text(
                                        text = question.passageText,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            } else {
                                Text(
                                    text = question.primaryDisplay,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            val allowRomajiHint = showRomaji && quizState.mode != QuizMode.LEVEL_EXAM
                            if (allowRomajiHint && !question.secondaryHint.isNullOrBlank()) {
                                Text(
                                    text = question.secondaryHint ?: "",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            } else if (quizState.mode == QuizMode.LEVEL_EXAM) {
                                Text(
                                    text = "Mode Ujian Resmi • Tanpa bantuan Romaji (Min. ${quizState.passingPercentRequired}%)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                            }
                        }
                    }

                    when (question) {
                        is QuizQuestion.MultipleChoice -> {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                question.options.forEachIndexed { index, option ->
                                    val isSelected = quizState.selectedOptionIndex == index
                                    val isCorrectOption = index == question.correctIndex
                                    val bgColor = when {
                                        quizState.isChecked && isCorrectOption -> soraColors.successContainer
                                        quizState.isChecked && isSelected && !isCorrectOption ->
                                            MaterialTheme.colorScheme.errorContainer
                                        isSelected -> MaterialTheme.colorScheme.primaryContainer
                                        else -> MaterialTheme.colorScheme.surface
                                    }
                                    val borderColor = when {
                                        quizState.isChecked && isCorrectOption -> soraColors.success
                                        quizState.isChecked && isSelected && !isCorrectOption ->
                                            MaterialTheme.colorScheme.error
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        else -> MaterialTheme.colorScheme.outlineVariant
                                    }

                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .minimumInteractiveComponentSize()
                                            .clip(MaterialTheme.shapes.medium)
                                            .clickable(enabled = !quizState.isChecked) {
                                                onSelectOption(index)
                                            }
                                            .testTag("quiz_mc_option_$index"),
                                        shape = MaterialTheme.shapes.medium,
                                        color = bgColor,
                                        border = BorderStroke(1.5.dp, borderColor)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 16.dp, vertical = 14.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = option,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.weight(1f)
                                            )
                                            if (quizState.isChecked && isCorrectOption) {
                                                Icon(
                                                    imageVector = Icons.Rounded.CheckCircle,
                                                    contentDescription = "Jawaban benar",
                                                    tint = soraColors.success
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        is QuizQuestion.SentenceBuilder -> {
                            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(86.dp),
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(12.dp),
                                        contentAlignment = Alignment.CenterStart
                                    ) {
                                        if (quizState.builtTokens.isEmpty()) {
                                            Text(
                                                text = "Ketuk kata di bawah sesuai urutan kalimat...",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        } else {
                                            FlowRow(
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                verticalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                quizState.builtTokens.forEachIndexed { idx, token ->
                                                    Surface(
                                                        shape = RoundedCornerShape(12.dp),
                                                        color = MaterialTheme.colorScheme.primaryContainer,
                                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                                                        modifier = Modifier
                                                            .minimumInteractiveComponentSize()
                                                            .clip(RoundedCornerShape(12.dp))
                                                            .clickable(enabled = !quizState.isChecked) {
                                                                onRemoveTokenAt(idx)
                                                            }
                                                    ) {
                                                        Text(
                                                            text = token,
                                                            style = MaterialTheme.typography.titleSmall,
                                                            fontWeight = FontWeight.Bold,
                                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                Text(
                                    text = "Pilihan Kata:",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    question.wordBankTokens.forEach { token ->
                                        val isUsed = quizState.builtTokens.contains(token)
                                        Surface(
                                            shape = RoundedCornerShape(14.dp),
                                            color = if (isUsed) {
                                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                            } else {
                                                MaterialTheme.colorScheme.surface
                                            },
                                            border = BorderStroke(
                                                1.dp,
                                                if (isUsed) MaterialTheme.colorScheme.outlineVariant
                                                else MaterialTheme.colorScheme.outline
                                            ),
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .clip(RoundedCornerShape(14.dp))
                                                .clickable(enabled = !quizState.isChecked) {
                                                    onToggleToken(token)
                                                }
                                                .testTag("quiz_token_$token")
                                        ) {
                                            Text(
                                                text = token,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = if (isUsed) {
                                                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                                                } else {
                                                    MaterialTheme.colorScheme.onSurface
                                                },
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(visible = quizState.isChecked) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = if (quizState.isCorrect) {
                        soraColors.successContainer
                    } else {
                        MaterialTheme.colorScheme.errorContainer
                    }
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (quizState.isCorrect) {
                                "Hebat! Jawabanmu tepat"
                            } else {
                                "Belum tepat — pelajari catatan ini"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Button(
                onClick = {
                    if (!quizState.isChecked) onCheckAnswer() else onAdvanceQuiz()
                },
                enabled = quizState.isChecked || canCheck,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("quiz_submit_next_btn"),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    text = if (!quizState.isChecked) {
                        "Periksa Jawaban"
                    } else if (quizState.currentIndex + 1 >= quizState.questions.size) {
                        "Lihat Ringkasan"
                    } else {
                        "Lanjut"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun QuizResultSummaryView(
    quizState: QuizSessionState,
    onReplay: () -> Unit,
    onSwitchToUnlockedLevel: (String) -> Unit,
    onBackToMenu: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val total = quizState.questions.size.coerceAtLeast(1)
    val accuracy = (quizState.correctCount * 100) / total
    val soraColors = LocalSoraColors.current
    val isPromotionExam = quizState.mode == QuizMode.LEVEL_EXAM

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (isPromotionExam && quizState.passedPromotionExam) {
                        soraColors.successContainer
                    } else {
                        soraColors.streakGoldContainer
                    },
                    modifier = Modifier.size(80.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = "Kuis selesai",
                            tint = if (isPromotionExam && quizState.passedPromotionExam) {
                                soraColors.success
                            } else {
                                soraColors.streakGold
                            },
                            modifier = Modifier.size(44.dp)
                        )
                    }
                }

                Text(
                    text = when {
                        isPromotionExam && quizState.newlyUnlockedLevelCode != null ->
                            "Naik ke ${quizState.newlyUnlockedLevelCode}!"
                        isPromotionExam && quizState.passedPromotionExam ->
                            "Lulus Ujian ${quizState.levelCode}!"
                        isPromotionExam ->
                            "Belum Mencapai ${quizState.passingPercentRequired}%"
                        accuracy >= 80 -> "Luar Biasa!"
                        else -> "Kerja Bagus!"
                    },
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = when {
                        isPromotionExam && quizState.newlyUnlockedLevelCode != null ->
                            "Selamat! Kamu lulus Ujian Resmi ${quizState.levelCode} dan berhasil membuka tingkat ${quizState.newlyUnlockedLevelCode}."
                        isPromotionExam && !quizState.passedPromotionExam ->
                            "Nilai minimum kelulusan ${quizState.levelCode} adalah ${quizState.passingPercentRequired}%. Pelajari lagi aksara, kosakata, dan tata bahasa ${quizState.levelCode}, lalu coba lagi!"
                        else ->
                            "Kamu menyelesaikan ${quizState.mode?.title ?: "kuis"} untuk ${quizState.language.displayName} (${quizState.levelCode})."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatSummaryPill(
                        label = "Akurasi",
                        value = "$accuracy%",
                        modifier = Modifier.weight(1f)
                    )
                    StatSummaryPill(
                        label = "Benar",
                        value = "${quizState.correctCount}/$total",
                        modifier = Modifier.weight(1f)
                    )
                    StatSummaryPill(
                        label = "XP Didapat",
                        value = "+${quizState.xpEarned}",
                        modifier = Modifier.weight(1f)
                    )
                }

                val unlockedCode = quizState.newlyUnlockedLevelCode
                if (unlockedCode != null) {
                    Button(
                        onClick = { onSwitchToUnlockedLevel(unlockedCode) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("quiz_goto_unlocked_level_btn")
                    ) {
                        Text("Lanjut Belajar $unlockedCode")
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onReplay,
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("quiz_replay_btn")
                    ) {
                        Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Ulangi")
                    }
                    Button(
                        onClick = onBackToMenu,
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("quiz_done_btn")
                    ) {
                        Text("Selesai")
                    }
                }
            }
        }
    }
}

@Composable
private fun StatSummaryPill(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
