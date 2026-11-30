package com.azer.browser

import android.os.Handler
import android.os.Looper
import java.util.concurrent.atomic.AtomicBoolean

class AzerBrowserDownloadProgressMonitor74(
    private val query: AzerBrowserDownloadMonitorQuery74,
    private val config: AzerBrowserDownloadMonitorConfig74 =
        AzerBrowserDownloadMonitorConfig74()
) {

    private val scheduler =
        AzerBrowserDownloadMonitorScheduler74()

    private val worker =
        AzerBrowserDownloadMonitorWorker74(query)

    private val eventBus =
        AzerBrowserDownloadMonitorEventBus74()

    private val stateStore =
        AzerBrowserDownloadMonitorStateStore74()

    private val mainHandler =
        Handler(Looper.getMainLooper())

    private val running = AtomicBoolean(false)
    private val loading = AtomicBoolean(false)

    @Volatile
    private var previous =
        emptyList<AzerBrowserDownloadRecord73>()

    private val interval =
        config.normalized().intervalMillis

    private val pollTask = object : Runnable {
        override fun run() {
            if (!running.get()) return

            loadNow()

            if (running.get()) {
                scheduler.schedule(interval, this)
            }
        }
    }

    fun register(listener: AzerBrowserDownloadMonitorListener74) {
        eventBus.register(listener)
    }

    fun unregister(listener: AzerBrowserDownloadMonitorListener74) {
        eventBus.unregister(listener)
    }

    fun start() {
        if (!config.enabled) return
        if (!running.compareAndSet(false, true)) return

        stateStore.update {
            it.copy(running = true, lastError = null)
        }

        eventBus.publish(AzerBrowserDownloadMonitorEvent74.Started)
        loadNow()
        scheduler.schedule(interval, pollTask)
    }

    fun stop() {
        if (!running.compareAndSet(true, false)) return

        scheduler.cancel(pollTask)

        stateStore.update {
            it.copy(running = false, loading = false)
        }

        eventBus.publish(AzerBrowserDownloadMonitorEvent74.Stopped)
    }

    fun refreshNow() {
        if (running.get()) loadNow()
    }

    private fun loadNow() {
        if (!running.get()) return
        if (!loading.compareAndSet(false, true)) return

        stateStore.update {
            it.copy(loading = true)
        }

        worker.execute { result ->
            mainHandler.post {
                loading.set(false)

                if (!running.get()) return@post

                result.fold(
                    onSuccess = { records ->
                        val changes =
                            AzerBrowserDownloadProgressDiff74.compare(
                                previous,
                                records
                            )

                        previous = records

                        val snapshot =
                            AzerBrowserDownloadMonitorSnapshotBuilder74
                                .build(records)

                        stateStore.update {
                            it.copy(
                                loading = false,
                                lastSuccessfulUpdate =
                                    System.currentTimeMillis(),
                                lastError = null,
                                updateCount = it.updateCount + 1
                            )
                        }

                        eventBus.publish(
                            AzerBrowserDownloadMonitorEvent74.SnapshotUpdated(
                                snapshot
                            )
                        )

                        if (changes.isNotEmpty()) {
                            eventBus.publish(
                                AzerBrowserDownloadMonitorEvent74.ProgressChanged(
                                    changes
                                )
                            )
                        }
                    },
                    onFailure = { error ->
                        stateStore.update {
                            it.copy(
                                loading = false,
                                lastError = error.message
                                    ?: "İndirmeler okunamadı"
                            )
                        }

                        eventBus.publish(
                            AzerBrowserDownloadMonitorEvent74.MonitorError(
                                error.message ?: "İndirmeler okunamadı"
                            )
                        )
                    }
                )
            }
        }
    }

    fun state(): AzerBrowserDownloadMonitorState74 {
        return stateStore.get()
    }

    fun close() {
        stop()
        scheduler.cancelAll()
        worker.close()
        eventBus.clear()
    }
}
