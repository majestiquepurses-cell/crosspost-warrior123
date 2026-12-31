package com.warrior.crosspost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.warrior.crosspost.ui.WarriorViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val vm: WarriorViewModel = viewModel()
                WarriorApp(vm)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun WarriorApp(vm: WarriorViewModel) {
    val videos by vm.videos.collectAsState()
    val message by vm.message.collectAsState()
    Scaffold(topBar = { TopAppBar(title = { Text("CROSSPOST WARRIOR") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Local-first video distribution", style = MaterialTheme.typography.titleMedium)
                Text("Batch mode • AI optimize • User approval required")
            }
            item {
                Button(onClick = vm::pickVideo) { Text("Import local video") }
            }
            item {
                OutlinedButton(onClick = vm::createDemoBatch, enabled = videos.isNotEmpty()) {
                    Text("Prepare review batch")
                }
            }
            item {
                Text(message, color = MaterialTheme.colorScheme.primary)
            }
            item { HorizontalDivider() }
            item { Text("Video library", style = MaterialTheme.typography.titleLarge) }
            if (videos.isEmpty()) {
                item { Text("No videos yet. Import a video to begin.") }
            } else {
                items(videos, key = { it.id }) { video ->
                    ElevatedCard(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text(video.displayName, style = MaterialTheme.typography.titleMedium)
                            Text(video.uri)
                            Text("Rights: ${video.rightsStatus}")
                        }
                    }
                }
            }
        }
    }
}
