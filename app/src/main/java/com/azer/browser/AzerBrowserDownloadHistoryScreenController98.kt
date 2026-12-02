
package com.azer.browser

import android.content.Context
import android.view.ViewGroup
import android.widget.LinearLayout

class AzerBrowserDownloadHistoryScreenController98(
    private val actions: AzerBrowserDownloadHistoryScreenActions98
) {

    fun render(
        context: Context,
        state: AzerBrowserDownloadHistoryScreenState98
    ): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 8, 8, 8)
            setBackgroundColor(AzerBrowserDownloadHistoryColors98.background)

            addView(
                AzerBrowserDownloadHistoryHeaderFactory98.create(
                    context,
                    actions::onRefresh
                )
            )

            addView(
                AzerBrowserDownloadHistorySummaryViewFactory98.create(
                    context,
                    state.summary
                )
            )

            addView(
                AzerBrowserDownloadHistorySearchFactory98.create(
                    context,
                    state.searchText,
                    actions::onSearch
                ),
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            )

            addView(
                AzerBrowserDownloadHistoryFilterFactory98.create(
                    context,
                    state.category,
                    actions::onCategoryChanged
                )
            )

            addView(
                AzerBrowserDownloadHistorySortFactory98.create(
                    context,
                    state.sortOrder,
                    actions::onSortChanged
                )
            )

            addView(
                AzerBrowserDownloadHistorySelectionBarFactory98.create(
                    context,
                    state.selectedIds.size,
                    {
                        state.selectedIds.forEach(actions::onDelete)
                    },
                    {
                        actions.onClearSelection()
                    }
                )
            )

            when {
                state.loading -> addView(
                    AzerBrowserDownloadHistoryLoadingViewFactory98.create(context)
                )

                state.error != null -> addView(
                    AzerBrowserDownloadHistoryErrorViewFactory98.create(
                        context,
                        state.error
                    )
                )

                state.items.isEmpty() -> addView(
                    AzerBrowserDownloadHistoryEmptyViewFactory98.create(context)
                )

                else -> addView(
                    AzerBrowserDownloadHistoryListViewFactory98.create(
                        context,
                        state.items,
                        state.selectedIds,
                        actions::onSelect,
                        actions::onDelete
                    )
                )
            }
        }
    }
}
