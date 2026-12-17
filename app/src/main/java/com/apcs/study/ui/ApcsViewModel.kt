package com.apcs.study.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.apcs.study.data.HeaderData
import com.apcs.study.data.HeaderQuizGenerator
import com.apcs.study.data.QuizData
import com.apcs.study.data.StudyProgressStore
import com.apcs.study.model.ApcsQuestion
import com.apcs.study.model.HeaderCategory
import com.apcs.study.model.HeaderEntry
import com.apcs.study.model.HeaderQuizMode
import com.apcs.study.model.HeaderQuizQuestion
import com.apcs.study.model.QuizTopic
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

data class ApcsUiState(
    val activeTab: Int = 0,
    val isDarkMode: Boolean = false,
    val statusMessage: String? = null,

    // Header cheat sheet
    val allHeaders: List<HeaderEntry> = HeaderData.entries,
    val headerQuery: String = "",
    val headerCategory: HeaderCategory? = null,
    val bookmarkedOnly: Boolean = false,
    val bookmarkedIds: Set<String> = emptySet(),
    val selectedHeader: HeaderEntry? = null,

    // Header / STL Quick Quiz
    val headerQuizMode: HeaderQuizMode = HeaderQuizMode.MIXED,
    val headerQuizQuestion: HeaderQuizQuestion = HeaderQuizGenerator.nextQuestion(HeaderQuizMode.MIXED),
    val headerQuizSelected: Int? = null,
    val headerQuizStreak: Int = 0,
    val headerQuizCorrect: Int = 0,
    val headerQuizTotal: Int = 0,

    // APCS Quiz
    val allQuestions: List<ApcsQuestion> = QuizData.questions,
    val quizTopic: QuizTopic? = null,
    val wrongOnly: Boolean = false,
    val currentQuestionId: String? = QuizData.questions.firstOrNull()?.id,
    val selectedOptionIndex: Int? = null,
    val correctIds: Set<String> = emptySet(),
    val wrongIds: Set<String> = emptySet()
) {
    val filteredHeaders: List<HeaderEntry>
        get() {
            val q = headerQuery.trim()
            return allHeaders.filter { item ->
                val matchCat = headerCategory == null || item.category == headerCategory
                val matchBookmark = !bookmarkedOnly || item.id in bookmarkedIds
                val matchQuery = q.isEmpty() ||
                    item.name.contains(q, ignoreCase = true) ||
                    item.summary.contains(q, ignoreCase = true) ||
                    item.examTip.contains(q, ignoreCase = true) ||
                    item.functions.any {
                        it.signature.contains(q, ignoreCase = true) ||
                            it.description.contains(q, ignoreCase = true)
                    }
                matchCat && matchBookmark && matchQuery
            }
        }

    val filteredQuestions: List<ApcsQuestion>
        get() = allQuestions.filter { q ->
            val matchTopic = quizTopic == null || q.topic == quizTopic
            val matchWrong = !wrongOnly || q.id in wrongIds
            matchTopic && matchWrong
        }

    val currentQuestion: ApcsQuestion?
        get() {
            val list = filteredQuestions
            if (selectedOptionIndex != null && currentQuestionId != null) {
                return allQuestions.find { it.id == currentQuestionId } ?: list.firstOrNull()
            }
            if (list.isEmpty()) return null
            return list.find { it.id == currentQuestionId } ?: list.first()
        }

    val currentQuestionIndex: Int
        get() {
            val cur = currentQuestion ?: return -1
            return filteredQuestions.indexOfFirst { it.id == cur.id }
        }

    val attemptedCount: Int get() = (correctIds + wrongIds).size
}

class ApcsViewModel(application: Application) : AndroidViewModel(application) {
    private val store = StudyProgressStore(application)
    private val _uiState = MutableStateFlow(
        ApcsUiState(
            isDarkMode = store.loadDarkMode(),
            bookmarkedIds = store.loadBookmarks(),
            correctIds = store.loadCorrectIds(),
            wrongIds = store.loadWrongIds()
        )
    )
    val uiState: StateFlow<ApcsUiState> = _uiState.asStateFlow()

    fun selectTab(tab: Int) {
        _uiState.update { it.copy(activeTab = tab, statusMessage = null) }
    }

    fun toggleDarkMode() {
        _uiState.update { state ->
            val next = !state.isDarkMode
            store.saveDarkMode(next)
            state.copy(isDarkMode = next)
        }
    }

    fun showMessage(msg: String) {
        _uiState.update { it.copy(statusMessage = msg) }
    }

    fun clearMessage() {
        _uiState.update { it.copy(statusMessage = null) }
    }

    // Header actions
    fun setHeaderQuery(query: String) {
        _uiState.update { it.copy(headerQuery = query) }
    }

    fun setHeaderCategory(category: HeaderCategory?) {
        _uiState.update { it.copy(headerCategory = category, bookmarkedOnly = false) }
    }

    fun toggleBookmarkedOnly() {
        _uiState.update {
            val next = !it.bookmarkedOnly
            it.copy(bookmarkedOnly = next, headerCategory = if (next) null else it.headerCategory)
        }
    }

    fun toggleBookmark(id: String) {
        _uiState.update { state ->
            val updated = if (id in state.bookmarkedIds) {
                state.bookmarkedIds - id
            } else {
                state.bookmarkedIds + id
            }
            store.saveBookmarks(updated)
            state.copy(bookmarkedIds = updated)
        }
    }

    fun openHeaderDetail(entry: HeaderEntry) {
        _uiState.update { it.copy(selectedHeader = entry) }
    }

    fun openHeaderById(id: String) {
        val entry = _uiState.value.allHeaders.find { it.id == id } ?: return
        _uiState.update { it.copy(selectedHeader = entry) }
    }

    fun closeHeaderDetail() {
        _uiState.update { it.copy(selectedHeader = null) }
    }

    // Header / STL Quick Quiz actions
    fun setHeaderQuizMode(mode: HeaderQuizMode) {
        _uiState.update { state ->
            state.copy(
                headerQuizMode = mode,
                headerQuizQuestion = HeaderQuizGenerator.nextQuestion(mode, state.headerQuizQuestion.id),
                headerQuizSelected = null
            )
        }
    }

    fun selectHeaderQuizAnswer(optionIndex: Int) {
        _uiState.update { state ->
            if (state.headerQuizSelected != null) return@update state
            val isRight = optionIndex == state.headerQuizQuestion.answerIndex
            state.copy(
                headerQuizSelected = optionIndex,
                headerQuizStreak = if (isRight) state.headerQuizStreak + 1 else 0,
                headerQuizCorrect = if (isRight) state.headerQuizCorrect + 1 else state.headerQuizCorrect,
                headerQuizTotal = state.headerQuizTotal + 1
            )
        }
    }

    fun nextHeaderQuizQuestion() {
        _uiState.update { state ->
            state.copy(
                headerQuizQuestion = HeaderQuizGenerator.nextQuestion(
                    state.headerQuizMode,
                    state.headerQuizQuestion.id
                ),
                headerQuizSelected = null
            )
        }
    }

    fun resetHeaderQuizStats() {
        _uiState.update {
            it.copy(
                headerQuizStreak = 0,
                headerQuizCorrect = 0,
                headerQuizTotal = 0,
                headerQuizSelected = null,
                headerQuizQuestion = HeaderQuizGenerator.nextQuestion(it.headerQuizMode, it.headerQuizQuestion.id),
                statusMessage = "已重設標頭測驗計分"
            )
        }
    }

    // Quiz actions
    fun setQuizTopic(topic: QuizTopic?) {
        _uiState.update { state ->
            val next = state.copy(quizTopic = topic, wrongOnly = false, selectedOptionIndex = null)
            next.copy(currentQuestionId = next.filteredQuestions.firstOrNull()?.id)
        }
    }

    fun toggleWrongOnly() {
        _uiState.update { state ->
            val nextWrong = !state.wrongOnly
            val next = state.copy(
                wrongOnly = nextWrong,
                quizTopic = if (nextWrong) null else state.quizTopic,
                selectedOptionIndex = null
            )
            next.copy(currentQuestionId = next.filteredQuestions.firstOrNull()?.id)
        }
    }

    fun selectAnswer(optionIndex: Int) {
        _uiState.update { state ->
            if (state.selectedOptionIndex != null) return@update state
            val q = state.currentQuestion ?: return@update state
            val isCorrect = optionIndex == q.answerIndex
            val newCorrect = if (isCorrect) state.correctIds + q.id else state.correctIds - q.id
            val newWrong = if (isCorrect) state.wrongIds - q.id else state.wrongIds + q.id
            store.saveQuizStats(newCorrect, newWrong)
            state.copy(
                currentQuestionId = q.id,
                selectedOptionIndex = optionIndex,
                correctIds = newCorrect,
                wrongIds = newWrong
            )
        }
    }

    fun retryCurrentQuestion() {
        _uiState.update { it.copy(selectedOptionIndex = null) }
    }

    fun goPrevQuestion() {
        _uiState.update { state ->
            val list = state.filteredQuestions
            if (list.isEmpty()) return@update state
            val idx = state.currentQuestionIndex.coerceAtLeast(0)
            val prevIdx = if (idx > 0) idx - 1 else list.lastIndex
            state.copy(currentQuestionId = list[prevIdx].id, selectedOptionIndex = null)
        }
    }

    fun goNextQuestion() {
        _uiState.update { state ->
            val list = state.filteredQuestions
            if (list.isEmpty()) return@update state.copy(selectedOptionIndex = null)
            val idx = state.currentQuestionIndex
            val nextIdx = if (idx < 0) 0 else (idx + 1) % list.size
            state.copy(currentQuestionId = list[nextIdx].id, selectedOptionIndex = null)
        }
    }

    fun goRandomQuestion() {
        _uiState.update { state ->
            val list = state.filteredQuestions
            if (list.size <= 1) return@update state.copy(selectedOptionIndex = null)
            val curId = state.currentQuestion?.id
            val candidates = list.filter { it.id != curId }
            val picked = candidates[Random.nextInt(candidates.size)]
            state.copy(currentQuestionId = picked.id, selectedOptionIndex = null)
        }
    }

    fun jumpToQuestion(id: String) {
        _uiState.update {
            it.copy(currentQuestionId = id, selectedOptionIndex = null)
        }
    }

    fun resetQuizProgress() {
        store.saveQuizStats(emptySet(), emptySet())
        _uiState.update {
            it.copy(
                correctIds = emptySet(),
                wrongIds = emptySet(),
                wrongOnly = false,
                selectedOptionIndex = null,
                statusMessage = "已重設所有作答進度"
            )
        }
    }
}
