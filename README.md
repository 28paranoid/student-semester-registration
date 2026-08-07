# Semester Registration App — Full Runnable Project

This is a **complete Android project** (unlike the earlier zip which was source
files only). It has the Gradle wrapper, build scripts, manifest, and everything
needed to build from the terminal with no Android Studio wizard required.

## Before you run anything

**You must have the Android SDK installed on your machine.** The easiest way
to get that is installing Android Studio once (even if you never open it
again after this) — it installs the SDK for you.
Get it at: https://developer.android.com/studio

## 1. Point the project at your SDK
Open `local.properties` in this folder and set `sdk.dir` to your actual SDK path:

- **Windows:** `sdk.dir=C\:\\Users\\YourName\\AppData\\Local\\Android\\Sdk`
- **macOS:** `sdk.dir=/Users/YourName/Library/Android/sdk`
- **Linux:** `sdk.dir=/home/YourName/Android/Sdk`

(Not sure where yours is? In Android Studio: Settings → Languages & Frameworks
→ Android SDK — the path is shown at the top.)

## 2. Build it
From **inside this project folder** (the one containing `gradlew.bat`):

**Windows (PowerShell or cmd):**
```
.\gradlew.bat assembleDebug
```

**macOS/Linux:**
```
./gradlew assembleDebug
```

First run will download Gradle 8.7 itself (~120MB) — that's normal, it only
happens once and gets cached.

This produces: `app\build\outputs\apk\debug\app-debug.apk`

## 3. Get a device running
**Emulator:**
```
emulator -list-avds
emulator -avd YOUR_AVD_NAME
```
(If you have none yet, create one via Android Studio's Device Manager once,
or via `avdmanager` — see the SDK's `cmdline-tools`.)

**Physical phone:** enable Developer Options + USB debugging, plug in via USB,
confirm with:
```
adb devices
```

## 4. Install and launch
```
.\gradlew.bat installDebug
adb shell am start -n com.yourname.semesterreg/.MainActivity
```
(macOS/Linux: use `./gradlew installDebug` instead)

## Iterating from here
Once set up, your loop after each code change is just:
```
.\gradlew.bat installDebug ; adb shell am start -n com.yourname.semesterreg/.MainActivity
```

## If the build fails
Paste me the actual error text from the terminal — Gradle errors are usually
very specific (missing SDK component, wrong SDK path, etc.) and easy to fix
once I see the real message.
