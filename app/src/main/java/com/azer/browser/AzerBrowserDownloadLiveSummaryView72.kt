package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class AzerBrowserDownloadLiveSummaryView72(
    context: Context
) : LinearLayout(context) {

    private val textView = TextView(context)

    init {
        orientation = HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        setPadding(16, 12, 16, 12)

        textView.textSize = 14f

        addView(
            textView,
            LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT
            )
        )

        update(0, 0)
    }

    fun update(
        total: Int,
        visible: Int
    ) {
        textView.text = if (total == visible) {
            "İndirmeler: $total"
        } else {
            "İndirmeler: $total · Görünen: $visible"
        }
    }

    fun setRefreshing(refreshing: Boolean) {
        textView.text = if (refreshing) {
            "İndirmeler güncelleniyor…"
        } else {
            textView.text
        }
    }
}
