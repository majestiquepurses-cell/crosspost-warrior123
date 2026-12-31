package com.warrior.crosspost.publishing

enum class Destination { YOUTUBE, FACEBOOK_PAGE_REELS, TIKTOK }

enum class PublishState {
    QUEUED, UPLOADING, PROCESSING, PUBLISHED, DRAFT_UPLOADED,
    FAILED, AUTH_REQUIRED, REVIEW_REQUIRED, NOT_CONFIGURED
}

data class DestinationResult(
    val destination: Destination,
    val state: PublishState,
    val remoteId: String? = null,
    val detail: String = ""
)

data class ApprovedBatch(
    val videoId: String,
    val destinations: Set<Destination>,
    val approvedByUser: Boolean
)
