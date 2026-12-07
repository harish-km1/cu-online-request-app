CU-Online Requests - Android app (WebView wrapper)

Build the APK:
1. Install Android Studio (free): https://developer.android.com/studio
2. Open Android Studio > Open > select this CUOnlineRequest folder. Wait for "Gradle sync" to finish.
3. Menu: Build > Build App Bundle(s) / APK(s) > Build APK(s)
4. Click "locate" in the popup. The file is app/build/outputs/apk/debug/app-debug.apk

For sharing with students, make a signed release APK:
Build > Generate Signed App Bundle / APK > APK > create a new key store (keep the .jks file and passwords safe;
you need the same key for every future update) > release > Create.
Output: app/release/app-release.apk

To change the link the app opens: edit APP_URL in
app/src/main/java/in/christuniversity/online/request/MainActivity.java
