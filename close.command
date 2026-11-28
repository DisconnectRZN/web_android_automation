echo "Kill processes"
kill $(lsof -ti:4444,4723,4771,4755,4731)
sleep 30s
echo "Shutdown emulators"
xcrun simctl shutdown all
sleep 60s
echo "Erase emulators"
xcrun simctl erase all
sleep 30s
echo "Close terminals"
osascript -e 'tell application "Terminal"' -e 'close (every window whose id ≠ 0)' -e 'end tell'
sleep 10s
