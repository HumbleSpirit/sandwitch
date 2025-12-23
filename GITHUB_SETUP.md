# GitHub Setup Guide

## Quick Setup (5 minutes)

### Step 1: Create Repository on GitHub

1. Go to https://github.com/new
2. Fill in:
   - **Repository name**: `sandwitch`
   - **Description**: `Android app for controlling Linux/Windows machines via Wake-on-LAN and SSH`
   - **Visibility**: Public (or Private if you prefer)
   - **Do NOT check**: "Initialize this repository with a README" (we already have one)
   - Click **Create repository**

### Step 2: Push Code to GitHub

After creating the repo, GitHub will show you push instructions. Use:

```bash
cd /home/sergey/sandwitch
git remote add origin https://github.com/YOUR_USERNAME/sandwitch.git
git branch -M main
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

### Alternative: Use the Helper Script

```bash
cd /home/sergey/sandwitch
./push-to-github.sh YOUR_USERNAME
```

## Verify Push

Check your repository on GitHub:
```
https://github.com/YOUR_USERNAME/sandwitch
```

You should see:
- All source files (app/src/main/java/...)
- All documentation files (README.md, BUILD_STATUS.md, etc.)
- Build configuration (build.gradle, settings.gradle, local.properties)
- 30 files total

## What's in the Repository

```
sandwitch/
├── README.md                           # Feature overview & usage
├── BUILD_STATUS.md                     # Current build status & solutions
├── IMMEDIATE_ACTION.md                 # Next steps guide
├── INDEX.md                            # Project navigation
├── QUICK_START.txt                     # Quick reference
├── APK_BUILD_GUIDE.md                  # Build instructions
├── INSTALLATION_GUIDE.md               # Installation steps
├── BUILD_MANIFEST.md                   # Build system details
│
├── app/
│   ├── build.gradle                   # App-level build config
│   ├── proguard-rules.pro             # Code obfuscation rules
│   └── src/main/
│       ├── java/com/sandwitch/
│       │   ├── MainActivity.java       # Main UI activity
│       │   ├── data/MachineConfig.java # Default machines
│       │   ├── model/Machine.java      # Device model
│       │   └── network/
│       │       ├── WakeOnLanManager.java   # WoL implementation
│       │       ├── SshManager.java        # SSH control
│       │       ├── LanDiscovery.java      # Network scanning
│       │       └── WinRmManager.java      # Windows notes
│       └── res/
│           ├── layout/activity_main.xml
│           ├── values/strings.xml
│           └── values/themes.xml
│
├── build.gradle                        # Root build config
├── settings.gradle                     # Module configuration
├── gradle.properties                   # Gradle settings
├── local.properties                    # Local SDK path
├── gradlew & gradlew.bat              # Gradle wrappers
│
├── docker-compose.yml                  # Docker build config
├── build-apk.sh                        # Build script
└── .gitignore                          # Git ignore rules
```

## Contributing (Optional)

If you want to contribute or continue development:

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/sandwitch.git
cd sandwitch

# Create a feature branch
git checkout -b feature/new-feature

# Make changes, then commit
git add .
git commit -m "Add: New feature description"

# Push to GitHub
git push origin feature/new-feature

# Create Pull Request on GitHub
```

## GitHub Actions (Automatic Builds)

To enable automatic APK builds on every push, create `.github/workflows/build.yml`:

```yaml
name: Build APK
on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      
      - name: Setup Android SDK
        uses: android-actions/setup-android@v2
        
      - name: Build APK
        run: |
          chmod +x ./gradlew
          ./gradlew assembleDebug
      
      - name: Upload APK
        uses: actions/upload-artifact@v3
        with:
          name: app-debug
          path: app/build/outputs/apk/debug/
```

This will automatically build your APK whenever you push to GitHub!

## Releases (Optional)

To create a release with APK download:

1. Build APK locally: `./gradlew assembleDebug`
2. Go to GitHub Releases: https://github.com/YOUR_USERNAME/sandwitch/releases
3. Click **Draft a new release**
4. Fill in:
   - Tag: `v1.0.0`
   - Release title: `Sandwitch v1.0.0 - Initial Release`
   - Description: (copy from README.md)
5. Upload **app/build/outputs/apk/debug/app-debug.apk**
6. Click **Publish release**

Users can then download the APK directly!

## Troubleshooting

**"fatal: remote origin already exists"**
```bash
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/sandwitch.git
```

**"Permission denied (publickey)"**
- Set up SSH key: https://github.com/settings/keys
- Or use HTTPS with personal access token

**"branch main set up to track origin/main"**
- This is normal, just means push was successful!

## Support

- For build issues: See BUILD_STATUS.md
- For features: See README.md
- For next steps: See IMMEDIATE_ACTION.md

---

Repository is ready for collaboration and distribution!
