# Jatre-Namma 🎪
### Digital Guide to Village Fair

A production-ready Android application built with Kotlin, Jetpack Compose, and Firebase.

---

## Features

| Module | Description |
|--------|-------------|
| 🗓️ Live Schedule | Real-time event listing with ONGOING/UPCOMING/COMPLETED status |
| 🔍 Lost & Found | Report lost items/persons, upload photos, mark as resolved |
| 🗺️ Fair Map | Google Maps with custom markers for parking, first aid, food stalls |
| 🛡️ Safety & Parking | Emergency contacts, parking occupancy, safety guidelines |
| 📖 Cultural Stories | Rich stories about fair traditions and heritage |

---

## Tech Stack

- **Language:** Kotlin 2.0
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM + Clean Architecture
- **DI:** Hilt
- **Backend:** Firebase (Firestore + Storage)
- **Maps:** Google Maps SDK + Maps Compose
- **Image Loading:** Coil
- **Navigation:** Jetpack Navigation Compose
- **State:** ViewModel + StateFlow

---

## Project Structure

```
app/src/main/java/com/jatrenamma/app/
├── data/
│   ├── mapper/          # DTO → Domain mappers
│   ├── remote/dto/      # Firebase DTOs
│   └── repository/      # Repository implementations
├── di/                  # Hilt DI modules
├── domain/
│   ├── model/           # Domain models
│   ├── repository/      # Repository interfaces
│   └── usecase/         # Use cases
└── presentation/
    ├── components/      # Shared Compose components
    ├── navigation/      # NavGraph + Screen routes
    ├── screens/
    │   ├── home/        # Home screen
    │   ├── schedule/    # Live schedule
    │   ├── lostfound/   # Lost & Found + Report form
    │   ├── map/         # Google Maps screen
    │   ├── safety/      # Safety & Parking
    │   └── stories/     # Cultural Stories + Detail
    └── theme/           # Colors, Typography, Theme
```

---

## Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Android SDK 35
- Google account for Firebase

### Step 1: Clone / Open Project
Open the project root folder in Android Studio.

### Step 2: Firebase Setup
Follow the complete guide in [FIREBASE_SETUP.md](FIREBASE_SETUP.md).

Replace `app/google-services.json` with your actual Firebase config file.

### Step 3: Google Maps API Key
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Enable **Maps SDK for Android**
3. Create an API key and restrict it to your app's package name
4. Add to `local.properties`:
   ```
   MAPS_API_KEY=your_actual_api_key_here
   ```

### Step 4: Build & Run
```bash
# Sync Gradle
./gradlew --refresh-dependencies

# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug
```

Or simply press **Run ▶** in Android Studio.

---

## Offline Behaviour

- The app uses Firebase's built-in memory cache for offline reads
- Static fallback data is shown for Safety, Stories, and Emergency Contacts when Firebase is empty or unreachable
- Lost & Found reports require an internet connection to submit

---

## Updating Fair Location on Map

In `MapScreen.kt`, update the `fairCenter` coordinates:
```kotlin
val fairCenter = LatLng(YOUR_LATITUDE, YOUR_LONGITUDE)
```

---

## Customisation

- **Theme colours:** `presentation/theme/Color.kt`
- **Fair name/tagline:** `res/values/strings.xml`
- **Default emergency contacts:** `SafetyScreen.kt` → `defaultEmergencyContacts()`
- **Static stories:** `StoriesScreen.kt` → `defaultStories()`
- **Parking zones:** `SafetyScreen.kt` → `defaultParkingZones()`

---

## Build Variants

| Variant | App ID Suffix | Debuggable | Minified |
|---------|--------------|------------|----------|
| debug | `.debug` | ✅ | ❌ |
| release | — | ❌ | ✅ |

---

## Minimum Requirements

- Android 7.0 (API 24) and above
- Internet connection for live data
- Location permission for map (optional)
- Storage/Camera permission for Lost & Found photo upload
