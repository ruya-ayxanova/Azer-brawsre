
package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout

object AzerBrowserDownloadHistoryEmptyViewFactory98 {

    fun create(context: Context): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 48, 24, 48)

            addView(
                AzerBrowserDownloadHistoryTextFactory98.create(
                    context,
                    "Henüz indirme kaydı yok",
                    18f,
                    true
                )
            )

            addView(
                AzerBrowserDownloadHistoryTextFactory98.create(
                    context,
                    "İndirdiğin dosyalar burada görünecek.",
                    13f
                )
            )
        }
    }
}
