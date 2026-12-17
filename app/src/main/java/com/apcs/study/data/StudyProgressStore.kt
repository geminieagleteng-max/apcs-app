package com.apcs.study.data

import android.content.Context

class StudyProgressStore(context: Context) {
    private val prefs = context.getSharedPreferences("apcs_study_prefs", Context.MODE_PRIVATE)

    fun loadBookmarks(): Set<String> =
        prefs.getStringSet(KEY_BOOKMARKS, emptySet())?.toSet() ?: emptySet()

    fun saveBookmarks(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_BOOKMARKS, ids).apply()
    }

    fun loadCorrectIds(): Set<String> =
        prefs.getStringSet(KEY_CORRECT, emptySet())?.toSet() ?: emptySet()

    fun loadWrongIds(): Set<String> =
        prefs.getStringSet(KEY_WRONG, emptySet())?.toSet() ?: emptySet()

    fun saveQuizStats(correctIds: Set<String>, wrongIds: Set<String>) {
        prefs.edit()
            .putStringSet(KEY_CORRECT, correctIds)
            .putStringSet(KEY_WRONG, wrongIds)
            .apply()
    }

    fun loadDarkMode(): Boolean = prefs.getBoolean(KEY_DARK_MODE, false)

    fun saveDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    companion object {
        private const val KEY_BOOKMARKS = "header_bookmarks"
        private const val KEY_CORRECT = "quiz_correct_ids"
        private const val KEY_WRONG = "quiz_wrong_ids"
        private const val KEY_DARK_MODE = "dark_mode"
    }
}
