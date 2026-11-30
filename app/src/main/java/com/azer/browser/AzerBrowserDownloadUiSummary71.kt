package com.azer.browser

import android.content.Context
import android.widget.LinearLayout

class AzerBrowserDownloadUiSummary71(
    private val context: Context
) {

    fun create(
        statistics: AzerBrowserDownloadUiStatistics70
    ): LinearLayout {

        val text = AzerBrowserDownloadUiText71(context)

        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 12, 18, 12)

            addView(
                text.create(
                    "Toplam: ${statistics.total}",
                    15f,
                    bold = true
                )
            )

            addView(
                text.create(
                    "Tamamlanan: ${statistics.completed}",
                    13f,
                    AzerBrowserDownloadTheme71.primary
                )
            )

            addView(
                text.create(
                    "Aktif: ${statistics.downloading}",
                    13f
                )
            )

            addView(
                text.create(
                    "Başarısız: ${statistics.failed}",
                    13f,
                    AzerBrowserDownloadTheme71.danger
                )
            )

            addView(
                text.create(
                    "Toplam dosya boyutu: ${statistics.totalSizeText}",
                    13f,
                    AzerBrowserDownloadTheme71.secondary
                )
            )
        }
    }
}
