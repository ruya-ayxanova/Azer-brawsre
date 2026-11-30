package com.azer.browser

class AzerBrowserDownloadHistoryStatsCalculator69 {

    fun calculate(
        items: List<AzerBrowserDownloadHistoryItem69>
    ): AzerBrowserDownloadHistoryStats69 {

        return AzerBrowserDownloadHistoryStats69(
            total = items.size,
            completed = items.count { it.isCompleted },
            running = items.count { it.isRunning },
            failed = items.count { it.isFailed },
            totalBytes = items.sumOf {
                it.totalBytes.coerceAtLeast(0)
            },
            completedBytes = items
                .filter { it.isCompleted }
                .sumOf { it.totalBytes.coerceAtLeast(0) }
        )
    }
}
