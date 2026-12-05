
package com.azer.browser.ui

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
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
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(context).apply {
            text = "Hızlı ve kolay internet tarayıcısı"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)

        layout.addView(
            subtitle,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 32
            }
        )

        val sites = listOf(
            "🌐  Google" to "https://www.google.com",
            "▶  YouTube" to "https://m.youtube.com",
            "📚  Wikipedia" to "https://www.wikipedia.org"
        )

        sites.forEach { (name, url) ->

            val card = TextView(context).apply {
                text = name
                textSize = 18f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD

                background = GradientDrawable().apply {
                    setColor(BrowserTheme.primary)
                    cornerRadius = 18f
                }

                setPadding(12, 12, 12, 12)

                setOnClickListener {
                    onSearch(url)
                }
            }

            layout.addView(
                card,
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    58
                ).apply {
                    bottomMargin = 14
                }
            )
        }

        return layout
    }
}
