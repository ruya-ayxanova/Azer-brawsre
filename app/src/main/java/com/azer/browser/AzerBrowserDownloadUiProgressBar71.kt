package com.azer.browser

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.widget.ProgressBar

class AzerBrowserDownloadUiProgressBar71(
    private val context: Context
) {
    fun create(progress: Int): ProgressBar {
        return ProgressBar(
            context,
            null,
            android.R.attr.progressBarStyleHorizontal
        ).apply {
            max = 100
            this.progress = progress.coerceIn(0, 100)

            progressDrawable = GradientDrawable().apply {
                setColor(AzerBrowserDownloadTheme71.primary)
                cornerRadius = 8f
            }

            background = GradientDrawable().apply {
                setColor(Color.rgb(65, 70, 78))
                cornerRadius = 8f
            }
        }
    }
}
