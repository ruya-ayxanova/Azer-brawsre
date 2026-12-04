package com.azer.browser

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.widget.EditText

class AzerBrowserDownloadUiSearch71(
    private val context: Context
) {
    fun create(
        onSearch: (String) -> Unit
    ): EditText {
        return EditText(context).apply {
            hint = "İndirilen dosyalarda ara..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 14f
            setSingleLine(true)

            background = GradientDrawable().apply {
                setColor(AzerBrowserDownloadTheme71.card)
                cornerRadius = 22f
            }

            setPadding(22, 12, 22, 12)

            addTextChangedListener(
                object : android.text.TextWatcher {
                    override fun beforeTextChanged(
                        s: CharSequence?,
                        start: Int,
                        count: Int,
                        after: Int
                    ) {}

                    override fun onTextChanged(
                        s: CharSequence?,
                        start: Int,
                        before: Int,
                        count: Int
                    ) {
                        onSearch(s?.toString().orEmpty())
                    }

                    override fun afterTextChanged(
                        s: android.text.Editable?
                    ) {}
                }
            )
        }
    }
}
