package com.azer.browser

class AzerBrowserPageLifecyclePolicy64 {

    fun canStart(
        state: AzerBrowserPageLifecycleState64?
    ): Boolean {
        if (state == null) return true

        return state.lifecycle !=
                AzerBrowserPageLifecycle64.LOADING
    }

    fun canStop(
        state: AzerBrowserPageLifecycleState64?
    ): Boolean {
        return state?.lifecycle ==
                AzerBrowserPageLifecycle64.LOADING
    }

    fun canReload(
        state: AzerBrowserPageLifecycleState64?
    ): Boolean {
        return state != null &&
                state.lifecycle !=
                AzerBrowserPageLifecycle64.STARTING
    }

    fun isTerminal(
        lifecycle: AzerBrowserPageLifecycle64
    ): Boolean {
        return lifecycle == AzerBrowserPageLifecycle64.FINISHED ||
                lifecycle == AzerBrowserPageLifecycle64.FAILED ||
                lifecycle == AzerBrowserPageLifecycle64.STOPPED
    }
}
