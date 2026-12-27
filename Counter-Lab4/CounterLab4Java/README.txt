LAB 4: COUNTER APPLICATION (JAVA + XML, NO FLUTTER OR DART)

The code follows the supplied Java Thread + Handler + Message example.
Corrections: prevent duplicate threads, stop promptly, ignore stale messages,
stop threads on Activity destruction, and use the main-thread Handler.

HOW TO RUN:
1. Extract CounterLab4Java.zip.
2. Android Studio > File > Open > select the CounterLab4Java folder.
3. Sync Gradle. Requires Android SDK 35, JDK 17, and Gradle 8.9.
4. Select Pixel emulator and click Run (not Build).
5. START displays 1 immediately and increases once every second.
6. STOP freezes the number. START again resets the counter to 1.

The user-supplied example imports EdgeToEdge and AppCompatActivity; this project
uses the built-in Activity class instead, avoiding extra AndroidX dependencies
while preserving the same Thread/Handler behavior and view IDs.

This is a source project, not an APK. ZIP structure validated; no Android
SDK/Gradle emulator build available in the creation environment.
