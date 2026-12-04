package com.azer.browser

import java.util.UUID

class TabPersistenceRestoreHandler(
    private val manager: TabPersistenceManager
) {

    fun restoreOrCreate(): List<BrowserTab> {

        val restored = manager.restoreTabs()

        if (restored.isNotEmpty()) {
            return restored
        }

        return listOf(
            BrowserTab(
                id = UUID.randomUUID().toString(),
                title = "Yeni sekme",
                url = "",
                isActive = true
            )
        )
    }
}
