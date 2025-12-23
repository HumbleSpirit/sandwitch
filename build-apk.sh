#!/bin/bash
# Sandwitch APK Build Script
# This script attempts to build the APK using available tools

set -e

export JAVA_HOME=/usr/lib/jvm/java-8-openjdk-amd64
export ANDROID_SDK_ROOT=/usr/lib/android-sdk
export PATH=$JAVA_HOME/bin:$PATH

cd /home/sergey/sandwitch

echo "=== Sandwitch APK Build Script ==="
echo "Java: $(java -version 2>&1 | head -1)"
echo "SDK: $ANDROID_SDK_ROOT"
echo ""

# Check prerequisites
if [ ! -f "$JAVA_HOME/bin/java" ]; then
    echo "ERROR: Java 8 not found at $JAVA_HOME"
    exit 1
fi

if [ ! -d "$ANDROID_SDK_ROOT" ]; then
    echo "ERROR: Android SDK not found at $ANDROID_SDK_ROOT"
    exit 1
fi

echo "Attempting build with Gradle 7.0..."
if [ -f "/tmp/gradle-7.0/bin/gradle" ]; then
    /tmp/gradle-7.0/bin/gradle assembleDebug --no-daemon -x lintVitalRelease
elif [ -f "/tmp/gradle-5.6.4/bin/gradle" ]; then
    echo "Gradle 7.0 not found, using Gradle 5.6.4..."
    /tmp/gradle-5.6.4/bin/gradle assembleDebug --no-daemon
else
    echo "ERROR: No compatible Gradle version found"
    echo "Please install Gradle 5.6.4 or 7.0"
    exit 1
fi

echo ""
if [ -f "app/build/outputs/apk/debug/app-debug.apk" ]; then
    echo "SUCCESS! APK created at:"
    ls -lh app/build/outputs/apk/debug/*.apk
else
    echo "Build completed but no APK found"
    exit 1
fi
