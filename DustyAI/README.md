# DustyAI Android Project

## How to Build the APK
1. Open **Android Studio** and select **Open** -> choose this extracted folder.
2. Wait for Gradle Sync to finish.
3. (Optional for Firebase) Create a free Firebase Spark project at https://console.firebase.google.com, add Android app `com.dustyai.app`, download `google-services.json`, and place it in `app/`.
4. Click **Build -> Build Bundle(s) / APK(s) -> Build APK(s)**.
5. Your installable APK will be generated at `app/build/outputs/apk/debug/app-debug.apk`.
