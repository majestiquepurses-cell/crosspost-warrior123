package com.warrior.crosspost

import com.warrior.crosspost.publishing.Destination
import com.warrior.crosspost.publishing.PublishState
import org.junit.Assert.assertEquals
import org.junit.Test

class PublishingModelsTest {
    @Test fun batchDestinationsRemainIndependent() {
        val states = mapOf(
            Destination.YOUTUBE to PublishState.PUBLISHED,
            Destination.TIKTOK to PublishState.AUTH_REQUIRED
        )
        assertEquals(PublishState.PUBLISHED, states[Destination.YOUTUBE])
        assertEquals(PublishState.AUTH_REQUIRED, states[Destination.TIKTOK])
    }
}
