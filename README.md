# Linkora

A smart hub app for every mobile device in the house / office. Links all kinds of tablets and smartphones to each other for in-app document transmission and location indicators.

## Status

Early development. Android first, iOS (with home screen support) later.

**v0.1 (this commit):** the app opens, shows an Apple-style "Devices" screen, and lists other Linkora devices found on the same Wi-Fi network.

## Tech stack

- Kotlin + Jetpack Compose
- Local Wi-Fi only, using Android network service discovery (no server, no accounts)
- Custom iOS-inspired theme, see [docs/DESIGN.md](docs/DESIGN.md)
- Built in the cloud with GitHub Actions, so no PC is needed

## Getting the app on your device

1. Push to `main` (or open the **Actions** tab and run **Build APK**).
2. When the run finishes, open it and download the `linkora-debug-apk` artifact.
3. Unzip it, copy `app-debug.apk` to your Android device and install it (allow installs from your file manager when asked).
4. Install it on two devices on the same Wi-Fi to see them find each other.

## Roadmap

1. **v0.1** Discover nearby devices and list them
2. **v0.2** Send one file between two devices
3. **v0.3** Device pairing and trust
4. **v0.4** Location indicators
5. **Later** iOS app and home screen widgets

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Design guide](docs/DESIGN.md)

## License

MIT, see [LICENSE](LICENSE).
