package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.TextView

class AzerBrowserDownloadUiText71(
    private val context: Context
) {
    fun create(
        text: String,
        size: Float = 14f,
        color: Int = AzerBrowserDownloadTheme71.text,
        bold: Boolean = false
    ): TextView {
        return TextView(context).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER_VERTICAL

            if (bold) {
                setTypeface(null, android.graphics.Typeface.BOLD)
            }
        }
    }
}
