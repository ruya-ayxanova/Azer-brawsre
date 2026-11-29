package com.azer.browser

class AzerBrowserNavigationController58(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    private val validator = AzerBrowserNavigationUrlValidator58()
    private val normalizer = AzerBrowserNavigationUrlNormalizer58()

    private val loader = AzerBrowserNavigationLoader58(registry)
    private val back = AzerBrowserNavigationBackController58(registry)
    private val forward = AzerBrowserNavigationForwardController58(registry)
    private val reload = AzerBrowserNavigationReloadController58(registry)
    private val stop = AzerBrowserNavigationStopController58(registry)

    val events = AzerBrowserNavigationEventBus58()

    fun navigate(tabId: String, input: String): AzerBrowserNavigationResult58 {
        if (registry.get(tabId) == null) {
            return AzerBrowserNavigationResult58.TabNotFound
        }

        val url = normalizer.normalize(input)

        if (!validator.isValid(url)) {
            return AzerBrowserNavigationResult58.Failure(
                tabId,
                "Invalid URL"
            )
        }

        return if (loader.load(tabId, url)) {
            AzerBrowserNavigationResult58.Success(tabId, url)
        } else {
            AzerBrowserNavigationResult58.Failure(
                tabId,
                "Navigation failed"
            )
        }
    }

    fun goBack(tabId: String) = back.goBack(tabId)

    fun goForward(tabId: String) = forward.goForward(tabId)

    fun reload(tabId: String) = reload.reload(tabId)

    fun stop(tabId: String) = stop.stop(tabId)

    fun currentUrl(tabId: String): String? {
        return registry.get(tabId)?.url
    }

    fun destroy() {
        events.clear()
    }
}
