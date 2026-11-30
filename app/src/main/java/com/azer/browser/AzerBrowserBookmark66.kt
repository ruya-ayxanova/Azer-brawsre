
package com.azer.browser

data class AzerBrowserBookmark66(
    val id: String,
    val title: String,
    val url: String,
    val folderId: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
)
