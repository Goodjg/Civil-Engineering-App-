# Civil Engineering Tutor

A beginner-friendly Android learning app starter for **Surveying** and **Reinforced Cement Concrete (RCC)**. The first version includes English learning content, multiple-choice practice with explanations, and worked numerical examples.

## Run the Android app

1. Open this repository in Android Studio (a current stable release with Android SDK 35 support is recommended).
2. Allow Gradle to sync and install the required Android SDK components.
3. Run the `app` configuration on an Android phone or emulator (Android 6.0 / API 23 or newer).

Or build from the repository root with an installed JDK 17 and Android SDK:

```bash
gradle assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Included in this starter

- Surveying and RCC subject selection.
- English-language lesson introductions.
- MCQs with selectable answers and explanations.
- Worked examples with visible calculation steps.
- Guest-first experience and an optional sign-in entry point.

**Login note:** sign-in is currently a UI placeholder. No account data is collected or authentication service is connected. Add a secure authentication provider before enabling real accounts.

## Project structure

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/com/goodjg/civilengineering/MainActivity.kt
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```
