
package com.azer.browser

import android.os.Environment

object AzerBrowserDownloadDestination68 {

    fun directory(): String {
        return Environment.DIRECTORY_DOWNLOADS
    }

    fun defaultFileName(): String {
        return "download_file"
    }
}
