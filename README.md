# Movies - Netflix-Style Streaming App

A modern Android movie streaming application with a clean, dark Netflix-inspired UI.

## Features

### ✨ What's Implemented

#### 1. **Dark Theme UI**
- Netflix-inspired dark color scheme (#141414 background)
- Netflix red accent color (#E50914)
- Consistent dark theme across all screens
- Material Design 3 components

#### 2. **Bottom Navigation**
- Floating bottom navigation bar with 4 tabs:
  - **Home** - Main content feed
  - **Search** - Search functionality
  - **My Space** - Personal content library
  - **Settings** - App settings and preferences
- Icons with color state animations
- Smooth navigation between fragments

#### 3. **Home Screen**
- "Movies" header
- "Trending Now" section with featured content card
- "Popular on Movies" section with movie cards
- Scrollable content layout
- Card-based UI with elevation and rounded corners

#### 4. **Search Screen**
- Search bar with Material Design text input
- Search icon and clear text functionality
- Placeholder for search results
- Ready for search implementation

#### 5. **My Space Screen**
- "My List" section for saved content
- "Continue Watching" section for in-progress content
- Placeholder cards ready for content
- Organized layout for personal library

#### 6. **Settings Screen**
- Account section with Profile Settings
- Preferences section with:
  - Video Quality settings
  - Notification preferences
- About section with app version info
- Card-based settings layout

## Technical Stack

### Dependencies
- **AndroidX AppCompat** - Backwards compatibility
- **Material Design 3** - Modern UI components
- **Navigation Component** - Fragment navigation
- **ViewBinding** - Type-safe view access
- **ConstraintLayout** - Flexible layouts
- **CardView** - Material card components

### Architecture
- Single Activity architecture
- Navigation Component for fragment management
- ViewBinding for view access
- Fragment-based screen implementation

## Project Structure

```
app/
├── src/main/
│   ├── java/com/studentanger/movies/
│   │   ├── MainActivity.java
│   │   └── fragments/
│   │       ├── HomeFragment.java
│   │       ├── SearchFragment.java
│   │       ├── MySpaceFragment.java
│   │       └── SettingsFragment.java
│   └── res/
│       ├── drawable/
│       │   ├── ic_home.xml
│       │   ├── ic_search.xml
│       │   ├── ic_my_space.xml
│       │   └── ic_settings.xml
│       ├── layout/
│       │   ├── activity_main.xml
│       │   ├── fragment_home.xml
│       │   ├── fragment_search.xml
│       │   ├── fragment_my_space.xml
│       │   └── fragment_settings.xml
│       ├── menu/
│       │   └── bottom_nav_menu.xml
│       ├── navigation/
│       │   └── nav_graph.xml
│       ├── values/
│       │   ├── colors.xml
│       │   ├── strings.xml
│       │   └── themes.xml
│       └── color/
│           └── bottom_nav_color.xml
```

## Color Scheme

```xml
Netflix Black: #141414 (Background)
Netflix Dark Gray: #1F1F1F (Surface/Cards)
Netflix Red: #E50914 (Primary/Accent)
Netflix Light Gray: #808080 (Secondary Text)
Netflix Lighter Gray: #B3B3B3 (Text)
Card Background: #2F2F2F
```

## How to Use

### Navigation
- Tap any icon in the bottom navigation to switch between screens
- The active tab is highlighted in Netflix red
- Inactive tabs are gray

### Ready for Enhancement
Each screen is set up with ViewBinding and ready for:
- API integration for movie data
- RecyclerViews for dynamic content
- Image loading with Glide/Coil
- Click handlers for user interactions
- Data persistence with Room/SharedPreferences

## Building the Project

1. Open the project in Android Studio
2. Sync Gradle dependencies
3. Run on an emulator or device (minSdk: 34)

```bash
./gradlew build
```

## Next Steps

To complete the streaming app, consider adding:

1. **API Integration**
   - TMDB API for movie data
   - Retrofit for network calls
   - Movie models and repositories

2. **Content Display**
   - RecyclerView with movie lists
   - Image loading (Glide/Coil)
   - Horizontal scrolling carousels

3. **Search Functionality**
   - Real-time search with debounce
   - Search history
   - Filters and categories

4. **Video Player**
   - ExoPlayer integration
   - Playback controls
   - Full-screen mode

5. **Persistence**
   - Room database for favorites
   - SharedPreferences for settings
   - Watch history tracking

6. **Authentication**
   - User login/registration
   - Profile management
   - Multi-profile support

## License

This project is created for educational purposes.

---

**Status:** ✅ Base UI Complete - Ready for feature implementation

