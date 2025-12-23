# Sandwitch - Remote Machine Control Android App

An Android application for controlling Linux and Windows machines remotely using Wake-on-LAN (WoL) and SSH.

## Features

### 1. **Wake-on-LAN (WoL)** - Start Machines
- Send magic packets to wake machines from sleep/shutdown state
- Supports any machine with WoL-enabled network interface
- Automatic broadcast address detection

**How it works:**
- Magic packet: 6 bytes of 0xFF followed by 16 repetitions of the target MAC address
- Sent via UDP broadcast on port 9
- Network broadcast required (same LAN)

### 2. **SSH Shutdown** - Stop Machines
- Execute shutdown commands via SSH
- Supports both Linux and Windows machines
- Password or public key authentication
- Secure encrypted connection

**Linux:** `sudo shutdown -h now`
**Windows:** `shutdown /s /t 30`

### 3. **LAN Discovery**
- Automatic discovery of available machines on local network
- Scans IP range and identifies reachable hosts
- Displays hostname and IP address
- Multi-threaded for fast scanning

### 4. **WinRM Support** (Planning)
- Install OpenSSH Server on Windows via WinRM
- Alternative remote management for Windows
- Manual setup guide provided

## Project Structure

```
sandwitch/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/sandwitch/
│   │   │   │   ├── MainActivity.java
│   │   │   │   └── network/
│   │   │   │       ├── WakeOnLanManager.java
│   │   │   │       ├── SshManager.java
│   │   │   │       ├── LanDiscovery.java
│   │   │   │       └── WinRmManager.java
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml
│   │   │   │   └── values/
│   │   │   │       ├── strings.xml
│   │   │   │       └── themes.xml
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## Dependencies

- **AndroidX** - Android support libraries
- **Jsch** - Java SSH library for remote command execution
- **Material Design** - Modern Android UI components

## Permissions Required

- `INTERNET` - Network communication
- `ACCESS_NETWORK_STATE` - Check network connectivity
- `CHANGE_NETWORK_STATE` - Access network information

## Usage Examples

### Wake-on-LAN
```java
WakeOnLanManager.sendWolPacket(
    "AA:BB:CC:DD:EE:FF",      // MAC address
    "192.168.1.255"             // Broadcast address
);
```

### SSH Shutdown (Linux)
```java
SshManager.shutdownLinux(
    "192.168.1.100",           // Hostname/IP
    "username",                 // SSH username
    "password",                 // SSH password
    null                        // Private key path (optional)
);
```

### SSH Shutdown (Windows)
```java
SshManager.shutdownWindows(
    "192.168.1.101",           // Hostname/IP
    "username",                 // SSH username
    "password",                 // SSH password
    null                        // Private key path (optional)
);
```

### LAN Discovery
```java
String networkBase = "192.168.1";
LanDiscovery.discoverHosts(networkBase, new LanDiscovery.DiscoveryCallback() {
    @Override
    public void onHostFound(String hostname, String ipAddress) {
        System.out.println("Found: " + hostname + " at " + ipAddress);
    }
    
    @Override
    public void onDiscoveryComplete(List<String> foundHosts) {
        System.out.println("Discovery complete. Found " + foundHosts.size() + " hosts");
    }
    
    @Override
    public void onDiscoveryError(String error) {
        System.err.println("Error: " + error);
    }
});
```

## Windows SSH Setup

For Windows machines without SSH installed, follow the guide in `WinRmManager.java::getManualSetupInstructions()`:

**Quick summary:**
1. Open PowerShell as Administrator
2. Install OpenSSH: `Add-WindowsCapability -Online -Name OpenSSH.Server~~~~0.0.1.0`
3. Start service: `Start-Service sshd`
4. Enable on startup: `Set-Service -Name sshd -StartupType 'Automatic'`
5. Configure firewall (if needed)

## Building & Running

```bash
# Build the project
./gradlew build

# Run on emulator/device
./gradlew installDebug
```

## Security Considerations

- Store credentials securely (use Android Keystore)
- Use SSH key authentication instead of passwords when possible
- Validate SSH host keys in production
- Ensure WoL packets are only sent on trusted networks
- Consider VPN for remote network access

## Future Enhancements

- [ ] Credential manager with encrypted storage
- [ ] SSH key generation and management
- [ ] Machine profiles with saved configurations
- [ ] Scheduled shutdown/wake tasks
- [ ] Network activity monitoring
- [ ] Full WinRM implementation
- [ ] Support for other remote protocols

## License

[Add appropriate license]

## Contributing

[Add contribution guidelines]