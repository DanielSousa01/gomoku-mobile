# Gomoku Mobile

Android client for a multiplayer Gomoku game, built with Kotlin and Jetpack Compose.

<p>
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-1.9.x-7F52FF?logo=kotlin&logoColor=white" />
  <img alt="Android" src="https://img.shields.io/badge/Android-SDK%2034-3DDC84?logo=android&logoColor=white" />
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-UI-4285F4?logo=jetpackcompose&logoColor=white" />
  <img alt="Gradle" src="https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A?logo=gradle&logoColor=white" />
  <img alt="License" src="https://img.shields.io/badge/License-Not%20specified-lightgrey" />
</p>

## About

This project was developed for the ISEL course **Programação em Dispositivos Moveis** (Winter Semester 2023/24), practical assignment Option C.

Team (Group 35 LEIC51D):
- Daniel Sousa (48642)
- Pedro Macedo (49471)
- Guilherme Ferreira (49472)

Demo video:
- https://github.com/isel-leic-pdm/gomoku-2023-g35/assets/94607405/d9384d78-22f7-45f0-a544-69880859c7c1

## Features

- User authentication (sign up, login, logout, token validation)
- Game setup and lobby flow
- Real-time game board interaction and move submission
- Leaderboard and about screens
- Persistent session storage with DataStore
- Compose-based UI across the app

## Tech Stack

- Kotlin
- Android SDK (compile/target SDK 34, min SDK 24)
- Jetpack Compose
- AndroidX Navigation
- OkHttp + Gson
- Gradle (Kotlin DSL)
- ktlint

## Project Structure

- `app/src/main/java/isel/leic/pdm/gomoku/core`:
  app configuration, dependency container, base activity/view model.
- `app/src/main/java/isel/leic/pdm/gomoku/service`:
  HTTP service layer and request utilities.
- `app/src/main/java/isel/leic/pdm/gomoku/domain`:
  domain models and error/result types.
- `app/src/main/java/isel/leic/pdm/gomoku/ui`:
  Compose screens, components, and feature view models.
- `app/src/main/java/isel/leic/pdm/gomoku/infrastructure`:
  session persistence implementation.

## Requirements

- Android Studio Hedgehog (or newer)
- JDK 11
- Android SDK 34
- Internet connection to reach the backend API

## Getting Started

1. Clone the repository:

```bash
git clone <your-fork-or-repo-url>
cd gomoku-mobile
```

2. Open the project in Android Studio.
3. Let Gradle sync finish.
4. Run the app on an emulator or physical Android device.

## Backend Configuration

The backend base URL is currently hardcoded in:

- `app/src/main/java/isel/leic/pdm/gomoku/core/AppConfig.kt`

If the API endpoint changes, update `BASE_URI` in that file.

## Build and Test

From the project root:

```bash
./gradlew assembleDebug
```

```bash
./gradlew test
```

```bash
./gradlew connectedAndroidTest
```

Linting:

```bash
./gradlew ktlintCheck
```

## Notes

- The app starts at `HomeActivity` (launcher activity).
- Network permissions are declared in `AndroidManifest.xml`.

## License

This repository does not currently define a license file.
