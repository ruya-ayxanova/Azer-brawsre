package com.azer.browser

import java.io.File
import java.util.Properties

class AzerBrowserDownloadResumeMetadataStore78 {

    fun save(
        file: File,
        metadata: AzerBrowserDownloadResumeMetadata78
    ) {
        val properties = Properties()

        properties.setProperty("url", metadata.url)
        properties.setProperty("fileName", metadata.fileName)
        properties.setProperty(
            "downloadedBytes",
            metadata.downloadedBytes.toString()
        )
        properties.setProperty(
            "totalBytes",
            metadata.totalBytes.toString()
        )

        metadata.etag?.let {
            properties.setProperty("etag", it)
        }

        metadata.lastModified?.let {
            properties.setProperty("lastModified", it)
        }

        file.outputStream().use {
            properties.store(it, "Azer Browser Resume Data")
        }
    }

    fun load(file: File): AzerBrowserDownloadResumeMetadata78? {
        if (!file.exists()) return null

        return try {
            val properties = Properties()

            file.inputStream().use {
                properties.load(it)
            }

            AzerBrowserDownloadResumeMetadata78(
                url = properties.getProperty("url", ""),
                fileName = properties.getProperty("fileName", ""),
                downloadedBytes = properties.getProperty(
                    "downloadedBytes", "0"
                ).toLongOrNull() ?: 0L,
                totalBytes = properties.getProperty(
                    "totalBytes", "-1"
                ).toLongOrNull() ?: -1L,
                etag = properties.getProperty("etag"),
                lastModified = properties.getProperty("lastModified")
            )
        } catch (_: Exception) {
            null
        }
    }

    fun delete(file: File) {
        if (file.exists()) file.delete()
    }
}
