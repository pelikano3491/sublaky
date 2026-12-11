package org.sublaky.player

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

internal enum class AppLanguage(val languageTag: String?) {
    SYSTEM(null),
    ENGLISH("en"),
    SPANISH("es")
}

internal fun appLanguageFromTags(languageTags: String?): AppLanguage {
    val primaryTag = languageTags
        ?.split(',')
        ?.firstOrNull()
        ?.trim()
        ?.lowercase()
        .orEmpty()
    return when {
        primaryTag == "en" || primaryTag.startsWith("en-") -> AppLanguage.ENGLISH
        primaryTag == "es" || primaryTag.startsWith("es-") -> AppLanguage.SPANISH
        else -> AppLanguage.SYSTEM
    }
}

internal fun currentAppLanguage(): AppLanguage =
    appLanguageFromTags(AppCompatDelegate.getApplicationLocales().toLanguageTags())

internal fun setAppLanguage(language: AppLanguage) {
    val locales = language.languageTag
        ?.let(LocaleListCompat::forLanguageTags)
        ?: LocaleListCompat.getEmptyLocaleList()
    AppCompatDelegate.setApplicationLocales(locales)
}
