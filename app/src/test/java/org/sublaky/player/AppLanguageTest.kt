package org.sublaky.player

import org.junit.Assert.assertEquals
import org.junit.Test

class AppLanguageTest {
    @Test
    fun resolvesSupportedLanguageTags() {
        assertEquals(AppLanguage.ENGLISH, appLanguageFromTags("en"))
        assertEquals(AppLanguage.ENGLISH, appLanguageFromTags("en-US"))
        assertEquals(AppLanguage.SPANISH, appLanguageFromTags("es"))
        assertEquals(AppLanguage.SPANISH, appLanguageFromTags("es-PA"))
    }

    @Test
    fun usesSystemDefaultForEmptyOrUnsupportedTags() {
        assertEquals(AppLanguage.SYSTEM, appLanguageFromTags(null))
        assertEquals(AppLanguage.SYSTEM, appLanguageFromTags(""))
        assertEquals(AppLanguage.SYSTEM, appLanguageFromTags("fr"))
    }

    @Test
    fun resolvesOnlyThePrimaryApplicationLocale() {
        assertEquals(AppLanguage.SPANISH, appLanguageFromTags("es-ES,en-US"))
    }
}
