#!/bin/bash
# Push Sandwitch to GitHub
# This script sets up remote and pushes code to GitHub

set -e

REPO_NAME="sandwitch"
GITHUB_USER="$1"  # Pass as: ./push-to-github.sh YOUR_GITHUB_USERNAME

if [ -z "$GITHUB_USER" ]; then
    echo "Usage: ./push-to-github.sh YOUR_GITHUB_USERNAME"
    echo ""
    echo "Steps:"
    echo "1. Create empty repo on GitHub: https://github.com/new"
    echo "   - Repository name: sandwitch"
    echo "   - Description: Android app for controlling Linux/Windows machines via WoL and SSH"
    echo "   - Do NOT initialize with README (we have one)"
    echo ""
    echo "2. Run this script with your GitHub username:"
    echo "   ./push-to-github.sh YOUR_USERNAME"
    exit 1
fi

REMOTE_URL="https://github.com/$GITHUB_USER/sandwitch.git"

echo "Setting up remote: $REMOTE_URL"
git remote add origin "$REMOTE_URL" 2>/dev/null || git remote set-url origin "$REMOTE_URL"

echo "Pushing to GitHub..."
git branch -M main
git push -u origin main

echo ""
echo "✓ Successfully pushed to: $REMOTE_URL"
echo ""
echo "Repository is now available at:"
echo "https://github.com/$GITHUB_USER/sandwitch"
