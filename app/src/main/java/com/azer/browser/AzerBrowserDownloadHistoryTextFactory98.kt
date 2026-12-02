
package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.TextView

object AzerBrowserDownloadHistoryTextFactory98 {

    fun create(
        context: Context,
        text: String,
        size: Float = 14f,
        bold: Boolean = false
    ): TextView {
        return TextView(context).apply {
            this.text = text
            textSize = size
            setTextColor(AzerBrowserDownloadHistoryColors98.text)
            gravity = Gravity.CENTER_VERTICAL

            if (bold) {
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            setPadding(8, 6, 8, 6)
        }
    }
}
