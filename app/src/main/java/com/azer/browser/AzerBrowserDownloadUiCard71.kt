package com.azer.browser

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.widget.LinearLayout

class AzerBrowserDownloadUiCard71(
    private val context: Context
) {
    fun create(): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL

            background = GradientDrawable().apply {
                setColor(AzerBrowserDownloadTheme71.card)
                cornerRadius = 24f
            }

            setPadding(18, 18, 18, 18)

            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(12, 8, 12, 8)
            }
        }
    }

    fun add(
        card: LinearLayout,
        view: View,
        spacing: Int = 8
    ) {
        card.addView(
            view,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = spacing
            }
        )
    }
}
