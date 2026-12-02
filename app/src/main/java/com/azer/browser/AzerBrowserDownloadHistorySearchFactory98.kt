
package com.azer.browser

import android.content.Context
import android.text.Editable
import android.text.TextWatcher
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.widget.EditText

object AzerBrowserDownloadHistorySearchFactory98 {

    fun create(
        context: Context,
        initialText: String,
        onSearch: (String) -> Unit
    ): EditText {
        return EditText(context).apply {
            hint = "Dosya adı veya bağlantı ara"
            textSize = 14f
            setSingleLine(true)
            setTextColor(AzerBrowserDownloadHistoryColors98.text)
            setHintTextColor(AzerBrowserDownloadHistoryColors98.secondaryText)
            setPadding(16, 8, 16, 8)
            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = 16f
                setStroke(1, AzerBrowserDownloadHistoryColors98.divider)
            }

            setText(initialText)

            addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?, start: Int, count: Int, after: Int
                ) {}

                override fun onTextChanged(
                    s: CharSequence?, start: Int, before: Int, count: Int
                ) {
                    onSearch(s?.toString().orEmpty())
                }

                override fun afterTextChanged(s: Editable?) {}
            })
        }
    }
}
