# Markiva — Culture & Heritage Digital Learning Platform (Java)

Markiva is an offline-first Java desktop learning platform built with **Java 21** and **Swing** that introduces learners to global culture, architecture, crafts, oral traditions, culinary heritage, and festivals.

## Features
- **Curated Global Curriculum:** 8 structured heritage lessons across Asia, Europe, Africa, the Americas, the Middle East, and Oceania.
- **Search & Filter:** Filter lessons by keyword, geographic region, cultural category, or saved bookmarks.
- **Lesson Reader:** Multi-section cultural essays, origin/era metadata, and highlighted *Key Heritage Facts*.
- **Interactive Quiz Arena:** 16 multiple-choice questions with instant feedback, cultural explanations, and XP rewards.
- **Progress & Persistence:** Tracks completed lessons, bookmarks, best quiz scores, XP, and learner rank locally in `~/.markiva/progress.properties`.

## Build & Run (JDK 21)

From the `markiva/` directory:

```powershell
# Compile application and tests
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName })
javac -cp out -d out (Get-ChildItem -Recurse test -Filter *.java | ForEach-Object { $_.FullName })

# Run automated verification tests
java -cp out com.markiva.MarkivaTest

# Launch the Markiva desktop GUI
java -cp out com.markiva.Main
```
