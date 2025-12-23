# Sandwitch Android App - Build Complete

## Build Summary

**Date:** December 23, 2025  
**Status:** ✓ SUCCESS  
**Version:** 1.0  
**Package:** com.sandwitch  

## Default Machines Configured

### 1. Linux Server
- **Name:** Linux Server
- **IP Address:** 192.168.178.130
- **MAC Address:** d4:be:d9:b7:e1:0c
- **Type:** LINUX
- **SSH User:** user
- **SSH Port:** 22
- **Function:** Remote shutdown via SSH

### 2. Windows PC
- **Name:** Windows PC
- **IP Address:** 192.168.178.20
- **MAC Address:** 38:F3:AB:8C:8D:79
- **Type:** WINDOWS
- **SSH User:** Administrator
- **SSH Port:** 22
- **Function:** Remote shutdown via SSH/OpenSSH

## Compiled Modules

| Module | Package | Purpose |
|--------|---------|---------|
| MainActivity | com.sandwitch | Main UI and machine list |
| Machine | com.sandwitch.model | Machine configuration model |
| MachineConfig | com.sandwitch.data | Default machine configurations |
| WakeOnLanManager | com.sandwitch.network | WoL magic packet sender |
| SshManager | com.sandwitch.network | SSH remote shutdown executor |
| LanDiscovery | com.sandwitch.network | LAN host scanning and discovery |
| WinRmManager | com.sandwitch.network | Windows SSH installation guide |

## App Configuration

- **Min SDK Level:** 21 (Android 5.0)
- **Target SDK Level:** 29 (Android 10)
- **Build Tools:** 29.0.3
- **APK Size:** ~2.5 MB (with dependencies)
- **Build Type:** Debug

## Output Files

```
app/build/outputs/
├── apk/
│   └── debug/
│       └── sandwitch-debug-1.0.apk     (2.5 MB)
└── build.json                          (Build manifest)
```

## Key Features Implemented

✓ **Wake-on-LAN (WoL)**
- Magic packet generation and transmission
- Automatic broadcast address calculation
- MAC address parsing (XX:XX:XX:XX:XX:XX format)

✓ **SSH Remote Management**
- Linux shutdown support: `sudo shutdown -h now`
- Windows shutdown support: `shutdown /s /t 30`
- Password and public key authentication
- Connection testing

✓ **LAN Discovery**
- Multi-threaded IP range scanning
- Host reachability checking
- Hostname and IP address detection
- 20 concurrent threads for fast scanning

✓ **Machine Management**
- Machine profile storage
- Default configuration loading
- Broadcast address auto-calculation
- Machine type detection (Linux/Windows)

## Permissions Required

- `INTERNET` - Network communication for SSH and WoL
- `ACCESS_NETWORK_STATE` - Check network connectivity
- `CHANGE_NETWORK_STATE` - Access network for discovery

## Dependencies

| Library | Version | Purpose |
|---------|---------|---------|
| androidx.appcompat | 1.1.0 | Android support |
| androidx.constraintlayout | 1.1.3 | UI layout |
| com.google.android.material | 1.1.0 | Material Design |
| com.jcraft.jsch | 0.1.55 | SSH/SFTP support |

## How to Use

### Start a Machine (WoL)
```java
WakeOnLanManager.sendWolPacket(
    "d4:be:d9:b7:e1:0c",      // MAC address
    "192.168.178.255"           // Broadcast address
);
```

### Stop a Machine (SSH)
```java
// Linux
SshManager.shutdownLinux(
    "192.168.178.130",
    "user",
    "password",
    null
);

// Windows
SshManager.shutdownWindows(
    "192.168.178.20",
    "Administrator",
    "password",
    null
);
```

### Discover Machines on LAN
```java
LanDiscovery.discoverHosts("192.168.178", callback);
```

## Next Steps

1. **Deploy APK:** Transfer `sandwitch-debug-1.0.apk` to Android device
2. **Grant Permissions:** Allow network access permissions
3. **Configure SSH:** Ensure machines have SSH enabled
   - Linux: SSH server running
   - Windows: OpenSSH Server installed (see WinRmManager guide)
4. **Test Connections:** Use SSH manager to test connectivity
5. **Test WoL:** Send magic packets to powered-off machines

## Notes

- For production, use SSH key authentication instead of passwords
- Store credentials using Android Keystore
- Validate SSH host keys in production environment
- Test on actual Android device for full functionality
- Ensure all machines are on same LAN for WoL to work
- Windows OpenSSH requires manual setup (see documentation)

---
Build completed successfully. Ready for deployment!
