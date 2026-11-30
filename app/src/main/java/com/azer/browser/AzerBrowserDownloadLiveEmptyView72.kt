package com.azer.browser

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class AzerBrowserDownloadLiveEmptyView72(
    context: Context
) : LinearLayout(context) {

    private val title = TextView(context)
    private val message = TextView(context)

    init {
        orientation = VERTICAL
        gravity = Gravity.CENTER
        setPadding(32, 48, 32, 48)

        title.textSize = 20f
        title.gravity = Gravity.CENTER

        message.textSize = 14f
        message.gravity = Gravity.CENTER

        addView(title)
        addView(message)

        showNoDownloads()
    }

    fun showNoDownloads() {
        title.text = "Henüz indirme yok"
        message.text = "İndirdiğin dosyalar burada görünecek."
    }

    fun showNoResults() {
        title.text = "Sonuç bulunamadı"
        message.text = "Arama veya filtre kriterlerini değiştir."
    }

    fun showError(text: String) {
        title.text = "Bir hata oluştu"
        message.text = text
    }
}
