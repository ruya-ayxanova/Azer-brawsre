package com.azer.browser

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.Button

class AzerBrowserDownloadUiButton71(
    private val context: Context
) {
    fun create(
        text: String,
        color: Int = AzerBrowserDownloadTheme71.primary,
        onClick: () -> Unit
    ): Button {
        return Button(context).apply {
            this.text = text
            setTextColor(Color.WHITE)
            textSize = 12f

            background = GradientDrawable().apply {
                setColor(color)
                cornerRadius = 18f
            }

            gravity = Gravity.CENTER
            setOnClickListener { onClick() }
        }
    }
}
