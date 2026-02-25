# Movies - Netflix-Style Streaming App 🎬

A beautiful, modern Android movie streaming application with a dark theme, powered by TMDB (The Movie Database) API.

## Features ✨

- **Home Screen**: Browse trending, popular, top-rated, now playing, and upcoming movies
- **Search**: Search for any movie with real-time results
- **Movie Details**: View detailed information about movies including:
  - High-quality backdrop and poster images
  - Movie title, rating, release date, and runtime
  - Genres and overview
  - Play button (ready for video player integration)
- **Clean UI**: Netflix-inspired dark theme
- **Bottom Navigation**: Easy navigation between Home, Search, My Space, and Settings

## TMDB API Integration 🔌

The app is fully integrated with TMDB API v3 using:
- **API Key**: `8867ce15030b42b791683835d14713f0`
- **Read Access Token**: Already configured in the app

## Tech Stack 💻

- **Language**: Java
- **Architecture**: MVVM (Model-View-ViewModel)
- **Networking**: Retrofit 2 + OkHttp
- **Image Loading**: Glide
- **UI Components**: Material Design 3
- **Navigation**: Navigation Component
- **Data Binding**: View Binding

## Project Structure 📁

```
app/
├── src/main/java/com/studentanger/movies/
│   ├── adapters/
│   │   └── MovieAdapter.java
│   ├── fragments/
│   │   ├── HomeFragment.java
│   │   ├── SearchFragment.java
│   │   ├── MySpaceFragment.java
│   │   ├── SettingsFragment.java
│   │   └── MovieDetailFragment.java
│   ├── models/
│   │   ├── Movie.java
│   │   ├── MovieResponse.java
│   │   ├── MovieDetail.java
│   │   └── Genre.java
│   ├── network/
│   │   ├── TMDBApiService.java
│   │   └── RetrofitClient.java
│   ├── repository/
│   │   └── MovieRepository.java
│   ├── utils/
│   │   └── Constants.java
│   ├── viewmodel/
│   │   ├── HomeViewModel.java
│   │   ├── SearchViewModel.java
│   │   └── MovieDetailViewModel.java
│   └── MainActivity.java
```

## How to Use 🚀

### Running the App

1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Connect your Android device or start an emulator
4. Click Run (or press Shift + F10)

### Using the App

1. **Home Screen**: 
   - Scroll through different movie categories
   - Tap on any movie to view details

2. **Search Screen**:
   - Type in the search box to find movies
   - Results appear in real-time
   - Tap any result to view details

3. **Movie Details**:
   - View movie information
   - Tap the Play button (video player integration needed)
   - Use the back button to return

### Next Steps for Video Playback 🎥

To enable actual movie playback, you'll need to:

1. **Add ExoPlayer dependency** in `app/build.gradle`:
```gradle
implementation 'com.google.android.exoplayer:exoplayer:2.19.1'
```

2. **Integrate a video streaming source**:
   - YouTube API for trailers
   - Your own video streaming server
   - Third-party streaming services

3. **Update the Play button** in `MovieDetailFragment.java` to launch a video player

## API Endpoints Used 🌐

- `GET /movie/popular` - Popular movies
- `GET /movie/top_rated` - Top rated movies
- `GET /movie/now_playing` - Now playing in theaters
- `GET /movie/upcoming` - Upcoming releases
- `GET /trending/movie/day` - Trending today
- `GET /movie/{id}` - Movie details
- `GET /search/movie` - Search movies

## Customization 🎨

### Change Theme Colors

Edit `app/src/main/res/values/colors.xml`:
```xml
<color name="netflix_black">#141414</color>
<color name="netflix_red">#E50914</color>
```

### Modify Movie Categories

Edit `HomeFragment.java` and add/remove categories in the ViewModel.

## Dependencies 📦

All dependencies are automatically downloaded during Gradle sync:
- Retrofit 2.9.0
- OkHttp 4.12.0
- Gson 2.10.1
- Glide 4.16.0
- Material Design 1.13.0
- Navigation Component 2.8.5
- Lifecycle Components 2.8.7

## Screenshots 📱

The app features:
- Dark theme throughout
- Horizontal scrolling movie lists
- Grid view for search results
- Detailed movie information screen
- Smooth navigation transitions

## Known Limitations ⚠️

- No actual video playback (requires integration)
- My Space and Settings screens are placeholders
- No user authentication
- No favorites/watchlist functionality (can be added)

## Future Enhancements 🔮

- [ ] Add video player with ExoPlayer
- [ ] Implement favorites/watchlist
- [ ] Add TV shows support
- [ ] User authentication
- [ ] Offline caching
- [ ] Recommendations based on viewing history
- [ ] Cast support (Chromecast)

## License 📄

This is a demo project for educational purposes. Movie data and images are provided by TMDB.

---

**Enjoy watching movies!** 🍿

For any issues or questions, the TMDB API is properly configured and ready to use.

