# Testing Guide - Search & Favorites

## Pre-Testing Setup

### 1. Build the Project
```bash
1. Clean project: Build → Clean Project
2. Build project: Build → Build Project
3. Wait for gradle build to complete
4. Check for any compilation errors
```

### 2. Run the App
```bash
1. Connect device or start emulator
2. Run → Run 'app'
3. Wait for app to install and launch
4. App should open on Home screen
```

## Testing Procedures

### TEST 1: Heart Button Visibility ✅

**Objective:** Verify heart button appears on movie detail screen

**Steps:**
1. Open app (Home screen)
2. Tap any movie from trending/popular section
3. Wait for movie detail to load
4. Look at top-right corner of screen
5. Heart button should be visible

**Expected Result:** 
- Heart button appears in top-right
- Icon is outlined (not favorite initially)
- Button is tappable

**Pass/Fail:** ___________

---

### TEST 2: Add to Favorites ✅

**Objective:** Verify adding movie to favorites works

**Steps:**
1. From movie detail screen
2. Tap the outlined heart button (top-right)
3. Wait 1 second for database update
4. Observe the heart button

**Expected Result:**
- Heart icon changes to filled (red)
- Toast appears: "Added to favorites"
- Button is still tappable

**Pass/Fail:** ___________

---

### TEST 3: Remove from Favorites ✅

**Objective:** Verify removing movie from favorites works

**Steps:**
1. From movie detail (with favorite movie)
2. Tap the filled heart button
3. Wait 1 second for database update

**Expected Result:**
- Heart icon changes to outlined
- Toast appears: "Removed from favorites"
- Button is still tappable

**Pass/Fail:** ___________

---

### TEST 4: My Space Display ✅

**Objective:** Verify favorites display in My Space

**Steps:**
1. Add 2-3 movies to favorites (Test 2)
2. Tap "My Space" in bottom navigation
3. Wait for screen to load

**Expected Result:**
- All added favorites appear
- Displayed in 3-column grid
- Favorites count shows correct number
- Empty state text is hidden

**Pass/Fail:** ___________

---

### TEST 5: Remove from My Space ✅

**Objective:** Verify removing favorite from My Space

**Steps:**
1. On My Space screen with favorites visible
2. Tap the heart button on any favorite card
3. Wait for update

**Expected Result:**
- Favorite removed from grid
- Count decreases by 1
- Toast shows "Removed from favorites"
- Grid updates immediately

**Pass/Fail:** ___________

---

### TEST 6: Empty Favorites State ✅

**Objective:** Verify empty state when no favorites

**Steps:**
1. On My Space with some favorites
2. Remove all favorites
3. Observe screen

**Expected Result:**
- RecyclerView hidden
- Empty state text visible
- Message: "No favorites yet!..."
- Count shows: "❤️ 0 Favorites"

**Pass/Fail:** ___________

---

### TEST 7: Favorites Persistence ✅

**Objective:** Verify favorites persist after app close

**Steps:**
1. Add 2 movies to favorites
2. Close app completely
3. Wait 5 seconds
4. Reopen app
5. Go to My Space

**Expected Result:**
- Previously added favorites appear
- Count is correct
- No need to re-add movies

**Pass/Fail:** ___________

---

### TEST 8: Search Minimum Characters ✅

**Objective:** Verify search only works with 3+ characters

**Steps:**
1. Open Search screen (bottom nav)
2. Type 1 character ("A")
3. Observe screen
4. Delete and type 2 characters ("AB")
5. Observe screen
6. Type 1 more character ("ABC")

**Expected Result:**
- With 1 char: Empty state "Search for movies..."
- With 2 chars: Still empty state
- With 3 chars: Progress bar appears, search triggers

**Pass/Fail:** ___________

---

### TEST 9: Search Results Display ✅

**Objective:** Verify search results display correctly

**Steps:**
1. On Search screen
2. Type "avatar" (popular movie)
3. Wait for results to load
4. Observe grid

**Expected Result:**
- Progress bar appears during search
- Results appear in 2-column grid
- Movie posters load with Glide
- Titles visible below posters

**Pass/Fail:** ___________

---

### TEST 10: Search No Results ✅

**Objective:** Verify proper handling of no search results

**Steps:**
1. On Search screen
2. Type "xyznonexistentmovie123"
3. Wait for search to complete

**Expected Result:**
- Progress bar disappears
- Empty state shows: "No movies found"
- Grid hidden
- Text centered on screen

**Pass/Fail:** ___________

---

### TEST 11: Search Clear ✅

**Objective:** Verify clearing search resets state

**Steps:**
1. On Search with results displayed
2. Clear search box completely
3. Observe screen

**Expected Result:**
- Results grid hidden
- Empty state shows: "Search for movies..."
- Progress bar hidden

**Pass/Fail:** ___________

---

### TEST 12: Search to Detail Navigation ✅

**Objective:** Verify navigating to detail from search

**Steps:**
1. On Search screen
2. Type "popular"
3. Wait for results
4. Tap any movie in grid
5. Wait for detail screen

**Expected Result:**
- Movie detail opens
- Title, plot, rating visible
- All details loaded
- Heart button visible

**Pass/Fail:** ___________

---

### TEST 13: Favorite from Search ✅

**Objective:** Verify adding favorite from search

**Steps:**
1. Open Search, find a movie
2. Tap movie to open detail
3. Tap heart button to add favorite
4. Go back to Search
5. Open same movie again

**Expected Result:**
- Heart button is filled (shows saved status)
- No need to re-add movie
- Status persists correctly

**Pass/Fail:** ___________

---

### TEST 14: Favorite to Detail Navigation ✅

**Objective:** Verify navigating to detail from favorite

**Steps:**
1. On My Space with favorites
2. Tap any favorite card
3. Wait for detail screen

**Expected Result:**
- Movie detail opens
- Heart button is filled (favorite)
- All details load correctly

**Pass/Fail:** ___________

---

### TEST 15: Multiple Screen Navigation ✅

**Objective:** Verify app works across multiple screen transitions

**Steps:**
1. Home → Tap movie → Add favorite
2. Go back (swipe left or back button)
3. Search for another movie
4. Tap different movie → Add favorite
5. Go to My Space → See both favorites
6. Tap first favorite → See filled heart
7. Go back → Go to My Space again

**Expected Result:**
- All navigations work smoothly
- Favorites persist correctly
- Heart status always accurate
- No crashes or errors

**Pass/Fail:** ___________

---

### TEST 16: Database Backup ✅

**Objective:** Verify database survives configuration changes

**Steps:**
1. Add 3 favorites
2. Rotate device (portrait ↔ landscape)
3. Wait for screen redraw
4. Check My Space

**Expected Result:**
- All favorites still visible
- Count unchanged
- No duplicates added
- UI reloads properly

**Pass/Fail:** ___________

---

### TEST 17: Internet Connectivity ✅

**Objective:** Verify behavior with poor/no internet

**Steps:**
1. Enable airplane mode
2. Try Search (without results cached)
3. Disable airplane mode
4. Try Search again

**Expected Result:**
- With internet off: Search fails gracefully
- Error handled properly
- No crash
- With internet on: Search works normally

**Pass/Fail:** ___________

---

### TEST 18: Heart Button Performance ✅

**Objective:** Verify heart button doesn't cause lag

**Steps:**
1. On My Space with 10+ favorites
2. Rapidly tap heart button on different movies
3. Switch screens quickly
4. Tap back rapidly

**Expected Result:**
- No lag or stutter
- All operations complete
- Database updates correctly
- No crashes

**Pass/Fail:** ___________

---

### TEST 19: Memory Leaks ✅

**Objective:** Verify no memory issues with repeated operations

**Steps:**
1. Add 10 favorites
2. Remove all 10 favorites
3. Add 10 again
4. Close and reopen app 5 times
5. Check device memory (Settings → Storage)

**Expected Result:**
- No noticeable memory increase
- App responsive throughout
- No crashes or slowdowns
- Memory stable after operations

**Pass/Fail:** ___________

---

### TEST 20: UI Responsiveness ✅

**Objective:** Verify UI remains responsive during operations

**Steps:**
1. Search for movies
2. During search, scroll RecyclerView
3. Add favorite while scrolling
4. Navigate to different screens

**Expected Result:**
- UI never freezes
- Scrolling smooth
- All touches register
- No dropped frames

**Pass/Fail:** ___________

---

## Bug Report Template

If you encounter a bug, fill this out:

```
Date/Time: _______________
Device: _______________
Android Version: _______________

Test Case: _______________
Steps to Reproduce:
1. _______________
2. _______________
3. _______________

Expected Result:
_______________

Actual Result:
_______________

Screenshots: (attach if possible)

Logs: (paste any error messages)
```

## Test Summary

### Overall Status
- Total Tests: 20
- Passed: ___
- Failed: ___
- Critical Issues: ___
- Minor Issues: ___

### Sign-Off
- Tested by: _______________
- Date: _______________
- Status: PASS / FAIL

## Performance Benchmarks

### Expected Performance Metrics
- Search response time: < 2 seconds
- Heart click response time: < 500ms
- My Space load time: < 1 second
- Grid scroll FPS: > 50 FPS
- Memory usage: < 150 MB

### Actual Performance
- Search response time: _______________
- Heart click response time: _______________
- My Space load time: _______________
- Grid scroll FPS: _______________
- Memory usage: _______________

## Compatibility Testing

### Device Testing
- [ ] Phone (Small screen)
- [ ] Tablet (Large screen)
- [ ] Different Android versions
- [ ] Different screen orientations

### Network Testing
- [ ] WiFi connection
- [ ] Mobile data (4G/5G)
- [ ] Slow internet (2G/3G)
- [ ] Airplane mode

## Accessibility Testing

- [ ] Navigation with keyboard only
- [ ] Text size accessibility
- [ ] High contrast mode
- [ ] Screen reader compatibility

## Final Sign-Off

After completing all tests:

✅ All tests passed - Ready for release
⚠️ Some tests failed - Needs fixes
❌ Critical issues found - Needs major rework

**Status:** _______________
**Date:** _______________
**QA Lead:** _______________

