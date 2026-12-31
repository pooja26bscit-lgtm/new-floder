# Markiva (Capacitor + Gradle Android APK)

Android mobile build of **Markiva — Culture & Heritage Digital Learning Platform** using **Capacitor** and **Gradle**.

## Project Structure
- `www/` — Responsive HTML/CSS/JS web app with 8 heritage lessons, 16-question quiz arena, bookmarks, and localStorage progress tracking
- `capacitor.config.json` — Capacitor configuration (`appId: com.markiva.heritage`, `appName: Markiva`)
- `android/` — Generated Android Gradle project

## Build APK
```powershell
npm.cmd install
npx.cmd cap sync android
cd android
.\gradlew.bat assembleDebug
```
The compiled APK is also copied to `../apk/Markiva.apk`.
