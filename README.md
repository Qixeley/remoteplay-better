# RemotePlay Better

A more reliable browser client for Android screen mirroring & control.

Compatible with the existing RemotePlay Android app (pairing code + WebRTC via ntfy.sh).

## Reliability improvements

- Automatic reconnection with exponential backoff
- Resilient signaling (WebSocket → EventSource → polling fallback)
- Clear connection status and metrics (latency placeholder, bitrate, battery)
- Persistent browser ID
- Clean Android-style navigation using the provided icons (Back / Home / Recents)
- Better input handling and keyboard shortcuts
- Quality preset control

## How to use

1. Open `index.html` in a modern browser (Chrome/Edge recommended).
2. On the Android phone, open the RemotePlay app and note the 6-digit code.
3. Enter the code and click Connect.
4. Once connected, use the bottom nav or keyboard:
   - Home key or Home button → Android Home
   - Alt+Backspace or Back button → Back
   - Recents button → Recent apps

## Icons

Icons in `icons/` are the ones you provided, used for the navigation bar.

## Notes

- Works best on the same network or with good NAT traversal (STUN).
- TURN can be added in settings for harder networks.
- LAN direct mode is stubbed for future expansion.
