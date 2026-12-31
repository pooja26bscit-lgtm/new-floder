# Markiva — Indian Culture & Heritage Digital Learning Platform

> **App Name:** `Markiva`  
> **App ID:** `com.markiva.heritage`  
> **Chest No:** `248`  
> **Platform:** Android APK (Capacitor + Gradle) & Java 21 Desktop App (Swing)  
> **Latest Release:** `v1.0.0` — [`apk/Markiva.apk`](apk/Markiva.apk)  
> **Status:** `Completed (100% Offline Ready)`

---

## Description

**Markiva** is an offline-first digital learning platform built to help students and learners explore **Indian Culture & Heritage** alongside their **school textbook topics** in **easy, clear English**. Designed in a high-contrast **Black & White** editorial theme, Markiva combines visual storytelling with structured school learning across every region of India (*North, South, East, West, Northeast, and Pan-India*).

Learners begin with a **compulsory login** (Name, Email ID, Password, and Learning Class), and the app tailors lessons, textbook explanations, 3-step visual process diagrams, interactive flashcards, and quizzes to their class level. Every lesson can be starred (`☆ Star` → `★ Starred`) and stored on a dedicated **Bookmarks** page, with progress, XP, and rank tracked locally by the **Learner Progressor**—requiring **zero internet connection**.

---

## End Users

- **School Students (Primary Classes 1–5, Middle School Classes 6–8, High School Classes 9–12):** Connect textbook chapters in History, Geography, Mathematics, Science, and Art to real-world Indian heritage with easy-English notes, exam tips, and visual diagrams.
- **College & Adult Learners:** Explore deeper Indian knowledge systems such as *Nalanda Mahavihara*, *Aryabhata's Zero & Decimal System*, and *Northeast Living Root Bridges*.
- **Teachers & Rural/Offline Classrooms:** Use Markiva without Wi-Fi or mobile data (`INTERNET` permission removed from the Android APK) for classroom demonstrations, audio read-aloud, and quick quizzes.

---

## App Features

- **Compulsory User Login & Class Selection:** Requires Full Name, Email ID, Password (min 6 characters), and Learning Class (`Primary`, `Middle School`, `High School`, or `College & Adult`) to personalize content.
- **Indian Culture & Heritage Curriculum (10 Lessons, 20 Quiz Questions):** Covers *Stepwells of Western India (Rani ki Vav)*, *Zero & Decimal System*, *Madhubani Folk Art*, *Bharatanatyam*, *Nalanda University*, *Ayurveda & Spices*, *Kalamkari Handloom*, *Diwali & Pongal*, *Northeast Bamboo & Living Root Bridges*, and *Warli Traditional Art*.
- **Visual Picture Galleries & 3-Step Process Diagrams:** Every lesson includes 4 visual illustrations—*Heritage Structure*, *3-Step How It Works Process*, *Textbook Concept*, and *Cultural Detail*—plus card thumbnails and a Home gallery.
- **Textbook Topic Helper & Exam Takeaways:** Dedicated search and quick-topic chips mapping cultural heritage directly to school textbook chapters with exam-ready tips.
- **Indian Traditional Art Studio:** Dedicated Home showcase for *Madhubani (Bihar)*, *Warli (Maharashtra)*, and *Kalamkari (Andhra Pradesh)*.
- **Star-to-Bookmark Separate Page:** Tap `☆ Star` on any lesson, gallery tile, or scan card to store it on the dedicated **Bookmarks** page (`★ Starred Bookmarks`).
- **Learner Progressor & Activities:** Tracks overall completion %, subject mastery breakdown, XP, ranks (*Apprentice Traveler* → *Heritage Explorer* → *Cultural Archivist* → *Master Heritage Curator*), *60s Quiz*, and *Myth or Fact* challenges.
- **100% Offline & Responsive:** Bundled local assets, Service Worker (`sw.js`), zero `INTERNET` permission in `AndroidManifest.xml`, audio read-aloud, and instant toast/status feedback.

---

## Technology Used

| Category | Technology / Tool |
|---|---|
| **Android Mobile Build** | Capacitor 6 (`com.markiva.heritage`), Gradle (`gradlew.bat assembleDebug`), HTML5, CSS3, JavaScript |
| **Desktop Application** | Java 21 (JDK 21), Swing UI, `Graphics2D` custom visual diagrams |
| **Offline Storage** | `localStorage` + Service Worker (`sw.js`) on Android; `~/.markiva/progress.properties` in Java |
| **App Icon & Branding** | Custom Markiva emblem ([`assets/icon.png`](assets/icon.png)) across Android mipmaps, Web UI, and Java `JFrame` |
| **Testing & Verification** | `com.markiva.MarkivaTest` (Java unit & persistence suite), Gradle APK build |
| **Version Control** | Git & GitHub (`https://github.com/pooja26bscit-lgtm/new-floder.git`) |

---

## Latest Release & APK

- **App Name:** `Markiva`
- **App ID:** `com.markiva.heritage`
- **Chest No:** `248`
- **Version:** `v1.0.0`
- **APK File:** [`apk/Markiva.apk`](apk/Markiva.apk)

---

## Project Structure

```text
.
├── markiva/                  # Java 21 Swing Desktop App (src/, test/, resources/, docs/)
├── markiva-capacitor/        # Capacitor + Gradle Android App (www/, android/, capacitor.config.json)
├── apk/
│   └── Markiva.apk           # Compiled offline Android APK (com.markiva.heritage)
├── assets/
│   └── icon.png              # 1024x1024 Markiva app logo
├── CHANGELOG.md              # Release & progression history
└── README.md                 # Project overview & documentation
```

---

## Getting Started (How to Run)

### 1. Run the Java 21 Desktop App
```powershell
# Compile application and tests
New-Item -ItemType Directory -Force -Path markiva\out | Out-Null
$src = Get-ChildItem -Recurse markiva\src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d markiva\out $src
$tst = Get-ChildItem -Recurse markiva\test -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -cp markiva\out -d markiva\out $tst

# Run automated tests
java -cp markiva\out com.markiva.MarkivaTest

# Launch Markiva GUI
java -cp markiva\out com.markiva.Main
```

### 2. Build the Android APK (Capacitor + Gradle)
```powershell
cd markiva-capacitor
npm.cmd install
npx.cmd cap sync android
cd android
.\gradlew.bat assembleDebug
```
The compiled APK is output to `markiva-capacitor/android/app/build/outputs/apk/debug/app-debug.apk` and copied to [`apk/Markiva.apk`](apk/Markiva.apk).

---

## Testing & Verification

| Check | Command | Result |
|---|---|---|
| Java Unit & Persistence Tests | `java -cp markiva\out com.markiva.MarkivaTest` | `PASS` (10 lessons, 20 questions, login, class filter, offline & persistence verified) |
| Android Gradle APK Build | `.\gradlew.bat assembleDebug` | `BUILD SUCCESSFUL` (`apk/Markiva.apk`) |

---

## Changelog

View the full release history in [CHANGELOG.md](CHANGELOG.md).
