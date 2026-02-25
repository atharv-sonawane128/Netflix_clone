# Architecture & Data Flow

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      UI LAYER (Fragments)                   │
│  ┌──────────────────┐  ┌──────────────────┐                │
│  │ MovieDetailFrag  │  │ MySpaceFragment  │                │
│  │  + Heart Button  │  │  + Favorites     │                │
│  │  + Favorites Mgmt│  │  + Grid Layout   │                │
│  └────────┬─────────┘  └────────┬─────────┘                │
│           │                     │                           │
│  ┌────────┴─────────────────────┴────────┐                 │
│  │     SearchFragment                    │                 │
│  │  + Search EditText                    │                 │
│  │  + Results Grid                       │                 │
│  └────────┬────────────────────────────┬─┘                 │
└───────────┼────────────────────────────┼─────────────────────┘
            │                            │
            ↓                            ↓
┌─────────────────────────────────────────────────────────────┐
│                  VIEWMODEL LAYER                            │
│  ┌──────────────────┐  ┌──────────────────┐                │
│  │MovieDetailVM     │  │SearchViewModel   │                │
│  │  - movieDetail   │  │  - searchResults │                │
│  │  - movieVideos   │  │  - searchMovies()│                │
│  └────────┬─────────┘  └────────┬─────────┘                │
│           │                     │                           │
└───────────┼─────────────────────┼──────────────────────────┘
            │                     │
            ↓                     ↓
┌─────────────────────────────────────────────────────────────┐
│               REPOSITORY LAYER                              │
│  ┌──────────────────────────────────────┐                  │
│  │  MovieRepository                     │                  │
│  │  ├─ getTrendingMovies()             │                  │
│  │  ├─ getPopularMovies()              │                  │
│  │  ├─ getTopRatedMovies()             │                  │
│  │  ├─ getNowPlayingMovies()           │                  │
│  │  ├─ getUpcomingMovies()             │                  │
│  │  ├─ searchMovies()                  │                  │
│  │  ├─ getMovieDetails()               │                  │
│  │  └─ getMovieVideos()                │                  │
│  └──────────┬───────────────────────────┘                  │
│             │                                               │
│  ┌──────────┴──────────────────────┐                       │
│  │  FavoritesRepository (NEW)      │                       │
│  │  ├─ addFavorite()               │                       │
│  │  ├─ removeFavorite()            │                       │
│  │  ├─ getAllFavorites()           │                       │
│  │  ├─ isFavorite()                │                       │
│  │  └─ getFavoritesCount()         │                       │
│  └──────────┬──────────────────────┘                       │
└─────────────┼────────────────────────────────────────────────┘
              │
    ┌─────────┴──────────┐
    ↓                    ↓
┌───────────────┐  ┌──────────────────────┐
│ TMDB API      │  │ Room Database (NEW)  │
│ (Network)     │  │                      │
│ ├─ GET /...   │  │ ┌──────────────────┐ │
│ └─ Search/    │  │ │ Favorites Table  │ │
│   Details     │  │ ├─ movieId (PK)    │ │
│               │  │ ├─ title           │ │
│               │  │ ├─ posterPath      │ │
│               │  │ ├─ rating          │ │
│               │  │ └─ addedAt         │ │
│               │  │                    │ │
│               │  │ FavoriteDao        │ │
│               │  │ ├─ insert()        │ │
│               │  │ ├─ delete()        │ │
│               │  │ ├─ getAll()        │ │
│               │  │ └─ isFavorite()    │ │
│               │  └──────────────────────┘ │
└───────────────┘  └──────────────────────────┘
```

## Data Flow - Adding to Favorites

```
User taps Heart Button
         ↓
MovieDetailFragment.toggleFavorite()
         ↓
FavoritesRepository.addFavorite(favorite)
         ↓
Background Thread (async)
         ↓
FavoriteDao.insertFavorite(favorite)
         ↓
Room Database (SQLite)
         ↓
Favorite saved ✅
         ↓
LiveData emits update
         ↓
MySpaceFragment observes change
         ↓
RecyclerView updates UI
         ↓
Toast: "Added to favorites"
```

## Data Flow - Searching Movies

```
User types 3+ characters
         ↓
SearchFragment.onTextChanged()
         ↓
SearchViewModel.searchMovies(query)
         ↓
MovieRepository.searchMovies()
         ↓
TMDB API (/search/movie)
         ↓
API Response: MovieResponse
         ↓
MutableLiveData.setValue(response)
         ↓
SearchFragment observes change
         ↓
SearchAdapter.setMovies(results)
         ↓
RecyclerView displays results
         ↓
User taps movie
         ↓
Navigate to MovieDetailFragment
```

## Data Flow - Displaying Favorites

```
User opens My Space
         ↓
MySpaceFragment.observeFavorites()
         ↓
FavoritesRepository.getAllFavorites()
         ↓
FavoriteDao.getAllFavorites()
         ↓
Room Database (query)
         ↓
LiveData<List<Favorite>>
         ↓
Observer receives update
         ↓
FavoriteAdapter.setFavorites(list)
         ↓
RecyclerView.notifyDataSetChanged()
         ↓
Favorites display in Grid (3 columns)
         ↓
User taps favorite
         ↓
Navigate to MovieDetailFragment
```

## Component Interactions

### Heart Button Click
```
MovieDetailFragment
    ↓
toggleFavorite()
    ├─ Check isFavorite status
    ├─ If yes: removeFavorite()
    └─ If no: addFavorite()
        ↓
    FavoritesRepository
        ↓
    Background Thread
        ↓
    FavoriteDao
        ↓
    Room Database
        ↓
    UpdateFavoriteButton()
        ↓
    Toast Notification
```

### Search Implementation
```
SearchFragment
    ↓
setupSearchView()
    ├─ TextWatcher
    ├─ onTextChanged()
    │   ├─ Check length >= 3
    │   └─ searchMovies(query)
    │       ↓
    │   SearchViewModel
    │       ↓
    │   MovieRepository
    │       ↓
    │   TMDBApiService
    │       ↓
    │   TMDB API
    │
    └─ observeSearchResults()
        ├─ Receive MovieResponse
        ├─ Check results != null
        ├─ SearchAdapter.setMovies()
        └─ Update RecyclerView
```

## State Management

### Favorite Status
```
Database (Source of Truth)
        ↓
LiveData<Boolean> isFavorite
        ↓
MovieDetailFragment observer
        ↓
updateFavoriteButton()
        ├─ isFavorite = true
        │   └─ heart_filled.xml
        └─ isFavorite = false
            └─ heart_outlined.xml
```

### Search Results
```
ViewModel
    ↓
MutableLiveData<MovieResponse>
    ↓
SearchFragment observer
    ├─ if isEmpty: show "No results"
    ├─ if hasResults: show grid
    └─ if null: show empty
```

### Favorites List
```
Room Database (Source of Truth)
    ↓
LiveData<List<Favorite>>
    ↓
MySpaceFragment observer
    ├─ if empty: show empty state
    └─ if has items: show grid
```

## Key Patterns Used

### 1. Repository Pattern
```
Fragment → ViewModel → Repository → DataSource
                              ↓
                         Network API
                         Local Database
```

### 2. MVVM Architecture
```
View (Fragment)
    ↓
ViewModel
    ↓
LiveData
    ↓
Repository
    ↓
Data Source
```

### 3. Observer Pattern
```
Fragment observes LiveData
    ↓
LiveData emits changes
    ↓
Fragment updates UI
```

### 4. Singleton Pattern
```
MovieRepository.getInstance()
FavoritesRepository.getInstance()
MoviesDatabase.getInstance()
```

## Threading Model

```
Main Thread (UI Updates)
    ↓
observeSearchResults()
observeFavorites()
isFavorite()
    ↓
background thread (DB Operations)
    ├─ addFavorite()
    ├─ removeFavorite()
    ├─ getAllFavorites()
    └─ API calls
```

## Error Handling Flow

```
Network/Database Error
    ↓
onFailure() callback
    ↓
setValue(null) or error state
    ↓
Observer notified
    ↓
Show error UI
    ├─ Empty state message
    ├─ Toast notification
    └─ Retry option
```

## Performance Optimization

### Image Loading
```
Glide
    ├─ In-memory cache
    ├─ Disk cache
    └─ Progressive loading
```

### Database Queries
```
LiveData
    ├─ Room queries on background
    ├─ Automatic UI thread switch
    └─ Only updates on data change
```

### RecyclerView
```
ViewBinding
    ├─ Efficient view access
    ├─ No findViewById() calls
    └─ Type-safe references
```

## Security Features

1. **Database Encryption** (Optional - can add)
2. **API Key Management** (Constants.java)
3. **SSL/TLS** (HTTPS for API calls)
4. **Network Security Config** (Cleartext traffic blocked)

## Scalability Considerations

1. **Add more movie categories** - Easy (new endpoints)
2. **Add user authentication** - Moderate (login system)
3. **Add cloud sync** - Moderate (backend server)
4. **Add recommendations** - Moderate (ML models)
5. **Add offline support** - Complex (full sync)

