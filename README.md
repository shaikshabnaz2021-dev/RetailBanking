# TEST Retail Banking — Android Practice Project

## Features

- Splash screen and mock login
- Home dashboard with JSONPlaceholder customer details
- Three locally mocked banking accounts
- Bottom navigation: Home, Payments, Cards, Profile
- Loading, error and retry states
- Logout
- Unit tests for login and customer use-case behaviour

## Demo credentials

- Username: `testuser`
- Password: `Password123`

These credentials are hard-coded demonstration values. Do not use real credentials.

## Architecture

Single Gradle module, with package-level Clean Architecture separation:

- `domain`: business models, repository contracts and use cases
- `data`: Retrofit API, DTOs and repository implementation
- `presentation`: Compose screens, ViewModels, UI state and theme
- `di`: Hilt network and repository bindings
- `core`: can be introduced for shared utilities as the app grows

Dependency direction: Presentation -> Domain; Data -> Domain. Domain does not depend on Android or Retrofit.

## Technology

- Kotlin, Jetpack Compose, Material 3
- MVVM, Clean Architecture
- Coroutines and StateFlow
- Hilt dependency injection
- Retrofit, OkHttp and Kotlin Serialization
- Navigation Compose
- JUnit, MockK and kotlinx-coroutines-test

Versions are pinned in `gradle/libs.versions.toml` and the Gradle plugin files. The Android Gradle Plugin is pinned to 8.13.2 as a conservative stable build baseline; update the toolchain as a coordinated set when upgrading Android Studio, AGP, Gradle and Kotlin.

## API

`GET https://jsonplaceholder.typicode.com/users`

The first returned user is used as the demo customer. Account information is local mock data and is not returned by the API.

## Build and run

1. Install a compatible Android Studio version and JDK 21.
2. Open the project root in Android Studio.
3. Allow Gradle sync to finish.
4. Run the `app` configuration on an emulator or device with internet access.
5. Run unit tests using `./gradlew test`.

If your installed Android Studio requires a newer Android Gradle Plugin, upgrade AGP, Gradle wrapper and Kotlin plugin together following the official compatibility table.

## Tests

- `LoginUseCaseTest`: valid, invalid and blank credentials
- `GetCustomerUseCaseTest`: successful customer retrieval and repository failure propagation

## Known limitations / learning opportunities

- Mock login is not authentication and is not secure.
- No passwords or real banking credentials are persisted.
- Account balances and masked account numbers are sample data.
- Session state is in-memory and is cleared when the process is recreated.
- Add UI tests, offline caching, token-based authentication, secure storage and production observability only in a separate, properly designed exercise.
- The repository catches API exceptions as `Result`; production code should map HTTP, connectivity and parsing failures to explicit domain error types.
