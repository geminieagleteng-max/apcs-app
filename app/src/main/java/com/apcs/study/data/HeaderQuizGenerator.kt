package com.apcs.study.data

import com.apcs.study.model.HeaderEntry
import com.apcs.study.model.HeaderQuizMode
import com.apcs.study.model.HeaderQuizQuestion
import kotlin.random.Random

object HeaderQuizGenerator {

    private val usableHeaders: List<HeaderEntry> by lazy {
        HeaderData.entries.filter { it.id != "bits" && it.functions.isNotEmpty() }
    }

    private val canonicalComplexities = listOf(
        "O(1)",
        "均攤 O(1)",
        "平均 O(1)",
        "O(log N)",
        "O(N)",
        "O(N log N)",
        "O(N²)"
    )

    private val complexityPairs by lazy {
        usableHeaders.flatMap { h ->
            h.functions
                .filter { it.complexity in canonicalComplexities }
                .map { h to it }
        }
    }

    private var seq = 0

    fun nextQuestion(mode: HeaderQuizMode, lastId: String? = null): HeaderQuizQuestion {
        val actualMode = if (mode == HeaderQuizMode.MIXED) {
            when (Random.nextInt(3)) {
                0 -> HeaderQuizMode.FUNC_TO_HEADER
                1 -> HeaderQuizMode.SUMMARY_TO_HEADER
                else -> HeaderQuizMode.COMPLEXITY
            }
        } else {
            mode
        }

        // Try a few times to avoid repeating the exact same key twice in a row
        repeat(4) {
            val q = when (actualMode) {
                HeaderQuizMode.FUNC_TO_HEADER, HeaderQuizMode.MIXED -> buildFuncToHeader()
                HeaderQuizMode.SUMMARY_TO_HEADER -> buildSummaryToHeader()
                HeaderQuizMode.COMPLEXITY -> buildComplexity()
            }
            if (lastId?.substringBeforeLast('_') != q.id) return q.copy(id = "${q.id}_${++seq}")
        }
        return buildFuncToHeader().copy(id = "fallback_${++seq}")
    }

    private fun buildFuncToHeader(): HeaderQuizQuestion {
        val target = usableHeaders[Random.nextInt(usableHeaders.size)]
        val fn = target.functions[Random.nextInt(target.functions.size)]
        val distractors = usableHeaders
            .filter { it.id != target.id }
            .shuffled()
            .take(3)
            .map { it.name }
        val options = (distractors + target.name).shuffled()
        val answerIdx = options.indexOf(target.name)

        val detail = buildString {
            append("${fn.signature} 屬於 ${target.name}（${target.category.label}）。")
            if (fn.usageFormat.isNotBlank()) {
                append("\n格式：${fn.usageFormat}")
            }
            if (fn.usageExample.isNotBlank()) {
                append("\n範例：${fn.usageExample}")
            }
        }

        return HeaderQuizQuestion(
            id = "f2h_${target.id}_${fn.signature}",
            modeLabel = "函式 → 標頭檔",
            prompt = "下列語法或函式應引入哪一個標準標頭檔？",
            highlightText = fn.signature,
            isHighlightMonospace = true,
            subHint = fn.description,
            options = options,
            answerIndex = answerIdx,
            explanation = detail,
            relatedHeaderId = target.id
        )
    }

    private fun buildSummaryToHeader(): HeaderQuizQuestion {
        val target = usableHeaders[Random.nextInt(usableHeaders.size)]
        val distractors = usableHeaders
            .filter { it.id != target.id }
            .shuffled()
            .take(3)
            .map { it.name }
        val options = (distractors + target.name).shuffled()
        val answerIdx = options.indexOf(target.name)
        val masked = maskHeaderName(target.summary, target.name)

        return HeaderQuizQuestion(
            id = "s2h_${target.id}",
            modeLabel = "用途 → 標頭檔",
            prompt = "下列描述對應哪一個 C++ 標頭檔？",
            highlightText = masked,
            isHighlightMonospace = false,
            subHint = "分類：${target.category.label} · 頻率：${target.frequency}",
            options = options,
            answerIndex = answerIdx,
            explanation = "正確答案為 ${target.name}：${target.summary}\n考場提醒：${target.examTip}",
            relatedHeaderId = target.id
        )
    }

    private fun buildComplexity(): HeaderQuizQuestion {
        if (complexityPairs.isEmpty()) return buildFuncToHeader()
        val (target, fn) = complexityPairs[Random.nextInt(complexityPairs.size)]
        val distractors = canonicalComplexities
            .filter { it != fn.complexity }
            .shuffled()
            .take(3)
        val options = (distractors + fn.complexity).shuffled()
        val answerIdx = options.indexOf(fn.complexity)

        return HeaderQuizQuestion(
            id = "cmp_${target.id}_${fn.signature}",
            modeLabel = "猜時間複雜度",
            prompt = "在 ${target.name} 中，下列語法的時間複雜度為何？",
            highlightText = fn.signature,
            isHighlightMonospace = true,
            subHint = fn.description,
            options = options,
            answerIndex = answerIdx,
            explanation = "${fn.signature} 的時間複雜度為 ${fn.complexity}。\n${fn.description}\n考場提醒：${target.examTip}",
            relatedHeaderId = target.id
        )
    }

    private fun maskHeaderName(summary: String, headerName: String): String {
        val bare = headerName.removePrefix("<").removeSuffix(">")
        var result = Regex("\\b${Regex.escape(bare)}\\b", RegexOption.IGNORE_CASE)
            .replace(summary, "____")
        // Also mask direct substrings for compound words like multiset / priority_queue / Hash Map
        if (bare == "set") {
            result = result.replace("multiset", "multi____", ignoreCase = true)
        } else if (bare == "queue") {
            result = result.replace("priority_queue", "priority_____", ignoreCase = true)
        } else if (bare == "unordered_map") {
            result = result.replace("Hash Map", "____", ignoreCase = true)
        }
        return result
    }
}
