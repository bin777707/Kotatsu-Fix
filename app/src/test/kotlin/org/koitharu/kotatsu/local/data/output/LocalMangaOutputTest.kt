package org.koitharu.kotatsu.local.data.output

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class LocalMangaOutputTest {

	@Test
	fun simultaneousSameTitleZipOutputsReserveDifferentPaths() {
		val root = Files.createTempDirectory("manga-output").toFile()
		try {
			val first = File(root, "same-title.cbz")
			val second = File(root, "same-title_1.cbz")

			assertTrue(LocalMangaOutput.reserveZipOutput(first))
			assertFalse(LocalMangaOutput.reserveZipOutput(first))
			assertTrue(LocalMangaOutput.reserveZipOutput(second))
		} finally {
			root.deleteRecursively()
		}
	}

	@Test
	fun simultaneousSameTitleDirectoryOutputsReserveDifferentPaths() {
		val root = Files.createTempDirectory("manga-output").toFile()
		try {
			val first = File(root, "same-title")
			val second = File(root, "same-title_1")

			assertTrue(LocalMangaOutput.reserveDirectory(first))
			assertFalse(LocalMangaOutput.reserveDirectory(first))
			assertTrue(LocalMangaOutput.reserveDirectory(second))
		} finally {
			root.deleteRecursively()
		}
	}
}
