package com.azer.browser

import android.os.Handler
import android.os.Looper

class AzerBrowserDownloadMonitorScheduler74 {

    private val handler = Handler(Looper.getMainLooper())

    fun schedule(
        delayMillis: Long,
        task: Runnable
    ) {
        handler.postDelayed(task, delayMillis)
    }

    fun cancel(task: Runnable) {
        handler.removeCallbacks(task)
    }

    fun cancelAll() {
        handler.removeCallbacksAndMessages(null)
    }
}
