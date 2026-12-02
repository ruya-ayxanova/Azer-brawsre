
package com.azer.browser

import android.content.Context
import android.widget.LinearLayout
import android.widget.ScrollView

class AzerBrowserDownloadHistoryScreen98(
    context: Context,
    private val actions: AzerBrowserDownloadHistoryScreenActions98
) : ScrollView(context) {

    private val controller =
        AzerBrowserDownloadHistoryScreenController98(actions)

    private val content = LinearLayout(context).apply {
        orientation = LinearLayout.VERTICAL
    }

    init {
        isFillViewport = true
        addView(
            content,
            LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT
            )
        )
    }

    fun render(state: AzerBrowserDownloadHistoryScreenState98) {
        content.removeAllViews()

        content.addView(
            controller.render(context, state),
            LinearLayout.LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT
            )
        )
    }
}
