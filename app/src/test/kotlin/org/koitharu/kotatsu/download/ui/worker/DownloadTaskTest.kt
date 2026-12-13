package org.koitharu.kotatsu.download.ui.worker

import org.junit.Assert.assertFalse
import org.junit.Test

class DownloadTaskTest {

	@Test
	fun toDataPreservesMeteredNetworkPreference() {
		val task = DownloadTask(
			mangaId = 42L,
			isPaused = false,
			isSilent = false,
			chaptersIds = null,
			destination = null,
			format = null,
			allowMeteredNetwork = false,
		)

		assertFalse(DownloadTask(task.toData()).allowMeteredNetwork)
	}
}
