# TMDB

An Android movie and TV series discovery client built with **Kotlin**, **Jetpack Compose**, and **Material 3**, powered by [The Movie Database (TMDB)](https://www.themoviedb.org/) API.

[![Download APK](https://img.shields.io/badge/Download-TMDB.apk%20(v1.2.0)-C90000?style=for-the-badge&logo=android)](https://github.com/mmelihm/TMDB/releases/latest/download/TMDB.apk)

> To try the application immediately, download the latest debug-signed APK:
> **[Download APP (v1.2.0)](https://github.com/mmelihm/TMDB/releases/latest/download/TMDB.apk)** · [All Releases](https://github.com/mmelihm/TMDB/releases)
>
> *Note: The release APK is debug-signed for testing and sideloading. Android may require uninstalling an older build signed with a different key; uninstalling clears its local accounts and watchlist.*

---

## Features

- **Home Feed**: Browse horizontally scrollable lists of **Popular Movies** and **Popular TV Series** with infinite-scroll pagination.
- **Movies & Series Catalogs**: Explore **Popular** and **Top Rated** movies and TV shows, or filter them by genre (19 movie genres and 16 TV genres) in a 2-column grid.
- **Daily Trending & Multi-Search**: Discover daily trending movies and series or search across both in real time with paginated results (double-tap the Search tab to focus the search bar).
- **Rich Title Details**:
  - Embedded **YouTube trailer player** with automatic fallback to poster artwork if a playable trailer is unavailable.
  - Dedicated detail pages with title overview, movie/series genres, and premiere/release date.
  - **Streaming Watch Providers** showing available flatrate platforms (`TR` region).
  - **Similar Recommendations** carousel opening each recommendation in its own detail page.
- **Navigation State**: Returning from a title keeps the previous catalog/search scroll position.
- **Personal Watchlist ("My List")**: Bookmark favorite movies and TV shows per account, stored locally in Room.
- **Local Account Management**: Register, sign in, log out, and delete accounts stored locally on-device with cascading cleanup of saved lists.
- **Material 3 Light & Dark Theme**: Custom red-accented theme adapting to system dark/light mode with edge-to-edge layout support.

---

## Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) & Material 3 (Edge-to-Edge)
- **Architecture**: MVVM (`ViewModel`, `StateFlow`, Compose State)
- **Dependency Injection**: [Dagger Hilt](https://dagger.dev/hilt/) (`@HiltAndroidApp`, `@HiltViewModel`, `@AndroidEntryPoint`)
- **Navigation**: [Navigation Compose](https://developer.android.com/guide/navigation/use-compose)
- **Networking**: [Retrofit](https://square.github.io/retrofit/), OkHttp Interceptor, and Gson Converter (TMDB API v3)
- **Pagination**: [Paging 3](https://developer.android.com/topic/libraries/architecture/paging/v3-overview) (`BasePagingSource` + `paging-compose`)
- **Local Storage**: [Room](https://developer.android.com/training/data-storage/room) (KSP)
- **Image Loading**: [Coil Compose](https://coil-kt.github.io/coil/compose/)
- **Trailer Playback**: [Android YouTube Player](https://github.com/PierfrancescoSoffritti/android-youtube-player)

---

## Project Structure

```text
app/src/main/java/com/example/tmdb/
├── data/            # Room entities (User, MyList), DAOs, AppDatabase, and TMDB DTOs
├── di/              # Hilt DatabaseModule
├── service/         # Retrofit API interfaces and Paging 3 BasePagingSource
├── ui/
│   ├── components/  # Reusable buttons, dialogs, bottom navigation bar, paging helpers
│   ├── screen/      # Splash, Auth, Home, Movies, Series, Search, My List, Details, Trailer, Retrofit DI
│   └── theme/       # Material 3 colors, typography, and TMDBTheme
├── TMDBActivity.kt  # Single-activity Compose NavHost entry point
└── TMDBApp.kt       # Hilt Application class
```

---

## Requirements

- **Android 7.0 (API 24)** or higher to run the app (`targetSdk 36`).
- **Android Studio** (or JDK 17 + Android SDK 36) to build from source.
- A free **TMDB v3 API Key** from [TMDB API Settings](https://www.themoviedb.org/settings/api) when building from source.

---

## Installation (APK)

1. Download **`TMDB.apk` (v1.2.0)** from the [latest release](https://github.com/mmelihm/TMDB/releases/latest/download/TMDB.apk).
2. Open the downloaded file on your Android device and allow installation from unknown sources if prompted.
3. Launch **TMDB**, create a local account via **Sign In**, and start browsing movies and TV series.

---

## Build from Source

1. Clone the repository:
   ```bash
   git clone https://github.com/mmelihm/TMDB.git
   cd TMDB
   ```
2. Add your TMDB API key to `local.properties` in the project root (or set the `TMDB_API_KEY` environment variable):
   ```properties
   TMDB_API_KEY=your_tmdb_api_key_here
   ```
3. Open the project in **Android Studio** and run the `app` configuration, or build a debug APK from the terminal:
   ```bash
   ./gradlew :app:assembleDebug
   ```
   The APK will be generated at `app/build/outputs/apk/debug/app-debug.apk` (application ID: `com.example.tmdb`).

---

## Acknowledgements

This product uses the [TMDB API](https://developer.themoviedb.org/docs) but is not endorsed or certified by TMDB.
