package com.example.data

enum class Discipline(val label: String, val shortLabel: String) {
    GYNAECOLOGY("Gynaecology", "GYNAE"),
    OBSTETRICS("Obstetrics", "OBS")
}

enum class Priority(val label: String, val badgeText: String) {
    MUST_CRACK("Must-Crack", "🔥🔥🔥"),
    HIGH_YIELD("High-Yield", "🔥🔥"),
    MODERATE("Moderate", "⭐")
}

data class BoxCard(
    val id: String,
    val code: String,
    val category: String,
    val focus: String
)

data class VivaQuestion(
    val id: String,
    val topicId: String,
    val discipline: Discipline,
    val title: String,
    val question: String,
    val answer: String,
    val batchTag: String,
    val examiners: List<String> = emptyList(),
    val isOob: Boolean = false
)

data class StudyTopic(
    val id: String,
    val number: Int,
    val discipline: Discipline,
    val title: String,
    val subtitle: String,
    val priority: Priority,
    val boxCards: List<BoxCard>,
    val questions: List<VivaQuestion>
)

data class LongCaseCrossQa(
    val id: String,
    val question: String,
    val answer: String
)

data class LongCaseItem(
    val id: String,
    val discipline: Discipline,
    val title: String,
    val subtitle: String,
    val isMostCommon: Boolean,
    val diagnosisTemplate: String,
    val formatTraps: List<String>,
    val checklist: List<Pair<String, String>>,
    val crossQuestions: List<LongCaseCrossQa>
)

data class VivaTrap(
    val id: String,
    val number: Int,
    val neverDo: String,
    val doInstead: String,
    val contextTag: String
)

data class ExaminerProfile(
    val id: String,
    val name: String,
    val tagline: String,
    val favoriteTopics: List<String>,
    val boardTip: String,
    val searchKey: String
)

data class FormulaItem(
    val id: String,
    val category: String,
    val label: String,
    val value: String,
    val note: String = ""
)
