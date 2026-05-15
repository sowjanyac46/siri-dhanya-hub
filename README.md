# Siri-Dhanya Hub

Siri-Dhanya Hub is a native Android prototype built with Kotlin. It helps buyers, farmers, and FPOs explore millet prices, recipes, health benefits, direct farmer contacts, orders, and profile settings.

## What Is Included

- Splash screen with app logo, name, tagline, and simple animation
- Login with email/password validation and Google sign-in prototype button
- Buyer and seller/farmer registration flows
- Home dashboard with search, market highlights, recipes, health tips, and direct buy entry points
- Millet prices with city filters, trend labels, and search
- Recipes with ingredients, preparation steps, nutrition notes, and saved favorites
- Health benefits for Ragi, Navane, Saame, Korale, Arka, and Udalu
- Direct buy marketplace with farmer/FPO product cards and contact actions
- Explore screen with category navigation and featured products
- Orders screen with delivery status filters
- Buyer and seller profile modules
- Edit profile, saved recipes, location, settings, and logout
- Offline prototype data using local Kotlin lists
- Local session/profile/favorites storage using `SharedPreferences`

## Tech Stack

- Kotlin
- Android SDK
- Native Android Views
- Gradle Android Plugin
- SharedPreferences

## Open In Android Studio

1. Open Android Studio.
2. Choose **Open**.
3. Select this folder:

   `C:\Users\SANTHOSH\Desktop\MindMatrix-1`

4. Let Gradle sync complete.
5. Run the `app` configuration on an emulator or Android phone.

## Project Structure

```text
MindMatrix-1/
  app/
    build.gradle
    src/main/
      AndroidManifest.xml
      java/com/mindmatrix/siridhanyahub/MainActivity.kt
      res/
        drawable/ic_launcher.xml
        values/
  build.gradle
  settings.gradle
```

## Notes

This is a polished offline Android prototype. Firebase Authentication, Firestore, RecyclerView, image loading, real market APIs, Maps, and a real gallery image picker can be added later when the app needs production accounts, cloud data, remote product images, and live farmer listings.
