
package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout

object AzerBrowserDownloadHistoryErrorViewFactory98 {

    fun create(
        context: Context,
        message: String
    ): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(16, 24, 16, 24)

            addView(
                AzerBrowserDownloadHistoryTextFactory98.create(
                    context,
                    "İndirme geçmişi yüklenemedi",
                    16f,
                    true
                )
            )

            addView(
                AzerBrowserDownloadHistoryTextFactory98.create(
                    context,
                    message,
                    13f
                )
            )
        }
    }
}
