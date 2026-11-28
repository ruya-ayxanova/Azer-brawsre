package com.azer.browser

data class AzerBrowserTab55(
    val id: String,
    var url: String = "",
    var title: String = "Yeni sekme",
    var isActive: Boolean = false,
    var isLoading: Boolean = false,
    var progress: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
