# 第 10 週 AI 使用與驗證紀錄

記錄本人實際操作。來源可填「教師模擬 AI」、「本人使用 AI」或「未使用真實 AI」。人工完成版先保存。

| 來源與目的 | 需求或 Prompt 摘要 | 採納／拒絕及理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 本人使用 AI（Gemini），實作 `SampleReport` 方法過載與 `SampleReportDemo` 向上轉型 | 依第 10 週 `starter` 程式碼的 TODO 1～3 需求，新增 `print(String, Rover)` 詳報與 `print(String, int)` 共用版，並修正 `SampleReportDemo` 避免因新增過載改變既有輸出。 | 採納。AI 提供正確的方法簽章、由 `SampleSource` 版本轉交 `int` 版本減少重複程式碼，並指出 `SampleReportDemo` 需用 `(SampleSource)` 向上轉型。 | 在 IntelliJ IDEA 將 `src` 設為 Sources Root 後編譯並執行 `SampleReportDemo`，確認三行皆只印出樣本數（重型探測車 6、樣本盒 4、空盒 0），未受新增 `Rover` 過載影響。 |
| 本人使用 AI（Gemini），完成 `SampleOverloadDemo` 六行過載測試 | 依 TODO 4 要求，建立同一台重型車的 `SampleSource` 介面參考，並將不同型態參考、樣本盒與手動整數並排傳入 `print` 比較輸出。 | 採納。範例清楚區分 `Rover` 參考（印出樣本數與能源）與 `SampleSource` 參考（只印樣本數）在編譯期選擇過載的差異。 | 修正 `SampleReport.java` 與 `SampleReportDemo.java` 貼錯檔案造成的編譯錯誤後，成功編譯並執行 `SampleOverloadDemo`，核對輸出六行格式與數值皆正確。 |