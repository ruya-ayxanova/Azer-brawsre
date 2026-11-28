package com.azer.browser

sealed class AzerWebViewPerformanceEvent54 {

    object Started : AzerWebViewPerformanceEvent54()

    data class Progress(
        val value: Int
    ) : AzerWebViewPerformanceEvent54()

    data class Finished(
        val report: AzerWebViewPerformanceReport54
    ) : AzerWebViewPerformanceEvent54()

    object RenderUnresponsive :
        AzerWebViewPerformanceEvent54()

    object RenderRecovered :
        AzerWebViewPerformanceEvent54()

    data class Error(
        val message: String
    ) : AzerWebViewPerformanceEvent54()
}
