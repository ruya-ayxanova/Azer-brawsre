package com.azer.browser

import java.io.File

object AzerBrowserDownloadPersistenceFactory79 {

    fun create(
        directory: File,
        config: AzerBrowserDownloadPersistenceConfig79 =
            AzerBrowserDownloadPersistenceConfig79()
    ): AzerBrowserDownloadPersistenceController79 {

        val files =
            AzerBrowserDownloadPersistenceFile79(
                directory,
                config
            )

        val reader =
            AzerBrowserDownloadPersistenceReader79(files)

        val writer =
            AzerBrowserDownloadPersistenceWriter79(files)

        val repository =
            AzerBrowserDownloadPersistenceRepository79(
                reader,
                writer
            )

        val store =
            AzerBrowserDownloadPersistenceStore79()

        val recovery =
            AzerBrowserDownloadPersistenceRecovery79()

        val validatorAdapter =
            AzerBrowserDownloadPersistenceValidatorAdapter79()

        val restorer =
            AzerBrowserDownloadPersistenceRestorer79(
                repository,
                recovery,
                validatorAdapter
            )

        return AzerBrowserDownloadPersistenceController79(
            store = store,
            repository = repository,
            filter =
                AzerBrowserDownloadPersistenceFilter79(config),
            restorer = restorer
        )
    }
}
