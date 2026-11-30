package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout

class AzerBrowserDownloadUiToolbar71(
    private val context: Context
) {
    fun create(
        onRefresh: () -> Unit,
        onDeleteCompleted: () -> Unit
    ): LinearLayout {

        val row = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val factory = AzerBrowserDownloadUiButton71(context)

        row.addView(
            factory.create("Yenile", onClick = onRefresh),
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        row.addView(
            factory.create(
                "Tamamlananları sil",
                AzerBrowserDownloadTheme71.danger,
                onDeleteCompleted
            ),
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        return row
    }
}
