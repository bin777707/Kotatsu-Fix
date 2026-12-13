package org.koitharu.kotatsu.download.ui.worker

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class DownloadTempFilesTest {

	@Test
	fun cleanupDeletesOnlyFilesOwnedByThisDownload() = runBlocking {
		val directory = Files.createTempDirectory("download-temp-files").toFile()
		try {
			val firstWorkerFile = File(directory, "first.tmp").apply { writeText("first") }
			val secondWorkerFile = File(directory, "second.tmp").apply { writeText("second") }
			val firstWorker = DownloadTempFiles().apply { track(firstWorkerFile) }
			DownloadTempFiles().track(secondWorkerFile)

			firstWorker.cleanup()

			assertFalse(firstWorkerFile.exists())
			assertTrue(secondWorkerFile.exists())
		} finally {
			directory.deleteRecursively()
		}
	}
}
