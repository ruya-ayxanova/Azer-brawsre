package com.azer.browser

import android.content.Context

class TabPersistenceRestoreHandler(
    private val manager: TabPersistenceManager,
    private val context: Context,
    private val listener: BrowserTabListener // gerçek listener tip adını yazın
) {

    fun restoreOrCreate(): List<BrowserTab> {
        val restored = manager.restoreTabs()

        if (restored.isNotEmpty()) {
            return restored
        }

        val tab = BrowserTabFactory.create(context, listener)
        tab.isActive = true // BrowserTab.isActive 'var' olmalı
        return listOf(tab)
    }
}
