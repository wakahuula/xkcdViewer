# xkcdViewer

[![Android CI](https://github.com/wakahuula/xkcdViewer/actions/workflows/android.yml/badge.svg?branch=compose-migration)](https://github.com/wakahuula/xkcdViewer/actions/workflows/android.yml)
[![Stargazers](https://img.shields.io/github/stars/wakahuula/xkcdViewer.svg?branch=master)](https://github.com/wakahuula/xkcdViewer/stargazers)
[![Forks](https://img.shields.io/github/forks/wakahuula/xkcdViewer.svg?branch=master)](https://github.com/wakahuula/xkcdViewer/network)
[![Issues](https://img.shields.io/github/issues/wakahuula/xkcdViewer.svg?branch=master)](https://github.com/wakahuula/xkcdViewer/issues)
[![License](https://img.shields.io/github/license/wakahuula/xkcdViewer.svg?branch=master)](https://github.com/wakahuula/xkcdViewer/blob/master/LICENSE)

xkcdViewer is an Android app for reading [xkcd](https://xkcd.com) comics. It is written in Kotlin Multiplatform with a Material 3 UI in Compose Multiplatform, and it runs on Android 6.0 (API 23) or later.

<img width="180" src="screen1.png" alt="Comic 614, Woodpecker"> <img width="180" src="screen2.png" alt="Alt text of the comic"> <img width="180" src="screen3.png" alt="List of favorites"> <img width="180" src="screen4.png" alt="Settings in the dark theme">

## Features

- Read the latest comic, step back and forth, or jump to a random one
- Open any comic by its number
- Zoom and pan, and press and hold a comic to read its alt text
- Save favorites
- Share a comic, download its image, or read the explanation on explainxkcd
- Light and dark theme with a choice of accent colors
- Data saver for lower-resolution images
- Nine languages

Favorites and the data saver setting from version 1.x are imported on update.

## Build and test Android

Open the repository root in Android Studio, not the `android/` subdirectory. Use JDK 21 for both `JAVA_HOME` and Android Studio's Gradle JDK. Install Android SDK Platform 37.0 and Build Tools 36.0.0. Point `ANDROID_HOME` to your SDK, or set `sdk.dir` in an untracked root `local.properties` file.

From PowerShell in the repository root:

```powershell
.\gradlew.bat -p build-logic test
.\gradlew.bat :shared:verifyLegacyResources :shared:jvmTest :app:assembleDebug :app:lintDebug
```

On macOS or Linux, use `./gradlew`. Run the build-logic and root builds sequentially; both compile the same included build. The debug APK is written to `android/app/build/outputs/apk/debug/app-debug.apk`.

Device tests run separately on a dedicated emulator or test device:

```powershell
$env:ANDROID_SERIAL = '<test-device-serial>'
.\gradlew.bat :app:connectedDebugAndroidTest
```

The GitHub Actions workflow runs build-logic tests, shared JVM tests, resource checks, debug/test APK compilation and lint. It does not run device tests or verify a release update. It requires no signing secrets.

Release builds require the original local `android/key.properties`, a compatible signing key, and confirmed published/new version numbers. Missing configuration deliberately blocks release builds; it never falls back to debug signing. See [release and update verification](docs/migration/android-update-verification.md) and the [current acceptance report](docs/migration/android-acceptance-2026-10-09.md).

## Translations

The app speaks German, English, Spanish, French, Hungarian, Japanese, Portuguese, Russian and Ukrainian. Send translation changes to the JSON files in `assets/locale/`. Gradle generates Compose resources from these files; do not edit generated files under `build/`.

Messages added after version 1.x are in `shared/src/commonMain/composeResources/values*/migration.xml`, one file per language.

<!--
[<img src="https://play.google.com/intl/en_us/badges/images/generic/en-play-badge.png"
     alt="Get it on Google Play"
     height="80">](https://play.google.com/store/apps/details?id=de.stoupas.xkcd)

Google Play and the Google Play logo are trademarks of Google LLC.
-->

The comics displayed in this app are licensed under a Creative Commons Attribution-NonCommercial 2.5 License. Visit [xkcd](https://xkcd.com) for additional information.

## Contributors

Contributions are welcome. Thanks to everyone who has helped so far:

[ahmdaeyz](https://github.com/ahmdaeyz), [deatheguard](https://github.com/deatheguard), [guastallaigor](https://github.com/guastallaigor), [HD97300](https://github.com/HD97300), [Himanshuranjan30](https://github.com/Himanshuranjan30), [JafetBenitez](https://github.com/JafetBenitez), [jerold](https://github.com/jerold), [rakvium](https://github.com/rakvium), [ruudhaya](https://github.com/ruudhaya) and [wakahuula](https://github.com/wakahuula).
