package com.azer.browser

import android.content.Context
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView

class AzerBrowserDownloadUiLayout71(
    private val context: Context
) {

    data class LayoutResult(
        val root: LinearLayout,
        val content: LinearLayout,
        val list: LinearLayout
    )

    fun create(): LayoutResult {

        val root = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(
                AzerBrowserDownloadTheme71.background
            )
        }

        val scroll = ScrollView(context)

        val content = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
        }

        val list = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
        }

        content.addView(
            list,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        return LayoutResult(root, content, list)
    }

    fun add(
        parent: LinearLayout,
        view: View
    ) {
        parent.addView(view)
    }
}
