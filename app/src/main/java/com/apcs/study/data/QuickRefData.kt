package com.apcs.study.data

data class QuickRefRow(
    val left: String,
    val right: String,
    val note: String = ""
)

enum class QuickRefTab(
    val label: String,
    val colLeft: String,
    val colRight: String,
    val tip: String,
    val rows: List<QuickRefRow>
) {
    ASCII(
        label = "ASCII",
        colLeft = "字元 / 寫法",
        colRight = "數值 / 意義",
        tip = "小寫比大寫大 32（'a' - 'A' = 32）；處理字元差值時建議直接寫 c - '0' 或 c - 'A'，不用死背數字。",
        rows = listOf(
            QuickRefRow("'0' ~ '9'", "48 ~ 57", "數字字元"),
            QuickRefRow("'A' ~ 'Z'", "65 ~ 90", "大寫英文（26 個）"),
            QuickRefRow("'a' ~ 'z'", "97 ~ 122", "小寫英文（26 個）"),
            QuickRefRow("' '", "32", "空白字元（Space）"),
            QuickRefRow("'\\n'", "10", "換行（LF）"),
            QuickRefRow("'\\t'", "9", "水平跳格（Tab）"),
            QuickRefRow("'\\0'", "0", "C 字串結尾空字元"),
            QuickRefRow("c - '0'", "0 ~ 9", "字元轉整數"),
            QuickRefRow("c - 'A'", "0 ~ 25", "大寫轉 0-based 索引"),
            QuickRefRow("c - 'a'", "0 ~ 25", "小寫轉 0-based 索引"),
            QuickRefRow("c ^ 32", "大小寫互換", "僅適用英文字母")
        )
    ),
    TYPES(
        label = "型別範圍",
        colLeft = "型別 (大小)",
        colRight = "約略範圍",
        tip = "只要數值可能超過 2×10⁹（例如兩個 10⁵ 相乘 = 10¹⁰），就必須改用 long long，避免 int 溢位！",
        rows = listOf(
            QuickRefRow("bool (1B)", "false(0) / true(1)", "布林值"),
            QuickRefRow("char (1B)", "-128 ~ 127", "單一字元"),
            QuickRefRow("short (2B)", "-32,768 ~ 32,767", "≈ ±3.2×10⁴"),
            QuickRefRow("int (4B)", "-2.14×10⁹ ~ 2.14×10⁹", "最大 2,147,483,647"),
            QuickRefRow("unsigned int", "0 ~ 4.29×10⁹", "size_t 注意減法下溢"),
            QuickRefRow("long long (8B)", "-9.22×10¹⁸ ~ 9.22×10¹⁸", "APCS 大數首選"),
            QuickRefRow("float (4B)", "有效位數約 6~7 位", "精度低，少用"),
            QuickRefRow("double (8B)", "有效位數約 15~16 位", "小數題首選"),
            QuickRefRow("long double", "有效位數約 18~19 位", "高精度浮點數")
        )
    ),
    PRECEDENCE(
        label = "優先順序",
        colLeft = "順位 / 運算子",
        colRight = "類別",
        tip = "APCS 超常考陷阱：位元運算子 & ^ | 的優先順序「低於」== 與 !=！寫 (n & 1) == 0 務必加括號。",
        rows = listOf(
            QuickRefRow("1. () [] . -> x++", "括號 / 索引 / 後置遞增", "最高"),
            QuickRefRow("2. ! ~ ++x --x -x", "邏輯非 / 位元反 / 前置", ""),
            QuickRefRow("3. * / %", "乘、除、取餘數", ""),
            QuickRefRow("4. + -", "加、減", ""),
            QuickRefRow("5. << >>", "位元左移、右移", ""),
            QuickRefRow("6. < <= > >=", "大小比較", ""),
            QuickRefRow("7. == !=", "相等比較", ""),
            QuickRefRow("8. &", "位元 AND", "比 == 低！"),
            QuickRefRow("9. ^", "位元 XOR", "比 == 低！"),
            QuickRefRow("10. |", "位元 OR", "比 == 低！"),
            QuickRefRow("11. &&", "邏輯 AND（會短路）", ""),
            QuickRefRow("12. ||", "邏輯 OR（會短路）", "比 && 低"),
            QuickRefRow("13. ? :", "三元條件運算子", ""),
            QuickRefRow("14. = += -=", "指派運算子", "最低")
        )
    ),
    COMPLEXITY(
        label = "複雜度上限",
        colLeft = "時間複雜度",
        colRight = "1 秒可過 N 上限",
        tip = "C++ 在 1 秒內大約可執行 10⁸ 次簡單運算。看到題目給的 N 範圍就能反推該用哪種演算法。",
        rows = listOf(
            QuickRefRow("O(N!)", "N ≤ 10 ~ 11", "全排列窮舉"),
            QuickRefRow("O(2ᴺ)", "N ≤ 20 ~ 22", "子集合 DFS / 狀壓 DP"),
            QuickRefRow("O(N³)", "N ≤ 400 ~ 500", "Floyd / 區間 DP"),
            QuickRefRow("O(N²)", "N ≤ 3,000 ~ 5,000", "雙層迴圈 / 基本 DP"),
            QuickRefRow("O(N√N)", "N ≤ 10⁵", "根號分塊 / 質數判定"),
            QuickRefRow("O(N log N)", "N ≤ 2×10⁵ ~ 10⁶", "sort / 二分搜 / 堆"),
            QuickRefRow("O(N)", "N ≤ 10⁷", "單層掃描 / 雙指標 / BFS"),
            QuickRefRow("O(log N)", "N ≤ 10¹⁸", "二分搜答案 / 快速冪 / gcd"),
            QuickRefRow("O(1)", "任意大", "數學公式 / 前綴和查詢")
        )
    )
}
