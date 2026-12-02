
package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ProgressBar

object AzerBrowserDownloadHistoryLoadingViewFactory98 {

    fun create(context: Context): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(16, 28, 16, 28)

            addView(ProgressBar(context))

            addView(
                AzerBrowserDownloadHistoryTextFactory98.create(
                    context,
                    "İndirme geçmişi yükleniyor...",
                    13f
                )
            )
        }
    }
}
