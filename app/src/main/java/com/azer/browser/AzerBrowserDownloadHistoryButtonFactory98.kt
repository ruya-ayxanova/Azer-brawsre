
package com.azer.browser

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.widget.Button

object AzerBrowserDownloadHistoryButtonFactory98 {

    fun create(
        context: Context,
        label: String,
        onClick: () -> Unit
    ): Button {
        return Button(context).apply {
            text = label
            textSize = 12f
            isAllCaps = false
            setTextColor(Color.WHITE)

            background = GradientDrawable().apply {
                setColor(AzerBrowserDownloadHistoryColors98.primary)
                cornerRadius = 18f
            }

            setPadding(12, 4, 12, 4)
            setOnClickListener { onClick() }
            layoutParams = android.widget.LinearLayout.LayoutParams(
                ViewGroupLayout.WRAP_CONTENT,
                ViewGroupLayout.WRAP_CONTENT
            )
        }
    }

    private object ViewGroupLayout {
        const val WRAP_CONTENT = -2
    }
}
