# Future self-hosted music design

This document is architectural planning, not a feature available in Sublaky 1.2.1.

## Goal

Allow a future Sublaky release to browse and play music from user-configured Subsonic/OpenSubsonic servers, using Navidrome as the reference implementation, without weakening local playback or privacy.

## Proposed boundary

The UI and playback queue should consume a small source-neutral model. A future `MusicSource` boundary could expose capabilities such as library browsing, search, metadata, artwork and playable media references. `LocalMusicSource` would wrap today's MediaStore/SAF repository; `SubsonicMusicSource` would be added only with a complete, tested implementation.

Do not introduce empty interfaces or a network stack before the feature is built. First extract the boundary around real use cases, keeping ExoPlayer/MediaSession as the playback owner and preserving content URIs for local tracks.

## Server configuration and security

- Servers are added explicitly by the user and can be given local aliases.
- Prefer HTTPS and normal certificate validation. Never disable TLS validation globally.
- Plain HTTP may be offered only as an explicit warning-gated option for trusted home networks.
- Store credentials with Android security APIs; never place secrets in logs, analytics, backups or URLs when avoidable.
- Detect server capabilities instead of assuming every Subsonic extension exists.
- Define timeouts, cancellation, retry limits and clear offline/error states.
- Consider Android local-network access requirements for the target SDK in use when implementation begins.
- Support private servers reachable through a user-managed VPN without learning or exporting network details.

## User experience

Local and remote libraries should be visibly distinguishable while sharing search, queue and cassette playback. Remote artwork needs bounded caches; offline behavior may include metadata and explicitly downloaded tracks, subject to storage policy. A failed server must never block the local library.

## Permissions

Version 1.2.1 intentionally has no Internet or connectivity-state permission. Future network permissions should be added only alongside a working feature, explained in release notes and verified in the merged manifest.

## Validation before release

- Navidrome and at least one additional compatible server.
- Capability negotiation and authentication failures.
- HTTPS, opt-in home HTTP and VPN access.
- Search, albums, artists, artwork, streaming and seeking.
- Network changes, timeouts and offline recovery.
- Credential redaction and dependency/privacy audit.
- Regression suite proving local playback still works with no account and no network.

Guiding principle: **Your music. Your server. Your cassette.**
