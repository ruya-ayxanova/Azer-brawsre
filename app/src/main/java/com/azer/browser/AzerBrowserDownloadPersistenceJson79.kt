package com.azer.browser

import org.json.JSONArray
import org.json.JSONObject

object AzerBrowserDownloadPersistenceJson79 {

    fun encode(
        snapshot: AzerBrowserDownloadPersistentSnapshot79
    ): String {

        val root = JSONObject()
        root.put("version", snapshot.version)
        root.put("savedAt", snapshot.savedAt)

        val array = JSONArray()

        snapshot.records.forEach { record ->

            val item = JSONObject()

            item.put("id", record.id)
            item.put("url", record.url)
            item.put("fileName", record.fileName)
            item.put("filePath", record.filePath)
            item.put("status", record.status.name)
            item.put("downloadedBytes", record.downloadedBytes)
            item.put("totalBytes", record.totalBytes)
            item.put("etag", record.etag ?: JSONObject.NULL)
            item.put(
                "lastModified",
                record.lastModified ?: JSONObject.NULL
            )
            item.put("createdAt", record.createdAt)
            item.put("updatedAt", record.updatedAt)
            item.put(
                "errorMessage",
                record.errorMessage ?: JSONObject.NULL
            )

            array.put(item)
        }

        root.put("records", array)

        return root.toString(2)
    }

    fun decode(
        json: String
    ): AzerBrowserDownloadPersistentSnapshot79 {

        val root = JSONObject(json)
        val array = root.optJSONArray("records") ?: JSONArray()

        val records = mutableListOf<
                AzerBrowserDownloadPersistentRecord79
                >()

        for (i in 0 until array.length()) {

            val item = array.optJSONObject(i) ?: continue

            val status = try {
                AzerBrowserDownloadPersistentStatus79.valueOf(
                    item.optString("status", "INTERRUPTED")
                )
            } catch (_: Exception) {
                AzerBrowserDownloadPersistentStatus79.INTERRUPTED
            }

            records.add(
                AzerBrowserDownloadPersistentRecord79(
                    id = item.optString("id"),
                    url = item.optString("url"),
                    fileName = item.optString("fileName"),
                    filePath = item.optString("filePath"),
                    status = status,
                    downloadedBytes =
                        item.optLong("downloadedBytes", 0L),
                    totalBytes =
                        item.optLong("totalBytes", -1L),
                    etag = item.optString("etag")
                        .takeUnless { it == "null" || it.isBlank() },
                    lastModified = item.optString("lastModified")
                        .takeUnless { it == "null" || it.isBlank() },
                    createdAt = item.optLong("createdAt", 0L),
                    updatedAt = item.optLong("updatedAt", 0L),
                    errorMessage = item.optString("errorMessage")
                        .takeUnless { it == "null" || it.isBlank() }
                )
            )
        }

        return AzerBrowserDownloadPersistentSnapshot79(
            records = records,
            savedAt = root.optLong("savedAt", 0L),
            version = root.optInt("version", 1)
        )
    }
}
