
package com.azer.browser.ui

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

object HomeScreen {

    fun create(
        context: Context,
        onSearch: (String) -> Unit
    ): LinearLayout {

        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(BrowserTheme.background)
        }

        val title = TextView(context).apply {
            text = "AZER BROWSER"
            textSize = 30f
            setTextColor(BrowserTheme.primary)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(context).apply {
            text = "Hızlı ve kolay internet tarayıcısı"
            textSize = 15f
            setTextColor(BrowserTheme.secondaryText)
            gravity = Gravity.CENTER
        }

        layout.addView(title)

        layout.addView(
            subtitle,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 28
            }
        )

        val sites = listOf(
            "Google" to "https://www.google.com",
            "YouTube" to "https://m.youtube.com",
            "Wikipedia" to "https://www.wikipedia.org"
        )

        sites.forEach { (name, url) ->

            val button = Button(context).apply {
                text = name
                textSize = 16f
                setTextColor(Color.WHITE)
                isAllCaps = false
                backgroundTintList =
                    ColorStateList.valueOf(BrowserTheme.primary)

                setOnClickListener {
                    onSearch(url)
                }
            }

            layout.addView(
                button,
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    54
                ).apply {
                    bottomMargin = 12
                }
            )
        }

        return layout
    }
}
