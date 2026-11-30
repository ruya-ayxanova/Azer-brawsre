package com.azer.browser

class AzerBrowserDownloadEngine77(
    private val config: AzerBrowserDownloadEngineConfig77 =
        AzerBrowserDownloadEngineConfig77()
) {

    private val registry =
        AzerBrowserDownloadEngineTaskRegistry77()

    private val dispatcher =
        AzerBrowserDownloadEngineDispatcher77(3)

    private val connectionFactory =
        AzerBrowserDownloadEngineConnection77(config)

    private val worker =
        AzerBrowserDownloadEngineWorker77(
            config = config,
            connectionFactory = connectionFactory,
            fileProvider =
                AzerBrowserDownloadEngineFileProvider77(),
            writer =
                AzerBrowserDownloadEngineFileWriter77(),
            cleanup =
                AzerBrowserDownloadEngineCleanup77()
        )

    fun start(
        request: AzerBrowserDownloadEngineRequest77,
        listener: AzerBrowserDownloadEngineListener77
    ): Boolean {

        if (!AzerBrowserDownloadEngineUrlValidator77.isValid(
                request.url
            )
        ) {
            return false
        }

        val task =
            AzerBrowserDownloadEngineTask77(request)

        if (!registry.add(task)) {
            return false
        }

        dispatcher.execute {
            worker.run(task, listener)
        }

        return true
    }

    fun pause(taskId: String): Boolean {
        val task = registry.get(taskId) ?: return false

        if (task.isFinished() || task.isCancelled()) return false

        task.pause()
        return true
    }

    fun resume(taskId: String): Boolean {
        val task = registry.get(taskId) ?: return false

        if (task.isFinished() || task.isCancelled()) return false

        task.resume()
        return true
    }

    fun cancel(taskId: String): Boolean {
        val task = registry.get(taskId) ?: return false

        if (task.isFinished()) return false

        task.cancel()
        task.resume()

        return true
    }

    fun getTask(
        taskId: String
    ): AzerBrowserDownloadEngineTask77? {
        return registry.get(taskId)
    }

    fun getAllTasks(): List<AzerBrowserDownloadEngineTask77> {
        return registry.all()
    }

    fun shutdown() {
        registry.clear()
        dispatcher.shutdown()
    }
}
