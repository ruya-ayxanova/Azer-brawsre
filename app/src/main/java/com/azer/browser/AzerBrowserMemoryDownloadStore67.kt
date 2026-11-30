
package com.azer.browser

class AzerBrowserMemoryDownloadStore67 :
    AzerBrowserDownloadStore67 {

    private val items = linkedMapOf<String, AzerBrowserDownloadItem67>()

    override fun getAll(): List<AzerBrowserDownloadItem67> {
        return items.values.toList()
    }

    override fun getById(id: String): AzerBrowserDownloadItem67? {
        return items[id]
    }

    override fun insert(item: AzerBrowserDownloadItem67) {
        require(AzerBrowserDownloadValidator67.isValid(item))
        require(!items.containsKey(item.id))
        items[item.id] = item
    }

    override fun update(item: AzerBrowserDownloadItem67) {
        require(AzerBrowserDownloadValidator67.isValid(item))
        require(items.containsKey(item.id))
        items[item.id] = item
    }

    override fun remove(id: String) {
        items.remove(id)
    }

    override fun clear() {
        items.clear()
    }
}
