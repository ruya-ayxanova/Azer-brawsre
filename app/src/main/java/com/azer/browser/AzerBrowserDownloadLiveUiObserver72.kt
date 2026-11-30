package com.azer.browser

import android.widget.TextView

class AzerBrowserDownloadLiveUiObserver72(
    private val summaryView:
        AzerBrowserDownloadLiveSummaryView72? = null,
    private val statusView:
        TextView? = null,
    private val onFullRefresh:
        (() -> Unit)? = null
) : AzerBrowserDownloadLiveObserver72 {

    override fun onDownloadUiChanged(
        state: AzerBrowserDownloadLiveState72,
        batch: AzerBrowserDownloadLiveUpdateBatch72
    ) {
        AzerBrowserDownloadLiveUiThread72.run {

            summaryView?.update(
                state.totalItems,
                state.visibleItems
            )

            statusView?.text = when {
                state.isRefreshing ->
                    "Güncelleniyor…"

                state.query.isNotBlank() ->
                    "Arama: ${state.query}"

                else ->
                    "Hazır"
            }

            if (batch.fullRefresh) {
                onFullRefresh?.invoke()
            }
        }
    }
}
