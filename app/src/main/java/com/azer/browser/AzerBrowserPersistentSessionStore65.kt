package com.azer.browser

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class AzerBrowserPersistentSessionStore65(
    context: Context
) : AzerBrowserSessionStore65 {

    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    override fun save(session: AzerBrowserSessionSnapshot65) {
        val tabsArray = JSONArray()

        session.tabs.forEach { tab ->
            val tabJson = JSONObject()
            tabJson.put("tabId", tab.tabId)
            tabJson.put("url", tab.url)
            tabJson.put("title", tab.title)
            tabJson.put("lastVisited", tab.lastVisited)
            tabJson.put("isPinned", tab.isPinned)
            tabsArray.put(tabJson)
        }

        val root = JSONObject()
        root.put("tabs", tabsArray)
        if (session.activeTabId != null) {
            root.put("activeTabId", session.activeTabId)
        }
        root.put("savedAt", session.savedAt)

        prefs.edit().putString(KEY_SESSION, root.toString()).apply()
    }

    override fun load(): AzerBrowserSessionSnapshot65? {
        val raw = prefs.getString(KEY_SESSION, null) ?: return null

        return try {
            val root = JSONObject(raw)
            val tabsArray = root.getJSONArray("tabs")
            val tabs = mutableListOf<AzerBrowserSessionTab65>()

            for (i in 0 until tabsArray.length()) {
                val tabJson = tabsArray.getJSONObject(i)
                tabs.add(
                    AzerBrowserSessionTab65(
                        tabId = tabJson.getString("tabId"),
                        url = tabJson.getString("url"),
                        title = tabJson.optString("title", ""),
                        lastVisited = tabJson.optLong("lastVisited", 0L),
                        isPinned = tabJson.optBoolean("isPinned", false)
                    )
                )
            }

            val activeTabId = if (root.has("activeTabId") && !root.isNull("activeTabId")) {
                root.getString("activeTabId")
            } else {
                null
            }

            AzerBrowserSessionSnapshot65(
                tabs = tabs,
                activeTabId = activeTabId,
                savedAt = root.optLong("savedAt", 0L)
            )
        } catch (e: Exception) {
            null
        }
    }

    override fun clear() {
        prefs.edit().remove(KEY_SESSION).apply()
    }

    private companion object {
        const val PREFS_NAME = "azer_browser_session_65"
        const val KEY_SESSION = "session_snapshot"
    }
}
