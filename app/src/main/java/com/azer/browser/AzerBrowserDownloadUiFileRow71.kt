package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout

class AzerBrowserDownloadUiFileRow71(
    private val context: Context
) {

    fun create(
        item: AzerBrowserDownloadUiItem70,
        onOpen: (Long) -> Unit,
        onDelete: (Long) -> Unit
    ): LinearLayout {

        val cardFactory = AzerBrowserDownloadUiCard71(context)
        val textFactory = AzerBrowserDownloadUiText71(context)
        val buttonFactory = AzerBrowserDownloadUiButton71(context)
        val sizeFactory = AzerBrowserDownloadUiSize70()
        val progressFactory = AzerBrowserDownloadUiProgressBar71(context)
        val iconFactory = AzerBrowserDownloadUiFileIcon71()

        val card = cardFactory.create()

        val titleRow = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        titleRow.addView(
            textFactory.create(
                iconFactory.icon(item.mimeType),
                24f
            )
        )

        titleRow.addView(
            textFactory.create(
                item.name,
                16f,
                bold = true
            ),
            LinearLayout.LayoutParams(
                0,
                -2,
                1f
            ).apply {
                leftMargin = 12
            }
        )

        card.addView(titleRow)

        card.addView(
            textFactory.create(
                item.status,
                13f,
                AzerBrowserDownloadTheme71.secondary
            )
        )

        card.addView(
            textFactory.create(
                sizeFactory.display(
                    item.downloadedBytes,
                    item.totalBytes
                ),
                12f,
                AzerBrowserDownloadTheme71.secondary
            )
        )

        if (!item.completed && !item.failed) {
            card.addView(
                progressFactory.create(item.progress),
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    12
                )
            )

            card.addView(
                textFactory.create("${item.progress}%", 12f)
            )
        }

        val actionRow = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }

        if (item.completed) {
            actionRow.addView(
                buttonFactory.create("Aç", onClick = {
                    onOpen(item.id)
                }),
                LinearLayout.LayoutParams(0, -2, 1f)
            )
        }

        actionRow.addView(
            buttonFactory.create(
                "Sil",
                AzerBrowserDownloadTheme71.danger
            ) {
                onDelete(item.id)
            },
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        card.addView(actionRow)

        return card
    }
}
