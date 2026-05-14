# Firebase Setup Guide — Jatre-Namma

## Step 1: Create Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click **Add project** → name it `jatre-namma`
3. Enable Google Analytics (optional)
4. Click **Create project**

---

## Step 2: Add Android App

1. In the Firebase console, click the **Android** icon
2. Enter package name: `com.jatrenamma.app`
3. Enter app nickname: `Jatre-Namma`
4. Click **Register app**
5. Download `google-services.json`
6. Replace the placeholder `app/google-services.json` with the downloaded file

---

## Step 3: Enable Firebase Services

### Firestore Database
1. Go to **Firestore Database** → **Create database**
2. Choose **Start in test mode** (for development)
3. Select your region (e.g., `asia-south1` for India)

### Firebase Storage
1. Go to **Storage** → **Get started**
2. Choose **Start in test mode**
3. Select same region as Firestore

### Authentication (Optional)
1. Go to **Authentication** → **Get started**
2. Enable **Anonymous** sign-in for basic usage

---

## Step 4: Firestore Schema & Sample Data

### Collection: `events`
```
events/
  {eventId}/
    title: "Rathotsava Procession"
    description: "The grand chariot procession of the village deity"
    location: "Main Street"
    start_time: Timestamp
    end_time: Timestamp
    category: "RATHOTSAVA"   // RATHOTSAVA | WRESTLING | DRAMA | MUSIC | DANCE | RELIGIOUS | FOOD | OTHER
    image_url: ""
    is_highlighted: true
```

**Sample events to add in Firestore console:**

| title | category | location | start_time | end_time |
|-------|----------|----------|------------|----------|
| Rathotsava Procession | RATHOTSAVA | Main Street | Today 8:00 AM | Today 12:00 PM |
| Kushti (Wrestling) | WRESTLING | Wrestling Ground | Today 2:00 PM | Today 5:00 PM |
| Yakshagana Drama | DRAMA | Main Stage | Today 7:00 PM | Tomorrow 2:00 AM |
| Devotional Music | MUSIC | Temple Courtyard | Today 6:00 AM | Today 8:00 AM |
| Folk Dance | DANCE | Cultural Stage | Today 4:00 PM | Today 6:00 PM |

---

### Collection: `lost_found`
```
lost_found/
  {itemId}/
    title: "Lost red wallet"
    description: "Red leather wallet with ID cards inside"
    contact_number: "9876543210"
    image_url: ""
    reported_at: Timestamp
    status: "ACTIVE"          // ACTIVE | RESOLVED
    type: "ITEM"              // ITEM | PERSON
    reported_by: "Ramu"
    last_seen_location: "Near food stalls"
```

---

### Collection: `map_markers`
```
map_markers/
  {markerId}/
    title: "Parking Zone A"
    description: "Main parking area near north gate. Capacity: 500 cars."
    latitude: 12.9716
    longitude: 77.5946
    type: "PARKING"   // PARKING | FIRST_AID | FOOD_STALL | EVENT_LOCATION | TOILET | ENTRY_GATE | OTHER
```

**Sample markers (update lat/lng to your actual fair location):**

| title | type | latitude | longitude |
|-------|------|----------|-----------|
| Parking Zone A | PARKING | 12.9720 | 77.5950 |
| Parking Zone B | PARKING | 12.9710 | 77.5940 |
| First Aid Center | FIRST_AID | 12.9716 | 77.5946 |
| Food Court | FOOD_STALL | 12.9718 | 77.5948 |
| Main Stage | EVENT_LOCATION | 12.9715 | 77.5945 |
| Main Entry Gate | ENTRY_GATE | 12.9712 | 77.5942 |
| Toilet Block | TOILET | 12.9719 | 77.5949 |

---

### Collection: `emergency_contacts`
```
emergency_contacts/
  {contactId}/
    name: "Police Control Room"
    phone: "100"
    role: "Police"
```

---

### Collection: `parking_zones`
```
parking_zones/
  {zoneId}/
    name: "Zone A – North Gate"
    capacity: 500
    current_occupancy: 210
    directions: "Enter from NH-48, turn left at the signal"
    vehicle_type: "Cars & SUVs"
```

---

### Collection: `safety_info`
```
safety_info/
  {infoId}/
    title: "Crowd Safety Tips"
    description: "Stay with your group at all times..."
    type: "CROWD"   // GENERAL | MEDICAL | FIRE | CROWD | PARKING
```

---

### Collection: `cultural_stories`
```
cultural_stories/
  {storyId}/
    title: "The Legend of the Village Jatre"
    content: "Full story text here..."
    image_url: ""
    category: "History"
    read_time_minutes: 4
```

---

## Step 5: Firestore Security Rules (Production)

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    // Events — read only
    match /events/{eventId} {
      allow read: if true;
      allow write: if false;
    }
    // Lost & Found — read/write for all (add auth check for production)
    match /lost_found/{itemId} {
      allow read: if true;
      allow create: if true;
      allow update: if resource.data.status == 'ACTIVE';
      allow delete: if false;
    }
    // Map markers — read only
    match /map_markers/{markerId} {
      allow read: if true;
      allow write: if false;
    }
    // Safety info — read only
    match /safety_info/{infoId} {
      allow read: if true;
      allow write: if false;
    }
    // Emergency contacts — read only
    match /emergency_contacts/{contactId} {
      allow read: if true;
      allow write: if false;
    }
    // Parking zones — read only
    match /parking_zones/{zoneId} {
      allow read: if true;
      allow write: if false;
    }
    // Cultural stories — read only
    match /cultural_stories/{storyId} {
      allow read: if true;
      allow write: if false;
    }
  }
}
```

---

## Step 6: Firebase Storage Rules

```javascript
rules_version = '2';
service firebase.storage {
  match /b/{bucket}/o {
    match /lost_found_images/{imageId} {
      allow read: if true;
      allow write: if request.resource.size < 5 * 1024 * 1024  // 5MB limit
                   && request.resource.contentType.matches('image/.*');
    }
  }
}
```
