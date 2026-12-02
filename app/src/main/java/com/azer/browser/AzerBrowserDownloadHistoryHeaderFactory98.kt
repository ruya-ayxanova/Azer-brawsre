
package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout

object AzerBrowserDownloadHistoryHeaderFactory98 {

    fun create(
        context: Context,
        onRefresh: () -> Unit
    ): LinearLayout {
        val title = AzerBrowserDownloadHistoryTextFactory98.create(
            context,
            "İndirme geçmişi",
            21f,
            true
        )

        val refresh = AzerBrowserDownloadHistoryButtonFactory98.create(
            context,
            "Yenile",
            onRefresh
        )

        return LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(12, 12, 12, 12)

            addView(
                title,
                LinearLayout.LayoutParams(0, -2, 1f)
            )
            addView(refresh)
        }
    }
}
