# Sparks ✨ – Social Connection App for Android

> **A native Kotlin Android app that helps you stay connected, one spark at a time.**

---

## 📖 Background

My close friend **Cora** has been struggling with keeping up social connections during busy days. She needed a simple, fun way to be reminded to reach out to the people she cares about.

**Sparks** solves this by suggesting a small, meaningful social action based on the time of day — whether it's a good morning text, an afternoon meme, or a quick dinner call.

---

## 🎯 App Features

| Feature | Description |
|---|---|
| ⏰ **Time Input** | User types in the time of day (Morning, Afternoon, Dinner, etc.) |
| ✨ **Spark Suggestions** | App displays a tailored social action for that time |
| 🔄 **Reset Button** | Clears input and suggestion for a fresh start |
| ⚠️ **Error Handling** | Motivating, constructive messages for invalid input |
| 📋 **Logging** | `Log.i`, `Log.d`, `Log.e` messages throughout for debugging |

---

## 🕐 Spark Suggestion Logic

The app uses `if-else` statements to match the user's input to a predefined spark:

| Time of Day | Spark Suggestion |
|---|---|
| Morning | Send a "Good morning" text to a family member |
| Mid-morning | Reach out to a colleague with a quick "Thank you" |
| Afternoon | Share a funny meme or interesting link with a friend |
| Afternoon Snack Time | Send a quick "thinking of you" message |
| Dinner | Call a friend or relative for a 5-minute catch-up |
| After Dinner / Night | Leave a thoughtful comment on a friend's post |

---

## 🏗️ Project Structure

```
Sparks/
├── app/
│   └── src/main/
│       ├── java/com/sparks/app/
│       │   └── MainActivity.kt       ← All app logic & spark suggestions
│       ├── res/
│       │   ├── layout/activity_main.xml  ← UI Layout
│       │   └── values/
│       │       ├── strings.xml       ← All string resources
│       │       ├── colors.xml        ← Colour palette
│       │       └── themes.xml        ← App theme
│       └── AndroidManifest.xml
├── .github/workflows/build.yml       ← GitHub Actions CI
└── README.md
```

---

## 🔧 Getting Started

### Prerequisites
- Android Studio (Hedgehog or newer)
- JDK 17+
- Android SDK (API 24+)

### Running Locally
1. Clone this repository: `git clone <repo-url>`
2. Open the project in **Android Studio**
3. Wait for Gradle sync to complete
4. Run on an emulator or physical device (Android 7.0+)

---

## 🔁 Version Control – GitHub

This project uses **GitHub** for version control:
- All source code is committed to the `main` branch
- Commits are made regularly as features are implemented
- No zip files are used — the full project is version-controlled

---

## ⚙️ CI/CD – GitHub Actions

This project uses **GitHub Actions** for automated building.

Every push to `main` triggers the [`build.yml`](.github/workflows/build.yml) workflow which:
1. Sets up **JDK 17** on an Ubuntu runner
2. Grants executable permission to `gradlew`
3. Runs `./gradlew assembleDebug` to compile the app
4. Confirms the APK builds successfully — ensuring the code works beyond just the local machine

### Build Status
![Build Status](https://github.com/<YOUR_USERNAME>/Sparks/actions/workflows/build.yml/badge.svg)

> 🔗 Replace `<YOUR_USERNAME>` with your GitHub username once the repo is created.

---

## 🎨 Design Decisions

- **Warm colour palette** (#FF6B35 orange, cream backgrounds) to feel energetic and social
- **Card-based layout** for clean separation between input and output sections
- **Material Design components** for a modern, polished feel
- **ScrollView wrapper** ensures layout works on all screen sizes
- **No unit tests required** — manual testing via logcat and emulator

---

## 🧪 Testing

Manual testing was conducted using the Android Emulator (API 34) with the following test cases:

| Input | Expected Result |
|---|---|
| "Morning" | Morning spark suggestion ✅ |
| "morning" (lowercase) | Same result (case-insensitive) ✅ |
| "Mid-morning" | Mid-morning suggestion ✅ |
| "Afternoon" | Afternoon suggestion ✅ |
| "Afternoon Snack Time" | Snack time suggestion ✅ |
| "Dinner" | Dinner suggestion ✅ |
| "Night" | After dinner/night suggestion ✅ |
| "" (empty) | Constructive error message ✅ |
| "Breakfast" | Unrecognised input error ✅ |
| Reset button | Clears all fields ✅ |

---

## 🎥 Video Presentation

> 📽️ **[Watch the full app demo here](<ADD VIDEO LINK>)**

The video walkthrough covers:
- App UI overview
- Entering different times of day and viewing sparks
- Error handling demonstration
- GitHub repository and Actions build overview

---

## 📚 References

- [Android Kotlin Documentation](https://developer.android.com/kotlin)
- [Material Design Components for Android](https://m3.material.io/)
- [GitHub Actions – Automated Build Android App](https://github.com/marketplace/actions/automated-build-android-app-with-github-action)
- [IMAD5112 GitHub Actions Reference](https://github.com/IMAD5112/Github-actions/blob/main/.github/workflows/build.yml)

---

*Made with ❤️ for Cora — stay connected, one spark at a time.*
