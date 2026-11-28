package com.azer.browser

class AzerWebViewRenderMonitor54 {

    private var state =
        AzerWebViewRenderState54.READY

    private var lastEventTime =
        System.currentTimeMillis()

    fun rendering() {
        state = AzerWebViewRenderState54.RENDERING
        lastEventTime = System.currentTimeMillis()
    }

    fun unresponsive() {
        state = AzerWebViewRenderState54.UNRESPONSIVE
        lastEventTime = System.currentTimeMillis()
    }

    fun recovered() {
        state = AzerWebViewRenderState54.RECOVERED
        lastEventTime = System.currentTimeMillis()
    }

    fun failed() {
        state = AzerWebViewRenderState54.FAILED
        lastEventTime = System.currentTimeMillis()
    }

    fun getState(): AzerWebViewRenderState54 {
        return state
    }

    fun getLastEventTime(): Long {
        return lastEventTime
    }

    fun reset() {
        state = AzerWebViewRenderState54.READY
        lastEventTime = System.currentTimeMillis()
    }
}
