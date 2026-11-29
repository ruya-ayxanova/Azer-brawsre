
package com.azer.browser

object AzerBrowserSessionJsonStorage65 {

    fun saveToJson(
        session: AzerBrowserSessionSnapshot65
    ): String? {
        return try {
            if (!AzerBrowserSessionValidator65.isValidSession(session)) {
                return null
            }

            AzerBrowserSessionJsonEncoder65.encode(
                AzerBrowserSessionCleaner65.clean(session)
            )
        } catch (e: Exception) {
            null
        }
    }

    fun restoreFromJson(
        json: String
    ): AzerBrowserSessionSnapshot65? {
        if (json.isBlank()) return null

        return AzerBrowserSessionJsonDecoder65.decode(json)
    }
}
