# Quick Reference Card - Search & Favorites Implementation

## 🎯 Quick Start

### Add a Movie to Favorites
```
1. Open any movie
2. Tap ❤️ button (top-right)
3. Heart fills with red
4. Toast: "Added to favorites"
```

### View Your Favorites
```
1. Tap "My Space" (bottom nav)
2. See all favorite movies
3. Count: "❤️ X Favorites"
```

### Search for Movies
```
1. Tap "Search" (bottom nav)
2. Type 3+ characters
3. Results appear in grid
4. Tap movie to view details
```

---

## 🗂️ File Locations

### Core Implementation Files

| File | Location | Purpose |
|------|----------|---------|
| Favorite.java | `models/` | Database entity |
| FavoriteDao.java | `database/` | Database operations |
| MoviesDatabase.java | `database/` | Room database |
| FavoritesRepository.java | `repository/` | Data access |
| FavoriteAdapter.java | `adapters/` | RecyclerView adapter |
| MovieDetailFragment.java | `fragments/` | Heart button logic |
| MySpaceFragment.java | `fragments/` | Favorites display |

### Layout Files

| File | Location | Purpose |
|------|----------|---------|
| fragment_movie_detail.xml | `layout/` | Movie detail + heart |
| fragment_my_space.xml | `layout/` | Favorites grid |
| item_favorite.xml | `layout/` | Favorite card |

### Drawable Files

| File | Location | Purpose |
|------|----------|---------|
| ic_heart_filled.xml | `drawable/` | Favorite icon |
| ic_heart_outlined.xml | `drawable/` | Not favorite icon |

---

## 🔧 Key Methods

### FavoritesRepository
```java
addFavorite(Favorite)              // Add to favorites
removeFavorite(int movieId)        // Remove from favorites
getAllFavorites()                  // Get all favorites
getFavoriteById(int movieId)       // Get single favorite
isFavorite(int movieId)            // Check if favorite
getFavoritesCount()                // Get count
```

### MovieDetailFragment
```java
toggleFavorite()                   // Add/remove favorite
updateFavoriteButton()             // Update heart icon
```

### SearchFragment
```java
searchMovies(String query)         // Search API
observeSearchResults()             // Listen for results
onMovieClick(Movie)                // Navigate to detail
```

### MySpaceFragment
```java
observeFavorites()                 // Load favorites
onFavoriteClick(Favorite)          // Navigate to detail
onFavoriteRemove(Favorite)         // Remove from DB
```

---

## 💾 Database Schema

```sql
CREATE TABLE favorites (
    movieId INTEGER PRIMARY KEY,
    title TEXT,
    posterPath TEXT,
    rating REAL,
    addedAt INTEGER
);
```

---

## 🎨 UI Components

### Heart Button Location
- **Position:** Top-right of movie detail
- **Size:** 48dp × 48dp
- **Color:** Red (#FF0000)
- **States:** 
  - Outlined = Not favorite
  - Filled = Favorite

### Favorites Grid
- **Columns:** 3
- **Item Layout:** `item_favorite.xml`
- **Scroll:** Vertical
- **Empty State:** Text message

### Search Results Grid
- **Columns:** 2
- **Item Layout:** `item_movie.xml`
- **Scroll:** Vertical
- **Min Search:** 3 characters

---

## 🔌 Dependencies

### Room Database
```gradle
implementation libs.room.runtime
implementation libs.room.ktx
annotationProcessor libs.room.compiler
```

### Version
```
room = "2.6.1"
```

---

## 📊 Data Flow

### Add to Favorites
```
User Tap ❤️
    ↓
toggleFavorite()
    ↓
FavoritesRepository.addFavorite()
    ↓
FavoriteDao.insertFavorite()
    ↓
Room Database (SQLite)
    ↓
LiveData Update
    ↓
updateFavoriteButton()
    ↓
Heart Icon Changes
    ↓
Toast: "Added to favorites"
```

### Search
```
User Type 3+ chars
    ↓
SearchViewModel.searchMovies()
    ↓
MovieRepository.searchMovies()
    ↓
TMDBApiService
    ↓
TMDB API Call
    ↓
MovieResponse
    ↓
MutableLiveData
    ↓
SearchFragment Observer
    ↓
SearchAdapter.setMovies()
    ↓
RecyclerView Display
```

---

## ⚙️ Navigation IDs

### Navigation Actions
```xml
action_home_to_movie_detail          // Home → Detail
action_search_to_movie_detail        // Search → Detail
action_myspace_to_movie_detail       // MySpace → Detail
```

### Fragment IDs
```xml
navigation_home                      // Home Fragment
navigation_search                    // Search Fragment
navigation_my_space                  // My Space Fragment
movieDetailFragment                  // Movie Detail Fragment
```

---

## 🧪 Testing Quick Checklist

### Must Test
- [ ] Heart button visible on detail
- [ ] Add favorite works
- [ ] Favorites appear in My Space
- [ ] Search works (3+ chars)
- [ ] Remove favorite works
- [ ] Favorites persist after close
- [ ] Navigation between screens
- [ ] No database errors
- [ ] No crashes

---

## 🐛 Common Issues & Fixes

| Issue | Cause | Fix |
|-------|-------|-----|
| Heart button not visible | Layout not updated | Rebuild project |
| Favorites not showing | Observer not set | Check observeFavorites() |
| Search not working | API call issue | Check internet connection |
| Database error | Migration issue | Rebuild and clean |
| Memory leak | Resource not released | Check onDestroyView() |

---

## 📱 Screen Navigation

```
┌─────────────┐
│   HOME      │◄─────┐
└──────┬──────┘      │
       │ Tap Movie   │
       ↓             │
┌─────────────────────┐
│  MOVIE DETAIL      │
│  + Heart Button     │──┐
└──────┬──────────────┘  │
       │ Back            │
       └────────────────┘

┌──────────────┐
│   SEARCH     │◄────┐
└──────┬───────┘     │
       │ Tap Movie   │
       ↓             │
  MOVIE DETAIL ───┘
       │ Back
       └─────────┐
                 ↓
┌──────────────────┐
│   MY SPACE       │
│ (Favorites)      │
└─────────────────┘
```

---

## 🎯 Key Classes at a Glance

### Favorite
- Entity model
- Primary key: movieId
- Fields: title, posterPath, rating, addedAt

### FavoriteDao
- @Dao interface
- insert(), delete(), getAll(), isFavorite()
- Returns LiveData for reactive updates

### MoviesDatabase
- @Database annotation
- Singleton instance
- Abstract getFavoriteDao()

### FavoritesRepository
- Singleton pattern
- Uses FavoriteDao
- Background thread operations
- LiveData wrapper

### FavoriteAdapter
- RecyclerView.Adapter
- ViewHolder with binding
- Click and remove listeners
- Glide image loading

---

## 🔐 Thread Safety Notes

- Database operations: Background threads
- UI updates: Main thread
- LiveData: Automatic thread switching
- Repository: Synchronized getInstance()
- ViewModel: Thread-safe observers

---

## 📝 Annotation Reference

```java
@Entity(tableName = "favorites")   // Database table
@PrimaryKey                        // Primary key column
@Dao                               // Data Access Object
@Database(entities = {Favorite.class})  // Room database
@Insert                            // Insert operation
@Delete                            // Delete operation
@Query("SELECT...")                // Custom query
@LiveData                          // Reactive updates
```

---

## 🚀 Performance Tips

1. Use 3+ character search to reduce API calls
2. Glide caches images automatically
3. LiveData prevents memory leaks
4. Room uses background threads
5. RecyclerView is efficient with large lists

---

## 📚 Documentation Files

| File | Contains |
|------|----------|
| FAVORITES_AND_SEARCH_QUICK_GUIDE.md | Quick start |
| SEARCH_AND_FAVORITES_GUIDE.md | Technical details |
| TESTING_GUIDE.md | Test procedures |
| ARCHITECTURE_AND_DATA_FLOW.md | System design |
| IMPLEMENTATION_CHECKLIST.md | Complete checklist |
| IMPLEMENTATION_COMPLETE.md | Summary |

---

## 🎓 Learning Resources

### MVVM Architecture
- Fragment uses ViewModel
- ViewModel accesses Repository
- Repository manages data
- LiveData for reactive updates

### Room Database
- Entity: Data model
- Dao: Database operations
- Database: Room instance
- LiveData: Reactive queries

### Repository Pattern
- Single source of truth
- Abstracts data sources
- Easy to test
- Easy to maintain

---

## 💡 Best Practices Implemented

✅ MVVM Architecture
✅ Repository Pattern
✅ Singleton Pattern
✅ LiveData for reactivity
✅ Room for persistence
✅ ViewBinding for safety
✅ Background threads for DB
✅ Error handling
✅ Proper resource cleanup
✅ Thread-safe operations
✅ Clear separation of concerns
✅ Reusable components

---

## 🎉 You're Ready!

This implementation provides:
- ✅ Complete favorites system
- ✅ Full-featured search
- ✅ Persistent database
- ✅ Production-ready code
- ✅ Comprehensive documentation
- ✅ Testing procedures

**Start with:** `FAVORITES_AND_SEARCH_QUICK_GUIDE.md`

**Then test using:** `TESTING_GUIDE.md`

**For deep dive:** `ARCHITECTURE_AND_DATA_FLOW.md`

---

**Last Updated:** February 12, 2026
**Status:** ✅ Complete & Ready

