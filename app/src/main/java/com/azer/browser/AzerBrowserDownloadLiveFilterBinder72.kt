package com.azer.browser

import android.view.View
import android.widget.Button

class AzerBrowserDownloadLiveFilterBinder72(
    private val buttons: Map<String, Button>,
    private val onFilterChanged: (String) -> Unit
) {

    fun bind() {
        buttons.forEach { (filter, button) ->
            button.setOnClickListener {
                onFilterChanged(filter.uppercase())
                updateSelection(filter)
            }
        }
    }

    fun updateSelection(selected: String) {
        buttons.forEach { (filter, button) ->
            val isSelected =
                filter.equals(selected, ignoreCase = true)

            button.isSelected = isSelected
            button.alpha = if (isSelected) 1.0f else 0.65f
        }
    }

    fun enable(enabled: Boolean) {
        buttons.values.forEach {
            it.isEnabled = enabled
            it.visibility = View.VISIBLE
        }
    }

    fun clearListeners() {
        buttons.values.forEach {
            it.setOnClickListener(null)
        }
    }
}
