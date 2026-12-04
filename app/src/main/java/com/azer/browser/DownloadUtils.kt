package com.azer.browser

import android.webkit.URLUtil

object DownloadUtils {

    fun getFileName(url: String, mimeType: String? = null): String {
        return URLUtil.guessFileName(url, null, mimeType)
    }
}
