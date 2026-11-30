package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout

class AzerBrowserDownloadUiEmpty71(
    private val context: Context
) {
    fun create(): LinearLayout {
        val text = AzerBrowserDownloadUiText71(context)

        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 70, 30, 70)

            addView(
                text.create("↓", 48f, AzerBrowserDownloadTheme71.primary)
            )

            addView(
                text.create(
                    "Henüz indirme yok",
                    18f,
                    bold = true
                )
            )

            addView(
                text.create(
                    "İndirdiğin dosyalar burada görünecek.",
                    14f,
                    AzerBrowserDownloadTheme71.secondary
                )
            )
        }
    }
}
