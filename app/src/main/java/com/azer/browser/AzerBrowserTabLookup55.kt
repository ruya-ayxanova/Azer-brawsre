package com.azer.browser

class AzerBrowserTabLookup55(
    private val collection: AzerBrowserTabCollection55
) {

    fun findByUrl(url: String): AzerBrowserTab55? {
        return collection.getAll()
            .find { it.url == url }
    }

    fun findByTitle(title: String): AzerBrowserTab55? {
        return collection.getAll()
            .find { it.title.equals(title, true) }
    }

    fun exists(id: String): Boolean {
        return collection.get(id) != null
    }
}
