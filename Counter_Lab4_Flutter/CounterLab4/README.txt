ANDROID LAB 4 - COUNTER APPLICATION (FLUTTER)

This is a Flutter/Dart Android Studio project, matching the supplied
Counter -Flutter.docx and purple-button screenshot.

REQUIREMENTS:
- Flutter SDK installed and Flutter + Dart plugins in Android Studio.
- Android SDK, emulator, JDK 17.
- Gradle 8.9 and Android Gradle Plugin 8.7.3.

HOW TO OPEN:
1. Extract CounterLab4.zip.
2. Open Android Studio > File > Open > select CounterLab4 folder.
3. Ensure Flutter SDK path is configured in Android Studio settings.
4. Open Android Studio terminal inside CounterLab4 and run:
   flutter pub get
5. If Android Studio reports missing Gradle wrapper files or local.properties,
   run: flutter create --platforms=android .
   This regenerates platform bootstrap files for your installed Flutter SDK.
6. Select the Pixel emulator, then click Run on lib/main.dart.

BEHAVIOR:
- Initially shows Counter Value.
- START displays 1 immediately and increases once every second.
- STOP freezes the current count.
- START again resets to 1 (same behavior as supplied program).

This source ZIP has been structurally checked but not built or emulator-tested
because Flutter SDK is unavailable in the creation environment.
