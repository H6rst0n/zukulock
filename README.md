# ZukuLock 快速鎖屏

從 Android 桌面點一下圖示，或從快速設定點「鎖定螢幕」，即可透過 Shizuku 關閉螢幕。兩個入口都送出 Android 的 `KEYCODE_SLEEP`，連點也只會要求休眠。成功時沒有額外的操作畫面。

這是 H6rst0n 維護的衍生版。原作由 Đỗ Ngọc Minh Tiến 開發，沿用 MIT 授權及原始提交歷史。[原作者的 ZukuLock](https://github.com/tiendnm/zukulock) · [MIT 授權](LICENSE)

## 在 Pixel 上使用

1. 安裝本版 APK。套件名稱為 `io.github.h6rst0n.zukulock`，可以與原版一起安裝。
2. 確認 Shizuku 正在執行，再點桌面上的「ZukuLock 快速鎖屏」。第一次使用請允許 Shizuku 授權，授權後再點一次即可關閉螢幕。
3. 從螢幕頂端下拉兩次，點鉛筆編輯快速設定。在可新增的按鈕中找到「鎖定螢幕」，加入常用面板。
4. 日後直接點該按鈕即可。若手機重開機，請先確認 Shizuku 已重新啟動。

Android 7.0 以上適用，需 Shizuku v11 或更新版本。App 不申請網路、無障礙或裝置管理員權限。螢幕關閉後的鎖定時間與解鎖方式由手機的安全性設定決定。Taiwan Pay 相容性需在實機確認。

## 從原始碼編譯

使用 JDK 17、Android SDK Platform 35 和 Build Tools 34.0.0。專案隨附 Gradle Wrapper。

```sh
./gradlew assembleDebug lintRelease
```

Windows 可使用 `gradlew.bat assembleDebug lintRelease`。測試版位於 `app/build/outputs/apk/debug/app-debug.apk`。若要製作發行版，執行 `assembleRelease`，再用自己的金鑰簽署 APK。同一套件後續更新需使用相同的簽署金鑰。
