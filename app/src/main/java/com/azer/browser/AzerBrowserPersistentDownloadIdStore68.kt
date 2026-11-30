
package com.azer.browser

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class AzerBrowserPersistentDownloadIdStore68(
    context: Context
) : AzerBrowserDownloadIdStore68 {

    private val prefs = context.applicationContext
        .getSharedPreferences(
            "azer_download_ids_68",
            Context.MODE_PRIVATE
        )

    private val lock = Any()

    override fun save(mapping: AzerBrowserDownloadIdMapping68) {
        synchronized(lock) {
            val list = getAll()
                .filterNot { it.browserId == mapping.browserId }

            val updated = list + mapping
            val array = JSONArray()

            updated.forEach {
                val item = JSONObject()
                item.put("browserId", it.browserId)
                item.put("systemId", it.systemId)
                item.put("fileName", it.fileName)
                item.put("createdAt", it.createdAt)
                array.put(item)
            }

            check(prefs.edit().putString("mappings", array.toString()).commit())
        }
    }

    override fun getByBrowserId(
        browserId: String
    ): AzerBrowserDownloadIdMapping68? {
        return getAll().find { it.browserId == browserId }
    }

    override fun getBySystemId(
        systemId: Long
    ): AzerBrowserDownloadIdMapping68? {
        return getAll().find { it.systemId == systemId }
    }

    override fun getAll(): List<AzerBrowserDownloadIdMapping68> {
        val json = prefs.getString("mappings", null) ?: return emptyList()

        return try {
            val array = JSONArray(json)
            val result = mutableListOf<AzerBrowserDownloadIdMapping68>()

            for (i in 0 until array.length()) {
                val item = array.optJSONObject(i) ?: continue

                result.add(
                    AzerBrowserDownloadIdMapping68(
                        browserId = item.optString("browserId"),
                        systemId = item.optLong("systemId"),
                        fileName = item.optString("fileName"),
                        createdAt = item.optLong("createdAt")
                    )
                )
            }

            result.filter {
                it.browserId.isNotBlank() && it.systemId >= 0
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    override fun remove(browserId: String) {
        synchronized(lock) {
            val updated = getAll().filterNot {
                it.browserId == browserId
            }

            val array = JSONArray()

            updated.forEach {
                val item = JSONObject()
                item.put("browserId", it.browserId)
                item.put("systemId", it.systemId)
                item.put("fileName", it.fileName)
                item.put("createdAt", it.createdAt)
                array.put(item)
            }

            prefs.edit().putString("mappings", array.toString()).apply()
        }
    }

    override fun clear() {
        prefs.edit().remove("mappings").apply()
    }
}
