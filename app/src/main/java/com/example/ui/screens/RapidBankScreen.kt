package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.BoxCard
import com.example.data.StudyRepository
import com.example.data.StudyTopic
import com.example.ui.BankFilter
import com.example.ui.StudyUiState
import com.example.ui.TopicChipFilter
import com.example.ui.components.BoxCardChip
import com.example.ui.components.DisciplineBadge
import com.example.ui.components.PriorityBadge
import com.example.ui.components.VivaQuestionCard
import com.example.ui.theme.rememberSemanticColors

@Composable
fun RapidBankScreen(
    uiState: StudyUiState,
    isExpandedScreen: Boolean,
    onSelectBankFilter: (BankFilter) -> Unit,
    onSelectChipFilter: (TopicChipFilter) -> Unit,
    onSelectTopic: (String?) -> Unit,
    onToggleBoxCard: (String) -> Unit,
    onToggleMastered: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleHideAnswers: () -> Unit,
    onRevealAnswer: (String) -> Unit,
    onLaunchRapidDrill: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedTopic = uiState.selectedTopicId?.let { StudyRepository.getTopicById(it) }

    if (isExpandedScreen) {
        val activeTopic = selectedTopic ?: uiState.filteredTopics.firstOrNull()
        Row(modifier = modifier.fillMaxSize()) {
            TopicListPane(
                uiState = uiState,
                selectedTopicId = activeTopic?.id,
                onSelectBankFilter = onSelectBankFilter,
                onSelectChipFilter = onSelectChipFilter,
                onSelectTopic = onSelectTopic,
                onLaunchRapidDrill = onLaunchRapidDrill,
                modifier = Modifier
                    .weight(0.45f)
                    .fillMaxSize()
            )
            if (activeTopic != null) {
                TopicDetailPane(
                    topic = activeTopic,
                    uiState = uiState,
                    showBackButton = false,
                    onBack = { onSelectTopic(null) },
                    onToggleBoxCard = onToggleBoxCard,
                    onToggleMastered = onToggleMastered,
                    onToggleBookmark = onToggleBookmark,
                    onToggleHideAnswers = onToggleHideAnswers,
                    onRevealAnswer = onRevealAnswer,
                    modifier = Modifier
                        .weight(0.55f)
                        .fillMaxSize()
                )
            }
        }
    } else {
        if (selectedTopic != null) {
            BackHandler { onSelectTopic(null) }
            TopicDetailPane(
                topic = selectedTopic,
                uiState = uiState,
                showBackButton = true,
                onBack = { onSelectTopic(null) },
                onToggleBoxCard = onToggleBoxCard,
                onToggleMastered = onToggleMastered,
                onToggleBookmark = onToggleBookmark,
                onToggleHideAnswers = onToggleHideAnswers,
                onRevealAnswer = onRevealAnswer,
                modifier = modifier.fillMaxSize()
            )
        } else {
            TopicListPane(
                uiState = uiState,
                selectedTopicId = null,
                onSelectBankFilter = onSelectBankFilter,
                onSelectChipFilter = onSelectChipFilter,
                onSelectTopic = onSelectTopic,
                onLaunchRapidDrill = onLaunchRapidDrill,
                modifier = modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun TopicListPane(
    uiState: StudyUiState,
    selectedTopicId: String?,
    onSelectBankFilter: (BankFilter) -> Unit,
    onSelectChipFilter: (TopicChipFilter) -> Unit,
    onSelectTopic: (String?) -> Unit,
    onLaunchRapidDrill: () -> Unit,
    modifier: Modifier = Modifier
) {
    val topics = uiState.filteredTopics
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            MasteryHeroBanner(
                boxTicked = uiState.progress.tickedBoxCardIds.size,
                boxTotal = uiState.allBoxCardsCount,
                qMastered = uiState.progress.masteredQuestionIds.size,
                qTotal = uiState.allQuestionsCount,
                onLaunchRapidDrill = onLaunchRapidDrill
            )
        }

        item {
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("discipline_segmented_row")
            ) {
                BankFilter.entries.forEachIndexed { index, filter ->
                    SegmentedButton(
                        selected = uiState.bankFilter == filter,
                        onClick = { onSelectBankFilter(filter) },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = index,
                            count = BankFilter.entries.size
                        ),
                        modifier = Modifier.testTag("filter_${filter.name.lowercase()}")
                    ) {
                        Text(
                            text = when (filter) {
                                BankFilter.ALL -> "All (17)"
                                BankFilter.GYNAE -> "Gynae (10)"
                                BankFilter.OBS -> "Obs (7)"
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(TopicChipFilter.entries) { chip ->
                    FilterChip(
                        selected = uiState.topicChipFilter == chip,
                        onClick = { onSelectChipFilter(chip) },
                        label = { Text(chip.label) },
                        modifier = Modifier.testTag("chip_${chip.name.lowercase()}")
                    )
                }
            }
        }

        if (topics.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(36.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "All topics in this filter are mastered!",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Switch filters or launch Rapid Drill to review.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(topics, key = { it.id }) { topic ->
                TopicSummaryCard(
                    topic = topic,
                    isSelected = topic.id == selectedTopicId,
                    tickedBoxIds = uiState.progress.tickedBoxCardIds,
                    masteredQIds = uiState.progress.masteredQuestionIds,
                    onClick = { onSelectTopic(topic.id) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun MasteryHeroBanner(
    boxTicked: Int,
    boxTotal: Int,
    qMastered: Int,
    qTotal: Int,
    onLaunchRapidDrill: () -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        primary,
                        primary.copy(alpha = 0.86f)
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val path = Path().apply {
                moveTo(0f, size.height * 0.72f)
                lineTo(size.width * 0.56f, size.height * 0.72f)
                lineTo(size.width * 0.63f, size.height * 0.35f)
                lineTo(size.width * 0.70f, size.height * 0.85f)
                lineTo(size.width * 0.77f, size.height * 0.52f)
                lineTo(size.width * 0.83f, size.height * 0.72f)
                lineTo(size.width, size.height * 0.72f)
            }
            drawPath(
                path = path,
                color = Color.White.copy(alpha = 0.14f),
                style = Stroke(width = 4f, cap = StrokeCap.Round)
            )
            drawCircle(
                color = secondary.copy(alpha = 0.25f),
                radius = size.height * 0.5f,
                center = Offset(size.width * 0.92f, size.height * 0.15f)
            )
        }

        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "FINAL PROF RAPID-CRACK",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.8f),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "29th & 30th Batch Master Bank",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HeroStatPill(
                    label = "Box Cards Ticked",
                    value = "$boxTicked / $boxTotal",
                    modifier = Modifier.weight(1f)
                )
                HeroStatPill(
                    label = "Viva Qs Mastered",
                    value = "$qMastered / $qTotal",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onLaunchRapidDrill,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = primary
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("hero_start_drill_btn")
            ) {
                Icon(
                    imageVector = Icons.Filled.Bolt,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Start Rapid Flashcard Drill",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun HeroStatPill(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = Color.White.copy(alpha = 0.14f)
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.85f)
            )
        }
    }
}

@Composable
private fun TopicSummaryCard(
    topic: StudyTopic,
    isSelected: Boolean,
    tickedBoxIds: Set<String>,
    masteredQIds: Set<String>,
    onClick: () -> Unit
) {
    val semantic = rememberSemanticColors()
    val tickedCount = topic.boxCards.count { it.id in tickedBoxIds }
    val masteredCount = topic.questions.count { it.id in masteredQIds }
    val oobCount = topic.questions.count { it.isOob }
    val progress = if (topic.questions.isNotEmpty()) {
        masteredCount.toFloat() / topic.questions.size.toFloat()
    } else 0f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("topic_card_${topic.id}"),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DisciplineBadge(topic.discipline)
                    PriorityBadge(topic.priority)
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Open topic",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "${topic.number}. ${topic.title}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = topic.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (tickedCount == topic.boxCards.size) {
                        semantic.successContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    }
                ) {
                    Text(
                        text = "Box Cards $tickedCount/${topic.boxCards.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (tickedCount == topic.boxCards.size) {
                            semantic.success
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                if (oobCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = "$oobCount OOB",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "$masteredCount/${topic.questions.size} Qs",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = if (progress >= 1f) semantic.success else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TopicDetailPane(
    topic: StudyTopic,
    uiState: StudyUiState,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onToggleBoxCard: (String) -> Unit,
    onToggleMastered: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleHideAnswers: () -> Unit,
    onRevealAnswer: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var inspectedBoxCard by remember(topic.id) { mutableStateOf<BoxCard?>(topic.boxCards.firstOrNull()) }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (showBackButton) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("topic_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to topics"
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        DisciplineBadge(topic.discipline)
                        PriorityBadge(topic.priority)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${topic.number}. ${topic.title}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "OFFICIAL BOX CARDS (TAP TO TICK)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        val ticked = topic.boxCards.count { it.id in uiState.progress.tickedBoxCardIds }
                        Text(
                            text = "$ticked / ${topic.boxCards.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        topic.boxCards.forEach { card ->
                            BoxCardChip(
                                boxCard = card,
                                isTicked = card.id in uiState.progress.tickedBoxCardIds,
                                isFocused = inspectedBoxCard?.id == card.id,
                                onToggleTick = { onToggleBoxCard(card.id) },
                                onInspect = { inspectedBoxCard = card }
                            )
                        }
                    }

                    AnimatedVisibility(visible = inspectedBoxCard != null) {
                        inspectedBoxCard?.let { card ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${card.code} • ${card.category}: ",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = card.focus,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (uiState.hideAnswersInTopic) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Viva Self-Test Mode",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "Hide instant answers until tapped",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Switch(
                        checked = uiState.hideAnswersInTopic,
                        onCheckedChange = { onToggleHideAnswers() },
                        modifier = Modifier.testTag("hide_answers_switch")
                    )
                }
            }
        }

        items(topic.questions, key = { it.id }) { q ->
            VivaQuestionCard(
                question = q,
                isMastered = q.id in uiState.progress.masteredQuestionIds,
                isBookmarked = q.id in uiState.progress.bookmarkedQuestionIds,
                hideAnswerMode = uiState.hideAnswersInTopic,
                isAnswerRevealed = q.id in uiState.revealedAnswerIdsInTopic,
                onRevealClick = { onRevealAnswer(q.id) },
                onToggleMastered = { onToggleMastered(q.id) },
                onToggleBookmark = { onToggleBookmark(q.id) }
            )
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
