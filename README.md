# Cross-Platform Analytics with KMM

Implementation of the article: [Cross-Platform Analytics Made Easy with KMM](https://medium.com/@alfatih.me/cross-platform-analytics-made-easy-with-kmm-a5a15e857a8b)

## Project Structure

```
├── kmm-shared-library/     # KMM shared module
├── native-android-app/     # Android application
└── native-ios-app/         # iOS application
```

## Setup Instructions

### 1. Build Shared Library

```bash
cd kmm-shared-library
./gradlew build
./gradlew :shared:assembleRelease  # Creates .aar
```

### 2. Run Android App

```bash
cd native-android-app
# Open in Android Studio
# Run ▶️
```

### 3. Run iOS App

```bash
cd native-ios-app
# Open in Xcode
# Run ▶️
```

## How It Works

The shared library provides:
- `AnalyticAttribute` - Centralized attribute keys
- `AnalyticEvent` - Sealed class with event types
- `AnalyticFactory` - Factory methods for creating events
- `getAnalyticAttributes()` - Converts events to HashMap

Both Android and iOS apps consume the shared library and send events through their native implementations.
