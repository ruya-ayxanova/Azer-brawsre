package com.azer.browser

import android.content.Context
import android.widget.LinearLayout

class AzerBrowserDownloadUiFilterButton71(
    private val context: Context
) {
    fun create(
        onFilter: (AzerBrowserDownloadUiFilter70) -> Unit
    ): LinearLayout {

        val row = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        val buttonFactory = AzerBrowserDownloadUiButton71(context)

        val filters = listOf(
            "Tümü" to AzerBrowserDownloadUiFilter70.ALL,
            "İndiriliyor" to AzerBrowserDownloadUiFilter70.DOWNLOADING,
            "Tamamlandı" to AzerBrowserDownloadUiFilter70.COMPLETED,
            "Hata" to AzerBrowserDownloadUiFilter70.FAILED
        )

        filters.forEach { (label, filter) ->
            val button = buttonFactory.create(label) {
                onFilter(filter)
            }

            row.addView(
                button,
                LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            )
        }

        return row
    }
}
