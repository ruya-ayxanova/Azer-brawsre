package com.azer.browser

import java.io.File
import java.util.UUID

class AzerBrowserDownloadResumeManager78(
    directory: File,
    config: AzerBrowserDownloadResumeConfig78 =
        AzerBrowserDownloadResumeConfig78()
) {

    private val files =
        AzerBrowserDownloadResumeFile78(directory)

    private val registry =
        AzerBrowserDownloadResumeRegistry78()

    private val controller =
        AzerBrowserDownloadResumeController78(registry)

    private val metadataStore =
        AzerBrowserDownloadResumeMetadataStore78()

    private val worker =
        AzerBrowserDownloadResumeWorker78(
            config,
            files,
            metadataStore
        )

    private val executor =
        AzerBrowserDownloadResumeExecutor78(2)

    fun start(
        url: String,
        fileName: String,
        listener: AzerBrowserDownloadResumeListener78
    ): String? {

        if (!AzerBrowserDownloadEngineUrlValidator77.isValid(url)) {
            return null
        }

        val id = UUID.randomUUID().toString()

        val state =
            AzerBrowserDownloadResumeState78(
                id = id,
                url = url,
                fileName = files.safeName(fileName)
            )

        if (!registry.add(state)) return null

        executor.execute {
            worker.run(state, listener)
        }

        return id
    }

    fun pause(id: String): Boolean {
        return controller.pause(id)
    }

    fun resume(id: String): Boolean {
        return controller.resume(id)
    }

    fun cancel(id: String): Boolean {
        return controller.cancel(id)
    }

    fun getTask(id: String): AzerBrowserDownloadResumeState78? {
        return controller.get(id)
    }

    fun getTasks(): List<AzerBrowserDownloadResumeState78> {
        return controller.all()
    }

    fun shutdown() {
        registry.clear()
        executor.shutdown()
    }
}
