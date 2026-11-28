package com.azer.browser

interface AzerWebViewObserver52 {

    fun onPageStarted(url: String)

    fun onPageFinished(url: String)

    fun onProgressChanged(progress: Int)

    fun onPageError(url: String, error: String)

    fun onTitleChanged(title: String)
}
