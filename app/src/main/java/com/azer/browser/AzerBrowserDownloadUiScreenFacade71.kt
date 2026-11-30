package com.azer.browser

import android.content.Context
import android.view.View

class AzerBrowserDownloadUiScreenFacade71(
    private val context: Context
) {

    private val controller =
        AzerBrowserDownloadUiScreenController71(context)

    fun create(
        onOpen: (Long) -> Unit,
        onDelete: (Long) -> Unit
    ): View {
        return controller.createScreen(
            onOpen = onOpen,
            onDelete = onDelete
        )
    }

    fun refresh() =
        controller.refresh()

    fun getItems() =
        controller.currentItems()

    fun getFilter() =
        controller.currentFilter()

    fun delete(id: Long) =
        controller.delete(id)

    fun open(id: Long) =
        controller.open(id)
}
