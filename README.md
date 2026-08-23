# MovieApp

This is an Android application demonstrating efficient data loading, offline caching, and clean architecture using the Paging 3 library.

## Architecture
The application follows the **MVVM (Model-View-ViewModel) pattern** combined with **Clean Architecture** principles to separate concerns into three distinct layers:

1.  **Presentation Layer**: Composable UI components that observe `ViewModel` states.
2.  **Domain Layer**: Contains business logic and repository interfaces.
3.  **Data Layer**: Handles data fetching from local (Room database) and remote (Retrofit API) sources.

## Key Libraries
- **Paging 3**: For efficient, incremental data loading.
- **Room**: For local database caching and offline support.
- **Retrofit**: For API networking.
- **Hilt (Dagger)**: For dependency injection.
- **Jetpack Compose**: For modern, declarative UI development.
- **Kotlin Coroutines & Flow**: For asynchronous operations.
- **Coil**: For image loading.

## Setup Instructions

To initialize this project as a git repository and push it to a remote:

1. **Initialize Git (already done if you are reading this from a local repository):**
   ```bash
   git init
   ```
2. **Add all files and commit:**
   ```bash
   git add .
   git commit -m "Initial commit"
   ```
3. **Connect to your remote repository:**
   ```bash
   git remote add origin <YOUR_REMOTE_REPOSITORY_URL>
   ```
4. **Push your code:**
   ```bash
   git branch -M main
   git push -u origin main
   ```
