package com.example.mydownloader

import android.app.Application
import android.content.Context
import android.os.Environment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.yausername.ffmpeg.FFmpeg
import com.yausername.youtubedl_android.YoutubeDL
import com.yausername.youtubedl_android.YoutubeDLRequest
import com.yausername.youtubedl_android.mapper.VideoInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File

/**
 * A singleton object to keep yt-dlp initialized only once.
 */
object Ytdl {
    private val mutex = Mutex()
    @Volatile private var ready = false

    suspend fun ensureInit(context: Context) {
        mutex.withLock {
            if (ready) return
            withContext(Dispatchers.IO) {
                YoutubeDL.getInstance().init(context)
                FFmpeg.getInstance().init(context)
            }
            ready = true
        }
    }
}

/**
 * The brain of the app.
 *
 * The single yt-dlp instance is initialized only once and shared with the Activity.
 */
class DownloadViewModel(app: Application) : AndroidViewModel(app) {

    var url by mutableStateOf("")
    var info by mutableStateOf<VideoInfo?>(null)
        private set
    var status by mutableStateOf("")
        private set
    var progress by mutableFloatStateOf(0f)
        private set
    var busy by mutableStateOf(false)
        private set
    val files = mutableStateListOf<File>()

    private val outDir: File =
        File(app.getExternalFilesDir(Environment.DIRECTORY_MOVIES) ?: app.filesDir, "downloads")
            .apply { mkdirs() }

    init {
        refreshFiles()
    }

    /**
     * Fetch metadata (title, thumbnail) for the URL.
     */
    fun fetchInfo() {
        viewModelScope.launch {
            busy = true
            info = null
            status = "വിവരം എടുക്കുന്നു…"
            try {
                Ytdl.ensureInit(getApplication<Application>())
                info = withContext(Dispatchers.IO) {
                    YoutubeDL.getInstance().getInfo(url.trim())
                }
                status = ""
            } catch (e: Exception) {
                status = "പിശക്: ${e.message}"
            } finally {
                busy = false
            }
        }
    }

    /**
     * Downloads a single video.
     */
    fun download() {
        viewModelScope.launch {
            busy = true
            progress = 0f
            status = "Download ചെയ്യുന്നു…"
            try {
                Ytdl.ensureInit(getApplication<Application>())
                val request = YoutubeDLRequest(url.trim()).apply {
                    addOption("-o", "${outDir.absolutePath}/%(title).80s [%(id)s].%(ext)s")
                    addOption("-f", "bv*[ext=mp4]+ba[ext=m4a]/b[ext=mp4]/b")
                    addOption("--merge-output-format", "mp4")
                    addOption("--no-mtime")
                }
                withContext(Dispatchers.IO) {
                    YoutubeDL.getInstance().execute(request, PROCESS_ID) { p, _, _ ->
                        viewModelScope.launch { progress = (p / 100f).coerceIn(0f, 1f) }
                    }
                }
                status = "പൂർത്തിയായി ✓"
            } catch (e: Exception) {
                status = "പിശക്: ${e.message}"
            } finally {
                busy = false
            }
        }
    }

    fun cancel() {
        YoutubeDL.getInstance().destroyProcessById(PROCESS_ID)
        refreshFiles()
    }

    /**
     * Updates yt-dlp.
     */
    fun updateYtDlp() {
        viewModelScope.launch {
            busy = true
            status = "yt-dlp update ചെയ്യുന്നു…"
            try {
                Ytdl.ensureInit(getApplication<Application>())
                val result = withContext(Dispatchers.IO) {
                    YoutubeDL.getInstance().updateYoutubeDL(
                        getApplication<Application>(),
                        YoutubeDL.UpdateChannel.STABLE
                    )
                }
                status = "yt-dlp: $result"
            } catch (e: Exception) {
                status = "Update പിശക്: ${e.message}"
            } finally {
                busy = false
            }
        }
    }

    /**
     * Lists download files.
     */
    fun refreshFiles() {
        val partial = Regex("""\.f\d+\.""")
        files.clear()
        files += outDir.listFiles().orEmpty()
            .filter { it.extension in setOf("mp4", "m4a", "webm", "mkv", "mp3") }
            .filterNot { partial.containsMatchIn(it.name) }
            .sortedByDescending { it.lastModified() }
    }

    companion object {
        private const val PROCESS_ID = "main-download"
    }
}
