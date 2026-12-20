# Contributing to Sublaky

Thank you for helping this little cassette player grow.

## Before opening a change

1. Search existing issues and pull requests.
2. Open an issue for broad redesigns, new network features or dependency changes.
3. Keep each pull request focused and explain the user-visible result.
4. Do not include music, proprietary artwork, credentials, signing files or generated build output.

## Development setup

Use JDK 17, Android SDK 36 and the repository Gradle wrapper. Before submitting, run:

```powershell
./gradlew.bat testDebugUnitTest lintDebug assembleRelease
```

Linux and macOS contributors should use `./gradlew`. Report any warnings or tests that could not be executed. A successful unsigned release build is not a signed production release.

## Project values

- Keep local music fully functional without an account or server.
- Do not add telemetry, advertising, trackers or hidden connections.
- Request only permissions used by an implemented feature.
- Preserve cassette animation, visual modes, accessibility and responsive layouts.
- Prefer small, reversible changes over unrelated refactors.
- Keep dependencies compatible with free-software distribution and F-Droid builds.

## Pull requests

Describe the problem, approach and verification. Include screenshots for visual changes and tests for logic when practical. Confirm behavior on the oldest supported Android version or state clearly when that testing is pending.

Translation changes should follow [TRANSLATING.md](TRANSLATING.md). Changes to playback should cover play/pause, seeking, next/previous, background playback and media controls. Language changes must not clear the queue or reset playback.

Maintainers review authorship, licensing, privacy, build reproducibility, F-Droid compatibility and visual consistency before integration. Community work remains credited to its contributors.

## Security and privacy reports

Do not post real credentials, private server addresses or personal media. For ordinary permission or privacy bugs, open a GitHub issue with reproducible details and the Android version involved.
