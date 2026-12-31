package com.warrior.crosspost.ai

import com.warrior.crosspost.publishing.Destination

data class MetadataSuggestion(
    val title: String,
    val description: String,
    val hashtags: List<String>,
    val rationale: String,
    val isAdvisory: Boolean = true
)

interface MetadataOptimizer {
    suspend fun optimize(
        sourceTitle: String,
        sourceDescription: String,
        destination: Destination
    ): MetadataSuggestion
}

/** Safe offline baseline. Replace with a tested local or remote optimizer later. */
class BaselineMetadataOptimizer : MetadataOptimizer {
    override suspend fun optimize(
        sourceTitle: String,
        sourceDescription: String,
        destination: Destination
    ): MetadataSuggestion = MetadataSuggestion(
        title = sourceTitle.take(100),
        description = sourceDescription,
        hashtags = emptyList(),
        rationale = "No analytics/model configured; preserved user-provided metadata.",
        isAdvisory = true
    )
}
