#!/bin/bash
# Sandwitch - Quick GitHub Push
# 
# Before running this:
# 1. Go to https://github.com/new
# 2. Create repo named "sandwitch"
# 3. Do NOT check "Initialize with README"
# 4. Click "Create repository"
# 5. Run this script with your username

set -e

if [ -z "$1" ]; then
    echo "Usage: ./quick-push.sh YOUR_GITHUB_USERNAME"
    echo ""
    echo "Steps:"
    echo "1. Create empty repo: https://github.com/new"
    echo "   - Name: sandwitch"
    echo "   - Don't initialize with README"
    echo ""
    echo "2. Run: ./quick-push.sh YOUR_USERNAME"
    echo ""
    echo "Example:"
    echo "   ./quick-push.sh octocat"
    exit 1
fi

USERNAME="$1"
REPO_URL="https://github.com/$USERNAME/sandwitch.git"

echo "================================"
echo "Pushing Sandwitch to GitHub"
echo "================================"
echo ""
echo "Remote: $REPO_URL"
echo ""

cd "$(dirname "$0")"

# Add remote
git remote add origin "$REPO_URL" 2>/dev/null || git remote set-url origin "$REPO_URL"

# Push
git branch -M main
git push -u origin main

echo ""
echo "================================"
echo "✓ Success!"
echo "================================"
echo ""
echo "Your repo is now at:"
echo "https://github.com/$USERNAME/sandwitch"
echo ""
echo "View it in your browser:"
echo "open https://github.com/$USERNAME/sandwitch"
echo ""
