# Sandwitch - APK Build Instructions

## Current Status
The Sandwitch app source code is complete and ready for compilation. All Java, Android manifest, and resource files are in place.

## Why the APK Needs Proper Compilation

Android APK files require:
1. **Java Bytecode Compilation** - Java source → `.class` files
2. **DEX Conversion** - `.class` files → `classes.dex` (Android format)
3. **Resource Compilation** - XML resources → binary `resources.arsc`
4. **Packaging** - All files + metadata → signed APK
5. **Signing** - Digital certificate for installation

## Three Ways to Build:

### Option 1: Android Studio (Recommended)
1. Download Android Studio from https://developer.android.com/studio
2. Open `/home/sergey/sandwitch` as a project
3. Click **Build → Build Bundle(s) / APK(s) → Build APK(s)**
4. APK appears in `app/build/outputs/apk/debug/`
5. Install: `adb install app/build/outputs/apk/debug/sandwitch-debug-1.0.apk`

### Option 2: Command Line (Gradle)
```bash
cd /home/sergey/sandwitch
export ANDROID_SDK_ROOT=/usr/lib/android-sdk
export ANDROID_HOME=/usr/lib/android-sdk

# Download full Android SDK (if not installed)
# Then run:
./gradlew assembleDebug

# APK is in: app/build/outputs/apk/debug/sandwitch-debug-1.0.apk
```

### Option 3: OnlineAPK Builder (No Local Setup)
1. Zip the project directory
2. Upload to https://www.onlineapkbuilder.com
3. Or use other online Android compilation services

## Current Project Structure

```
sandwitch/
├── app/
│   ├── src/main/
│   │   ├── java/com/sandwitch/
│   │   │   ├── MainActivity.java
│   │   │   ├── model/Machine.java
│   │   │   ├── data/MachineConfig.java
│   │   │   └── network/
│   │   │       ├── WakeOnLanManager.java
│   │   │       ├── SshManager.java
│   │   │       ├── LanDiscovery.java
│   │   │       └── WinRmManager.java
│   │   ├── res/
│   │   │   ├── layout/activity_main.xml
│   │   │   └── values/ (strings, themes)
│   │   └── AndroidManifest.xml
│   ├── build.gradle (Dependencies)
│   └── proguard-rules.pro (Obfuscation)
├── build.gradle (Project config)
├── settings.gradle
├── README.md (Feature documentation)
└── BUILD_MANIFEST.md
```

## Requirements for Full Compilation

**Minimum:**
- Java 8+ (for compilation)
- Android SDK (download ~5GB)
- Android Build Tools 29.0.3
- Gradle 3.6.4+

**Recommended:**
- Android Studio (includes everything)
- 8GB RAM
- 10GB disk space

## Default Machines

After compilation, the app comes pre-configured with:

1. **Linux Server**
   - IP: 192.168.178.130
   - MAC: d4:be:d9:b7:e1:0c
   - User: `user`

2. **Windows PC**
   - IP: 192.168.178.20
   - MAC: 38:F3:AB:8C:8D:79
   - User: `Administrator`

## Next Steps

1. **Choose your build method** (Android Studio recommended)
2. **Install required SDK components**
3. **Run build** (usually one click in Android Studio)
4. **Verify APK** is generated
5. **Install on device**:
   ```bash
   adb install app/build/outputs/apk/debug/sandwitch-debug-1.0.apk
   ```
6. **Grant permissions** when prompted
7. **Configure SSH credentials** (enter actual passwords)
8. **Test functionality**

## Troubleshooting

**"Could not find android.jar"**
- Make sure `ANDROID_SDK_ROOT` is set
- Download Android SDK components via SDK Manager

**"Gradle version mismatch"**
- Use Android Studio which handles versions automatically
- Or install matching Java/Gradle versions

**"Build takes forever"**
- First build is slow (downloads dependencies)
- Subsequent builds are much faster

## Support

All source code is well-commented. Check specific files:
- `WakeOnLanManager.java` - WoL implementation details
- `SshManager.java` - SSH connection logic
- `LanDiscovery.java` - Network scanning
- `MachineConfig.java` - Default machine setup

---

**Recommendation:** Use Android Studio for fastest, easiest build with least setup.
