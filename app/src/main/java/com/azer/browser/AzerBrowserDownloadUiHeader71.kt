package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout

class AzerBrowserDownloadUiHeader71(
    private val context: Context
) {
    fun create(
        title: String = "İndirmeler",
        count: Int = 0
    ): LinearLayout {
        val text = AzerBrowserDownloadUiText71(context)

        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(20, 20, 20, 12)

            addView(
                text.create(title, 24f, bold = true)
            )

            addView(
                text.create(
                    "$count fayl",
                    14f,
                    AzerBrowserDownloadTheme71.secondary
                )
            )
        }
    }
}
