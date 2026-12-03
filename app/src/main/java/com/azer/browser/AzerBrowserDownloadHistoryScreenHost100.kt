
package com.azer.browser

import android.content.Context
import android.view.ViewGroup
import android.widget.FrameLayout

class AzerBrowserDownloadHistoryScreenHost100(
    context: Context,
    private val launcher: AzerBrowserDownloadHistoryScreenLauncher100
) : FrameLayout(context) {

    init {
        addView(
            launcher.view,
            LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )
    }

    fun openHistory() {
        launcher.launch()
    }

    fun refreshHistory() {
        launcher.refresh()
    }
}
