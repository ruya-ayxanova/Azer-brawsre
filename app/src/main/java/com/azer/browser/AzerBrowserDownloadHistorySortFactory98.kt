
package com.azer.browser

import android.content.Context
import android.widget.LinearLayout

object AzerBrowserDownloadHistorySortFactory98 {

    fun create(
        context: Context,
        selected: String,
        onChanged: (String) -> Unit
    ): LinearLayout {
        val row = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(8, 4, 8, 4)
        }

        row.addView(
            AzerBrowserDownloadHistoryTextFactory98.create(
                context,
                "Sıralama:",
                13f,
                true
            )
        )

        val options = listOf(
            "NEWEST" to "En yeni",
            "OLDEST" to "En eski",
            "NAME_ASC" to "İsim"
        )

        options.forEach { (key, label) ->
            row.addView(
                AzerBrowserDownloadHistoryButtonFactory98.create(
                    context,
                    if (key == selected) "✓ $label" else label
                ) {
                    onChanged(key)
                }
            )
        }

        return row
    }
}
