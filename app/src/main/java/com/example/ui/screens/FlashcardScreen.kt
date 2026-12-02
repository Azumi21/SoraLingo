package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.FlashcardEntity
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.data.model.VocabCategory
import com.example.ui.components.FlashcardListItemCard
import com.example.ui.components.LanguageSelectorPill
import com.example.ui.components.LevelProgressionStrip
import com.example.ui.components.MasteryStatusBadge
import com.example.ui.components.SpeakerIconButton
import com.example.ui.theme.LocalSoraColors
import com.example.ui.viewmodel.FlashcardFilter
import com.example.ui.viewmodel.SoraLingoUiState

@Composable
fun FlashcardScreen(
    uiState: SoraLingoUiState,
    onSelectLanguage: (LanguageTrack) -> Unit,
    onSelectLevel: (LevelProgressEntity) -> Unit,
    onSelectCategory: (VocabCategory) -> Unit,
    onSelectFilter: (FlashcardFilter) -> Unit,
    onToggleRomaji: () -> Unit,
    onOpenScripts: () -> Unit,
    onRateCard: (cardId: String, masteryLevel: Int) -> Unit,
    onSpeak: (text: String, language: LanguageTrack) -> Unit,
    modifier: Modifier = Modifier,
) {
    val cards = uiState.flashcardsForLanguage
    val language = uiState.preferences.selectedLanguage
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var isFlipped by rememberSaveable { mutableStateOf(false) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var isListMode by rememberSaveable { mutableStateOf(false) }

    val filteredCards = remember(cards, searchQuery) {
        val query = searchQuery.trim()
        if (query.isEmpty()) {
            cards
        } else {
            cards.filter { card ->
                card.nativeText.contains(query, ignoreCase = true) ||
                    card.readingText.contains(query, ignoreCase = true) ||
                    card.meaningId.contains(query, ignoreCase = true)
            }
        }
    }

    LaunchedEffect(
        filteredCards.size,
        searchQuery,
        language,
        uiState.selectedCategory,
        uiState.flashcardFilter
    ) {
        if (currentIndex >= filteredCards.size) {
            currentIndex = 0
        }
        isFlipped = false
    }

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
            item(key = "header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Kartu Memori",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = if (isListMode) {
                                "Ketuk kata untuk membuka kartu 3D"
                            } else {
                                "Ketuk kartu untuk melihat arti & contoh"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50))
                            .clickable { onToggleRomaji() }
                            .testTag("flashcard_toggle_romaji")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (uiState.preferences.showRomaji) {
                                    Icons.Rounded.Visibility
                                } else {
                                    Icons.Rounded.VisibilityOff
                                },
                                contentDescription = "Tampilkan atau sembunyikan cara baca",
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = if (uiState.preferences.showRomaji) "Romaji On" else "Romaji Off",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item(key = "language_selector") {
                LanguageSelectorPill(
                    selected = language,
                    onSelect = onSelectLanguage
                )
            }

            item(key = "level_strip") {
                LevelProgressionStrip(
                    levels = uiState.levelsForLanguage,
                    activeLevelCode = uiState.activeLevel?.levelCode
                        ?: uiState.preferences.activeLevelCode(language),
                    onSelectLevel = onSelectLevel
                )
            }

            item(key = "open_scripts_btn") {
                OutlinedButton(
                    onClick = onOpenScripts,
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("flashcard_open_aksara_btn")
                ) {
                    Text(
                        text = if (language == LanguageTrack.JAPANESE) {
                            "Pelajari Tabel Hiragana, Katakana & Kanji"
                        } else {
                            "Pelajari Tabel Hangul & Aturan Batchim"
                        },
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            item(key = "mastery_filters") {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(end = 8.dp)
                ) {
                    items(FlashcardFilter.entries) { filter ->
                        val selected = filter == uiState.flashcardFilter
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectFilter(filter) },
                            label = { Text(filter.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("flashcard_filter_${filter.name.lowercase()}")
                        )
                    }
                }
            }

            item(key = "category_filters") {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(end = 8.dp)
                ) {
                    items(VocabCategory.entries) { category ->
                        val selected = category == uiState.selectedCategory
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectCategory(category) },
                            label = { Text(category.label) },
                            modifier = Modifier.testTag("flashcard_cat_${category.name.lowercase()}")
                        )
                    }
                }
            }

            item(key = "search_and_view_mode") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = {
                            searchQuery = it
                            currentIndex = 0
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("flashcard_search_input"),
                        placeholder = { Text("Cari kosakata, bacaan, atau arti...") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = "Cari kosakata"
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = {
                                        searchQuery = ""
                                        currentIndex = 0
                                    },
                                    modifier = Modifier.testTag("flashcard_search_clear")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Hapus pencarian"
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        FilterChip(
                            selected = !isListMode,
                            onClick = { isListMode = false },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Style,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            label = { Text("Kartu 3D") },
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("flashcard_mode_card")
                        )
                        FilterChip(
                            selected = isListMode,
                            onClick = { isListMode = true },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.FormatListBulleted,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            label = { Text("Daftar Kata (${filteredCards.size})") },
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("flashcard_mode_list")
                        )
                    }
                }
            }

            if (filteredCards.isEmpty()) {
                item(key = "empty_state") {
                    EmptyFlashcardsCard(
                        onResetFilters = {
                            searchQuery = ""
                            onSelectCategory(VocabCategory.ALL)
                            onSelectFilter(FlashcardFilter.ALL)
                        }
                    )
                }
            } else {
                val safeIndex = currentIndex.coerceIn(0, filteredCards.lastIndex)
                val activeCard = filteredCards[safeIndex]

                if (isListMode) {
                    itemsIndexed(
                        items = filteredCards,
                        key = { _, card -> card.id }
                    ) { index, card ->
                        FlashcardListItemCard(
                            card = card,
                            index = index,
                            language = language,
                            showRomaji = uiState.preferences.showRomaji,
                            isCurrent = index == safeIndex,
                            onClick = {
                                currentIndex = index
                                isFlipped = false
                                isListMode = false
                            },
                            onSpeak = onSpeak
                        )
                    }
                } else {
                    item(key = "deck_progress") {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Kartu ${safeIndex + 1} dari ${filteredCards.size}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                MasteryStatusBadge(masteryLevel = activeCard.masteryLevel)
                            }
                            LinearProgressIndicator(
                                progress = { (safeIndex + 1).toFloat() / filteredCards.size.toFloat() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            )
                        }
                    }

                    item(key = "flip_card") {
                        AnimatedContent(
                            targetState = activeCard.id,
                            label = "card_switch_anim"
                        ) { _ ->
                            FlippableVocabCard(
                                card = activeCard,
                                language = language,
                                isFlipped = isFlipped,
                                showRomaji = uiState.preferences.showRomaji,
                                onFlip = { isFlipped = !isFlipped },
                                onSpeak = onSpeak
                            )
                        }
                    }

                    item(key = "nav_controls") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedButton(
                                onClick = {
                                    isFlipped = false
                                    currentIndex = if (safeIndex > 0) safeIndex - 1 else filteredCards.lastIndex
                                },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("flashcard_prev_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Kartu sebelumnya",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("Sebelumnya")
                            }

                            OutlinedButton(
                                onClick = {
                                    isFlipped = false
                                    currentIndex = (safeIndex + 1) % filteredCards.size
                                },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("flashcard_next_btn")
                            ) {
                                Text("Berikutnya")
                                Spacer(Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Kartu berikutnya",
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    item(key = "srs_actions") {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "Seberapa ingat kosakata ini?",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    val soraColors = LocalSoraColors.current
                                    Button(
                                        onClick = {
                                            onRateCard(activeCard.id, 1)
                                            isFlipped = false
                                            currentIndex = (safeIndex + 1) % filteredCards.size
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .testTag("flashcard_rate_again"),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.errorContainer,
                                            contentColor = MaterialTheme.colorScheme.onErrorContainer
                                        ),
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp)
                                    ) {
                                        Text("Ulangi", style = MaterialTheme.typography.labelLarge)
                                    }
                                    Button(
                                        onClick = {
                                            onRateCard(activeCard.id, 2)
                                            isFlipped = false
                                            currentIndex = (safeIndex + 1) % filteredCards.size
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .testTag("flashcard_rate_good"),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = soraColors.streakGoldContainer,
                                            contentColor = soraColors.onStreakGoldContainer
                                        ),
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp)
                                    ) {
                                        Text("Lumayan", style = MaterialTheme.typography.labelLarge)
                                    }
                                    Button(
                                        onClick = {
                                            onRateCard(activeCard.id, 3)
                                            isFlipped = false
                                            currentIndex = (safeIndex + 1) % filteredCards.size
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .testTag("flashcard_rate_mastered"),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = soraColors.successContainer,
                                            contentColor = soraColors.onSuccessContainer
                                        ),
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp)
                                    ) {
                                        Text("Hafal!", style = MaterialTheme.typography.labelLarge)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item(key = "bottom_spacer") {
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun FlippableVocabCard(
    card: FlashcardEntity,
    language: LanguageTrack,
    isFlipped: Boolean,
    showRomaji: Boolean,
    onFlip: () -> Unit,
    onSpeak: (String, LanguageTrack) -> Unit,
) {
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "card_flip_rotation"
    )
    val density = LocalDensity.current.density
    val showingBack = rotation > 90f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(310.dp)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 14f * density
            }
            .clip(MaterialTheme.shapes.extraLarge)
            .clickable { onFlip() }
            .testTag("flashcard_flip_surface"),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(
            containerColor = if (showingBack) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = 1.5.dp,
            color = if (showingBack) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        )
    ) {
        if (!showingBack) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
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
                            text = card.category,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                    SpeakerIconButton(
                        onClick = { onSpeak(card.nativeText, language) }
                    )
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = card.nativeText,
                        style = MaterialTheme.typography.displayLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (showRomaji) {
                        Text(
                            text = card.readingText,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Row(
                    modifier = Modifier.align(Alignment.BottomCenter),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Flip,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Ketuk kartu untuk balik",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f }
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Arti Kosakata",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = card.meaningId,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    SpeakerIconButton(
                        onClick = { onSpeak(card.exampleNative, language) }
                    )
                }

                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Contoh Kalimat",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = card.exampleNative,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (showRomaji) {
                            Text(
                                text = card.exampleReading,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = "\"${card.exampleMeaning}\"",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = "Catatan: ${card.culturalNote}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun EmptyFlashcardsCard(onResetFilters: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Style,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(44.dp)
            )
            Text(
                text = "Belum ada kartu di filter ini",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Coba ubah kategori, kata kunci pencarian, atau tampilkan semua kartu.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Button(onClick = onResetFilters) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Tampilkan Semua")
            }
        }
    }
}
