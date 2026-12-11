# Sublaky

[![F-Droid](https://img.shields.io/f-droid/v/org.sublaky.player?logo=f-droid&label=F-Droid)](https://f-droid.org/packages/org.sublaky.player/)
[![License: MIT](https://img.shields.io/badge/License-MIT-f0b86c.svg)](LICENSE)

Sublaky is a local-first Android music player built with Kotlin, Jetpack Compose and Media3. It turns an offline music library into an animated cassette player without accounts, ads, analytics or cloud services.

Version 1.2.1 targets Android 8.0 and newer (API 26), compiles against API 36, and provides English and Spanish interfaces with an in-app language selector.

![Sublaky portrait interface](fastlane/metadata/android/en-US/images/phoneScreenshots/1.png)

Install the stable release from [F-Droid](https://f-droid.org/packages/org.sublaky.player/). Release and F-Droid maintenance notes are in [F_DROID.md](F_DROID.md).

## Highlights

- Local playback through MediaStore and user-selected folders.
- Animated cassette, reels and a 32-band PCM spectrum visualizer.
- Walkman, Deck, Desktop and Full-screen layouts for phones and tablets.
- Search, shuffle, seeking, background playback and system media controls.
- MP3-only mode plus optional AAC/M4A, FLAC, OGG, Opus and WAV scanning.
- English fallback, complete Spanish resources and native per-app language handling.
- No `INTERNET`, connectivity, microphone, advertising or tracking permissions.

The spectrum is computed from the audio Sublaky is already decoding. It never records the microphone or audio from other apps. Cassette reels are artistic animation, not a measuring instrument.

## Build and test

Open the project in Android Studio with JDK 17 and Android SDK 36, or run the Gradle wrapper directly:

```powershell
./gradlew.bat testDebugUnitTest lintDebug assembleRelease
```

On macOS or Linux, use `./gradlew` instead. The release task produces an unsigned APK; official distribution builds are signed by their distributor. Never commit signing keys or passwords.

Optional screenshot tests live in `app/src/screenshotTest`. Android Studio can run them with `updateDebugScreenshotTest` for visual review.

## Contributing

Bug reports, translations and focused pull requests are welcome. Read [CONTRIBUTING.md](CONTRIBUTING.md) before changing code, and [TRANSLATING.md](TRANSLATING.md) before adding a language. Verified community contributors are listed in [CONTRIBUTORS.md](CONTRIBUTORS.md).

Changes should preserve the cassette identity, local playback, offline operation, accessibility and F-Droid compatibility. The public direction is described in [ROADMAP.md](ROADMAP.md); the future self-hosted server design is documented in [docs/SELF_HOSTED_DESIGN.md](docs/SELF_HOSTED_DESIGN.md).

## Architecture

- `domain`: track, scan-policy and spectrum logic with JVM tests.
- `data`: MediaStore and Storage Access Framework scanning.
- `playback`: ExoPlayer and `MediaSessionService` ownership.
- `PlayerViewModel`: observable state, preferences, scanning and controller connection.
- `MainActivity`: Compose UI, permissions and folder selection.

The current release remains entirely local. Remote-library support is a future, optional direction and is not included in 1.2.1.

## Privacy

Sublaky does not include telemetry, ads, Firebase, Google Play Services or a network client. It requests only the storage and foreground-playback permissions needed for local music. The merged release manifest is checked during development so transitive dependencies do not silently add connectivity permissions.

## Español

Sublaky es un reproductor local para Android inspirado en los cassettes. Funciona sin cuentas, anuncios, telemetría ni conexión a Internet. La interfaz puede seguir el idioma del sistema o seleccionarse manualmente en inglés o español.

Para compilar, usa JDK 17, Android SDK 36 y `./gradlew.bat testDebugUnitTest lintDebug assembleRelease`. Las contribuciones y traducciones son bienvenidas; consulta [CONTRIBUTING.md](CONTRIBUTING.md) y [TRANSLATING.md](TRANSLATING.md).

## License

Code and original artwork are released under the [MIT License](LICENSE).
