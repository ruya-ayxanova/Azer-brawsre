package com.azer.browser

data class AzerWebViewMemoryInfo54(
    val usedMemory: Long,
    val maxMemory: Long,
    val timestamp: Long = System.currentTimeMillis()
) {
    fun usagePercent(): Int {
        if (maxMemory <= 0) return 0
        return ((usedMemory * 100) / maxMemory)
            .toInt()
            .coerceIn(0, 100)
    }

    fun isHighUsage(): Boolean {
        return usagePercent() >= 85
    }
}
