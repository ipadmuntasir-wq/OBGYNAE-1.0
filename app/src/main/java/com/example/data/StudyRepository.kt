package com.example.data

object StudyRepository {

    val allTopics: List<StudyTopic> = GynaeData.topics + ObsData.topics

    val allQuestions: List<VivaQuestion> = allTopics.flatMap { it.questions }

    val allBoxCards: List<BoxCard> = allTopics.flatMap { it.boxCards }

    val longCases: List<LongCaseItem> = CasesAndBoardData.longCases

    val traps: List<VivaTrap> = CasesAndBoardData.traps

    val examiners: List<ExaminerProfile> = CasesAndBoardData.examiners

    val formulas: List<FormulaItem> = CasesAndBoardData.formulas

    fun getTopicById(topicId: String): StudyTopic? = allTopics.find { it.id == topicId }
}
