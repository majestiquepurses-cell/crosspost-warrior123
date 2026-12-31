package com.warrior.crosspost.publishing

/**
 * Implement each adapter against the platform's current official API.
 * Never report PUBLISHED until the API confirms the remote post ID/status.
 */
interface PlatformPublisher {
    val destination: Destination
    suspend fun publish(videoUri: String, title: String, description: String): DestinationResult
}

class NotConfiguredPublisher(
    override val destination: Destination,
    private val platformName: String
) : PlatformPublisher {
    override suspend fun publish(
        videoUri: String,
        title: String,
        description: String
    ): DestinationResult = DestinationResult(
        destination = destination,
        state = PublishState.NOT_CONFIGURED,
        detail = "$platformName API credentials and verified upload implementation are not configured."
    )
}
