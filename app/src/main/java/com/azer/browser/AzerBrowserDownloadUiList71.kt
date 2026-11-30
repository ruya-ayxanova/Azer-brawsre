package com.azer.browser

import android.content.Context
import android.view.View
import android.widget.LinearLayout

class AzerBrowserDownloadUiList71(
    private val context: Context
) {

    fun create(): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
        }
    }

    fun render(
        container: LinearLayout,
        items: List<AzerBrowserDownloadUiItem70>,
        onOpen: (Long) -> Unit,
        onDelete: (Long) -> Unit
    ) {
        container.removeAllViews()

        if (items.isEmpty()) {
            container.addView(
                AzerBrowserDownloadUiEmpty71(context).create()
            )
            return
        }

        val rowFactory =
            AzerBrowserDownloadUiFileRow71(context)

        items.forEach { item ->
            container.addView(
                rowFactory.create(item, onOpen, onDelete)
            )
        }
    }

    fun addView(
        container: LinearLayout,
        view: View
    ) {
        container.addView(view)
    }
}
