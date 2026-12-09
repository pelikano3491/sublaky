# Translating Sublaky

Sublaky uses standard Android string resources. English is the base and fallback language in `app/src/main/res/values/strings.xml`; Spanish is in `app/src/main/res/values-es/strings.xml`.

## Add a language

1. Copy the base resource into the correct Android locale folder, for example `values-fr` or `values-ar`.
2. Translate the text after each resource name without renaming keys.
3. Preserve placeholders exactly: `%1$s`, `%d`, line breaks and escaped punctuation.
4. Keep every required plural quantity for the target language. Android Lint reports missing forms.
5. Add the locale tag to `app/src/main/res/xml/locales_config.xml` only after the translation is complete and reviewed.
6. Add the language's native name to the selector only when the locale is ready to ship.

Do not translate `Sublaky`, file extensions, technical identifiers or artist/album metadata. Prefer natural musical terminology over literal machine translation. Keep labels concise enough for phone layouts and provide meaningful accessibility descriptions.

## French and Arabic

French and Arabic are community goals, not currently shipped languages. Arabic requires an additional RTL review. Use logical start/end alignment, test mixed Arabic and Latin metadata, and preserve the physical direction of transport controls and cassette artwork when mirroring would change their meaning.

## Verification

Run:

```powershell
./gradlew.bat testDebugUnitTest lintDebug assembleRelease
```

Then review the app in portrait and landscape, with large font size and long track names. Test the system language, manual selection, returning to system default and an unsupported system language (which must fall back to English). Pseudolocales and an RTL locale are strongly recommended before shipping.

## Contribution and credit

Open a focused pull request, identify the locale and native-language reviewer, and state which layouts were tested. Translators whose completed work is integrated will be credited in [CONTRIBUTORS.md](CONTRIBUTORS.md) and the relevant release notes.
