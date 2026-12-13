package org.koitharu.kotatsu.download.ui.worker

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.koitharu.kotatsu.core.util.ext.deleteAwait
import java.io.File
import java.io.IOException
import java.util.concurrent.ConcurrentHashMap

internal class DownloadTempFiles {

	private val files = ConcurrentHashMap.newKeySet<File>()
	private val cleanupMutex = Mutex()

	fun track(file: File): File {
		files.add(file)
		return file
	}

	suspend fun delete(file: File) {
		if (file !in files) {
			return
		}
		if (file.exists() && !file.deleteAwait()) {
			throw IOException("Failed to delete download temp file: ${file.absolutePath}")
		}
		files.remove(file)
	}

	suspend fun cleanup() = cleanupMutex.withLock {
		files.toList().forEach { file ->
			delete(file)
		}
	}
}
