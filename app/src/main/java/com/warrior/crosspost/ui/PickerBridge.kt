package com.warrior.crosspost.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

/**
 * Kept as a small reusable bridge. The current screen wires this launcher in a later UI pass.
 * SAF grants URI access without broad storage permissions.
 */
@Composable
fun rememberVideoPicker(onPicked: (Uri?) -> Unit) =
    rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument(), onPicked)
