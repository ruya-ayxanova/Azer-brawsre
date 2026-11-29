
package com.azer.browser

import org.json.JSONArray
import org.json.JSONObject

object AzerBrowserSessionJsonEncoder65 {

    fun encode(
        session: AzerBrowserSessionSnapshot65
    ): String {

        val root = JSONObject()
        val tabs = JSONArray()

        session.tabs.forEach { tab ->
            val item = JSONObject()

            item.put("tabId", tab.tabId)
            item.put("url", tab.url)
            item.put("title", tab.title)
            item.put("lastVisited", tab.lastVisited)
            item.put("isPinned", tab.isPinned)

            tabs.put(item)
        }

        root.put("version", 1)
        root.put("tabs", tabs)
        root.put("activeTabId", session.activeTabId)
        root.put("savedAt", session.savedAt)

        return root.toString()
    }
}
