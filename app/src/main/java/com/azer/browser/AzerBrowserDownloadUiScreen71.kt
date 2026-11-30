package com.azer.browser

import android.content.Context
import android.widget.LinearLayout

class AzerBrowserDownloadUiScreen71(
    private val context: Context
) {

    private val layoutFactory =
        AzerBrowserDownloadUiLayout71(context)

    private val headerFactory =
        AzerBrowserDownloadUiHeader71(context)

    private val searchFactory =
        AzerBrowserDownloadUiSearch71(context)

    private val filterFactory =
        AzerBrowserDownloadUiFilterButton71(context)

    private val toolbarFactory =
        AzerBrowserDownloadUiToolbar71(context)

    private val listFactory =
        AzerBrowserDownloadUiList71(context)

    private val summaryFactory =
        AzerBrowserDownloadUiSummary71(context)

    fun create(
        items: List<AzerBrowserDownloadUiItem70>,
        statistics: AzerBrowserDownloadUiStatistics70,
        onSearch: (String) -> Unit,
        onFilter: (AzerBrowserDownloadUiFilter70) -> Unit,
        onRefresh: () -> Unit,
        onDeleteCompleted: () -> Unit,
        onOpen: (Long) -> Unit,
        onDelete: (Long) -> Unit
    ): LinearLayout {

        val layout = layoutFactory.create()
        val content = layout.content

        content.addView(
            headerFactory.create(
                count = items.size
            )
        )

        content.addView(
            summaryFactory.create(statistics)
        )

        content.addView(
            searchFactory.create(onSearch)
        )

        content.addView(
            filterFactory.create(onFilter)
        )

        content.addView(
            toolbarFactory.create(
                onRefresh,
                onDeleteCompleted
            )
        )

        listFactory.render(
            layout.list,
            items,
            onOpen,
            onDelete
        )

        return layout.root
    }
}
