package com.azer.browser

class AzerWebViewMemoryMonitor54 {

    fun capture(): AzerWebViewMemoryInfo54 {
        val runtime = Runtime.getRuntime()

        val used = runtime.totalMemory() - runtime.freeMemory()

        return AzerWebViewMemoryInfo54(
            usedMemory = used,
            maxMemory = runtime.maxMemory()
        )
    }

    fun isMemoryHigh(): Boolean {
        return capture().isHighUsage()
    }
}
