package com.azer.browser

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText

class AzerBrowserDownloadLiveSearchBinder72(
    private val editText: EditText,
    private val onQueryChanged: (String) -> Unit
) {

    private var watcher: TextWatcher? = null

    fun bind() {
        unbind()

        val newWatcher = object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) = Unit

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                onQueryChanged(s?.toString().orEmpty())
            }

            override fun afterTextChanged(
                s: Editable?
            ) = Unit
        }

        watcher = newWatcher
        editText.addTextChangedListener(newWatcher)
    }

    fun setQuery(value: String) {
        if (editText.text.toString() != value) {
            editText.setText(value)
            editText.setSelection(editText.text.length)
        }
    }

    fun unbind() {
        watcher?.let {
            editText.removeTextChangedListener(it)
        }
        watcher = null
    }
}
