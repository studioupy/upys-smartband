# upy's smartband — Android starter 0.1.0

Companion app starter for REDMI Watch 6 Active. It is designed to run alongside Mi Fitness.

## Included in this starter
- Kotlin + Jetpack Compose + Material 3 shell UI.
- Dashboard, Navigation, Device, and Features tabs.
- Android NotificationListenerService that locally detects Google Maps notifications.
- Device profile defaults from the project discussion: REDMI Watch 6 Active, firmware 3.230.201, Android 16.

## Build
1. Open this folder in Android Studio (a recent version supporting Android Gradle Plugin 8.9.1).
2. Install Android SDK Platform 36 and a JDK 17 toolchain.
3. Sync Gradle, then Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Install on the Android 16 phone.
5. Open Navigation > Buka pengaturan and enable notification access for upy's smartband.
6. In Mi Fitness, keep notification mirroring enabled for Google Maps if available.

## Important compatibility boundary
This is a starter source project, not a tested APK. The first milestone detects Google Maps navigation notifications on the phone. It does not claim direct access to the watch's proprietary protocol or guaranteed notification forwarding. Since the app is intentionally used alongside Mi Fitness, the initial watch display depends on Mi Fitness and watch firmware notification support. Direct BLE integration, sensor data, media controls, and watch-face support require device-level testing and protocol/API verification.

## Next milestone
On-device test: start a Google Maps route, confirm a Maps notification appears, and check whether Mi Fitness mirrors it to the watch. Then refine notification parsing and add a live instruction card in the app.

## Build APK with GitHub Actions (without Android Studio)
1. Upload the complete project folder contents to the root of your GitHub repository, including `.github/workflows/android.yml`.
2. Open the repository's **Actions** tab. If prompted, enable workflows.
3. The workflow starts automatically after a push to `main`. You can also choose **Build Android APK** > **Run workflow**.
4. When the run finishes successfully, open that run and download the `upys-smartband-debug-apk` artifact.
5. Extract the ZIP artifact; it contains `app-debug.apk`.

The workflow builds a debug APK. It is suitable for testing and is not a Play Store release build.
