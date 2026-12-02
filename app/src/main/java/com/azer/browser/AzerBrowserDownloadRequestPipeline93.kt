package com.azer.browser

class AzerBrowserDownloadRequestPipeline93(
    private val validator: AzerBrowserDownloadRequestValidator93,
    private val mapper: AzerBrowserDownloadRequestMapper93
) {

    fun prepare(
        request: AzerBrowserDownloadFlowRequest88
    ): Result<AzerBrowserDownloadEngineBindingRequest89> {

        val mapped = try {
            mapper.map(request)
        } catch (exception: Exception) {
            return Result.failure(exception)
        }

        val validation = validator.validate(mapped)

        if (!validation.valid) {
            return Result.failure(
                IllegalArgumentException(
                    validation.message ?: "Invalid download request"
                )
            )
        }

        return Result.success(mapped)
    }
}
