
package com.azer.browser

import org.json.JSONObject

object AzerBrowserSessionJsonDecoder65 {

    fun decode(json: String): AzerBrowserSessionSnapshot65? {
        return try {
            val root = JSONObject(json)

            if (root.optInt("version", -1) != 1) {
                return null
            }

            val array = root.optJSONArray("tabs")
                ?: return null

            val tabs = mutableListOf<AzerBrowserSessionTab65>()

            for (i in 0 until array.length()) {
                val item = array.optJSONObject(i) ?: continue

                tabs.add(
                    AzerBrowserSessionTab65(
                        tabId = item.optString("tabId"),
                        url = item.optString("url"),
                        title = item.optString("title"),
                        lastVisited = item.optLong("lastVisited"),
                        isPinned = item.optBoolean("isPinned")
                    )
                )
            }

            val session = AzerBrowserSessionSnapshot65(
                tabs = tabs,
                activeTabId = root.optString("activeTabId")
                    .takeIf { it.isNotBlank() && it != "null" },
                savedAt = root.optLong("savedAt")
            )

            if (!AzerBrowserSessionValidator65.isValidSession(session)) {
                null
            } else {
                AzerBrowserSessionCleaner65.clean(session)
            }

        } catch (e: Exception) {
            null
        }
    }
}
