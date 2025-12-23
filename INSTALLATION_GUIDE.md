# How to Build and Install Sandwitch APK

## Current APK Status

The current APK (`sandwitch-debug-1.0.apk`) contains:
- ✓ Complete source code
- ✓ Android manifest  
- ✓ Resource files (layouts, strings, themes)
- ✓ Project configuration
- **✗ Compiled DEX bytecode** (requires compilation)

**This APK won't install as-is because Android needs compiled bytecode.**

---

## Three Ways to Build

### Method 1: Android Studio (EASIEST) ⭐ Recommended

**Step 1:** Download Android Studio
- Visit https://developer.android.com/studio
- Install it

**Step 2:** Open Project
- Launch Android Studio
- Click `File → Open`
- Select `/home/sergey/sandwitch`
- Wait for gradle sync (5-10 minutes first time)

**Step 3:** Build APK
- Click `Build` menu
- Select `Build Bundle(s) / APK(s) → Build APK(s)`
- Wait for build to complete

**Step 4:** Install on Device
```bash
adb connect <your_device_ip>  # if wireless
adb install app/build/outputs/apk/debug/sandwitch-debug-1.0.apk
```

**Pros:** Easiest, one-click build, handles everything  
**Cons:** Requires downloading Android Studio (~1-2 GB)  
**Time:** 5-10 minutes (plus 1-2 hours first time setup)

---

### Method 2: Command Line (FASTER for experts)

**Prerequisites:**
```bash
# Install Java 8-17
sudo apt-get install openjdk-11-jdk

# Set environment variables
export ANDROID_SDK_ROOT=/usr/lib/android-sdk
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64
```

**Build:**
```bash
cd /home/sergey/sandwitch
./gradlew assembleDebug
```

**Install:**
```bash
adb install app/build/outputs/apk/debug/sandwitch-debug-1.0.apk
```

**Pros:** Fast, full control, no GUI  
**Cons:** Requires SDK setup, more error-prone  
**Time:** 2-3 minutes per build

---

### Method 3: Online APK Builder (NO SETUP)

**Step 1:** Prepare Source
```bash
cd /home/sergey
zip -r sandwitch.zip sandwitch/
```

**Step 2:** Upload Online
- Visit https://www.onlineapkbuilder.com
- Or https://apkbuilder.online/
- Upload `sandwitch.zip`
- Click "Build"

**Step 3:** Download & Install
```bash
# Download the compiled APK
adb install sandwitch-compiled.apk
```

**Pros:** No local setup needed  
**Cons:** Uploads source to internet, may be slower  
**Time:** 5-10 minutes

---

## Installation on Device

### Using ADB (Recommended)

**Connect Device:**
```bash
# For USB connection
adb devices
adb install app/build/outputs/apk/debug/sandwitch-debug-1.0.apk

# For wireless
adb connect <device_ip>:5555
adb install app/build/outputs/apk/debug/sandwitch-debug-1.0.apk
```

### Manual Installation
1. Transfer APK to device
2. Open file manager on phone
3. Locate APK file
4. Tap to install
5. Allow installation from "Unknown Sources"
6. Grant permissions

---

## Troubleshooting

### "Build Failed - Cannot find android.jar"
**Solution:**
```bash
export ANDROID_SDK_ROOT=/usr/lib/android-sdk
export ANDROID_HOME=/usr/lib/android-sdk
./gradlew assembleDebug
```

### "Gradle version too old"
**Solution:** Use Android Studio instead of command line

### "Permission denied" during install
**Solution:**
```bash
adb root  # if available
adb install -r app/build/outputs/apk/debug/sandwitch-debug-1.0.apk
```

### "Device not found"
**Solution:** 
- Enable USB debugging on phone
- Check: `adb devices`
- Unplug/replug USB

### "App crashes on launch"
- Check logcat: `adb logcat | grep sandwitch`
- Make sure SSH servers are running on target machines
- Verify network connectivity

---

## Project Structure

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
│   │   │   └── values/{strings.xml, themes.xml}
│   │   └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
├── gradlew
├── gradle/ (wrapper configuration)
└── README.md
```

---

## First Run Configuration

After installation, configure default machines:

1. **Linux Server** (comes pre-configured)
   - IP: 192.168.178.130
   - MAC: d4:be:d9:b7:e1:0c
   - SSH User: `user`
   - SSH Password: (configure)

2. **Windows PC** (comes pre-configured)
   - IP: 192.168.178.20
   - MAC: 38:F3:AB:8C:8D:79
   - SSH User: `Administrator`
   - SSH Password: (configure)

### Required Setup on Machines

**Linux:**
```bash
# Ensure SSH is running
sudo systemctl start ssh
sudo systemctl enable ssh

# Enable WoL on network interface
ethtool -s eth0 wol g
```

**Windows:**
```powershell
# Install OpenSSH Server
Add-WindowsCapability -Online -Name OpenSSH.Server~~~~0.0.1.0

# Start service
Start-Service sshd
Set-Service -Name sshd -StartupType 'Automatic'

# Enable WoL in BIOS/UEFI
# (varies by manufacturer)
```

---

## Expected Build Times

| Method | First Build | Subsequent | Total Setup |
|--------|-------------|------------|------------|
| Android Studio | 10-15 min | 2-3 min | 2-3 hours |
| Gradle CLI | 5-10 min | 1-2 min | 30 min |
| Online Builder | 5-10 min | 5-10 min | 5 min |

---

## Next Steps

1. **Choose your build method** (Android Studio recommended)
2. **Follow the steps** for your chosen method
3. **Verify APK** was created
4. **Install on device**
5. **Test connections** to Linux and Windows machines
6. **Report any issues**

---

**Questions?** Check the main README.md for feature documentation!
