package com.azer.browser.ui

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

object SettingsScreen {

    fun create(
        context: Context,
        onThemeChanged: () -> Unit = {}
    ): LinearLayout {

        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 20, 20, 20)
            setBackgroundColor(BrowserTheme.background)
        }

        fun addText(
            value: String,
            size: Float,
            color: Int,
            bold: Boolean = false
        ): TextView {
            return TextView(context).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER_VERTICAL
                if (bold) typeface = Typeface.DEFAULT_BOLD
                setPadding(12, 12, 12, 12)
            }
        }

        val title = addText("Ayarlar", 30f, BrowserTheme.text, true)
        layout.addView(title)

        layout.addView(
            addText("Görünüm ve Temalar", 21f, BrowserTheme.primary, true)
        )

        val night = TextView(context).apply {
            text = if (BrowserTheme.nightMode) {
                "☀  Gece Modu: Açık"
            } else {
                "🌙  Gece Modu: Kapalı"
            }
            textSize = 20f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(12, 16, 12, 16)
            background = GradientDrawable().apply {
                setColor(BrowserTheme.primary)
                cornerRadius = 16f
            }
            setOnClickListener {
                BrowserTheme.setNightMode(
                    context,
                    !BrowserTheme.nightMode
                )
                onThemeChanged()
            }
        }

        layout.addView(
            night,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                58
            ).apply {
                bottomMargin = 16
            }
        )

        layout.addView(
            addText("6 Farklı Tema", 21f, BrowserTheme.text, true)
        )

        BrowserTheme.themeNames.forEachIndexed { index, name ->

            val selected = BrowserTheme.selectedTheme == index

            val item = TextView(context).apply {
                text = if (selected) "✓  $name" else "    $name"
                textSize = 19f
                setTextColor(BrowserTheme.text)
                gravity = Gravity.CENTER_VERTICAL
                setPadding(16, 12, 16, 12)
                background = GradientDrawable().apply {
                    setColor(BrowserTheme.surface)
                    cornerRadius = 14f
                    setStroke(
                        if (selected) 3 else 1,
                        if (selected) BrowserTheme.primary
                        else BrowserTheme.divider
                    )
                }

                setOnClickListener {
                    BrowserTheme.setTheme(context, index)
                    onThemeChanged()
                }
            }

            layout.addView(
                item,
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    54
                ).apply {
                    bottomMargin = 9
                }
            )
        }

        layout.addView(
            addText("Diğer Ayarlar", 21f, BrowserTheme.primary, true)
        )

        val vpn = addText("VPN", 19f, BrowserTheme.text)
        vpn.setOnClickListener {
            Toast.makeText(
                context,
                "VPN bağlantısı sonraki aşamada tamamlanacak.",
                Toast.LENGTH_LONG
            ).show()
        }
        layout.addView(vpn)

        val language = addText("Dil: Türkçe", 19f, BrowserTheme.text)
        language.setOnClickListener {
            Toast.makeText(
                context,
                "Çoklu dil desteği sonraki aşamada eklenecek.",
                Toast.LENGTH_SHORT
            ).show()
        }
        layout.addView(language)

        val privacy = addText("Gizlilik Bilgisi", 19f, BrowserTheme.text)
        privacy.setOnClickListener {
            Toast.makeText(
                context,
                "Gizlilik ayarları geliştiriliyor.",
                Toast.LENGTH_SHORT
            ).show()
        }
        layout.addView(privacy)

        layout.addView(
            addText(
                "Azer Browser — Sürüm 1.0",
                16f,
                BrowserTheme.secondaryText
            )
        )

        return layout
    }
}
