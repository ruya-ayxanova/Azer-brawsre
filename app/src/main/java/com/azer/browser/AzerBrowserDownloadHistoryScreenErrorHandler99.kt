
package com.azer.browser

object AzerBrowserDownloadHistoryScreenErrorHandler99 {

    fun message(error: Throwable?): String {
        return when (error) {
            null -> "Bilinmeyen bir hata oluştu"
            is SecurityException -> "Dosya erişim izni bulunamadı"
            is IllegalStateException -> "İndirme geçmişi şu anda kullanılamıyor"
            else -> error.message?.takeIf { it.isNotBlank() }
                ?: "İşlem tamamlanamadı"
        }
    }
}
