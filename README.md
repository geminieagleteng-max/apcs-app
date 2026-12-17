# 程題 APCS — C++ 常用標頭檔速查與觀念題演練

沿用「再題 ZAITI」無印極簡紙張風設計的 Android 離線 APCS 備考 App（Kotlin + Jetpack Compose）。

## 核心功能
1. **常用 C++ 標頭檔速查表**：收錄 APCS 實作與觀念最常見的 19 個標頭檔（含 `<bits/stdc++.h>` 與 IO 加速模板），提供分類篩選、即時關鍵字搜尋（可搜標頭檔名、函式名或中文用途）、收藏星號、時間複雜度與一鍵複製範例程式碼。
2. **APCS 觀念題刷題**：收錄 18 題經典 C/C++ 程式追蹤與觀念題（涵蓋迴圈、遞迴、陣列與字串、指標與參考、位元與邏輯、排序與複雜度、函式與作用域），提供等寬程式碼卡片、即時批改、分步詳解、單元篩選、「只刷錯題」與作答進度本機保存。

## 自動建置 APK
推送至 GitHub `main` 分支（或手動觸發 Actions → Build Android APK）即可自動建置 `apcs-study.apk` 並發布至 Release `latest`。若要支援覆蓋更新，於 Repo Settings → Secrets 設定 `KEYSTORE_BASE64`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD` 即可（可直接沿用 ZAITI 的同一組金鑰）。
