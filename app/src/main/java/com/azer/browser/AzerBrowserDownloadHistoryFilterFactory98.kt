
package com.azer.browser

import android.content.Context
import android.view.ViewGroup
import android.widget.HorizontalScrollView
import android.widget.LinearLayout

object AzerBrowserDownloadHistoryFilterFactory98 {

    fun create(
        context: Context,
        selected: String,
        onChanged: (String) -> Unit
    ): HorizontalScrollView {
        val categories = listOf(
            "ALL" to "Tümü",
            "ACTIVE" to "Etkin",
            "COMPLETED" to "Tamamlanan",
            "FAILED" to "Hatalı",
            "CANCELLED" to "İptal"
        )

        val row = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        categories.forEach { (key, label) ->
            val button = AzerBrowserDownloadHistoryButtonFactory98.create(
                context,
                if (key == selected) "✓ $label" else label
            ) {
                onChanged(key)
            }

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(4, 4, 4, 4)
            row.addView(button, params)
        }

        return HorizontalScrollView(context).apply {
            isHorizontalScrollBarEnabled = false
            addView(row)
        }
    }
}
