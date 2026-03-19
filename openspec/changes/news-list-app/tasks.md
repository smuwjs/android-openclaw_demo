## 1. Project Setup

- [ ] 1.1 Verify existing Android project structure and build configuration
- [ ] 1.2 Add Jetpack Compose dependencies to build.gradle
- [ ] 1.3 Add Retrofit, OkHttp, and JSON parsing dependencies
- [ ] 1.4 Add Hilt dependency injection dependencies
- [ ] 1.5 Add Coil for image loading
- [ ] 1.6 Sync Gradle and verify build

## 2. Data Layer

- [ ] 2.1 Create data model classes (Article, NewsResponse)
- [ ] 2.2 Create Retrofit API service interface for news API
- [ ] 2.3 Create Repository implementation
- [ ] 2.4 Create NetworkModule for Hilt dependency injection

## 3. UI Layer - News List Screen

- [ ] 3.1 Create NewsListUiState sealed class for UI states
- [ ] 3.2 Create NewsListViewModel with load and refresh logic
- [ ] 3.3 Create NewsListScreen composable with LazyColumn
- [ ] 3.4 Create NewsItem composable for list item display
- [ ] 3.5 Implement pull-to-refresh with pullRefresh modifier
- [ ] 3.6 Add error state display with retry button
- [ ] 3.7 Add navigation to detail screen on item click

## 4. UI Layer - News Detail Screen

- [ ] 4.1 Create NewsDetailScreen composable
- [ ] 4.2 Display full article content (title, description, image, source)
- [ ] 4.3 Add back navigation

## 5. Navigation & Integration

- [ ] 5.1 Setup Navigation Compose with NavHost
- [ ] 5.2 Connect news list and detail screens
- [ ] 5.3 Update MainActivity to use Compose content

## 6. Build and Verify

- [ ] 6.1 Build debug APK with ./gradlew assembleDebug
- [ ] 6.2 Verify APK is generated at app/build/outputs/apk/debug/
