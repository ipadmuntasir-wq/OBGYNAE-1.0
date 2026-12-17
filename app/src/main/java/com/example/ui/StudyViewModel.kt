package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BoxCard
import com.example.data.Discipline
import com.example.data.ExaminerProfile
import com.example.data.FormulaItem
import com.example.data.LongCaseItem
import com.example.data.Priority
import com.example.data.StudyProgressState
import com.example.data.StudyProgressStore
import com.example.data.StudyRepository
import com.example.data.StudyTopic
import com.example.data.VivaQuestion
import com.example.data.VivaTrap
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class BankFilter(val label: String) {
    ALL("All"),
    GYNAE("Gynae"),
    OBS("Obs")
}

enum class TopicChipFilter(val label: String) {
    ALL("All Topics"),
    MUST_CRACK("Must-Crack"),
    HAS_OOB("OOB Traps"),
    IN_PROGRESS("Unfinished")
}

enum class DrillDeckMode(val label: String) {
    ALL("All High-Yield"),
    OOB_ONLY("OOB Traps Only"),
    GYNAE("Gynae"),
    OBS("Obs"),
    BOOKMARKED("Bookmarked"),
    UNMASTERED("Unmastered")
}

data class SearchResults(
    val topics: List<StudyTopic> = emptyList(),
    val boxCards: List<Pair<StudyTopic, BoxCard>> = emptyList(),
    val questions: List<VivaQuestion> = emptyList(),
    val longCases: List<LongCaseItem> = emptyList(),
    val traps: List<VivaTrap> = emptyList(),
    val formulas: List<FormulaItem> = emptyList()
) {
    val isEmpty: Boolean
        get() = topics.isEmpty() && boxCards.isEmpty() && questions.isEmpty() &&
            longCases.isEmpty() && traps.isEmpty() && formulas.isEmpty()
}

data class StudyUiState(
    val progress: StudyProgressState = StudyProgressState(),
    val bankFilter: BankFilter = BankFilter.ALL,
    val topicChipFilter: TopicChipFilter = TopicChipFilter.ALL,
    val selectedTopicId: String? = null,
    val hideAnswersInTopic: Boolean = false,
    val revealedAnswerIdsInTopic: Set<String> = emptySet(),
    val searchQuery: String = "",
    val isSearchActive: Boolean = false,
    val drillMode: DrillDeckMode = DrillDeckMode.ALL,
    val drillExaminerFilter: String? = null,
    val drillIndex: Int = 0,
    val drillCardRevealed: Boolean = false,
    val drillSessionCorrect: Int = 0,
    val drillSessionTotal: Int = 0,
    val casesDisciplineFilter: BankFilter = BankFilter.ALL,
    val hideFormulaValues: Boolean = false,
    val revealedFormulaIds: Set<String> = emptySet(),
    val selectedExaminerForSheet: ExaminerProfile? = null
) {
    val allTopics: List<StudyTopic> get() = StudyRepository.allTopics
    val allQuestions: List<VivaQuestion> get() = StudyRepository.allQuestions
    val allBoxCardsCount: Int get() = StudyRepository.allBoxCards.size
    val allQuestionsCount: Int get() = StudyRepository.allQuestions.size

    val filteredTopics: List<StudyTopic>
        get() = allTopics.filter { topic ->
            val matchesDisc = when (bankFilter) {
                BankFilter.ALL -> true
                BankFilter.GYNAE -> topic.discipline == Discipline.GYNAECOLOGY
                BankFilter.OBS -> topic.discipline == Discipline.OBSTETRICS
            }
            val matchesChip = when (topicChipFilter) {
                TopicChipFilter.ALL -> true
                TopicChipFilter.MUST_CRACK -> topic.priority == Priority.MUST_CRACK
                TopicChipFilter.HAS_OOB -> topic.questions.any { it.isOob }
                TopicChipFilter.IN_PROGRESS -> {
                    val qDone = topic.questions.count { it.id in progress.masteredQuestionIds }
                    val bDone = topic.boxCards.count { it.id in progress.tickedBoxCardIds }
                    qDone < topic.questions.size || bDone < topic.boxCards.size
                }
            }
            matchesDisc && matchesChip
        }

    val filteredCases: List<LongCaseItem>
        get() = StudyRepository.longCases.filter { item ->
            when (casesDisciplineFilter) {
                BankFilter.ALL -> true
                BankFilter.GYNAE -> item.discipline == Discipline.GYNAECOLOGY
                BankFilter.OBS -> item.discipline == Discipline.OBSTETRICS
            }
        }

    val drillDeck: List<VivaQuestion>
        get() {
            val base = StudyRepository.allQuestions.filter { q ->
                val matchesMode = when (drillMode) {
                    DrillDeckMode.ALL -> true
                    DrillDeckMode.OOB_ONLY -> q.isOob
                    DrillDeckMode.GYNAE -> q.discipline == Discipline.GYNAECOLOGY
                    DrillDeckMode.OBS -> q.discipline == Discipline.OBSTETRICS
                    DrillDeckMode.BOOKMARKED -> q.id in progress.bookmarkedQuestionIds
                    DrillDeckMode.UNMASTERED -> q.id !in progress.masteredQuestionIds
                }
                val matchesExaminer = drillExaminerFilter == null ||
                    q.examiners.any { it.equals(drillExaminerFilter, ignoreCase = true) }
                matchesMode && matchesExaminer
            }
            return base
        }

    val searchResults: SearchResults
        get() {
            val q = searchQuery.trim()
            if (q.isEmpty()) return SearchResults()
            val topics = allTopics.filter {
                it.title.contains(q, ignoreCase = true) ||
                    it.subtitle.contains(q, ignoreCase = true)
            }
            val boxCards = allTopics.flatMap { topic ->
                topic.boxCards.filter {
                    it.code.contains(q, ignoreCase = true) ||
                        it.focus.contains(q, ignoreCase = true) ||
                        it.category.contains(q, ignoreCase = true)
                }.map { topic to it }
            }
            val questions = allQuestions.filter {
                it.title.contains(q, ignoreCase = true) ||
                    it.question.contains(q, ignoreCase = true) ||
                    it.answer.contains(q, ignoreCase = true) ||
                    it.batchTag.contains(q, ignoreCase = true) ||
                    it.examiners.any { ex -> ex.contains(q, ignoreCase = true) }
            }
            val longCases = StudyRepository.longCases.filter {
                it.title.contains(q, ignoreCase = true) ||
                    it.diagnosisTemplate.contains(q, ignoreCase = true) ||
                    it.crossQuestions.any { cq ->
                        cq.question.contains(q, ignoreCase = true) ||
                            cq.answer.contains(q, ignoreCase = true)
                    }
            }
            val traps = StudyRepository.traps.filter {
                it.neverDo.contains(q, ignoreCase = true) ||
                    it.doInstead.contains(q, ignoreCase = true) ||
                    it.contextTag.contains(q, ignoreCase = true)
            }
            val formulas = StudyRepository.formulas.filter {
                it.label.contains(q, ignoreCase = true) ||
                    it.value.contains(q, ignoreCase = true) ||
                    it.note.contains(q, ignoreCase = true)
            }
            return SearchResults(topics, boxCards, questions, longCases, traps, formulas)
        }
}

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val store = StudyProgressStore(application)
    private val localState = MutableStateFlow(StudyUiState())

    val uiState: StateFlow<StudyUiState> = combine(
        store.progressFlow,
        localState
    ) { progress, state ->
        val deckSize = state.copy(progress = progress).drillDeck.size
        val safeIndex = if (deckSize == 0) 0 else state.drillIndex.coerceIn(0, deckSize - 1)
        state.copy(progress = progress, drillIndex = safeIndex)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StudyUiState()
    )

    fun setBankFilter(filter: BankFilter) {
        localState.update { it.copy(bankFilter = filter) }
    }

    fun setTopicChipFilter(filter: TopicChipFilter) {
        localState.update { it.copy(topicChipFilter = filter) }
    }

    fun selectTopic(topicId: String?) {
        localState.update {
            it.copy(
                selectedTopicId = topicId,
                revealedAnswerIdsInTopic = emptySet()
            )
        }
    }

    fun toggleHideAnswersInTopic() {
        localState.update {
            it.copy(
                hideAnswersInTopic = !it.hideAnswersInTopic,
                revealedAnswerIdsInTopic = emptySet()
            )
        }
    }

    fun toggleRevealAnswerInTopic(questionId: String) {
        localState.update { state ->
            val updated = if (questionId in state.revealedAnswerIdsInTopic) {
                state.revealedAnswerIdsInTopic - questionId
            } else {
                state.revealedAnswerIdsInTopic + questionId
            }
            state.copy(revealedAnswerIdsInTopic = updated)
        }
    }

    fun setSearchActive(active: Boolean) {
        localState.update {
            it.copy(
                isSearchActive = active,
                searchQuery = if (!active) "" else it.searchQuery
            )
        }
    }

    fun updateSearchQuery(query: String) {
        localState.update { it.copy(searchQuery = query) }
    }

    fun setCasesDisciplineFilter(filter: BankFilter) {
        localState.update { it.copy(casesDisciplineFilter = filter) }
    }

    fun setDrillMode(mode: DrillDeckMode) {
        localState.update {
            it.copy(
                drillMode = mode,
                drillIndex = 0,
                drillCardRevealed = false
            )
        }
    }

    fun setDrillExaminerFilter(examinerKey: String?) {
        localState.update {
            it.copy(
                drillExaminerFilter = examinerKey,
                drillIndex = 0,
                drillCardRevealed = false
            )
        }
    }

    fun toggleDrillCardReveal() {
        localState.update { it.copy(drillCardRevealed = !it.drillCardRevealed) }
    }

    fun gradeDrillCard(gotIt: Boolean, questionId: String) {
        viewModelScope.launch {
            store.markQuestionMastered(questionId, gotIt)
        }
        localState.update { state ->
            val deckSize = state.copy(progress = uiState.value.progress).drillDeck.size.coerceAtLeast(1)
            val nextIdx = (state.drillIndex + 1) % deckSize
            state.copy(
                drillIndex = nextIdx,
                drillCardRevealed = false,
                drillSessionCorrect = state.drillSessionCorrect + if (gotIt) 1 else 0,
                drillSessionTotal = state.drillSessionTotal + 1
            )
        }
    }

    fun stepDrillCard(delta: Int) {
        localState.update { state ->
            val deckSize = state.copy(progress = uiState.value.progress).drillDeck.size.coerceAtLeast(1)
            val next = ((state.drillIndex + delta) % deckSize + deckSize) % deckSize
            state.copy(drillIndex = next, drillCardRevealed = false)
        }
    }

    fun toggleHideFormulaValues() {
        localState.update {
            it.copy(
                hideFormulaValues = !it.hideFormulaValues,
                revealedFormulaIds = emptySet()
            )
        }
    }

    fun toggleRevealFormula(id: String) {
        localState.update { state ->
            val updated = if (id in state.revealedFormulaIds) {
                state.revealedFormulaIds - id
            } else {
                state.revealedFormulaIds + id
            }
            state.copy(revealedFormulaIds = updated)
        }
    }

    fun setSelectedExaminerForSheet(examiner: ExaminerProfile?) {
        localState.update { it.copy(selectedExaminerForSheet = examiner) }
    }

    fun toggleBoxCard(id: String) {
        viewModelScope.launch { store.toggleBoxCard(id) }
    }

    fun toggleMasteredQuestion(id: String) {
        viewModelScope.launch { store.toggleMasteredQuestion(id) }
    }

    fun toggleBookmarkedQuestion(id: String) {
        viewModelScope.launch { store.toggleBookmarkedQuestion(id) }
    }

    fun toggleChecklistItem(id: String) {
        viewModelScope.launch { store.toggleChecklistItem(id) }
    }

    fun toggleSafeTrap(id: String) {
        viewModelScope.launch { store.toggleSafeTrap(id) }
    }

    fun toggleDarkMode(currentlyDark: Boolean) {
        viewModelScope.launch { store.setDarkModeOverride(!currentlyDark) }
    }
}
