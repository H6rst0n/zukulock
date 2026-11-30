# ZukuLock 快速鎖屏

**[下載 Android APK（v1.1.0）](https://github.com/H6rst0n/zukulock/releases/download/v1.1.0/ZukuLock-QS-1.1.0.apk)** · [查看最新發行版本](https://github.com/H6rst0n/zukulock/releases/latest)

點一下桌面圖示，或從手機的快速設定面板點「鎖定螢幕」，就能透過 Shizuku 關閉螢幕。兩個入口都使用 Android 的休眠指令，連點也不會把螢幕喚醒。手機何時上鎖、能用哪些方式解鎖，依系統的安全性設定而定。

## 支援條件與測試紀錄

- **系統需求**　Android 7.0 以上，且已啟動 Shizuku v11 或更新版本並授權給 ZukuLock。其他品牌的 Android 手機也可以使用，設定選單和快速設定面板的名稱可能因品牌而異。
- **Pixel 8a 實機**　已確認 v1.1.0 能在 Google Pixel 8a 上成功鎖屏。
- **Android 11 模擬器**　已驗證桌面圖示與快速設定按鈕都能讓螢幕休眠，重複觸發後仍維持休眠。

ZukuLock 使用 Shizuku 授權執行鎖屏，不需開啟無障礙服務，也不申請網路或裝置管理員權限。

## 安裝並啟動 Shizuku

Shizuku 是讓 ZukuLock 能夠執行系統休眠指令的工具。先安裝 Shizuku，再依手機的 Android 版本選擇啟動方式。如果 Shizuku 首頁已顯示服務正在執行，可直接跳到下一節安裝 ZukuLock。[下載 Shizuku](https://github.com/RikkaApps/Shizuku/releases/latest) · [Shizuku 繁體中文圖解手冊](https://shizuku.rikka.app/zh-hant/guide/setup/)

### Android 11 以上：在手機上透過 Wi-Fi 配對

1. 手機連上 Wi-Fi，在系統設定開啟「開發人員選項」。多數手機可在「關於手機」連點「版本號碼」七次啟用。
2. 在「開發人員選項」開啟「USB 偵錯」和「無線偵錯」。回到 Shizuku，在無線偵錯區塊點「配對」，並允許顯示通知。
3. 進入系統的「無線偵錯」頁面，點「使用配對碼配對裝置」。在 **Shizuku 通知**中輸入系統顯示的六位數配對碼。
4. 配對成功後回到 Shizuku，點「啟動」，確認首頁顯示服務正在執行。配對通常只需做一次。手機重開機後，請先確認服務狀態，必要時再點「啟動」。

#### 關閉無線偵錯與切換 Wi-Fi

- **Shizuku 啟動後，可以試著只關閉「無線偵錯」。** 關閉後點一次「鎖定螢幕」。只要 Shizuku 仍在執行，就能繼續鎖屏。若服務已停止，請連回信任的 Wi-Fi，重新開啟無線偵錯，再到 Shizuku 點「啟動」。
- **換 Wi-Fi 時，如果系統詢問是否允許在這個網路上使用無線偵錯，選「取消」仍可正常上網。** 只有在信任這個網路，而且需要用它啟動 Shizuku 時，才選「允許」。

### Android 7～10：用電腦透過 USB 啟動

1. 電腦下載並解壓縮 Android SDK Platform-Tools。手機在「開發人員選項」開啟「USB 偵錯」，用 USB 線連接電腦。[Google 官方 Platform-Tools 下載頁](https://developer.android.com/tools/releases/platform-tools)
2. 在解壓縮後的資料夾開啟終端機，Windows PowerShell 執行 `.\adb.exe devices`，macOS 或 Linux 執行 `./adb devices`。在手機上允許這台電腦進行 USB 偵錯，再執行一次，確認裝置狀態顯示為 `device`。
3. 在手機的 Shizuku 選擇透過電腦啟動，將 App 顯示的指令複製到電腦執行。如果指令以 `adb` 開頭，請使用上一步對應的平台寫法。回到 Shizuku 確認服務正在執行。手機重開機後需重新啟動服務。

已 root 的手機也可直接在 Shizuku 選擇透過 root 啟動。

## 在 Android 手機上使用

1. 用手機點本頁最上方的 APK 下載連結，下載後開啟檔案安裝。若 Android 詢問是否允許從這個來源安裝，請依畫面提示允許。此版可與原作者的 ZukuLock 並存，套件名稱為 `io.github.h6rst0n.zukulock`。
2. 點桌面的「**ZukuLock 快速鎖屏**」，首次使用時允許 Shizuku 授權。授權後再點一次圖示，即可關閉螢幕。
3. 想從下拉面板鎖屏時，先展開「快速設定」（通常從螢幕頂端下拉兩次），點鉛筆或「編輯」，將「**鎖定螢幕**」加入常用面板。之後點一下這個按鈕就能鎖屏。

## 專案來源

這是 H6rst0n 維護的衍生版。原作由 Đỗ Ngọc Minh Tiến 開發，沿用 MIT 授權及原始提交歷史。[原作者的 ZukuLock](https://github.com/tiendnm/zukulock) · [MIT 授權](LICENSE)

## 從原始碼編譯

使用 JDK 17、Android SDK Platform 35 和 Build Tools 34.0.0。專案隨附 Gradle Wrapper。

```sh
./gradlew assembleDebug lintRelease
```

Windows 可使用 `gradlew.bat assembleDebug lintRelease`。測試版位於 `app/build/outputs/apk/debug/app-debug.apk`。若要製作發行版，執行 `assembleRelease`，再用自己的金鑰簽署 APK。同一套件後續更新需使用相同的簽署金鑰。
