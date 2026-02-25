# 🎬 Image Loading Fix - Quick Reference

## What Was Fixed

**Problem**: Glide couldn't load TMDB images - `HttpException(Failed to connect or obtain data, status code: -1)`

**Root Cause**: Missing SSL/TLS configuration and improper network setup for image loading

## Changes Made (Summary)

### 1️⃣ Created Network Security Config
```
📁 app/src/main/res/xml/network_security_config.xml
```
- Allows TMDB image servers to load properly
- Configures SSL/TLS trust chains

### 2️⃣ Updated AndroidManifest.xml
```xml
android:networkSecurityConfig="@xml/network_security_config"
```

### 3️⃣ Enhanced RetrofitClient.java
- Added TLSv1.2 SSL/TLS support
- Added retry on connection failure
- Improved logging for debugging

### 4️⃣ Created Glide Module
```
📁 app/src/main/java/com/studentanger/movies/config/MyAppGlideModule.java
```
- Custom Glide configuration for OkHttp integration
- Ensures consistent image loading behavior

### 5️⃣ Updated build.gradle & libs.versions.toml
- Added: `implementation libs.glide.okhttp`
- Enables Glide to use OkHttp for image requests

## How to Test

1. **Run the app**
2. **Go to Home screen** - Movie posters should load ✅
3. **Check Logcat** - No "Failed to connect" errors ✅
4. **Scroll through movies** - Images load smoothly ✅

## If Images Still Don't Load

### Check These Steps:

**Step 1: Verify Network**
```
- Is device connected to WiFi/Mobile data?
- Try on WiFi first for faster debugging
```

**Step 2: Check Logcat**
```
Filter: "Glide" in Android Studio Logcat
Look for actual error messages (not just the generic -1)
```

**Step 3: Force Clean Build**
```bash
./gradlew clean build
```

**Step 4: Check TMDB URLs**
- Open in browser: `https://image.tmdb.org/t/p/w500/tSPT36ZKlP2WVHJLM4cQPLSzv3b.jpg`
- Should display an image (if this one exists)

## Troubleshooting Guide

| Issue | Solution |
|-------|----------|
| All images fail to load | Check internet connection, run clean build |
| Images timeout | Increase timeout values in RetrofitClient |
| SSL certificate errors | Already fixed in configuration |
| Glide not found after build | Wait for Gradle sync to complete |
| Placeholder shows always | Check if image path is null or malformed |

## Key Files Reference

| File | Purpose |
|------|---------|
| `network_security_config.xml` | Network trust configuration |
| `RetrofitClient.java` | API & OkHttp setup |
| `MyAppGlideModule.java` | Glide image loading config |
| `Constants.java` | Image URL configuration |
| `ImageLoader.java` | Utility for loading images |

## Pro Tips

✅ **Images cache after first load** - Second scroll is instant
✅ **Use placeholder images** - Gracefully handles failures
✅ **Check file sizes** - w500 for posters (fast loading)
✅ **Monitor bandwidth** - Image loading uses data

---

**Status**: ✅ Configuration Complete
**Next**: Build and test the app!

