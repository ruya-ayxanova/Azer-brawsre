
package com.azer.browser

import android.content.Context
import android.view.ViewGroup
import android.widget.LinearLayout

object AzerBrowserDownloadHistoryListViewFactory98 {

    fun create(
        context: Context,
        items: List<AzerBrowserDownloadUiItem96>,
        selectedIds: Set<String>,
        onSelect: (String) -> Unit,
        onDelete: (String) -> Unit
    ): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 8, 8, 16)

            items.forEach { item ->
                val itemView =
                    AzerBrowserDownloadHistoryItemViewFactory98.create(
                        context = context,
                        item = item,
                        selected = selectedIds.contains(item.id),
                        onSelect = { onSelect(item.id) },
                        onDelete = { onDelete(item.id) }
                    )

                val params = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(0, 5, 0, 5)
                addView(itemView, params)
            }
        }
    }
}
