# Movie App (Android)

A modern, scalable Android application to browse movie details using The Movie Database (TMDB) API. This project is built with **Jetpack Compose** and follows **Clean Architecture** principles with a robust MVVM pattern and Dependency Injection.

---

## Features

- **Fetch & Display Movies**: Browse a list of trending movies from TMDB.
- **Detailed View**: View comprehensive movie information including overview, ratings, genres, and production companies.
- **Clean Architecture**: Modularized into Data, Domain, and Presentation layers for maximum scalability and testability.
- **Modern UI/UX**: Built entirely with Jetpack Compose, featuring:
  - **Dark Mode Support**: Automatic switching based on system theme.
  - **Edge-to-Edge**: Seamless full-screen experience.
  - **Dynamic State Management**: Real-time loading, error, and data states using Flow.
- **Resilient Networking**:
  - Handles "No Internet" scenarios with a dedicated UI and **Retry logic**.
  - Optimized image loading with Coil.
- **Dependency Injection**: Powered by Dagger Hilt for clean and decoupled components.

---

## Getting Started

### 1. Clone the repository
```bash
git clone <your-repo-url>
```

### 2. API Key Setup (IMPORTANT)
This project uses the TMDB API. You must add your own API key before running the project.

1. Create an account on [TMDB](https://www.themoviedb.org/).
2. Generate your API key in the settings.
3. Open the file:
   `app/src/main/java/com/composeapiintegration/app/core/constants/AppConstants.kt`
4. Add your API key:
   ```kotlin
   object AppConstants {
       const val API_KEY = "YOUR_API_KEY_HERE"
       // ... other constants
   }
   ```

### 3. Build and Run
Open the project in **Android Studio** (Koala or later) and run the `app` module on an emulator or physical device.

---

## Tech Stack

- **UI**: Jetpack Compose
- **Language**: Kotlin
- **Networking**: Retrofit & OkHttp
- **Dependency Injection**: Dagger Hilt
- **Asynchronous Logic**: Coroutines & Flow
- **Image Loading**: Coil
- **Architecture**: Clean Architecture (MVVM)

---

## Project Structure

- **`core/`**: Shared network configuration, constants, and utilities.
- **`domain/`**: Pure business logic (Entities, UseCases, Repository Interfaces).
- **`data/`**: Data source implementation (DTOs, Mappers, Repository Implementations).
- **`presentation/`**: UI layer (Screens, ViewModels, Components, Navigation).

---

## Best Practices Used

- **Separation of Concerns**: UI, Business Logic, and Data sources are strictly decoupled.
- **Reactive Programming**: State is managed via `StateFlow` and collected as state in Compose.
- **Resiliency**: Built-in handling for network failures and edge cases.
- **Modern Styling**: Uses Material 2/3 design guidelines with premium aesthetics.

---

## Future Improvements

- [ ] **Local Database (Room)**: Implement offline-first caching.
- [ ] **Pagination**: Add support for infinite scrolling in the movie list.
- [ ] **Search**: Add a search bar to filter movies by title.
- [ ] **Trailers**: Integrate YouTube player for movie trailers.

---

## Contribution

Feel free to fork and improve this project! Pull requests are welcome.

---

## License

This project is licensed under the Apache-2.0 License.

---
*Note: Do not commit your real API key to public repositories.*
