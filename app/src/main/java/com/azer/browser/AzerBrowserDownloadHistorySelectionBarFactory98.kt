
package com.azer.browser

import android.content.Context
import android.view.ViewGroup
import android.widget.LinearLayout

object AzerBrowserDownloadHistorySelectionBarFactory98 {

    fun create(
        context: Context,
        selectedCount: Int,
        onDeleteSelected: () -> Unit,
        onClearSelection: () -> Unit
    ): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(8, 8, 8, 8)

            addView(
                AzerBrowserDownloadHistoryTextFactory98.create(
                    context,
                    "Seçilen: $selectedCount",
                    14f,
                    true
                ),
                LinearLayout.LayoutParams(0, -2, 1f)
            )

            if (selectedCount > 0) {
                addView(
                    AzerBrowserDownloadHistoryButtonFactory98.create(
                        context,
                        "Sil"
                    ) { onDeleteSelected() }
                )
            }

            addView(
                AzerBrowserDownloadHistoryButtonFactory98.create(
                    context,
                    "Seçimi temizle"
                ) { onClearSelection() }
            )
        }
    }
}
