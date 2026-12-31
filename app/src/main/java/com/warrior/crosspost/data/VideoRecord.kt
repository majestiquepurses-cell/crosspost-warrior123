package com.warrior.crosspost.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "videos")
data class VideoRecord(
    @PrimaryKey val id: String,
    val uri: String,
    val displayName: String,
    val importedAtEpochMs: Long,
    val rightsStatus: String = "REVIEW_REQUIRED"
)
