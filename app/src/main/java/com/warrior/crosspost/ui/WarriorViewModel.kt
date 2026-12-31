package com.warrior.crosspost.ui

import android.app.Application
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.warrior.crosspost.data.VideoRecord
import com.warrior.crosspost.data.WarriorDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class WarriorViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = WarriorDatabase.get(app).videoDao()
    val videos = dao.observeAll()
    private val _message = MutableStateFlow("Import a video to start.")
    val message = _message.asStateFlow()

    private var picker: (() -> Unit)? = null

    fun attachPicker(action: () -> Unit) { picker = action }
    fun pickVideo() { picker?.invoke() ?: run { _message.value = "Video picker is not ready. Reopen the screen." } }

    fun onVideoSelected(uri: android.net.Uri?) {
        if (uri == null) {
            _message.value = "No video selected."
            return
        }
        viewModelScope.launch {
            val name = uri.lastPathSegment?.substringAfterLast('/') ?: "Imported video"
            dao.upsert(
                VideoRecord(
                    id = UUID.randomUUID().toString(),
                    uri = uri.toString(),
                    displayName = name,
                    importedAtEpochMs = System.currentTimeMillis()
                )
            )
            _message.value = "Imported. Review usage rights before publishing."
        }
    }

    fun createDemoBatch() {
        _message.value = "Batch preparation is ready for the next step. Select destinations and approve before queueing."
    }
}
