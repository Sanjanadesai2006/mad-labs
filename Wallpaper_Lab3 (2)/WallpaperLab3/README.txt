ANDROID LAB 3 - CHANGING WALLPAPER APPLICATION

Full Android Studio Java/XML source project, NOT a compiled APK.
Matches Lab 3: a button changes the ACTUAL Android home-screen wallpaper.
There is no image preview inside the app.

Includes:
- Five image resources are included (one.jpg to five.jpg).
- Random choice, avoiding the immediately previous image.
- The first change occurs when Start is tapped; subsequent changes every 30 seconds.
- Prevents duplicate timers and includes Stop.
- SET_WALLPAPER permission is declared.
- Wallpaper operations run on a background worker.

HOW TO RUN
1. Extract WallpaperLab3.zip.
2. Android Studio > File > Open > extracted WallpaperLab3 folder.
3. Sync Gradle. Requires Gradle 8.9, Android Gradle Plugin 8.7.3,
   Android SDK 35 and JDK 17. Gradle/dependencies may download on first sync.
4. Select emulator or Android device and click Run (not Build).
5. Tap CLICK HERE TO CHANGE WALLPAPER, then press Home to see wallpaper.
6. Return to the app after 30 seconds to check the next image.

IMPORTANT: This is a simple classroom demonstration using an Activity timer.
The timer works while the app process remains active; Android can pause/kill
background apps. For guaranteed continuous background wallpaper changes,
a foreground service with a notification would be needed.

The images are included as example wallpaper pictures; replace them with your
own one.jpg, two.jpg, three.jpg, four.jpg, five.jpg if desired.
