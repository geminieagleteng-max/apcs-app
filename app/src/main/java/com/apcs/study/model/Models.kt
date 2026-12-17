package com.apcs.study.model

enum class HeaderCategory(val label: String) {
    IO("輸入輸出"),
    CONTAINER("STL 容器"),
    ALGORITHM("演算法"),
    STRING("字串字元"),
    MATH("數學位元"),
    UTILITY("工具極值")
}

data class HeaderFunction(
    val signature: String,
    val description: String,
    val complexity: String,
    val usageFormat: String = "",
    val usageExample: String = ""
)

data class HeaderEntry(
    val id: String,
    val name: String,
    val summary: String,
    val category: HeaderCategory,
    val frequency: String,
    val functions: List<HeaderFunction>,
    val exampleCode: String,
    val examTip: String
)

enum class QuizTopic(val label: String) {
    LOOP("迴圈控制"),
    RECURSION("遞迴追蹤"),
    ARRAY("陣列字串"),
    POINTER("指標參考"),
    BITWISE("位元邏輯"),
    FUNCTION("函式作用域"),
    COMPLEXITY("排序複雜度")
}

enum class Difficulty(val label: String) {
    BASIC("基礎"),
    MEDIUM("進階"),
    HARD("挑戰")
}

data class ApcsQuestion(
    val id: String,
    val topic: QuizTopic,
    val difficulty: Difficulty,
    val prompt: String,
    val code: String?,
    val options: List<String>,
    val answerIndex: Int,
    val explanation: String
)
