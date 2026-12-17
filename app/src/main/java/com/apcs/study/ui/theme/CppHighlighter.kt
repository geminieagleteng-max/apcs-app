package com.apcs.study.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight

/**
 * Lightweight, low-saturation MUJI-toned C++ syntax highlighter.
 * Designed to preserve the calm paper aesthetic while improving code readability.
 */
object CppHighlighter {
    private val LightComment = Color(0xFF8C877E)
    private val LightPreprocessor = Color(0xFF7F0019)
    private val LightString = Color(0xFF3A6B52)
    private val LightKeyword = Color(0xFF365070)
    private val LightType = Color(0xFF735338)
    private val LightNumber = Color(0xFF99482C)

    private val DarkComment = Color(0xFF827C72)
    private val DarkPreprocessor = Color(0xFFE06C7E)
    private val DarkString = Color(0xFF7CC49E)
    private val DarkKeyword = Color(0xFF82A8D8)
    private val DarkType = Color(0xFFD4AC82)
    private val DarkNumber = Color(0xFFE08B6D)

    private val keywords = setOf(
        "auto", "break", "case", "char", "class", "const", "continue", "default",
        "do", "double", "else", "enum", "false", "float", "for", "if", "int",
        "long", "namespace", "nullptr", "public", "private", "return", "short",
        "signed", "sizeof", "static", "struct", "switch", "template", "true",
        "typedef", "typename", "unsigned", "using", "void", "while", "bool"
    )

    private val stdTypes = setOf(
        "string", "vector", "map", "unordered_map", "set", "multiset",
        "unordered_set", "queue", "priority_queue", "stack", "deque", "pair",
        "tuple", "stringstream", "size_t", "cin", "cout", "cerr", "endl",
        "ios", "std", "greater", "less", "INT_MAX", "INT_MIN", "LLONG_MAX",
        "LLONG_MIN", "npos"
    )

    fun highlight(code: String, isDark: Boolean = false): AnnotatedString = buildAnnotatedString {
        val colorComment = if (isDark) DarkComment else LightComment
        val colorPreprocessor = if (isDark) DarkPreprocessor else LightPreprocessor
        val colorString = if (isDark) DarkString else LightString
        val colorKeyword = if (isDark) DarkKeyword else LightKeyword
        val colorType = if (isDark) DarkType else LightType
        val colorNumber = if (isDark) DarkNumber else LightNumber

        append(code)
        val n = code.length
        var i = 0
        while (i < n) {
            val c = code[i]

            // Single-line comment //
            if (c == '/' && i + 1 < n && code[i + 1] == '/') {
                val start = i
                while (i < n && code[i] != '\n') i++
                addStyle(
                    SpanStyle(color = colorComment, fontStyle = FontStyle.Italic),
                    start,
                    i
                )
                continue
            }

            // Multi-line comment /* ... */
            if (c == '/' && i + 1 < n && code[i + 1] == '*') {
                val start = i
                i += 2
                while (i + 1 < n && !(code[i] == '*' && code[i + 1] == '/')) i++
                i = (i + 2).coerceAtMost(n)
                addStyle(
                    SpanStyle(color = colorComment, fontStyle = FontStyle.Italic),
                    start,
                    i
                )
                continue
            }

            // String or char literal
            if (c == '"' || c == '\'') {
                val quote = c
                val start = i
                i++
                while (i < n) {
                    if (code[i] == '\\' && i + 1 < n) {
                        i += 2
                    } else if (code[i] == quote) {
                        i++
                        break
                    } else if (code[i] == '\n') {
                        break
                    } else {
                        i++
                    }
                }
                addStyle(SpanStyle(color = colorString), start, i)
                continue
            }

            // Preprocessor directive (#include, #define, etc.)
            if (c == '#') {
                val start = i
                i++
                while (i < n && code[i].isLetterOrDigit()) i++
                addStyle(
                    SpanStyle(color = colorPreprocessor, fontWeight = FontWeight.Medium),
                    start,
                    i
                )
                // If followed by whitespace + <header>, highlight the header path too
                if (code.substring(start, i) == "#include") {
                    var j = i
                    while (j < n && (code[j] == ' ' || code[j] == '\t')) j++
                    if (j < n && code[j] == '<') {
                        val hStart = j
                        while (j < n && code[j] != '>' && code[j] != '\n') j++
                        if (j < n && code[j] == '>') {
                            j++
                            addStyle(SpanStyle(color = colorString), hStart, j)
                            i = j
                        }
                    }
                }
                continue
            }

            // Numbers (including hex 0x..., decimals, suffixes like LL, e9)
            if (c.isDigit()) {
                val start = i
                if (c == '0' && i + 1 < n && (code[i + 1] == 'x' || code[i + 1] == 'X')) {
                    i += 2
                    while (i < n && (code[i].isDigit() || code[i] in 'a'..'f' || code[i] in 'A'..'F')) i++
                } else {
                    while (i < n && code[i].isDigit()) i++
                    if (i < n && code[i] == '.' && i + 1 < n && code[i + 1].isDigit()) {
                        i++
                        while (i < n && code[i].isDigit()) i++
                    }
                    if (i < n && (code[i] == 'e' || code[i] == 'E')) {
                        i++
                        if (i < n && (code[i] == '+' || code[i] == '-')) i++
                        while (i < n && code[i].isDigit()) i++
                    }
                }
                while (i < n && (code[i] == 'L' || code[i] == 'l' || code[i] == 'U' || code[i] == 'u' || code[i] == 'f')) i++
                addStyle(SpanStyle(color = colorNumber), start, i)
                continue
            }

            // Identifiers / keywords / STL types
            if (c.isLetter() || c == '_') {
                val start = i
                while (i < n && (code[i].isLetterOrDigit() || code[i] == '_')) i++
                val word = code.substring(start, i)
                when {
                    word in keywords -> addStyle(
                        SpanStyle(color = colorKeyword, fontWeight = FontWeight.Medium),
                        start,
                        i
                    )
                    word in stdTypes -> addStyle(
                        SpanStyle(color = colorType),
                        start,
                        i
                    )
                }
                continue
            }

            i++
        }
    }
}
