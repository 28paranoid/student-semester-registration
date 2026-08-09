# Semester Registration App 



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
