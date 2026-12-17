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
                HeaderFunction(
                    signature = "#include <bits/stdc++.h>",
                    description = "一次引入 vector, algorithm, map, set, queue, stack, string 等標準庫",
                    complexity = "—",
                    usageFormat = "#include <bits/stdc++.h>  // 放在程式最上方",
                    usageExample = "#include <bits/stdc++.h>\nusing namespace std;"
                ),
                HeaderFunction(
                    signature = "ios::sync_with_stdio(false)",
                    description = "關閉 cin/cout 與 C 標準 IO 同步，大幅加速輸入輸出",
                    complexity = "—",
                    usageFormat = "ios::sync_with_stdio(是否同步);",
                    usageExample = "ios::sync_with_stdio(false); // 放在 main() 第一行"
                ),
                HeaderFunction(
                    signature = "cin.tie(nullptr)",
                    description = "解除 cin 與 cout 綁定，避免每次讀輸入前強制刷新輸出緩衝",
                    complexity = "—",
                    usageFormat = "cin.tie(綁定的串流指標);",
                    usageExample = "cin.tie(nullptr); // 解除綁定，加速讀取"
                )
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
                HeaderFunction(
                    signature = "cin >> x",
                    description = "讀取以空白或換行分隔的資料",
                    complexity = "O(長度)",
                    usageFormat = "cin >> 變數1 >> 變數2;",
                    usageExample = "int a, b;\ncin >> a >> b; // 輸入 3 5 → a=3, b=5"
                ),
                HeaderFunction(
                    signature = "cout << x << '\\n'",
                    description = "輸出資料，用 '\\n' 換行比 endl 快很多",
                    complexity = "O(長度)",
                    usageFormat = "cout << 要輸出的內容 << '\\n';",
                    usageExample = "cout << \"答案=\" << 10 << '\\n'; // 輸出：答案=10"
                ),
                HeaderFunction(
                    signature = "cin.ignore()",
                    description = "略過緩衝區殘留字元（常見於 cin >> 後接 getline 前）",
                    complexity = "O(1)",
                    usageFormat = "cin.ignore(最多略過字元數, 遇到哪個字元停止);",
                    usageExample = "int n; string s;\ncin >> n;\ncin.ignore();    // 吃掉殘留的換行 '\\n'\ngetline(cin, s); // 正常讀下一整行"
                ),
                HeaderFunction(
                    signature = "while (cin >> x)",
                    description = "持續讀取直到 EOF（檔案結尾），適合不定組數輸入",
                    complexity = "—",
                    usageFormat = "while (cin >> 變數) { 處理每一筆; }",
                    usageExample = "int x, sum = 0;\nwhile (cin >> x) sum += x; // 讀到測資結束"
                )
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
                HeaderFunction(
                    signature = "fixed + setprecision(k)",
                    description = "以固定小數點格式輸出，並保留小數點後 k 位（會四捨五入）",
                    complexity = "O(1)",
                    usageFormat = "cout << fixed << setprecision(小數位數) << 浮點數;",
                    usageExample = "double pi = 3.14159;\ncout << fixed << setprecision(2) << pi; // 3.14"
                ),
                HeaderFunction(
                    signature = "setw(w)",
                    description = "設定下一次輸出的最小欄寬，不足會靠右補字元（僅生效一次）",
                    complexity = "O(1)",
                    usageFormat = "cout << setw(總寬度) << 要輸出的值;",
                    usageExample = "cout << setw(5) << 42; // 輸出：\"   42\""
                ),
                HeaderFunction(
                    signature = "setfill(ch)",
                    description = "搭配 setw 設定不足寬度時的填補字元（預設為空白）",
                    complexity = "O(1)",
                    usageFormat = "cout << setw(總寬度) << setfill(補字元) << 要輸出的值;",
                    usageExample = "cout << setw(4) << setfill('0') << 7; // 輸出：0007"
                )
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
                HeaderFunction(
                    signature = "stringstream ss(line)",
                    description = "將字串包裝成可像 cin 一樣讀取的串流",
                    complexity = "O(N)",
                    usageFormat = "stringstream 串流名(要拆解的字串);",
                    usageExample = "string line = \"10 20 30\";\nstringstream ss(line);"
                ),
                HeaderFunction(
                    signature = "ss >> token",
                    description = "依空白擷取下一個字串或數字，回傳 false 表示讀完",
                    complexity = "O(詞長)",
                    usageFormat = "while (串流名 >> 接收變數) { ... }",
                    usageExample = "int x;\nwhile (ss >> x) cout << x << ','; // 10,20,30,"
                ),
                HeaderFunction(
                    signature = "getline(ss, tok, delim)",
                    description = "依指定分隔符號（例如逗號、冒號）切分字串",
                    complexity = "O(詞長)",
                    usageFormat = "getline(串流名, 接收字串, 分隔字元);",
                    usageExample = "stringstream ss(\"a,b,c\"); string t;\nwhile (getline(ss, t, ',')) cout << t; // abc"
                ),
                HeaderFunction(
                    signature = "ss.str(\"\"); ss.clear();",
                    description = "清空舊內容並重設 EOF 狀態，才能重複使用同一個 ss",
                    complexity = "O(1)",
                    usageFormat = "串流名.str(新字串); 串流名.clear();",
                    usageExample = "ss.str(\"99 88\");\nss.clear(); // 必須先 clear 才能再讀"
                )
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
                HeaderFunction(
                    signature = "vector<T> v(n, val)",
                    description = "宣告長度為 n、每個元素初始值皆為 val 的動態陣列",
                    complexity = "O(N)",
                    usageFormat = "vector<型別> 名稱(長度, 初始值);",
                    usageExample = "vector<int> v(5, 0); // {0, 0, 0, 0, 0}"
                ),
                HeaderFunction(
                    signature = "v.push_back(x)",
                    description = "在陣列尾端新增一個元素 x",
                    complexity = "均攤 O(1)",
                    usageFormat = "陣列名.push_back(要加入的值);",
                    usageExample = "vector<int> v = {1, 2};\nv.push_back(3); // {1, 2, 3}"
                ),
                HeaderFunction(
                    signature = "v.pop_back()",
                    description = "移除陣列最後一個元素（不回傳值，空陣列不可呼叫）",
                    complexity = "O(1)",
                    usageFormat = "陣列名.pop_back();",
                    usageExample = "v.pop_back(); // {1, 2, 3} → {1, 2}"
                ),
                HeaderFunction(
                    signature = "v.size() / v.empty()",
                    description = "取得目前元素個數 / 判斷陣列是否為空（回傳 bool）",
                    complexity = "O(1)",
                    usageFormat = "int n = (int)陣列名.size();  bool b = 陣列名.empty();",
                    usageExample = "vector<int> v = {7, 8};\ncout << v.size() << ' ' << v.empty(); // 2 0"
                ),
                HeaderFunction(
                    signature = "v.front() / v.back()",
                    description = "存取第一個元素 / 最後一個元素",
                    complexity = "O(1)",
                    usageFormat = "陣列名.front()   陣列名.back()",
                    usageExample = "vector<int> v = {4, 9, 2};\ncout << v.front() << ' ' << v.back(); // 4 2"
                ),
                HeaderFunction(
                    signature = "v.resize(n, val)",
                    description = "調整陣列長度；變長時多出的格子填 val，變短則截斷",
                    complexity = "O(N)",
                    usageFormat = "陣列名.resize(新長度, 補上的預設值);",
                    usageExample = "vector<int> v = {1};\nv.resize(4, -1); // {1, -1, -1, -1}"
                ),
                HeaderFunction(
                    signature = "v.assign(n, val)",
                    description = "清空舊內容並全部重設為 n 個 val",
                    complexity = "O(N)",
                    usageFormat = "陣列名.assign(個數, 統一重設的值);",
                    usageExample = "v.assign(3, 5); // {5, 5, 5}"
                ),
                HeaderFunction(
                    signature = "v.clear()",
                    description = "清空所有元素（size 變 0，但不釋放已配置記憶體）",
                    complexity = "O(N)",
                    usageFormat = "陣列名.clear();",
                    usageExample = "v.clear(); // v.size() 變成 0"
                )
            ),
            exampleCode = """#include <vector>
#include <iostream>
using namespace std;

int main() {
    int r = 3, c = 4;
    // 二維動態陣列 r 列 c 行，初值 0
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
                HeaderFunction(
                    signature = "sort(l, r[, cmp])",
                    description = "排序區間 [l, r)，預設由小到大；加 greater<>() 可由大到小",
                    complexity = "O(N log N)",
                    usageFormat = "sort(起點迭代器, 終點迭代器, 自訂比較函式);",
                    usageExample = "vector<int> v = {3, 1, 4};\nsort(v.begin(), v.end());              // {1, 3, 4}\nsort(v.begin(), v.end(), greater<>()); // {4, 3, 1}"
                ),
                HeaderFunction(
                    signature = "lower_bound(l, r, x)",
                    description = "在已排序區間中找第一個「>= x」的位置（減 begin() 得索引）",
                    complexity = "O(log N)",
                    usageFormat = "int idx = lower_bound(起點, 終點, 目標值) - 起點;",
                    usageExample = "vector<int> v = {1, 3, 3, 5};\nint i = lower_bound(v.begin(), v.end(), 3) - v.begin(); // 1"
                ),
                HeaderFunction(
                    signature = "upper_bound(l, r, x)",
                    description = "在已排序區間中找第一個「> x」的位置",
                    complexity = "O(log N)",
                    usageFormat = "int idx = upper_bound(起點, 終點, 目標值) - 起點;",
                    usageExample = "vector<int> v = {1, 3, 3, 5};\nint i = upper_bound(v.begin(), v.end(), 3) - v.begin(); // 3"
                ),
                HeaderFunction(
                    signature = "reverse(l, r)",
                    description = "原地反轉區間內的元素順序（vector 或 string 皆可）",
                    complexity = "O(N)",
                    usageFormat = "reverse(起點迭代器, 終點迭代器);",
                    usageExample = "string s = \"APCS\";\nreverse(s.begin(), s.end()); // \"SCPA\""
                ),
                HeaderFunction(
                    signature = "unique(l, r)",
                    description = "移除「相鄰」重複元素並回傳新尾端（須先 sort 再搭配 erase）",
                    complexity = "O(N)",
                    usageFormat = "v.erase(unique(起點, 終點), 終點);",
                    usageExample = "vector<int> v = {1, 1, 2, 3, 3};\nv.erase(unique(v.begin(), v.end()), v.end()); // {1, 2, 3}"
                ),
                HeaderFunction(
                    signature = "min(a, b) / max(a, b)",
                    description = "回傳較小或較大值（多於兩個值可用大括號包起來）",
                    complexity = "O(1)",
                    usageFormat = "int m = min(值1, 值2);  int M = max({值1, 值2, 值3});",
                    usageExample = "cout << min(3, 7) << ' ' << max({2, 9, 5}); // 3 9"
                ),
                HeaderFunction(
                    signature = "next_permutation(l, r)",
                    description = "原地改成下一個字典序排列，沒有下一個時回傳 false",
                    complexity = "均攤 O(1)",
                    usageFormat = "do { 使用目前排列; } while (next_permutation(起點, 終點));",
                    usageExample = "vector<int> v = {1, 2, 3};\nnext_permutation(v.begin(), v.end()); // {1, 3, 2}"
                )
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
                HeaderFunction(
                    signature = "getline(cin, s)",
                    description = "讀取一整行文字（包含空白，不含結尾換行符）",
                    complexity = "O(N)",
                    usageFormat = "getline(輸入串流, 字串變數);",
                    usageExample = "string s;\ngetline(cin, s); // 輸入 \"Hello World\" → 全讀入"
                ),
                HeaderFunction(
                    signature = "s.substr(pos, len)",
                    description = "從索引 pos 開始，擷取長度為 len 的子字串（省略 len 則取到結尾）",
                    complexity = "O(len)",
                    usageFormat = "string sub = 字串.substr(起始索引, 擷取長度);",
                    usageExample = "string s = \"APCS-2026\";\ncout << s.substr(0, 4); // \"APCS\"\ncout << s.substr(5);    // \"2026\""
                ),
                HeaderFunction(
                    signature = "s.find(sub)",
                    description = "尋找子字串首次出現的索引，找不到時回傳 string::npos",
                    complexity = "O(N*M)",
                    usageFormat = "size_t pos = 字串.find(要找的子字串, 起始搜尋索引);",
                    usageExample = "string s = \"banana\";\nif (s.find(\"na\") != string::npos) cout << s.find(\"na\"); // 2"
                ),
                HeaderFunction(
                    signature = "stoi(s) / stoll(s)",
                    description = "將數字字串轉成 int / long long",
                    complexity = "O(N)",
                    usageFormat = "int x = stoi(數字字串);  long long y = stoll(大數字字串);",
                    usageExample = "int x = stoi(\"123\") + 7; // 130"
                ),
                HeaderFunction(
                    signature = "to_string(x)",
                    description = "將整數或浮點數轉成字串",
                    complexity = "O(位數)",
                    usageFormat = "string s = to_string(數字);",
                    usageExample = "string s = to_string(2026); // \"2026\""
                )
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
                HeaderFunction(
                    signature = "mp[key] = val",
                    description = "存取或修改 key 對應的值；若 key 不存在會自動建立初值 0",
                    complexity = "O(log N)",
                    usageFormat = "map名[鍵] = 值;",
                    usageExample = "map<string, int> mp;\nmp[\"apple\"]++; // 0 → 1"
                ),
                HeaderFunction(
                    signature = "mp.count(key)",
                    description = "回傳 1（存在）或 0（不存在），不會誤新增 key",
                    complexity = "O(log N)",
                    usageFormat = "if (map名.count(要查的鍵)) { 存在; }",
                    usageExample = "if (mp.count(\"apple\")) cout << mp[\"apple\"]; // 1"
                ),
                HeaderFunction(
                    signature = "mp.find(key)",
                    description = "回傳指向該鍵值對的迭代器，找不到等於 mp.end()",
                    complexity = "O(log N)",
                    usageFormat = "auto it = map名.find(要查的鍵);",
                    usageExample = "auto it = mp.find(\"apple\");\nif (it != mp.end()) cout << it->second; // 1"
                ),
                HeaderFunction(
                    signature = "mp.erase(key)",
                    description = "刪除指定的鍵與其對應的值",
                    complexity = "O(log N)",
                    usageFormat = "map名.erase(要刪除的鍵);",
                    usageExample = "mp.erase(\"apple\"); // 移除 \"apple\""
                ),
                HeaderFunction(
                    signature = "mp.lower_bound(key)",
                    description = "找第一個鍵值「>= key」的元素迭代器",
                    complexity = "O(log N)",
                    usageFormat = "auto it = map名.lower_bound(目標鍵);",
                    usageExample = "auto it = mp.lower_bound(\"b\"); // 第一個 >= \"b\" 的鍵"
                )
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
                HeaderFunction(
                    signature = "um[key]++",
                    description = "快速計數，適合大範圍數值統計（不依 key 排序）",
                    complexity = "平均 O(1)",
                    usageFormat = "雜湊表名[鍵] = 值;",
                    usageExample = "unordered_map<int, int> um;\num[999999]++; // 1"
                ),
                HeaderFunction(
                    signature = "um.count(key)",
                    description = "檢查 key 是否存在（回傳 1 或 0）",
                    complexity = "平均 O(1)",
                    usageFormat = "if (雜湊表名.count(要查的鍵)) { 存在; }",
                    usageExample = "cout << um.count(999999); // 1"
                ),
                HeaderFunction(
                    signature = "um.reserve(n)",
                    description = "預先配置至少可容納 n 筆的桶數，減少 rehash",
                    complexity = "O(N)",
                    usageFormat = "雜湊表名.reserve(預計元素個數);",
                    usageExample = "unordered_map<int, int> um;\num.reserve(100000);"
                )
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
                HeaderFunction(
                    signature = "st.insert(x)",
                    description = "插入元素 x（若已存在則自動忽略，並維持排序）",
                    complexity = "O(log N)",
                    usageFormat = "集合名.insert(要加入的值);",
                    usageExample = "set<int> st;\nst.insert(3); st.insert(1); st.insert(3); // {1, 3}"
                ),
                HeaderFunction(
                    signature = "st.erase(x)",
                    description = "刪除所有值為 x 的元素（multiset 只刪一個須傳迭代器）",
                    complexity = "O(log N)",
                    usageFormat = "集合名.erase(值 或 迭代器);",
                    usageExample = "st.erase(1); // {1, 3} → {3}"
                ),
                HeaderFunction(
                    signature = "st.count(x)",
                    description = "檢查元素 x 是否存在（set 回傳 0 或 1）",
                    complexity = "O(log N)",
                    usageFormat = "if (集合名.count(目標值)) { 存在; }",
                    usageExample = "cout << st.count(3); // 1"
                ),
                HeaderFunction(
                    signature = "*st.begin() / *st.rbegin()",
                    description = "取得目前集合中的最小值 / 最大值（空集合不可呼叫）",
                    complexity = "O(1)",
                    usageFormat = "int mn = *集合名.begin();  int mx = *集合名.rbegin();",
                    usageExample = "set<int> st = {2, 8, 5};\ncout << *st.begin() << ' ' << *st.rbegin(); // 2 8"
                ),
                HeaderFunction(
                    signature = "st.lower_bound(x)",
                    description = "找第一個「>= x」的元素（務必用成員函式才會有 O(log N)）",
                    complexity = "O(log N)",
                    usageFormat = "auto it = 集合名.lower_bound(目標值);",
                    usageExample = "auto it = st.lower_bound(4);\nif (it != st.end()) cout << *it; // 5"
                )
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
                HeaderFunction(
                    signature = "q.push(x) / q.pop()",
                    description = "從隊尾加入元素 / 從隊首移除元素（pop 不回傳值）",
                    complexity = "O(1)",
                    usageFormat = "佇列名.push(值);   佇列名.pop();",
                    usageExample = "queue<int> q;\nq.push(10); q.push(20); q.pop(); // 剩 {20}"
                ),
                HeaderFunction(
                    signature = "q.front() / q.back()",
                    description = "查看最前面（下一個要取出）/ 最後面的元素",
                    complexity = "O(1)",
                    usageFormat = "int f = 佇列名.front();  int b = 佇列名.back();",
                    usageExample = "cout << q.front(); // 20"
                ),
                HeaderFunction(
                    signature = "priority_queue<T>",
                    description = "優先佇列，預設最大堆（Max-Heap），top() 永遠最大",
                    complexity = "O(log N)",
                    usageFormat = "priority_queue<型別> 最大堆;\npriority_queue<型別, vector<型別>, greater<型別>> 最小堆;",
                    usageExample = "priority_queue<int> pq;\npq.push(3); pq.push(9); // pq.top() == 9"
                ),
                HeaderFunction(
                    signature = "pq.top()",
                    description = "查看優先度最高的元素（注意名稱是 top，不是 front）",
                    complexity = "O(1)",
                    usageFormat = "int x = 優先佇列名.top(); 優先佇列名.pop();",
                    usageExample = "cout << pq.top(); // 9"
                )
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
                HeaderFunction(
                    signature = "st.push(x)",
                    description = "將元素放上堆疊頂端",
                    complexity = "O(1)",
                    usageFormat = "堆疊名.push(要壓入的值);",
                    usageExample = "stack<char> st;\nst.push('('); st.push('[');"
                ),
                HeaderFunction(
                    signature = "st.top()",
                    description = "查看最頂端的元素（不會移除）",
                    complexity = "O(1)",
                    usageFormat = "auto x = 堆疊名.top();",
                    usageExample = "cout << st.top(); // '['"
                ),
                HeaderFunction(
                    signature = "st.pop()",
                    description = "移除最頂端的元素（void，不回傳值）",
                    complexity = "O(1)",
                    usageFormat = "堆疊名.pop();",
                    usageExample = "st.pop(); // '[' 被移除，頂端剩 '('"
                ),
                HeaderFunction(
                    signature = "st.empty() / st.size()",
                    description = "判斷是否為空 / 取得目前元素數量",
                    complexity = "O(1)",
                    usageFormat = "while (!堆疊名.empty()) { ... }",
                    usageExample = "cout << st.size() << ' ' << st.empty(); // 1 0"
                )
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
                HeaderFunction(
                    signature = "push_front / push_back",
                    description = "從前端或尾端加入元素",
                    complexity = "O(1)",
                    usageFormat = "dq.push_front(前端值);  dq.push_back(尾端值);",
                    usageExample = "deque<int> dq;\ndq.push_back(2); dq.push_front(1); // {1, 2}"
                ),
                HeaderFunction(
                    signature = "pop_front / pop_back",
                    description = "從前端或尾端移除元素（不回傳值）",
                    complexity = "O(1)",
                    usageFormat = "dq.pop_front();  dq.pop_back();",
                    usageExample = "dq.pop_front(); // {1, 2} → {2}"
                ),
                HeaderFunction(
                    signature = "front / back / dq[i]",
                    description = "存取頭尾元素，或像陣列一樣直接存取第 i 格",
                    complexity = "O(1)",
                    usageFormat = "dq.front()   dq.back()   dq[索引]",
                    usageExample = "deque<int> dq = {4, 5, 6};\ncout << dq[1] << ' ' << dq.back(); // 5 6"
                )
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
                HeaderFunction(
                    signature = "abs(x) / fabs(x)",
                    description = "取絕對值（C++ 中 abs 對整數與浮點數皆適用）",
                    complexity = "O(1)",
                    usageFormat = "int a = abs(整數);  double b = abs(浮點數);",
                    usageExample = "cout << abs(-7) << ' ' << abs(-2.5); // 7 2.5"
                ),
                HeaderFunction(
                    signature = "sqrt(x)",
                    description = "計算平方根，回傳 double（x 須 >= 0）",
                    complexity = "O(1)",
                    usageFormat = "double ans = sqrt(被開根號的數);",
                    usageExample = "double ans = sqrt(25.0); // 5.0"
                ),
                HeaderFunction(
                    signature = "pow(a, b)",
                    description = "計算次方，回傳 double（大整數注意浮點誤差！）",
                    complexity = "O(1)",
                    usageFormat = "double ans = pow(被次方的數, 次方數);",
                    usageExample = "double ans = pow(2.0, 3.0); // 8.0"
                ),
                HeaderFunction(
                    signature = "ceil(x)",
                    description = "無條件進位（往正無窮大取整）",
                    complexity = "O(1)",
                    usageFormat = "double ans = ceil(浮點數);",
                    usageExample = "cout << ceil(2.1) << ' ' << ceil(-2.1); // 3 -2"
                ),
                HeaderFunction(
                    signature = "floor(x)",
                    description = "無條件捨去（往負無窮大取整）",
                    complexity = "O(1)",
                    usageFormat = "double ans = floor(浮點數);",
                    usageExample = "cout << floor(2.9) << ' ' << floor(-2.1); // 2 -3"
                ),
                HeaderFunction(
                    signature = "round(x)",
                    description = "四捨五入到最接近的整數",
                    complexity = "O(1)",
                    usageFormat = "double ans = round(浮點數);",
                    usageExample = "cout << round(2.5) << ' ' << round(2.4); // 3 2"
                ),
                HeaderFunction(
                    signature = "log2(x) / log10(x)",
                    description = "計算以 2 或 10 為底的對數（x 須 > 0）",
                    complexity = "O(1)",
                    usageFormat = "double ans = log2(正數);  double d = log10(正數);",
                    usageExample = "cout << log2(8.0) << ' ' << log10(1000.0); // 3 3"
                )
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
                HeaderFunction(
                    signature = "gcd(a, b) (C++17)",
                    description = "計算兩整數的最大公因數",
                    complexity = "O(log min(a,b))",
                    usageFormat = "int g = gcd(整數1, 整數2);",
                    usageExample = "int g = gcd(12, 18); // 6"
                ),
                HeaderFunction(
                    signature = "lcm(a, b) (C++17)",
                    description = "計算兩整數的最小公倍數（內部先除後乘較不易溢位）",
                    complexity = "O(log min(a,b))",
                    usageFormat = "long long m = lcm(整數1, 整數2);",
                    usageExample = "int m = lcm(12, 18); // 36"
                ),
                HeaderFunction(
                    signature = "accumulate(l, r, init)",
                    description = "計算區間總和（回傳型別由第 3 個參數 init 決定！）",
                    complexity = "O(N)",
                    usageFormat = "long long sum = accumulate(起點, 終點, 初始總和);",
                    usageExample = "vector<int> v = {10, 20, 30};\nlong long s = accumulate(v.begin(), v.end(), 0LL); // 60"
                ),
                HeaderFunction(
                    signature = "iota(l, r, start)",
                    description = "依序填入 start, start+1, start+2, ...",
                    complexity = "O(N)",
                    usageFormat = "iota(起點, 終點, 起始數值);",
                    usageExample = "vector<int> p(4);\niota(p.begin(), p.end(), 1); // {1, 2, 3, 4}"
                ),
                HeaderFunction(
                    signature = "partial_sum(l, r, out)",
                    description = "計算前綴和並寫入目標起點 out",
                    complexity = "O(N)",
                    usageFormat = "partial_sum(輸入起點, 輸入終點, 輸出起點);",
                    usageExample = "vector<int> a = {2, 3, 5}, pre(3);\npartial_sum(a.begin(), a.end(), pre.begin()); // {2, 5, 10}"
                )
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
                HeaderFunction(
                    signature = "isalpha(c) / isdigit(c)",
                    description = "判斷字元是否為英文字母 / 數字 '0'~'9'",
                    complexity = "O(1)",
                    usageFormat = "if (isalpha(字元)) ...   if (isdigit(字元)) ...",
                    usageExample = "cout << (bool)isalpha('A') << ' ' << (bool)isdigit('9'); // 1 1"
                ),
                HeaderFunction(
                    signature = "isupper(c) / islower(c)",
                    description = "判斷字元是否為大寫 / 小寫英文字母",
                    complexity = "O(1)",
                    usageFormat = "if (isupper(字元)) ...   if (islower(字元)) ...",
                    usageExample = "cout << (bool)isupper('Z') << ' ' << (bool)islower('Z'); // 1 0"
                ),
                HeaderFunction(
                    signature = "isspace(c)",
                    description = "判斷是否為空白、Tab 或換行等空白字元",
                    complexity = "O(1)",
                    usageFormat = "if (isspace(字元)) { ... }",
                    usageExample = "cout << (bool)isspace(' '); // 1"
                ),
                HeaderFunction(
                    signature = "toupper(c) / tolower(c)",
                    description = "轉成大寫 / 小寫字母（回傳 int，建議強制轉型回 char）",
                    complexity = "O(1)",
                    usageFormat = "char big = (char)toupper(字元);  char small = (char)tolower(字元);",
                    usageExample = "cout << (char)toupper('a') << (char)tolower('G'); // Ag"
                )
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
                HeaderFunction(
                    signature = "pair<T1, T2> p",
                    description = "儲存一對資料，分別用 p.first 與 p.second 存取",
                    complexity = "O(1)",
                    usageFormat = "pair<型別1, 型別2> 名稱 = {第一項, 第二項};",
                    usageExample = "pair<int, int> p = {3, 5};\ncout << p.first << ',' << p.second; // 3,5"
                ),
                HeaderFunction(
                    signature = "make_pair(a, b) / {a, b}",
                    description = "快速建立 pair（C++11 後通常直接寫 {a, b} 即可）",
                    complexity = "O(1)",
                    usageFormat = "auto p = make_pair(第一項, 第二項);",
                    usageExample = "auto p = make_pair(\"A\", 100); // p.first=\"A\", p.second=100"
                ),
                HeaderFunction(
                    signature = "swap(a, b)",
                    description = "交換兩個同型別變數或容器的內容",
                    complexity = "O(1)",
                    usageFormat = "swap(變數1, 變數2);",
                    usageExample = "int a = 3, b = 7;\nswap(a, b); // a=7, b=3"
                )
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
                HeaderFunction(
                    signature = "INT_MAX / INT_MIN",
                    description = "int 最大值（+2,147,483,647）與最小值（-2,147,483,648）",
                    complexity = "O(1)",
                    usageFormat = "int mn = INT_MAX;  int mx = INT_MIN;",
                    usageExample = "int mn = INT_MAX;\nmn = min(mn, 42); // 42"
                ),
                HeaderFunction(
                    signature = "LLONG_MAX / LLONG_MIN",
                    description = "long long 最大值（約 +9.22e18）與最小值（約 -9.22e18）",
                    complexity = "O(1)",
                    usageFormat = "long long mn = LLONG_MAX;",
                    usageExample = "long long mn = LLONG_MAX;\nmn = min(mn, 10000000000LL);"
                ),
                HeaderFunction(
                    signature = "1e9 / 0x3f3f3f3f (INF 慣例)",
                    description = "DP 與最短路常用的安全無限大，避免 +1 或相加時溢位",
                    complexity = "O(1)",
                    usageFormat = "const int INF = 1e9;  const long long LINF = 4e18;",
                    usageExample = "const int INF = 0x3f3f3f3f; // 約 1.06e9，兩倍也不溢位"
                )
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
                HeaderFunction(
                    signature = "memset(a, val, sizeof(a))",
                    description = "將整塊記憶體的每個位元組設為 val（只建議填 0、-1、0x3f）",
                    complexity = "O(位元組數)",
                    usageFormat = "memset(陣列名, 每個byte的值, sizeof(陣列名));",
                    usageExample = "int dp[100];\nmemset(dp, 0, sizeof(dp));    // 全部變 0\nmemset(dp, -1, sizeof(dp));   // 全部變 -1\nmemset(dp, 0x3f, sizeof(dp)); // 全部變 0x3f3f3f3f"
                ),
                HeaderFunction(
                    signature = "strlen(s)",
                    description = "計算 C 風格字元陣列（char[]）的長度（不含結尾 '\\0'）",
                    complexity = "O(N)",
                    usageFormat = "int len = strlen(char陣列);",
                    usageExample = "char s[] = \"APCS\";\nint len = strlen(s); // 4"
                )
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
