package com.azer.browser

import android.view.View
import android.view.ViewGroup

class AzerBrowserDownloadLiveListUpdater72(
    private val container: ViewGroup
) {

    fun replaceAll(
        views: List<View>
    ) {
        AzerBrowserDownloadLiveUiThread72.run {
            container.removeAllViews()

            views.forEach { view ->
                container.addView(view)
            }

            container.requestLayout()
            container.invalidate()
        }
    }

    fun clear() {
        AzerBrowserDownloadLiveUiThread72.run {
            container.removeAllViews()
            container.requestLayout()
            container.invalidate()
        }
    }

    fun append(view: View) {
        AzerBrowserDownloadLiveUiThread72.run {
            container.addView(view)
            container.requestLayout()
        }
    }

    fun count(): Int {
        return container.childCount
    }
}
