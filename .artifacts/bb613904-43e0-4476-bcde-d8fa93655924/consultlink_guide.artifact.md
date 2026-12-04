# ConsultLink: Project Summary & Firebase Integration Guide

## 1. Project Implementation Overview (Phase 1: Local Prototype)
The **ConsultLink** Android application has been successfully created and built in Android Studio using Kotlin and ViewBinding, fulfilling all requirements from **Case Study 03: Faculty Consultation Scheduler** (Student Name: *John Vincent C. Alivio*, ID: *23236904*, Section: *3O - TTH - 3:00 PM - 5:30 PM*).

### What Has Been Implemented:
1. **Data Models (`model` package):**
   - `User`: Supports Student, Faculty, and Admin roles.
   - `ConsultationSlot`: Faculty availability time slots (`isOpen`).
   - `Booking`: Consultation requests with statuses (`PENDING`, `APPROVED`, `DECLINED`, `COMPLETED`, `CANCELLED`).
   - `Notification`: In-app alerts for status changes.
   - `Settings`: Configurable rules (weekly limit, minimum hours ahead).

2. **Offline Data Repository & Business Rules (`ConsultLinkRepository.kt`):**
   - Pre-populated sample data (5 faculty, 4 students, 1 admin, 10 slots, 6 bookings).
   - **BR-01:** Prevents double booking of the same slot.
   - **BR-02:** Enforces maximum 3 approved consultations per week with the same faculty.
   - **BR-03:** Validates that end time > start time for availability periods.
   - **BR-04:** Enforces booking at least 12 hours in advance.
   - **BR-05:** Validates status transition sequences.
   - **BR-06:** Enforces own-record access control.

3. **User Interfaces & Screens:**
   - **Login & Register Screens:** Role-based redirection after login.
   - **Student Portal:** Browse faculty list, view open slots, book consultation with topic, view my consultations & history, view in-app alerts.
   - **Faculty Portal:** View booking requests, approve/decline/complete/cancel bookings, set availability (add consultation periods), view alerts.
   - **Admin Portal:** Manage user accounts and deactivate inactive profiles.

### Demo Credentials:
- **Student:** `mark@usc.edu.ph` / `password123`
- **Faculty:** `liza.cabrera@usc.edu.ph` / `password123`
- **Admin:** `admin@usc.edu.ph` / `password123`

---

## 2. Step-by-Step Guide: Connecting ConsultLink to Firebase (Phase 2)

When you are ready to transition your Phase 1 local prototype to use Firebase (Cloud Firestore & Firebase Authentication), follow these steps:

### Step 1: Create a Firebase Project
1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Click **Add project** and name it `ConsultLink`.
3. Follow the setup steps (you can disable Google Analytics for simplicity).

### Step 2: Register your Android App in Firebase
1. In your Firebase project overview, click the **Android** icon to add an Android app.
2. Enter your Android package name: `com.example.consultlink` (found in `app/build.gradle.kts`).
3. Click **Register app**.
4. Download the `google-services.json` configuration file.
5. Move `google-services.json` directly into your project's `app/` folder (`C:/Users/Kent/AndroidStudioProjects/ConsultLink/app/google-services.json`).

### Step 3: Add Firebase SDK Dependencies
1. Open your project-level `build.gradle.kts` (or settings/project gradle) and add the Google Services classpath/plugin:
   ```kotlin
   plugins {
       // ... existing plugins
       id("com.google.gms.google-services") version "4.4.2" apply false
   }
   ```
2. Open your app-level `app/build.gradle.kts` and apply the plugin and dependencies:
   ```kotlin
   plugins {
       // ... existing plugins
       id("com.google.gms.google-services")
   }

   dependencies {
       // Import the Firebase BOM
       implementation(platform("com.google.firebase:firebase-bom:33.7.0"))

       // Add Firebase Authentication and Cloud Firestore
       implementation("com.google.firebase:firebase-auth-ktx")
       implementation("com.google.firebase:firebase-firestore-ktx")
   }
   ```
3. Click **Sync Now** in Android Studio.

### Step 4: Enable Firebase Authentication
1. In the Firebase Console, navigate to **Build** -> **Authentication**.
2. Click **Get started**.
3. Select **Email/Password**, enable it, and click **Save**.

### Step 5: Set Up Cloud Firestore
1. In the Firebase Console, navigate to **Build** -> **Firestore Database**.
2. Click **Create database**, choose production or test mode, and select your region.
3. Create the collections specified in Section 9 of your proposal:
   - `users`
   - `slots`
   - `bookings`
   - `notifications`
   - `settings`

### Step 6: Update Repository (`ConsultLinkRepository.kt`) to use Firebase
Instead of reading/writing from local `SharedPreferences` JSON arrays, update your repository methods to use Firebase Firestore and Auth APIs:

- **Authentication Example:**
  ```kotlin
  val auth = FirebaseAuth.getInstance()
  auth.signInWithEmailAndPassword(email, password)
      .addOnSuccessListener { authResult ->
          val uid = authResult.user?.uid
          // Fetch user role from Firestore 'users' collection using uid
      }
  ```

- **Firestore Slot Booking (Transaction for BR-01):**
  ```kotlin
  val db = FirebaseFirestore.getInstance()
  val slotRef = db.collection("slots").document(slotId)

  db.runTransaction { transaction ->
      val snapshot = transaction.get(slotRef)
      val isOpen = snapshot.getBoolean("isOpen") ?: false
      if (!isOpen) {
          throw FirebaseFirestoreException("Slot already taken", FirebaseFirestoreException.Code.ABORTED)
      }
      transaction.update(slotRef, "isOpen", false)

      val bookingRef = db.collection("bookings").document()
      transaction.set(bookingRef, bookingMap)
  }.addOnSuccessListener {
      // Success
  }
  ```
