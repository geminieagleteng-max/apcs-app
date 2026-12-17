package com.apcs.study.data

import com.apcs.study.model.HeaderCategory
import com.apcs.study.model.HeaderEntry
import com.apcs.study.model.HeaderFunction

object HeaderData {
    const val IO_SPEEDUP_SNIPPET = """#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    
    return 0;
}"""

    val entries: List<HeaderEntry> = listOf(
        HeaderEntry(
            id = "bits",
            name = "<bits/stdc++.h>",
            summary = "GCC 萬用標頭檔，一次引入幾乎所有標準 C++ 標頭檔",
            category = HeaderCategory.UTILITY,
            frequency = "必背",
            functions = listOf(
                HeaderFunction("包含全部 STL", "vector, algorithm, map, set, queue, stack, string 等", "—"),
                HeaderFunction("ios::sync_with_stdio(false)", "關閉 cin/cout 與 C 標準 IO 同步以大幅加速", "—"),
                HeaderFunction("cin.tie(nullptr)", "解除 cin 與 cout 綁定，避免每次輸入強制 flush", "—")
            ),
            exampleCode = IO_SPEEDUP_SNIPPET,
            examTip = "APCS 使用 GCC 編譯器支援萬用標頭檔；但觀念題與部分學校環境仍會考各別標頭檔名稱，建議也要認得。"
        ),
        HeaderEntry(
            id = "iostream",
            name = "<iostream>",
            summary = "標準輸入輸出串流（cin、cout、endl）",
            category = HeaderCategory.IO,
            frequency = "必背",
            functions = listOf(
                HeaderFunction("cin >> x", "讀取以空白或換行分隔的資料", "O(長度)"),
                HeaderFunction("cout << x << '\\n'", "輸出資料，用 '\\n' 比 endl 快很多", "O(長度)"),
                HeaderFunction("cin.ignore()", "忽略緩衝區殘留的 1 個字元（常見於 getline 前）", "O(1)"),
                HeaderFunction("while (cin >> x)", "持續讀取直到 EOF（檔案結尾）", "—")
            ),
            exampleCode = """#include <iostream>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    int n;
    while (cin >> n) {
        cout << n * 2 << '\n';
    }
}""",
            examTip = "關閉 sync_with_stdio 後「不要」混用 scanf/printf 與 cin/cout；大量輸出請用 '\\n' 而非 endl。"
        ),
        HeaderEntry(
            id = "iomanip",
            name = "<iomanip>",
            summary = "格式化輸出控制（小數位數、補零、欄寬）",
            category = HeaderCategory.IO,
            frequency = "高頻",
            functions = listOf(
                HeaderFunction("fixed", "改為固定小數點表示法（不轉科學記號）", "O(1)"),
                HeaderFunction("setprecision(k)", "搭配 fixed 設定小數點後保留 k 位", "O(1)"),
                HeaderFunction("setw(w)", "設定下一次輸出的最小寬度（僅生效一次）", "O(1)"),
                HeaderFunction("setfill('0')", "搭配 setw 設定不足寬度時的補字元", "O(1)")
            ),
            exampleCode = """#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    double pi = 3.1415926;
    cout << fixed << setprecision(2) << pi << '\n'; // 3.14
    cout << setw(4) << setfill('0') << 7 << '\n';   // 0007
}""",
            examTip = "fixed 與 setprecision 設定後會一直生效；setw(w) 只對緊接著的下一個輸出項目有效。"
        ),
        HeaderEntry(
            id = "sstream",
            name = "<sstream>",
            summary = "字串串流，最適合把一整行文字依空白拆成多個詞或數字",
            category = HeaderCategory.IO,
            frequency = "中頻",
            functions = listOf(
                HeaderFunction("stringstream ss(line)", "將字串 line 包裝成可像 cin 讀取的串流", "O(N)"),
                HeaderFunction("ss >> token", "依空白擷取下一個字串或數字", "O(詞長)"),
                HeaderFunction("getline(ss, tok, ',')", "依指定分隔符號（如逗號）切分字串", "O(詞長)"),
                HeaderFunction("ss.str(\"\"); ss.clear();", "清空並重設錯誤狀態以便重複使用", "O(1)")
            ),
            exampleCode = """#include <iostream>
#include <sstream>
#include <string>
using namespace std;

int main() {
    string line;
    getline(cin, line);
    stringstream ss(line);
    int x, sum = 0;
    while (ss >> x) sum += x;
    cout << sum << '\n';
}""",
            examTip = "當題目說「每行有不定個數的整數」時，getline 搭配 stringstream 是最穩的寫法。"
        ),
        HeaderEntry(
            id = "vector",
            name = "<vector>",
            summary = "動態陣列，APCS 實作題最常用的萬用容器",
            category = HeaderCategory.CONTAINER,
            frequency = "必背",
            functions = listOf(
                HeaderFunction("vector<int> v(n, 0)", "建立長度 n、初值皆為 0 的陣列", "O(N)"),
                HeaderFunction("v.push_back(x) / pop_back()", "尾端新增或移除元素", "均攤 O(1)"),
                HeaderFunction("v.size() / v.empty()", "取得元素個數 / 判斷是否為空", "O(1)"),
                HeaderFunction("v.resize(n, val)", "調整大小，多出空間填 val", "O(N)"),
                HeaderFunction("v.assign(n, val)", "直接清空並重設為 n 個 val", "O(N)"),
                HeaderFunction("v.clear()", "清空元素（不釋放記憶體）", "O(N)")
            ),
            exampleCode = """#include <vector>
#include <iostream>
using namespace std;

int main() {
    int r = 3, c = 4;
    // 二維動態陣列 r x c，初值 0
    vector<vector<int>> grid(r, vector<int>(c, 0));
    grid[1][2] = 9;
    vector<int> a;
    a.push_back(10);
    cout << a.size() << ' ' << a.back() << '\n';
}""",
            examTip = "v.size() 回傳無號整數 size_t，若 v 為空時寫 v.size() - 1 會溢位成超大數字！建議轉成 (int)v.size()。"
        ),
        HeaderEntry(
            id = "algorithm",
            name = "<algorithm>",
            summary = "排序、二分搜、反轉、去重、極值與全排列等核心演算法",
            category = HeaderCategory.ALGORITHM,
            frequency = "必背",
            functions = listOf(
                HeaderFunction("sort(l, r[, cmp])", "排序區間 [l, r)，預設由小到大", "O(N log N)"),
                HeaderFunction("lower_bound(l, r, x)", "已排序區間中第一個「>= x」的迭代器", "O(log N)"),
                HeaderFunction("upper_bound(l, r, x)", "已排序區間中第一個「> x」的迭代器", "O(log N)"),
                HeaderFunction("reverse(l, r)", "反轉區間元素順序", "O(N)"),
                HeaderFunction("unique(l, r)", "將相鄰重複元素移到尾端（須先 sort）", "O(N)"),
                HeaderFunction("min(a, b) / max(a, b)", "回傳較小／較大值（支援大括號 initializer_list）", "O(1)"),
                HeaderFunction("next_permutation(l, r)", "產生下一個字典序排列（須先由小到大排序）", "均攤 O(1)")
            ),
            exampleCode = """#include <algorithm>
#include <vector>
#include <iostream>
using namespace std;

int main() {
    vector<int> v = {4, 1, 3, 1, 2};
    sort(v.begin(), v.end());
    // 排序後去重標準寫法
    v.erase(unique(v.begin(), v.end()), v.end());
    // 找第一個 >= 3 的索引
    int idx = lower_bound(v.begin(), v.end(), 3) - v.begin();
    cout << idx << '\n'; // 2
}""",
            examTip = "lower_bound / upper_bound 前一定要先 sort；計算 x 出現次數可直接寫 upper_bound - lower_bound。"
        ),
        HeaderEntry(
            id = "string",
            name = "<string>",
            summary = "C++ 字串物件與型別轉換（getline、substr、find、stoi）",
            category = HeaderCategory.STRING,
            frequency = "必背",
            functions = listOf(
                HeaderFunction("getline(cin, s)", "讀取一整行（包含空白，不含結尾換行）", "O(N)"),
                HeaderFunction("s.substr(pos, len)", "從索引 pos 擷取長度 len 的子字串", "O(len)"),
                HeaderFunction("s.find(sub)", "尋找子字串起始索引，找不到回傳 string::npos", "O(N*M)"),
                HeaderFunction("stoi(s) / stoll(s)", "將字串轉成 int / long long", "O(N)"),
                HeaderFunction("to_string(x)", "將數字轉成字串", "O(位數)")
            ),
            exampleCode = """#include <string>
#include <iostream>
using namespace std;

int main() {
    string s = "APCS-2026";
    cout << s.substr(0, 4) << '\n'; // APCS
    int year = stoi(s.substr(5));   // 2026
    if (s.find("2026") != string::npos) {
        cout << year + 1 << '\n';
    }
}""",
            examTip = "cin >> n 後面如果要接 getline(cin, s)，中間務必加 cin.ignore() 吃掉換行符號。"
        ),
        HeaderEntry(
            id = "map",
            name = "<map>",
            summary = "紅黑樹有序鍵值對（自動依 key 由小到大排序）",
            category = HeaderCategory.CONTAINER,
            frequency = "高頻",
            functions = listOf(
                HeaderFunction("mp[key] = val", "存取或新增；若 key 不存在會自動建立初值 0", "O(log N)"),
                HeaderFunction("mp.count(key)", "回傳 1（存在）或 0（不存在），不會新增 key", "O(log N)"),
                HeaderFunction("mp.find(key)", "回傳迭代器，找不到等於 mp.end()", "O(log N)"),
                HeaderFunction("mp.erase(key)", "刪除指定 key", "O(log N)"),
                HeaderFunction("mp.lower_bound(key)", "找第一個鍵值 >= key 的元素", "O(log N)")
            ),
            exampleCode = """#include <map>
#include <string>
#include <iostream>
using namespace std;

int main() {
    map<string, int> cnt;
    cnt["apple"]++;
    cnt["banana"] += 2;
    for (auto &[k, v] : cnt) {
        cout << k << ": " << v << '\n';
    }
}""",
            examTip = "判斷 key 是否存在請用 mp.count(k) 或 mp.find(k) != mp.end()，不要直接 if (mp[k]) 以免誤插入。"
        ),
        HeaderEntry(
            id = "unordered_map",
            name = "<unordered_map>",
            summary = "雜湊表（Hash Map），平均 O(1) 查詢但不排序",
            category = HeaderCategory.CONTAINER,
            frequency = "高頻",
            functions = listOf(
                HeaderFunction("um[key]++", "快速計數，適合大範圍數值離散化或統計", "平均 O(1)"),
                HeaderFunction("um.count(key)", "檢查 key 是否存在", "平均 O(1)"),
                HeaderFunction("um.reserve(n)", "預先配置桶數，減少 rehash 與碰撞", "O(N)")
            ),
            exampleCode = """#include <unordered_map>
#include <iostream>
using namespace std;

int main() {
    unordered_map<long long, int> cnt;
    cnt.reserve(100000);
    cnt[1000000007LL]++;
    cout << cnt.count(1000000007LL) << '\n';
}""",
            examTip = "不需排序且資料量大時很快；但遇到極端雜湊碰撞最壞為 O(N)，若 TLE 可改用 map 或排序。"
        ),
        HeaderEntry(
            id = "set",
            name = "<set>",
            summary = "有序不重複集合（multiset 可允許重複元素）",
            category = HeaderCategory.CONTAINER,
            frequency = "高頻",
            functions = listOf(
                HeaderFunction("st.insert(x)", "插入元素（重複則忽略）", "O(log N)"),
                HeaderFunction("st.erase(x)", "刪除所有值為 x 的元素", "O(log N)"),
                HeaderFunction("st.count(x)", "檢查元素是否存在（0 或 1）", "O(log N)"),
                HeaderFunction("*st.begin() / *st.rbegin()", "取得目前最小值 / 最大值", "O(1)"),
                HeaderFunction("st.lower_bound(x)", "找第一個 >= x 的元素（請用成員函式）", "O(log N)")
            ),
            exampleCode = """#include <set>
#include <iostream>
using namespace std;

int main() {
    set<int> st = {5, 1, 3, 1};
    cout << *st.begin() << ' ' << *st.rbegin() << '\n'; // 1 5
    multiset<int> ms = {2, 2, 5};
    // multiset 只刪「一個」2 的正確寫法
    auto it = ms.find(2);
    if (it != ms.end()) ms.erase(it);
}""",
            examTip = "注意！對 multiset 呼叫 ms.erase(x) 會把「全部的 x」都刪掉，只刪一個要傳迭代器 ms.erase(ms.find(x))。"
        ),
        HeaderEntry(
            id = "queue",
            name = "<queue>",
            summary = "佇列 queue（FIFO，BFS 必用）與優先佇列 priority_queue（Heap）",
            category = HeaderCategory.CONTAINER,
            frequency = "必背",
            functions = listOf(
                HeaderFunction("q.push(x) / q.pop()", "從尾端加入 / 從前端移除", "O(1)"),
                HeaderFunction("q.front() / q.back()", "查看最前 / 最後元素", "O(1)"),
                HeaderFunction("priority_queue<int>", "預設最大堆（Max-Heap），top() 最大", "O(log N)"),
                HeaderFunction("pq.top()", "查看優先度最高的元素（注意不是 front）", "O(1)")
            ),
            exampleCode = """#include <queue>
#include <vector>
#include <iostream>
using namespace std;

int main() {
    queue<int> q;
    q.push(1); q.push(2);
    cout << q.front() << '\n'; // 1
    q.pop();

    // 最小堆（Min-Heap）寫法
    priority_queue<int, vector<int>, greater<int>> pq;
    pq.push(5); pq.push(2); pq.push(8);
    cout << pq.top() << '\n'; // 2
}""",
            examTip = "記住 queue 用 q.front()，priority_queue 與 stack 用 top()；pop() 之前務必先檢查 !empty()。"
        ),
        HeaderEntry(
            id = "stack",
            name = "<stack>",
            summary = "堆疊（LIFO 後進先出），括號匹配、單調堆疊、DFS 常用",
            category = HeaderCategory.CONTAINER,
            frequency = "高頻",
            functions = listOf(
                HeaderFunction("st.push(x)", "將元素壓入頂端", "O(1)"),
                HeaderFunction("st.pop()", "彈出頂端元素（不回傳值）", "O(1)"),
                HeaderFunction("st.top()", "查看頂端元素", "O(1)"),
                HeaderFunction("st.empty() / st.size()", "是否為空 / 元素數量", "O(1)")
            ),
            exampleCode = """#include <stack>
#include <iostream>
using namespace std;

int main() {
    stack<char> st;
    st.push('A');
    st.push('B');
    while (!st.empty()) {
        cout << st.top(); // BA
        st.pop();
    }
}""",
            examTip = "stack::pop() 是 void，不能寫 int x = st.pop();，必須先 top() 再 pop()。"
        ),
        HeaderEntry(
            id = "deque",
            name = "<deque>",
            summary = "雙端佇列，支援頭尾 O(1) 新增移除與隨機存取（滑動視窗必用）",
            category = HeaderCategory.CONTAINER,
            frequency = "中頻",
            functions = listOf(
                HeaderFunction("dq.push_front(x) / push_back(x)", "從前端或尾端加入", "O(1)"),
                HeaderFunction("dq.pop_front() / pop_back()", "從前端或尾端移除", "O(1)"),
                HeaderFunction("dq.front() / dq.back() / dq[i]", "存取頭尾或第 i 個元素", "O(1)")
            ),
            exampleCode = """#include <deque>
#include <iostream>
using namespace std;

int main() {
    deque<int> dq;
    dq.push_back(2);
    dq.push_front(1);
    dq.push_back(3);
    cout << dq[0] << ' ' << dq.back() << '\n'; // 1 3
}""",
            examTip = "單調佇列（Sliding Window Maximum）與 0-1 BFS 都會用到 deque。"
        ),
        HeaderEntry(
            id = "cmath",
            name = "<cmath>",
            summary = "常用數學函式（開根號、次方、取整、絕對值）",
            category = HeaderCategory.MATH,
            frequency = "高頻",
            functions = listOf(
                HeaderFunction("abs(x) / fabs(x)", "取絕對值（整數與浮點數皆可用）", "O(1)"),
                HeaderFunction("sqrt(x)", "回傳平方根（double）", "O(1)"),
                HeaderFunction("pow(a, b)", "回傳 a 的 b 次方（注意浮點誤差！）", "O(1)"),
                HeaderFunction("ceil(x) / floor(x) / round(x)", "無條件進位 / 無條件捨去 / 四捨五入", "O(1)"),
                HeaderFunction("log2(x) / log10(x)", "以 2 或 10 為底的對數", "O(1)")
            ),
            exampleCode = """#include <cmath>
#include <iostream>
using namespace std;

int main() {
    cout << (int)sqrt(25) << '\n'; // 5
    // 正整數向上取整建議用整數運算避免誤差：
    int a = 7, b = 3;
    cout << (a + b - 1) / b << '\n'; // 3
}""",
            examTip = "大整數次方千萬不要直接用 pow()（double 精度只有約 15 位會錯），請改用迴圈或快速冪。"
        ),
        HeaderEntry(
            id = "numeric",
            name = "<numeric>",
            summary = "數值演算法：最大公因數 gcd、最小公倍數 lcm、前綴和與加總",
            category = HeaderCategory.MATH,
            frequency = "中頻",
            functions = listOf(
                HeaderFunction("gcd(a, b) (C++17)", "計算最大公因數", "O(log min(a,b))"),
                HeaderFunction("lcm(a, b) (C++17)", "計算最小公倍數（先除後乘較不易溢位）", "O(log min(a,b))"),
                HeaderFunction("accumulate(l, r, 0LL)", "計算區間總和（注意初值型別！）", "O(N)"),
                HeaderFunction("iota(l, r, 0)", "依序填入遞增數列 0, 1, 2, ...", "O(N)"),
                HeaderFunction("partial_sum(l, r, out)", "計算前綴和陣列", "O(N)")
            ),
            exampleCode = """#include <numeric>
#include <vector>
#include <iostream>
using namespace std;

int main() {
    cout << gcd(12, 18) << ' ' << lcm(12, 18) << '\n'; // 6 36
    vector<int> v = {1000000000, 1000000000, 1000000000};
    long long s = accumulate(v.begin(), v.end(), 0LL);
    cout << s << '\n';
}""",
            examTip = "accumulate 第三個參數若寫 0 會用 int 加總而溢位，超過 2e9 請務必寫 0LL。"
        ),
        HeaderEntry(
            id = "cctype",
            name = "<cctype>",
            summary = "字元分類與大小寫轉換（處理單一 char 時超方便）",
            category = HeaderCategory.STRING,
            frequency = "中頻",
            functions = listOf(
                HeaderFunction("isalpha(c) / isdigit(c)", "判斷是否為英文字母 / 數字 '0'~'9'", "O(1)"),
                HeaderFunction("isupper(c) / islower(c)", "判斷是否為大寫 / 小寫字母", "O(1)"),
                HeaderFunction("isspace(c)", "判斷是否為空白、Tab 或換行", "O(1)"),
                HeaderFunction("toupper(c) / tolower(c)", "轉成大寫 / 小寫（回傳 int 建議轉 char）", "O(1)")
            ),
            exampleCode = """#include <cctype>
#include <string>
#include <iostream>
using namespace std;

int main() {
    string s = "Apcs 101";
    for (char &c : s) {
        if (islower(c)) c = (char)toupper(c);
    }
    cout << s << '\n'; // APCS 101
}""",
            examTip = "寫 APCS 交錯字串、密碼驗證、凱撒密碼等題目時搭配 isupper/islower 不易寫錯 ASCII 邊界。"
        ),
        HeaderEntry(
            id = "utility",
            name = "<utility>",
            summary = "pair 成對資料與 swap 交換（座標、權重邊常用）",
            category = HeaderCategory.UTILITY,
            frequency = "高頻",
            functions = listOf(
                HeaderFunction("pair<int, int> p", "儲存一對資料，透過 p.first 與 p.second 存取", "O(1)"),
                HeaderFunction("make_pair(a, b) / {a, b}", "快速建立 pair（C++11 後直接用 {a, b}）", "O(1)"),
                HeaderFunction("swap(a, b)", "交換兩個變數或容器內容", "O(1)")
            ),
            exampleCode = """#include <utility>
#include <vector>
#include <algorithm>
#include <iostream>
using namespace std;

int main() {
    vector<pair<int, int>> pts = {{2, 5}, {1, 9}, {1, 3}};
    sort(pts.begin(), pts.end()); // 先比 first，再比 second
    cout << pts[0].first << ',' << pts[0].second << '\n'; // 1,3
}""",
            examTip = "pair 內建比較運算子會自動「先比 first，相同再比 second」，配合 sort 與 priority_queue 很省事。"
        ),
        HeaderEntry(
            id = "climits",
            name = "<climits>",
            summary = "整數型別上下界常數（INT_MAX、LLONG_MAX 等）",
            category = HeaderCategory.UTILITY,
            frequency = "中頻",
            functions = listOf(
                HeaderFunction("INT_MAX / INT_MIN", "約 +2.14e9 / -2.14e9", "O(1)"),
                HeaderFunction("LLONG_MAX / LLONG_MIN", "約 +9.22e18 / -9.22e18", "O(1)"),
                HeaderFunction("1e9 / 1e18 (INF 慣例)", "DP 初始化常用 0x3f3f3f3f (約 1e9) 防加法溢位", "O(1)")
            ),
            exampleCode = """#include <climits>
#include <iostream>
using namespace std;

int main() {
    int ans = INT_MAX;
    const int INF = 1e9; // 若要做 dp[i] + dp[j]，用 1e9 較不會溢位
    cout << ans << ' ' << INF << '\n';
}""",
            examTip = "不要直接對 INT_MAX 做加法（INT_MAX + 1 會溢位變成負數），做最短路或 DP 建議改用 1e9 或 4e18。"
        ),
        HeaderEntry(
            id = "cstring",
            name = "<cstring>",
            summary = "傳統 C 陣列初始化（memset）與 C 字串函式",
            category = HeaderCategory.STRING,
            frequency = "中頻",
            functions = listOf(
                HeaderFunction("memset(a, 0, sizeof(a))", "將整個陣列清為 0（或設為 -1 / 0x3f）", "O(位元組數)"),
                HeaderFunction("strlen(s)", "取得 C 字串長度（注意不要放進 for 條件！）", "O(N)")
            ),
            exampleCode = """#include <cstring>
#include <iostream>
using namespace std;

int main() {
    int dp[100];
    memset(dp, -1, sizeof(dp));     // 全部設為 -1
    memset(dp, 0x3f, sizeof(dp));   // 全部設為 0x3f3f3f3f (≈1.06e9)
    cout << dp[0] << '\n';
}""",
            examTip = "memset 是以「每個 byte」填值！所以 memset(a, 1, sizeof(a)) 不會變成 1，而會變成 16843009；只適合填 0、-1、0x3f。"
        )
    )
}
