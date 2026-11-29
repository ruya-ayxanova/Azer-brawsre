package com.azer.browser

import android.view.View

class AzerBrowserTabWebViewVisibility61(
    private val store: AzerBrowserTabWebViewBindingStore61
) {

    fun show(tabId: String): Boolean {
        val binding = store.getBinding(tabId) ?: return false

        binding.webView.visibility = View.VISIBLE
        binding.visible = true

        return true
    }

    fun hide(tabId: String): Boolean {
        val binding = store.getBinding(tabId) ?: return false

        binding.webView.visibility = View.GONE
        binding.visible = false

        return true
    }

    fun hideAll() {
        store.all().forEach {
            it.webView.visibility = View.GONE
            it.visible = false
        }
    }
}
