package com.azer.browser

import android.content.Context

object AzerBrowserDownloadNotificationPermissionHelper75 {

    fun canNotify(context: Context): Boolean {
        return AzerBrowserDownloadNotificationPermission75
            .isGranted(context)
    }
}
