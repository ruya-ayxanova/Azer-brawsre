package com.azer.browser

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.view.ViewGroup
import android.widget.LinearLayout

object AzerBrowserDownloadHistoryItemViewFactory98 {

    fun create(
        context: Context,
        item: AzerBrowserDownloadUiItem96,
        selected: Boolean,
        onSelect: () -> Unit,
        onDelete: () -> Unit
    ): LinearLayout {
        val card = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 10, 12, 10)
            background = GradientDrawable().apply {
                setColor(
                    if (selected) AzerBrowserDownloadHistoryColors98.selected
                    else AzerBrowserDownloadHistoryColors98.surface
                )
                cornerRadius = 14f
                setStroke(
                    1,
                    AzerBrowserDownloadHistoryColors98.divider
                )
            }
            isClickable = true
            setOnClickListener { onSelect() }
        }

        card.addView(
            AzerBrowserDownloadHistoryTextFactory98.create(
                context,
                item.fileName,
                15f,
                true
            )
        )

        card.addView(
            AzerBrowserDownloadHistoryTextFactory98.create(
                context,
                item.status.toString(),
                12f
            )
        )

        card.addView(
            AzerBrowserDownloadHistoryTextFactory98.create(
                context,
                item.url,
                11f
            )
        )

        card.addView(
            AzerBrowserDownloadHistoryTextFactory98.create(
                context,
                "${AzerBrowserDownloadHistoryByteFormatter98.format(item.downloadedBytes)} / " +
                    AzerBrowserDownloadHistoryByteFormatter98.format(item.totalBytes),
                12f
            )
        )

        val deleteButton = AzerBrowserDownloadHistoryButtonFactory98.create(
            context,
            "Kaydı sil",
            onDelete
        )

        card.addView(
            deleteButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        return card
    }
}
