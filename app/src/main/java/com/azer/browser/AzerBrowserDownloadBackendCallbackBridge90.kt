package com.azer.browser

class AzerBrowserDownloadBackendCallbackBridge90(
    private val controller: AzerBrowserDownloadBackendController90
) {

    fun create(
        id: String
    ): AzerBrowserDownloadEngineBindingCallback89 {

        return object : AzerBrowserDownloadEngineBindingCallback89 {

            override fun onStarted(id: String) {
                // Görev durumu controller tarafından yönetilir.
            }

            override fun onProgress(
                id: String,
                downloadedBytes: Long,
                totalBytes: Long
            ) {
                // İlerleme bilgisi daha sonra UI katmanına aktarılabilir.
            }

            override fun onCompleted(id: String) {
                // Tamamlanma doğrudan controller completion katmanından yönetilir.
            }

            override fun onFailed(id: String, message: String) {
                // Hata doğrudan controller completion katmanından yönetilir.
            }

            override fun onCancelled(id: String) {
                // İptal doğrudan controller completion katmanından yönetilir.
            }
        }
    }
}
