package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.data.model.ScriptCharacterEntity
import com.example.data.model.ScriptType
import com.example.ui.components.LanguageSelectorPill
import com.example.ui.components.LevelProgressionStrip
import com.example.ui.components.SpeakerIconButton
import com.example.ui.theme.LocalSoraColors
import com.example.ui.viewmodel.SoraLingoUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AksaraScreen(
    uiState: SoraLingoUiState,
    onBack: () -> Unit,
    onSelectLanguage: (LanguageTrack) -> Unit,
    onSelectLevel: (LevelProgressEntity) -> Unit,
    onToggleMastered: (ScriptCharacterEntity) -> Unit,
    onStartScriptQuiz: () -> Unit,
    onSpeak: (String, LanguageTrack) -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler { onBack() }

    val language = uiState.preferences.selectedLanguage
    val activeLevelCode = uiState.activeLevel?.levelCode ?: uiState.preferences.activeLevelCode(language)

    val availableTabs = remember(language) {
        if (language == LanguageTrack.JAPANESE) {
            listOf(ScriptType.HIRAGANA, ScriptType.KATAKANA, ScriptType.KANJI)
        } else {
            listOf(ScriptType.HANGUL_VOWEL, ScriptType.HANGUL_CONSONANT, ScriptType.HANGUL_COMBO)
        }
    }

    var selectedTabCode by rememberSaveable(language) {
        mutableStateOf(availableTabs.first().code)
    }
    var selectedScriptId by rememberSaveable(language, selectedTabCode) {
        mutableStateOf<String?>(null)
    }

    LaunchedEffect(language) {
        if (availableTabs.none { it.code == selectedTabCode }) {
            selectedTabCode = availableTabs.first().code
        }
    }

    val filteredScripts = remember(uiState.scriptsForLanguage, selectedTabCode, activeLevelCode, language) {
        uiState.scriptsForLanguage.filter { item ->
            val typeMatch = item.scriptType == selectedTabCode
            val levelMatch = if (language == LanguageTrack.JAPANESE && selectedTabCode == ScriptType.KANJI.code) {
                item.levelCode == activeLevelCode
            } else {
                true
            }
            typeMatch && levelMatch
        }
    }

    val groupedScripts = remember(filteredScripts) {
        filteredScripts.groupBy { it.rowGroup }.entries.map { it.key to it.value }
    }

    val selectedCharacter = remember(filteredScripts, selectedScriptId) {
        filteredScripts.firstOrNull { it.id == selectedScriptId } ?: filteredScripts.firstOrNull()
    }

    val masteredInTab = filteredScripts.count { it.isMastered }
    val soraColors = LocalSoraColors.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top bar with Back
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("aksara_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Kembali ke Beranda"
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (language == LanguageTrack.JAPANESE) {
                                "Aksara Jepang"
                            } else {
                                "Aksara Hangul"
                            },
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (language == LanguageTrack.JAPANESE) {
                                "Hiragana, Katakana & Kanji JLPT N5–N1"
                            } else {
                                "Vokal, Konsonan Dasar & Aturan Batchim"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OutlinedButton(
                        onClick = onStartScriptQuiz,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("aksara_quiz_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("Uji", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            item {
                LanguageSelectorPill(
                    selected = language,
                    onSelect = onSelectLanguage
                )
            }

            // Script type tabs
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(availableTabs) { tab ->
                        val isSelected = selectedTabCode == tab.code
                        val tabItems = uiState.scriptsForLanguage.filter {
                            it.scriptType == tab.code &&
                                (tab != ScriptType.KANJI || it.levelCode == activeLevelCode)
                        }
                        val done = tabItems.count { it.isMastered }
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedTabCode = tab.code },
                            label = {
                                Text(
                                    text = "${tab.label} ($done/${tabItems.size})",
                                    maxLines = 1
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("aksara_tab_${tab.code}")
                        )
                    }
                }
            }

            // If Kanji is selected, allow picking unlocked JLPT level
            if (language == LanguageTrack.JAPANESE && selectedTabCode == ScriptType.KANJI.code) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Tingkatan Kanji JLPT (Terbuka bertahap sesuai ujian):",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LevelProgressionStrip(
                            levels = uiState.levelsForLanguage,
                            activeLevelCode = activeLevelCode,
                            onSelectLevel = onSelectLevel
                        )
                    }
                }
            }

            // Selected Character Inspector Card
            if (selectedCharacter != null) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("aksara_inspector_card"),
                        shape = MaterialTheme.shapes.extraLarge,
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(
                            1.5.dp,
                            if (selectedCharacter.isMastered) soraColors.success else MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(22.dp),
                                    color = if (selectedCharacter.isMastered) {
                                        soraColors.successContainer
                                    } else {
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                                    },
                                    modifier = Modifier.size(92.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = selectedCharacter.symbol,
                                            fontSize = 46.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = MaterialTheme.colorScheme.surfaceVariant
                                        ) {
                                            Text(
                                                text = "${selectedCharacter.rowGroup} • ${selectedCharacter.strokeCount} goresan",
                                                style = MaterialTheme.typography.labelSmall,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }

                                    Text(
                                        text = if (selectedCharacter.scriptType == ScriptType.KANJI.code) {
                                            selectedCharacter.meaning
                                        } else {
                                            "Baca: ${selectedCharacter.reading}"
                                        },
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
                                    )

                                    if (selectedCharacter.scriptType == ScriptType.KANJI.code) {
                                        if (selectedCharacter.onyomi.isNotBlank()) {
                                            Text(
                                                text = "On'yomi: ${selectedCharacter.onyomi}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }
                                        if (selectedCharacter.kunyomi.isNotBlank()) {
                                            Text(
                                                text = "Kun'yomi: ${selectedCharacter.kunyomi}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.secondary,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = selectedCharacter.meaning,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                SpeakerIconButton(
                                    onClick = {
                                        val speakTarget = if (selectedCharacter.scriptType == ScriptType.KANJI.code) {
                                            selectedCharacter.sampleWord
                                        } else {
                                            selectedCharacter.symbol
                                        }
                                        onSpeak(speakTarget, language)
                                    }
                                )
                            }

                            // Mnemonic & Stroke Tip
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lightbulb,
                                        contentDescription = null,
                                        tint = soraColors.streakGold,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = selectedCharacter.mnemonicTip,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            // Sample Word Row
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Contoh Kata: ${selectedCharacter.sampleWord} (${selectedCharacter.sampleReading})",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "Arti: ${selectedCharacter.sampleMeaning}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    SpeakerIconButton(
                                        onClick = { onSpeak(selectedCharacter.sampleWord, language) }
                                    )
                                }
                            }

                            Button(
                                onClick = { onToggleMastered(selectedCharacter) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("aksara_toggle_mastered_btn"),
                                colors = if (selectedCharacter.isMastered) {
                                    ButtonDefaults.buttonColors(
                                        containerColor = soraColors.success,
                                        contentColor = soraColors.onSuccessContainer
                                    )
                                } else {
                                    ButtonDefaults.buttonColors()
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (selectedCharacter.isMastered) {
                                        "Sudah Dikuasai ✓ (Ketuk untuk batal)"
                                    } else {
                                        "Tandai Sudah Hafal (+5 XP)"
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Progress strip
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Ketuk aksara di bawah untuk detail & audio",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "$masteredInTab/${filteredScripts.size} hafal",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = soraColors.success
                    )
                }
            }

            // Grouped character grids
            items(groupedScripts, key = { it.first }) { (groupName, groupItems) ->
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = groupName,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        groupItems.forEach { item ->
                            val isSelected = selectedCharacter?.id == item.id
                            val bgColor = when {
                                isSelected -> MaterialTheme.colorScheme.primaryContainer
                                item.isMastered -> soraColors.successContainer.copy(alpha = 0.7f)
                                else -> MaterialTheme.colorScheme.surface
                            }
                            val borderColor = when {
                                isSelected -> MaterialTheme.colorScheme.primary
                                item.isMastered -> soraColors.success
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }

                            Surface(
                                modifier = Modifier
                                    .size(width = 72.dp, height = 76.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable {
                                        selectedScriptId = item.id
                                        onSpeak(
                                            if (item.scriptType == ScriptType.KANJI.code) item.sampleWord else item.symbol,
                                            language
                                        )
                                    }
                                    .testTag("aksara_cell_${item.id}"),
                                shape = RoundedCornerShape(16.dp),
                                color = bgColor,
                                border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(6.dp)
                                ) {
                                    if (item.isMastered) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "Sudah hafal",
                                            tint = soraColors.success,
                                            modifier = Modifier
                                                .size(14.dp)
                                                .align(Alignment.TopEnd)
                                        )
                                    }
                                    Column(
                                        modifier = Modifier.align(Alignment.Center),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = item.symbol,
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = if (item.scriptType == ScriptType.KANJI.code) {
                                                item.meaning.substringBefore(" /")
                                            } else {
                                                item.reading
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}
