package com.azer.browser.ui.bookmarks

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.TextView

object BookmarkButtonFactory {

    fun create(
        context: Context,
        isSaved: Boolean,
        onClick: () -> Unit
    ): View {
        return TextView(context).apply {
            text = if (isSaved) "★" else "☆"
            textSize = 20f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(27, 94, 65))
            setPadding(10, 8, 10, 8)

            background = GradientDrawable().apply {
                setColor(Color.rgb(240, 245, 241))
                cornerRadius = 12f
            }

            setOnClickListener {
                onClick()
            }
        }
    }
}
