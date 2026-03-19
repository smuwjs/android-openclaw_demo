## Context

This Android news list application uses Jetpack Compose with Material Design 3. The app fetches news from a public API and displays articles in a scrollable list. Users can tap to view article details and pull-to-refresh to update the feed.

**Tech Stack:**
- Kotlin 1.9+
- Jetpack Compose with Material3
- Retrofit + OkHttp for networking
- Hilt for dependency injection
- Kotlin Coroutines + Flow for async operations
- AndroidX ViewModel for state management

## Goals / Non-Goals

**Goals:**
- Clean, fast news browsing experience
- Pull-to-refresh functionality
- Error handling with retry options
- Material Design 3 aesthetic

**Non-Goals:**
- Offline caching (future enhancement)
- User authentication
- Push notifications
- Article search/filtering

## Decisions

1. **MVVM Architecture**
   - ViewModel manages UI state and survives configuration changes
   - Repository pattern abstracts data source from ViewModel
   - Clear separation between UI, business logic, and data layers

2. **Jetpack Compose over XML**
   - Declarative UI simplifies complex list rendering
   - Better integration with Kotlin coroutines
   - Reduced boilerplate compared to View-based UI

3. **Retrofit + OkHttp for Networking**
   - Battle-tested Android HTTP client
   - Built-in coroutine support with suspend functions
   - Easy JSON parsing with Moshi/Kotlinx Serialization

4. **Hilt for Dependency Injection**
   - Standard DI solution for Android
   - Reduces manual dependency wiring
   - Supports ViewModel injection

## Risks / Trade-offs

[Risk] API rate limiting → Mitigation: Add exponential backoff and cache responses
[Risk] Large image loading → Mitigation: Use Coil for efficient image loading with memory/disk cache
[Risk] Network failures → Mitigation: Show error state with retry button, use sealed classes for UI state
