package com.azer.browser

class AzerWebViewCallbackManager53 {

    private var onStart: ((String) -> Unit)? = null
    private var onFinish: ((String) -> Unit)? = null
    private var onProgress: ((Int) -> Unit)? = null
    private var onError: ((String, String) -> Unit)? = null
    private var onTitle: ((String) -> Unit)? = null

    fun setStartCallback(callback: (String) -> Unit) {
        onStart = callback
    }

    fun setFinishCallback(callback: (String) -> Unit) {
        onFinish = callback
    }

    fun setProgressCallback(callback: (Int) -> Unit) {
        onProgress = callback
    }

    fun setErrorCallback(
        callback: (String, String) -> Unit
    ) {
        onError = callback
    }

    fun setTitleCallback(callback: (String) -> Unit) {
        onTitle = callback
    }

    fun start(url: String) {
        onStart?.invoke(url)
    }

    fun finish(url: String) {
        onFinish?.invoke(url)
    }

    fun progress(value: Int) {
        onProgress?.invoke(value.coerceIn(0, 100))
    }

    fun error(url: String, message: String) {
        onError?.invoke(url, message)
    }

    fun title(value: String) {
        onTitle?.invoke(value)
    }

    fun clear() {
        onStart = null
        onFinish = null
        onProgress = null
        onError = null
        onTitle = null
    }
}
