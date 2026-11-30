package com.azer.browser

import android.os.Handler
import android.os.Looper

object AzerBrowserDownloadLiveUiThread72 {

    private val handler = Handler(Looper.getMainLooper())

    fun run(action: () -> Unit) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            action()
        } else {
            handler.post(action)
        }
    }

    fun post(action: () -> Unit) {
        handler.post(action)
    }
}
