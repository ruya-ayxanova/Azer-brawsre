
package com.azer.browser

data class BrowserTab(
    val id: String,
    var title: String,
    var url: String,
    var isActive: Boolean = false,
    var isLoading: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    var lastAccessedAt: Long = System.currentTimeMillis()
)
