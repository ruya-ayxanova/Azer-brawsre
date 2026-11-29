package com.azer.browser

class AzerBrowserTabLifecycleValidator60(
    private val store: AzerBrowserTabLifecycleStore60
) {

    fun canCreate(id: String): Boolean =
        id.isNotBlank() && !store.contains(id)

    fun canActivate(id: String): Boolean =
        store.contains(id)

    fun canClose(id: String): Boolean =
        store.contains(id)

    fun canPause(id: String): Boolean =
        store.contains(id)
}
