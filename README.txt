TRADE TRACKER - how to make the APK
1. Install Android Studio (free) from developer.android.com/studio
2. File > Open > choose this TradeTracker folder. Wait for Gradle sync to finish.
3. Test: connect your phone (USB debugging on) or use an emulator, press the green Run button.
4. APK: Build > Build Bundle(s) / APK(s) > Build APK(s).
   File: app/build/outputs/apk/debug/app-debug.apk  (copy to phone and install)
App screens = app/src/main/assets/index.html (edit this to change the app).
CSV saves in the phone's Downloads folder. For PDF choose "Save as PDF" in the print screen.

NO ANDROID STUDIO? BUILD ONLINE (free, GitHub)
1. Create a free account at github.com and make a new repository.
2. Upload ALL files of this folder (including the hidden .github folder) to it.
3. Open the Actions tab > Build APK > wait for the green tick (about 5 minutes).
4. Open that run > Artifacts > download TradeTracker-APK, unzip it to get app-debug.apk.

SETTINGS (gear button, top right): Export backup / Import backup (.json), export all trades (CSV), clear all trades.
