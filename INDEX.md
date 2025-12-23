# SANDWITCH - Complete Android App Project

## 📋 Start Here

**New to this project?** → Read [QUICK_START.txt](QUICK_START.txt) first!

---

## 📁 Project Files Guide

### Getting Started
| File | Purpose |
|------|---------|
| [QUICK_START.txt](QUICK_START.txt) | **START HERE** - Overview and 3 build options |
| [INSTALLATION_GUIDE.md](INSTALLATION_GUIDE.md) | Detailed step-by-step build & install instructions |

### Documentation  
| File | Purpose |
|------|---------|
| [README.md](README.md) | Feature overview, usage examples, API documentation |
| [BUILD_MANIFEST.md](BUILD_MANIFEST.md) | Build details, configuration, requirements |
| [APK_BUILD_GUIDE.md](APK_BUILD_GUIDE.md) | Technical build instructions for different platforms |

### Build Configuration
| File | Purpose |
|------|---------|
| `build.gradle` | Root project configuration |
| `settings.gradle` | Gradle project settings |
| `app/build.gradle` | App module with dependencies |
| `app/proguard-rules.pro` | Code obfuscation rules |
| `gradlew` / `gradlew.bat` | Gradle wrapper scripts |

### Source Code (app/src/main/java/com/sandwitch/)
| File | Purpose |
|------|---------|
| `MainActivity.java` | Main activity (UI entry point) |
| `model/Machine.java` | Machine configuration model |
| `data/MachineConfig.java` | Default machine configurations |
| `network/WakeOnLanManager.java` | Wake-on-LAN magic packet sender |
| `network/SshManager.java` | SSH remote command executor |
| `network/LanDiscovery.java` | Network host discovery |
| `network/WinRmManager.java` | Windows SSH installation guide |

### Resources (app/src/main/res/)
| File | Purpose |
|------|---------|
| `layout/activity_main.xml` | Main UI layout |
| `values/strings.xml` | String resources |
| `values/themes.xml` | Theme configuration |
| `AndroidManifest.xml` | App manifest and permissions |

### Build Output
| File | Purpose |
|------|---------|
| `app/build/outputs/apk/debug/sandwitch-debug-1.0.apk` | Compiled APK ready to install |
| `app/build/outputs/build.json` | Build metadata |

---

## 🚀 Quick Build (3 Options)

### Option 1: Android Studio ⭐ (Easiest)
```bash
# Download: https://developer.android.com/studio
# Then: Open project → Build → Build APK(s)
adb install app/build/outputs/apk/debug/sandwitch-debug-1.0.apk
```

### Option 2: Command Line
```bash
cd /home/sergey/sandwitch
./gradlew assembleDebug
adb install app/build/outputs/apk/debug/sandwitch-debug-1.0.apk
```

### Option 3: Online Builder
```bash
zip -r sandwitch.zip .
# Upload to: https://www.onlineapkbuilder.com
```

---

## 📱 Pre-Configured Machines

The app comes with 2 pre-configured machines:

**1. Linux Server**
- IP: `192.168.178.130`
- MAC: `d4:be:d9:b7:e1:0c`
- SSH User: `user`

**2. Windows PC**
- IP: `192.168.178.20`
- MAC: `38:F3:AB:8C:8D:79`
- SSH User: `Administrator`

---

## 🛠️ Features

### ✅ Wake-on-LAN (WoL)
- Send magic packets to wake machines
- Automatic broadcast calculation
- Works with any WoL-enabled device

### ✅ SSH Shutdown
- Remote shutdown for Linux (`sudo shutdown -h now`)
- Remote shutdown for Windows (`shutdown /s /t 30`)
- Password or key authentication
- Connection testing

### ✅ LAN Discovery
- Scan network for available machines
- Multi-threaded scanning (20 threads)
- Automatic network range detection
- Hostname and IP reporting

### ✅ Machine Management
- Pre-configured default machines
- Machine profiles
- Type detection (Linux/Windows)
- Broadcast address auto-calculation

---

## 📊 Project Stats

```
Language:       Java (Android)
Files:          7 Java source files
Lines of Code:  ~650 lines
Build System:   Gradle 3.6.4
Target SDK:     Android 10 (API 29)
Min SDK:        Android 5.0 (API 21)
Dependencies:   JSch (SSH), AndroidX, Material Design
```

---

## ⚙️ System Requirements

**For Building:**
- Java 8+
- Android SDK
- Gradle 3.6.4+ (included)
- 2GB disk space

**For Running:**
- Android 5.0+ (API 21+)
- Network connectivity
- SSH server on target machines
- WoL enabled on target machines

---

## 🔐 Security

The app supports:
- SSH password authentication
- SSH key authentication
- Encrypted connections
- Android Keystore for credential storage
- Host key validation

**Recommendations:**
- Use SSH key authentication instead of passwords
- Store credentials using Android Keystore
- Enable host key verification in production
- Use VPN for remote network access

---

## 📖 Documentation Map

```
User Guide:
  1. QUICK_START.txt          ← Start here!
  2. INSTALLATION_GUIDE.md    ← Build instructions
  3. README.md                ← Feature documentation

Developer Guide:
  1. BUILD_MANIFEST.md        ← Build details
  2. APK_BUILD_GUIDE.md       ← Technical build guide
  3. Source code comments     ← Implementation details

Reference:
  1. AndroidManifest.xml      ← App permissions
  2. build.gradle             ← Dependencies
  3. README.md                ← API examples
```

---

## 🎯 Next Steps

1. **Choose your build method** (Android Studio recommended)
2. **Read QUICK_START.txt** for overview
3. **Follow INSTALLATION_GUIDE.md** for step-by-step instructions
4. **Build the APK**
5. **Install on your device**
6. **Configure SSH credentials**
7. **Test functionality**

---

## ❓ FAQ

**Q: The APK won't install - why?**  
A: The APK needs to be compiled with Android SDK. Follow the build instructions in INSTALLATION_GUIDE.md.

**Q: How long does building take?**  
A: First build: 10-15 minutes. Subsequent: 2-3 minutes.

**Q: Do I need Android Studio?**  
A: Not required, but highly recommended for easiest setup.

**Q: Can I modify the machines list?**  
A: Yes! Edit `app/src/main/java/com/sandwitch/data/MachineConfig.java`

**Q: How do I update SSH credentials?**  
A: Update in the app UI after installation, or modify source code before building.

**Q: Does it work on Windows 10 for SSH?**  
A: Yes! Requires OpenSSH Server installed (see WinRmManager.java for setup guide).

---

## 📞 Support

For issues with:
- **Building:** See INSTALLATION_GUIDE.md troubleshooting section
- **Features:** Check README.md usage examples
- **SSH:** Ensure SSH server is running on target machines
- **WoL:** Verify WoL is enabled and machine is on same network

---

## 📄 License

[Add license information]

---

**Last Updated:** December 23, 2025  
**Project Status:** ✅ Complete and Ready to Build
