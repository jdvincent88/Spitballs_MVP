# Spitballs MVP

Native Android app, written in Kotlin with Jetpack Compose.

| | |
|---|---|
| Package | `com.spitballs.app` |
| minSdk / targetSdk | 26 / 36 |
| Toolchain | Gradle 8.14.3 (wrapper), AGP 8.13.0, Kotlin 2.2.20, JDK 17+ |

## Open in Android Studio

File > Open, then pick this folder. Android Studio writes `local.properties` (the SDK path) itself. That file is git-ignored.

## Build and test from the command line

```sh
./gradlew assembleDebug            # build app/build/outputs/apk/debug/app-debug.apk
./gradlew test                     # JVM unit tests (app/src/test), no device needed
./gradlew connectedAndroidTest     # instrumented tests (app/src/androidTest), needs a device
./gradlew installDebug             # install on the connected device or emulator
```

On Windows, use `gradlew.bat` (or `.\gradlew` in PowerShell).

## Emulator (AVD)

The dev machine has an AVD named `Spitballs_API36` (Pixel 7, Android 16 / API 36, Google APIs, x86_64). To recreate it:

```sh
sdkmanager "emulator" "system-images;android-36;google_apis;x86_64"
avdmanager create avd -n Spitballs_API36 -k "system-images;android-36;google_apis;x86_64" -d pixel_7
emulator -avd Spitballs_API36
```

Or use Android Studio's Device Manager. On a headless first boot you may see a "System UI isn't responding" dialog. Tap **Wait**; the dialog is harmless.

## Physical phone (USB debugging)

1. On the phone, open Settings > About phone and tap **Build number** 7 times to turn on Developer options.
2. Open Settings > System > Developer options and turn on **USB debugging**.
3. Plug the phone in over USB, then accept the "Allow USB debugging?" prompt on the phone.
4. Run `adb devices`. The phone should be listed as `device`, not `unauthorized`.
5. Run `./gradlew installDebug`, or pick the phone as the run target in Android Studio.

On Windows, some phones (non-Pixel) need the maker's USB driver before `adb` can see them.
