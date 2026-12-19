# Architecture

## Principles

- Local-first: everything works on the local Wi-Fi network, with no cloud server and no accounts.
- Simple: one Android app, one language (Kotlin).
- Portable: keep networking and data logic separate from UI so it can be shared with iOS later.

## Code layout

```
app/src/main/java/com/linkora/app/
  MainActivity.kt          entry point, starts and stops discovery
  network/DeviceDiscovery.kt   announces this device, finds others
  ui/theme/Theme.kt        iOS-inspired colors, type, shapes
  ui/components/           LargeTitle, GroupedList, ListRow, ...
  ui/devices/DevicesScreen.kt  the Devices screen
```

## Device discovery (done in v0.1)

Android's Network Service Discovery (mDNS/DNS-SD). Each device registers a `_linkora._tcp.` service named `Linkora <device model>` and listens for others. Found services are resolved one at a time (an Android limitation) and exposed as a list of `NearbyDevice`. Discovery runs only while the app is on screen.

## Document transfer (v0.2)

- The sender opens a direct TCP connection to the receiver's address and port found through discovery.
- The receiver must accept an incoming file before it is saved.
- Files are streamed in chunks, with progress shown on both devices.
- Later: encrypt the connection and verify paired devices.

## Location indicators (v0.4)

To be designed after transfer works. Likely approach: devices share an approximate position or room label with paired devices only, and only while the person has switched sharing on.

## Security to do

- Pairing with a code or QR before any transfer
- Encrypted connections
- Explicit consent for file receiving and location sharing

## Open questions

- How precise should location indicators be (room-level or map position)?
- Maximum file size and supported types for v1?
