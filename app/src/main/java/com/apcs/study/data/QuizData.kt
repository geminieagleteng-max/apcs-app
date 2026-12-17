package com.apcs.study.data

import com.apcs.study.model.ApcsQuestion
import com.apcs.study.model.Difficulty
import com.apcs.study.model.QuizTopic

object QuizData {
    val questions: List<ApcsQuestion> = listOf(
        ApcsQuestion(
            id = "q01",
            topic = QuizTopic.LOOP,
            difficulty = Difficulty.BASIC,
            prompt = "執行下列程式片段後，輸出結果為何？",
            code = """int s = 0;
for (int i = 1; i <= 5; i++) {
    if (i % 2 == 0) continue;
    s += i;
}
cout << s;""",
            options = listOf("6", "9", "10", "15"),
            answerIndex = 1,
            explanation = "當 i 為偶數（2、4）時會執行 continue 跳過加總，因此只累加奇數 1 + 3 + 5 = 9。"
        ),
        ApcsQuestion(
            id = "q02",
            topic = QuizTopic.LOOP,
            difficulty = Difficulty.BASIC,
            prompt = "執行下列巢狀迴圈後，變數 cnt 的輸出值為何？",
            code = """int cnt = 0;
for (int i = 0; i < 4; i++) {
    for (int j = 0; j < 4; j++) {
        if (i == j) break;
        cnt++;
    }
}
cout << cnt;""",
            options = listOf("4", "6", "10", "12"),
            answerIndex = 1,
            explanation = "break 只會跳出最內層的 j 迴圈。\n• i=0：j=0 立刻跳出（0 次）\n• i=1：j=0（1 次）\n• i=2：j=0, 1（2 次）\n• i=3：j=0, 1, 2（3 次）\n總計 0 + 1 + 2 + 3 = 6。"
        ),
        ApcsQuestion(
            id = "q03",
            topic = QuizTopic.LOOP,
            difficulty = Difficulty.MEDIUM,
            prompt = "執行下列 switch 程式片段後，輸出值為何？",
            code = """int x = 2, y = 0;
switch (x) {
    case 1: y += 1;
    case 2: y += 2;
    case 3: y += 3; break;
    default: y += 4;
}
cout << y;""",
            options = listOf("2", "5", "6", "9"),
            answerIndex = 1,
            explanation = "x = 2 會進入 case 2（y 變成 2）。因為 case 2 結尾沒有 break，會發生 fall-through 繼續執行 case 3（y 變成 2 + 3 = 5），遇到 break 後才跳出 switch。"
        ),
        ApcsQuestion(
            id = "q04",
            topic = QuizTopic.RECURSION,
            difficulty = Difficulty.BASIC,
            prompt = "下列遞迴函式呼叫 f(6) 的回傳值為何？",
            code = """int f(int n) {
    if (n <= 1) return 1;
    return n + f(n - 2);
}""",
            options = listOf("12", "13", "15", "21"),
            answerIndex = 1,
            explanation = "逐步展開：\nf(6) = 6 + f(4)\n= 6 + 4 + f(2)\n= 6 + 4 + 2 + f(0)\n注意終止條件為 n <= 1 回傳 1（不是 0），所以 12 + 1 = 13。"
        ),
        ApcsQuestion(
            id = "q05",
            topic = QuizTopic.RECURSION,
            difficulty = Difficulty.MEDIUM,
            prompt = "全域變數 cnt 初始為 0，呼叫一次 fib(4) 後，cnt 的值（總呼叫次數）為何？",
            code = """int cnt = 0;
int fib(int n) {
    cnt++;
    if (n <= 1) return n;
    return fib(n - 1) + fib(n - 2);
}""",
            options = listOf("5", "7", "8", "9"),
            answerIndex = 3,
            explanation = "記 C(n) 為 fib(n) 的總呼叫次數：\n• C(0) = 1, C(1) = 1\n• C(2) = 1 + C(1) + C(0) = 3\n• C(3) = 1 + C(2) + C(1) = 5\n• C(4) = 1 + C(3) + C(2) = 9。"
        ),
        ApcsQuestion(
            id = "q06",
            topic = QuizTopic.RECURSION,
            difficulty = Difficulty.HARD,
            prompt = "呼叫 g(13) 後，螢幕上會輸出什麼？",
            code = """void g(int n) {
    if (n == 0) return;
    g(n / 2);
    cout << n % 2;
}""",
            options = listOf("1011", "1101", "0110", "1110"),
            answerIndex = 1,
            explanation = "因為先遞迴 g(n / 2) 再輸出 n % 2，會由最深層依序往回印出：\ng(13) → g(6) → g(3) → g(1) → g(0)\n回傳時印出：1%2=1、3%2=1、6%2=0、13%2=1，即 1101（13 的二進位）。"
        ),
        ApcsQuestion(
            id = "q07",
            topic = QuizTopic.RECURSION,
            difficulty = Difficulty.BASIC,
            prompt = "呼叫 h(42, 18) 的回傳值為何？",
            code = """int h(int a, int b) {
    if (b == 0) return a;
    return h(b, a % b);
}""",
            options = listOf("2", "3", "6", "12"),
            answerIndex = 2,
            explanation = "這是輾轉相除法（歐幾里得演算法）求最大公因數：\nh(42, 18) → h(18, 6) → h(6, 0) → 6。"
        ),
        ApcsQuestion(
            id = "q08",
            topic = QuizTopic.ARRAY,
            difficulty = Difficulty.BASIC,
            prompt = "執行下列程式片段後，輸出值為何？",
            code = """int a[5] = {3, 1, 4, 1, 5};
int ans = a[a[1]] + a[a[2] - 2];
cout << ans;""",
            options = listOf("4", "5", "6", "8"),
            answerIndex = 1,
            explanation = "由內往外代換索引（從 0 開始）：\n• a[1] = 1 → a[a[1]] = a[1] = 1\n• a[2] = 4 → a[4 - 2] = a[2] = 4\n因此 ans = 1 + 4 = 5。"
        ),
        ApcsQuestion(
            id = "q09",
            topic = QuizTopic.ARRAY,
            difficulty = Difficulty.MEDIUM,
            prompt = "執行下列二維陣列程式片段後，輸出結果為何？",
            code = """int a[3][3] = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
int s = 0;
for (int i = 0; i < 3; i++) {
    s += a[i][2 - i];
}
cout << s;""",
            options = listOf("12", "15", "18", "45"),
            answerIndex = 1,
            explanation = "a[i][2 - i] 走訪的是「副對角線」（右上到左下）：\na[0][2] + a[1][1] + a[2][0] = 3 + 5 + 7 = 15。"
        ),
        ApcsQuestion(
            id = "q10",
            topic = QuizTopic.ARRAY,
            difficulty = Difficulty.MEDIUM,
            prompt = "執行下列字串程式片段後，輸出結果為何？",
            code = """string s = "ACE";
for (int i = 0; i < 3; i++) {
    s[i] = s[i] + i;
}
cout << s;""",
            options = listOf("ACE", "ADF", "ADG", "BDF"),
            answerIndex = 2,
            explanation = "字元會依 ASCII 碼遞增：\n• i=0：'A' + 0 = 'A'\n• i=1：'C' + 1 = 'D'\n• i=2：'E' + 2 = 'G'\n結果為 ADG。"
        ),
        ApcsQuestion(
            id = "q11",
            topic = QuizTopic.POINTER,
            difficulty = Difficulty.BASIC,
            prompt = "執行下列程式後，輸出結果為何？",
            code = """void swap1(int a, int b) { int t = a; a = b; b = t; }
void swap2(int &a, int &b) { int t = a; a = b; b = t; }

int main() {
    int x = 3, y = 7;
    swap1(x, y);
    swap2(x, y);
    cout << x << " " << y;
}""",
            options = listOf("3 7", "7 3", "3 3", "7 7"),
            answerIndex = 1,
            explanation = "swap1 是「傳值呼叫」（Call by Value），只交換函式內的複本，x 與 y 仍是 3、7；swap2 是「傳參考呼叫」（Call by Reference），會真正交換 x 與 y，最後輸出 7 3。"
        ),
        ApcsQuestion(
            id = "q12",
            topic = QuizTopic.POINTER,
            difficulty = Difficulty.MEDIUM,
            prompt = "執行下列指標程式片段後，輸出結果為何？",
            code = """int a[4] = {10, 20, 30, 40};
int *p = a + 1;
*p += 5;
cout << a[1] << " " << *(p + 2);""",
            options = listOf("20 30", "25 30", "20 40", "25 40"),
            answerIndex = 3,
            explanation = "a 指向 a[0]，故 p = a + 1 指向 a[1]（值為 20）。*p += 5 會直接把 a[1] 改為 25；*(p + 2) 則是往後兩格的 a[3]，值為 40。"
        ),
        ApcsQuestion(
            id = "q13",
            topic = QuizTopic.BITWISE,
            difficulty = Difficulty.BASIC,
            prompt = "已知整數 a = 6（二進位 110）、b = 3（二進位 011），下列輸出為何？",
            code = """int a = 6, b = 3;
cout << (a & b) << " " << (a ^ b);""",
            options = listOf("2 5", "2 7", "1 5", "3 6"),
            answerIndex = 0,
            explanation = "• 位元 AND（&）：110 & 011 = 010₂ = 2\n• 位元 XOR（^）：110 ^ 011 = 101₂ = 5\n因此輸出 2 5。"
        ),
        ApcsQuestion(
            id = "q14",
            topic = QuizTopic.BITWISE,
            difficulty = Difficulty.MEDIUM,
            prompt = "執行下列程式片段後，變數 c 的輸出值為何？",
            code = """int n = 22, c = 0;
while (n > 0) {
    n = n & (n - 1);
    c++;
}
cout << c;""",
            options = listOf("2", "3", "4", "5"),
            answerIndex = 1,
            explanation = "n & (n - 1) 是經典技巧，每次都會把 n 的二進位中「最右邊的 1」清成 0。22 = 16 + 4 + 2 = 10110₂，共有 3 個 1，因此迴圈執行 3 次，c = 3。"
        ),
        ApcsQuestion(
            id = "q15",
            topic = QuizTopic.FUNCTION,
            difficulty = Difficulty.MEDIUM,
            prompt = "執行下列程式片段後，輸出結果為何？",
            code = """int x = 1, y = 2;
if (x > 5 && ++y > 2) {
    x = 10;
}
if (x == 1 || ++y > 2) {
    x = 20;
}
cout << x << " " << y;""",
            options = listOf("20 2", "20 3", "20 4", "1 2"),
            answerIndex = 0,
            explanation = "考驗邏輯運算的「短路求值」（Short-circuit）：\n1. 第一個 if：x > 5 為 false，&& 右側的 ++y 不會執行（y 仍為 2）。\n2. 第二個 if：x == 1 為 true，|| 右側的 ++y 也不會執行（y 仍為 2），接著執行 x = 20。\n輸出 20 2。"
        ),
        ApcsQuestion(
            id = "q16",
            topic = QuizTopic.FUNCTION,
            difficulty = Difficulty.MEDIUM,
            prompt = "執行下列包含 static 區域變數的程式後，輸出結果為何？",
            code = """int inc() {
    static int v = 0;
    v += 2;
    return v;
}
int main() {
    cout << inc() + inc() + inc();
}""",
            options = listOf("6", "8", "10", "12"),
            answerIndex = 3,
            explanation = "static 區域變數只會在第一次進入函式時初始化為 0，之後會保留上次的值。\n三次呼叫依序回傳 2、4、6，總和為 2 + 4 + 6 = 12。"
        ),
        ApcsQuestion(
            id = "q17",
            topic = QuizTopic.COMPLEXITY,
            difficulty = Difficulty.BASIC,
            prompt = "在 C++ 中，若想使用 sort() 與 lower_bound()，應引入哪一個標準標頭檔？對長度為 N 的 vector 呼叫 sort() 的時間複雜度為何？",
            code = null,
            options = listOf(
                "<vector>，O(N)",
                "<algorithm>，O(N log N)",
                "<numeric>，O(N log N)",
                "<algorithm>，O(N²)"
            ),
            answerIndex = 1,
            explanation = "sort() 與 lower_bound() 皆定義在 <algorithm> 中；C++ 標準保證 std::sort() 的時間複雜度為 O(N log N)（GCC 採用 Introsort）。"
        ),
        ApcsQuestion(
            id = "q18",
            topic = QuizTopic.COMPLEXITY,
            difficulty = Difficulty.MEDIUM,
            prompt = "下列程式片段的時間複雜度為何？",
            code = """int c = 0;
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j *= 2) {
        c++;
    }
}""",
            options = listOf("O(n)", "O(log n)", "O(n log n)", "O(n²)"),
            answerIndex = 2,
            explanation = "外層迴圈執行 n 次；內層迴圈 j 每次乘以 2（1, 2, 4, ... ≤ n），執行約 log₂n + 1 次。兩者相乘為 O(n log n)。"
        )
    )
}
