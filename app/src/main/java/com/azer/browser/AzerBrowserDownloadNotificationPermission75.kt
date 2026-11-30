package com.azer.browser

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

object AzerBrowserDownloadNotificationPermission75 {

    fun isGranted(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < 33) return true

        return context.checkSelfPermission(
            Manifest.permission.POST_NOTIFICATIONS
        ) == PackageManager.PERMISSION_GRANTED
    }
}
