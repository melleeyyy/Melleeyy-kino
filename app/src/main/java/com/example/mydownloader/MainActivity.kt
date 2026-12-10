package com.example.mydownloader

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import coil.compose.AsyncImage
import java.io.File

/**
 * The single Activity of this app.
 *
 * The yt-dlp API is accessed via the DownloadViewModel.
 */
class MainActivity : ComponentActivity() {

    private val vm: DownloadViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleShare(intent)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) { AppScreen(vm) }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleShare(intent)
    }

    /**
     * Accept links shared by other apps (ACTION_SEND).
     */
    private fun handleShare(intent: Intent?) {
        if (intent?.action == Intent.ACTION_SEND) {
            intent.getStringExtra(Intent.EXTRA_TEXT)?.let { vm.url = it }
        }
    }
}

/**
 * The app screen and the video player.
 */
@Composable
fun AppScreen(vm: DownloadViewModel) {
    var playing by remember { mutableStateOf<File?>(null) }

    val current = playing
    if (current != null) {
        PlayerScreen(current) { playing = null }
        return
    }

    Column(
        Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = vm.url,
            onValueChange = { vm.url = it },
            label = { Text("Video link") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        Row {
            OutlinedButton(
                onClick = { vm.fetchInfo() },
                enabled = !vm.busy && vm.url.isNotBlank()
            ) { Text("വിവരം") }
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = { vm.download() },
                enabled = !vm.busy && vm.url.isNotBlank()
            ) { Text("Download") }
            Spacer(Modifier.width(8.dp))
            if (vm.busy) {
                TextButton(onClick = { vm.cancel() }) { Text("നിർത്തുക") }
            }
        }

        vm.info?.let { info ->
            Spacer(Modifier.height(8.dp))
            AsyncImage(
                model = info.thumbnail,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Text(info.title ?: "", style = MaterialTheme.typography.titleMedium)
        }

        if (vm.busy) {
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { vm.progress },
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (vm.status.isNotEmpty()) {
            Text(vm.status, modifier = Modifier.padding(vertical = 4.dp))
        }

        TextButton(onClick = { vm.updateYtDlp() }, enabled = !vm.busy) {
            Text("yt-dlp update")
        }

        HorizontalDivider()
        Text(
            "Downloads",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        LazyColumn {
            items(vm.files, key = { it.absolutePath }) { file ->
                ListItem(
                    headlineContent = { Text(file.name) },
                    supportingContent = { Text("${file.length() / 1_048_576} MB") },
                    modifier = Modifier.clickable { playing = file }
                )
            }
        }
    }
}

/**
 * The player.
 */
@Composable
fun PlayerScreen(file: File, onClose: () -> Unit) {
    val context = LocalContext.current
    val player = remember(file) {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(Uri.fromFile(file)))
            prepare()
            playWhenReady = true
        }
    }
    DisposableEffect(player) {
        onDispose { player.release() }
    }
    BackHandler(onBack = onClose)

    AndroidView(
        factory = { ctx -> PlayerView(ctx).apply { this.player = player } },
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    )
}
