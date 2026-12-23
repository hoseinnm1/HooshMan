package com.shounak.localmeshai.ai.voice

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.security.MessageDigest
import java.util.concurrent.TimeUnit

data class VoiceRemoteArtifact(
    val id: String,
    val relativeUrl: String,
    val localFileName: String,
    val expectedSizeBytes: Long,
    val expectedSha256: String
)

data class VoiceModelSpec(
    val id: String,
    val displayName: String,
    val repository: String,
    val revision: String,
    val description: String,
    val artifacts: List<VoiceRemoteArtifact>
) {
    val totalSizeBytes: Long
        get() = artifacts.sumOf { it.expectedSizeBytes }

    fun artifactUrls(artifact: VoiceRemoteArtifact): List<String> = listOf(
        "https://huggingface.co/$repository/resolve/$revision/${artifact.relativeUrl}?download=true"
    )
}

data class VoiceAssetsDownloadStatus(
    val isDownloading: Boolean = false,
    val currentModelName: String = "",
    val bytesDownloaded: Long = 0L,
    val totalBytes: Long = 0L,
    val errorMessage: String? = null
) {
    val fraction: Float
        get() = if (totalBytes > 0L) (bytesDownloaded.toFloat() / totalBytes.toFloat()).coerceIn(0f, 1f) else 0f
}

/**
 * Registry and resumable SHA-256 verified downloader for offline voice assets
 * (Silero VAD ONNX + multilingual Whisper Tiny quantized ONNX) stored strictly in app-private files.
 */
object VoiceModelCatalog {
    const val SILERO_VAD_ID = "silero-vad-onnx"
    const val WHISPER_TINY_MULTI_ID = "whisper-tiny-multilingual-onnx"
    @Deprecated("Use WHISPER_TINY_MULTI")
    const val WHISPER_TINY_EN_ID = WHISPER_TINY_MULTI_ID

    val SILERO_VAD = VoiceModelSpec(
        id = SILERO_VAD_ID,
        displayName = "Silero VAD ONNX",
        repository = "DictionLabs/silero-vad-onnx",
        revision = "main",
        description = "Lightweight MIT-licensed neural voice activity detector (~2.3 MB) for hands-free speech boundary & barge-in detection.",
        artifacts = listOf(
            VoiceRemoteArtifact(
                id = "silero_vad_onnx",
                relativeUrl = "silero_vad.onnx",
                localFileName = "silero_vad.onnx",
                expectedSizeBytes = 2_327_524L,
                expectedSha256 = "1a153a22f4509e292a94e67d6f9b85e8deb25b4988682b7e174c65279d8788e3"
            )
        )
    )

    val WHISPER_TINY_MULTI = VoiceModelSpec(
        id = WHISPER_TINY_MULTI_ID,
        displayName = "Whisper Tiny Multilingual (INT8 ONNX)",
        repository = "Xenova/whisper-tiny",
        revision = "5332fcc35e32a33b86612b9a57a89be7906102b1",
        description = "Compact multilingual Whisper Tiny INT8 ONNX speech-to-text pipeline, including Persian language detection.",
        artifacts = listOf(
            VoiceRemoteArtifact(
                id = "whisper_encoder_int8",
                relativeUrl = "onnx/encoder_model_quantized.onnx",
                localFileName = "encoder_model_quantized.onnx",
                expectedSizeBytes = 10_124_910L,
                expectedSha256 = "fd9d995b9dcb0520f0dbf6cf68651af639fc385f594d9d876e69ca2802dc438e"
            ),
            VoiceRemoteArtifact(
                id = "whisper_decoder_merged_int8",
                relativeUrl = "onnx/decoder_model_merged_quantized.onnx",
                localFileName = "decoder_model_merged_quantized.onnx",
                expectedSizeBytes = 30_727_765L,
                expectedSha256 = "6c0c125986b007d2e3734bec84c18bda0152071b90b87fadac6d7764499927a0"
            ),
            VoiceRemoteArtifact(
                id = "whisper_tokenizer",
                relativeUrl = "tokenizer.json",
                localFileName = "tokenizer.json",
                expectedSizeBytes = 2_480_466L,
                expectedSha256 = "27fc476bfe7f17299480be2273fc0608e4d5a99aba2ab5dec5374b4482d1a566"
            ),
            VoiceRemoteArtifact(
                id = "whisper_config",
                relativeUrl = "config.json",
                localFileName = "config.json",
                expectedSizeBytes = 2_248L,
                expectedSha256 = "2b2e4e519084e0ea028b19b153f95202735a971870d6844aa26e559edd292e94"
            )
        )
    )

    private val httpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .followRedirects(true)
            .followSslRedirects(true)
            .build()
    }

    private val _downloadStatus = MutableStateFlow(VoiceAssetsDownloadStatus())
    val downloadStatus: StateFlow<VoiceAssetsDownloadStatus> = _downloadStatus.asStateFlow()

    private val _revision = MutableStateFlow(0L)
    val revision: StateFlow<Long> = _revision.asStateFlow()

    fun directory(context: Context, spec: VoiceModelSpec): File =
        File(context.filesDir, "voice/${spec.id}")

    fun sileroVadFile(context: Context): File =
        File(directory(context, SILERO_VAD), "silero_vad.onnx")

    fun whisperDirectory(context: Context): File =
        directory(context, WHISPER_TINY_MULTI)

    fun isInstalled(context: Context, spec: VoiceModelSpec): Boolean =
        isInstalled(directory(context, spec), spec)

    internal fun isInstalled(dir: File, spec: VoiceModelSpec): Boolean =
        spec.artifacts.all { art ->
            val f = File(dir, art.localFileName)
            f.isFile && f.length() == art.expectedSizeBytes
        }

    fun partialDownloadedBytes(context: Context, spec: VoiceModelSpec): Long {
        val dir = directory(context, spec)
        return spec.artifacts.sumOf { art ->
            val target = File(dir, art.localFileName)
            val part = File(dir, "${art.localFileName}.part")
            when {
                target.isFile && target.length() == art.expectedSizeBytes -> target.length()
                part.isFile -> part.length().coerceAtMost(art.expectedSizeBytes)
                else -> 0L
            }
        }
    }

    fun delete(context: Context, spec: VoiceModelSpec): Boolean {
        val dir = directory(context, spec)
        val ok = !dir.exists() || dir.deleteRecursively()
        if (ok) _revision.value += 1L
        return ok
    }

    suspend fun downloadMissingAssets(
        context: Context,
        specs: List<VoiceModelSpec>,
        bearerToken: String? = null
    ) = withContext(Dispatchers.IO) {
        val pending = specs.filterNot { isInstalled(context, it) }
        if (pending.isEmpty()) return@withContext
        val grandTotal = pending.sumOf { it.totalSizeBytes }
        var completedAcrossSpecs = 0L
        _downloadStatus.value = VoiceAssetsDownloadStatus(
            isDownloading = true,
            currentModelName = pending.first().displayName,
            bytesDownloaded = 0L,
            totalBytes = grandTotal
        )
        try {
            for (spec in pending) {
                currentCoroutineContext().ensureActive()
                downloadSpec(
                    dir = directory(context, spec),
                    spec = spec,
                    bearerToken = bearerToken
                ) { specDone, _ ->
                    _downloadStatus.value = VoiceAssetsDownloadStatus(
                        isDownloading = true,
                        currentModelName = spec.displayName,
                        bytesDownloaded = completedAcrossSpecs + specDone,
                        totalBytes = grandTotal
                    )
                }
                completedAcrossSpecs += spec.totalSizeBytes
                _revision.value += 1L
            }
            _downloadStatus.value = VoiceAssetsDownloadStatus(
                isDownloading = false,
                currentModelName = "",
                bytesDownloaded = grandTotal,
                totalBytes = grandTotal
            )
        } catch (t: Throwable) {
            _downloadStatus.value = VoiceAssetsDownloadStatus(
                isDownloading = false,
                errorMessage = t.message ?: "Voice asset download failed."
            )
            throw t
        }
    }

    internal suspend fun downloadSpec(
        dir: File,
        spec: VoiceModelSpec,
        bearerToken: String? = null,
        client: OkHttpClient = httpClient,
        urlsFor: (VoiceRemoteArtifact) -> List<String> = spec::artifactUrls,
        onProgress: (Long, Long) -> Unit = { _, _ -> }
    ) = withContext(Dispatchers.IO) {
        if (!dir.isDirectory && !dir.mkdirs()) {
            throw IOException("Cannot create directory ${dir.absolutePath}")
        }
        val total = spec.totalSizeBytes
        var done = 0L
        for (artifact in spec.artifacts) {
            currentCoroutineContext().ensureActive()
            val target = File(dir, artifact.localFileName)
            if (target.isFile && target.length() == artifact.expectedSizeBytes && sha256(target) == artifact.expectedSha256) {
                done += artifact.expectedSizeBytes
                onProgress(done, total)
                continue
            }
            val part = File(dir, "${artifact.localFileName}.part")
            val urls = urlsFor(artifact)
            require(urls.isNotEmpty()) { "No URLs for ${artifact.localFileName}" }
            var lastError: IOException? = null
            for (url in urls) {
                currentCoroutineContext().ensureActive()
                try {
                    fetchVerifiedResumable(client, url, artifact, part, bearerToken) { written ->
                        onProgress(done + written, total)
                    }
                    lastError = null
                    break
                } catch (e: IOException) {
                    lastError = e
                }
            }
            if (lastError != null) throw lastError
            if (target.exists() && !target.delete()) {
                throw IOException("Could not replace ${target.name}")
            }
            if (!part.renameTo(target)) {
                part.copyTo(target, overwrite = true)
                part.delete()
            }
            done += artifact.expectedSizeBytes
            onProgress(done, total)
        }
    }

    private suspend fun fetchVerifiedResumable(
        client: OkHttpClient,
        url: String,
        artifact: VoiceRemoteArtifact,
        part: File,
        bearerToken: String?,
        onBytes: (Long) -> Unit
    ) {
        var existingBytes = if (part.isFile) part.length() else 0L
        if (existingBytes > artifact.expectedSizeBytes) {
            part.delete()
            existingBytes = 0L
        }
        val reqBuilder = Request.Builder().url(url)
        if (!bearerToken.isNullOrBlank()) {
            reqBuilder.header("Authorization", "Bearer ${bearerToken.trim()}")
        }
        if (existingBytes > 0L && existingBytes < artifact.expectedSizeBytes) {
            reqBuilder.header("Range", "bytes=$existingBytes-")
        }
        client.newCall(reqBuilder.build()).execute().use { response ->
            val isPartial = response.code == 206
            if (!response.isSuccessful) {
                if (response.code == 416) {
                    part.delete()
                }
                throw IOException("HTTP ${response.code} downloading ${artifact.localFileName}")
            }
            val append = isPartial && existingBytes > 0L
            var written = if (append) existingBytes else 0L
            val body = response.body
            FileOutputStream(part, append).use { out ->
                body.byteStream().use { input ->
                    val buffer = ByteArray(16 * 1024)
                    while (true) {
                        currentCoroutineContext().ensureActive()
                        val read = input.read(buffer)
                        if (read <= 0) break
                        out.write(buffer, 0, read)
                        written += read
                        onBytes(written)
                    }
                }
                out.flush()
            }
        }
        val actualLength = part.length()
        if (actualLength != artifact.expectedSizeBytes) {
            part.delete()
            throw IOException("Size mismatch for ${artifact.localFileName}: expected ${artifact.expectedSizeBytes}, got $actualLength")
        }
        val actualSha = sha256(part)
        if (!actualSha.equals(artifact.expectedSha256, ignoreCase = true)) {
            part.delete()
            throw IOException("SHA-256 verification failed for ${artifact.localFileName}")
        }
    }

    internal fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buf = ByteArray(16 * 1024)
            while (true) {
                val n = input.read(buf)
                if (n <= 0) break
                digest.update(buf, 0, n)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }
}
