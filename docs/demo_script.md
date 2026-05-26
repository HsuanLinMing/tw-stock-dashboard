# Demo Recording Script

目標長度：60–90 秒。
不要錄成 YouTube Shorts（直拍 < 60s 會被自動歸類 Shorts），影片解析度建議錄成手機畫面比例（9:16）但長度抓 75 秒上下。

錄影前先把資料載完一次，確認列表正常出現，再開始錄。

## 鏡頭流程

| 區段 | 秒數 | 操作 | 重點 |
|------|------|------|------|
| 1 | 0:00 – 0:05 | 從桌面點開「台股行情看板」 | 開場、App 名稱 |
| 2 | 0:05 – 0:15 | 列表載入完，停留兩秒 | toolbar 標題「上市個股行情」、右上 filter icon、列表自然出現 |
| 3 | 0:15 – 0:30 | 上下滑動列表 | 牌卡欄位齊全（代號 / 名稱 / 開高低收 / 漲跌 / 月均 / 成交資訊）+ 右上 Compose 徽章 |
| 4 | 0:30 – 0:40 | 在一張紅字、一張綠字的牌卡上各停一下 | 收盤 vs 月均的紅/綠規則、漲跌價差的紅/綠規則 |
| 5 | 0:40 – 0:55 | 點右上 filter icon → Bottom Sheet 滑入 → 切「依股票代號升序」 → 再切回降序 | 排序生效，列表平順刷新 |
| 6 | 0:55 – 1:10 | 點一張牌卡 → Alert Dialog | 本益比 / 殖利率(%) / 股價淨值比 三個欄位 |
| 7 | 1:10 – 1:20 | （任選一項展示） dark mode 切換 或 螢幕轉向 | dark mode 紅綠對比 / 轉向後資料沒重撈 |
| 8 | 1:20 – 1:25 | 回到主畫面、停一秒收尾 | 結束 |

時間是參考值，總長壓在 75–85 秒，最多不超過 90 秒。

## 旁白小抄（可選）

如果要加旁白，重點講三件事就夠：

1. 三支證交所 API 合併成一份牌卡列表。
2. 收盤高於月均紅字、低於綠字；漲跌價差同規則。
3. 右上 filter 切排序、點卡片看本益比 / 殖利率 / 股價淨值比。

不用念架構、不用念測試覆蓋率，影片是給面試官 30 秒內看懂功能用。

## 錄影工具

- **Android Studio Emulator**：右側工具列點「Camera/Screen Record」按鈕，停止後輸出 .webm / .mp4。
- **adb screenrecord**（實機 / 模擬器皆可）：

```bash
adb shell screenrecord /sdcard/tw_stock_dashboard_demo.mp4
# Ctrl+C 結束錄影（screenrecord 預設最長 180 秒）

adb pull /sdcard/tw_stock_dashboard_demo.mp4 ~/Desktop/tw_stock_dashboard_demo.mp4
```

## 上傳

- YouTube 上傳後，可見度設為「**不公開** (Unlisted)」，不要設「私人」（面試官會打不開），也不要選 Shorts。
- 標題建議：`TwStockDashboard Demo` 或 `台股行情看板 Demo`。
- 描述可放 GitHub repo 連結。

## 自我檢查

錄完先自己看一次：

- [ ] 右上 filter icon 看得到
- [ ] 點 card 有 Material ripple、Bottom sheet 滑入滑出順暢
- [ ] 紅字綠字各至少出現一張
- [ ] Bottom Sheet 升降序都按過
- [ ] Dialog 三個欄位都有值（或顯示 `--`）
- [ ] 影片長度 ≥ 60 秒、< 90 秒
- [ ] 解析度沒糊掉
