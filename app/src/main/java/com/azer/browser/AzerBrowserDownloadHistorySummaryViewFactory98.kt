
package com.azer.browser

import android.content.Context
import android.widget.LinearLayout

object AzerBrowserDownloadHistorySummaryViewFactory98 {

    fun create(
        context: Context,
        summary: AzerBrowserDownloadHistorySummary97?
    ): LinearLayout {
        val values = summary ?: AzerBrowserDownloadHistorySummary97(
            total = 0,
            active = 0,
            completed = 0,
            failed = 0,
            cancelled = 0
        )

        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 8, 12, 8)

            addView(
                AzerBrowserDownloadHistoryTextFactory98.create(
                    context,
                    "Toplam: ${values.total}    Etkin: ${values.active}",
                    14f,
                    true
                )
            )

            addView(
                AzerBrowserDownloadHistoryTextFactory98.create(
                    context,
                    "Tamamlanan: ${values.completed}    Hatalı: ${values.failed}    İptal: ${values.cancelled}",
                    12f
                )
            )
        }
    }
}
