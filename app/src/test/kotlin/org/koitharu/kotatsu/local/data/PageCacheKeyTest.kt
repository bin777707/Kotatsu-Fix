package org.koitharu.kotatsu.local.data

import org.junit.Assert.assertNotEquals
import org.junit.Test

class PageCacheKeyTest {

	@Test
	fun pageCacheKeySeparatesPagesWithSameUrlAndIdFromDifferentSources() {
		assertNotEquals(
			pageCacheKey(source = "source-a", pageId = 1L, pageUrl = "https://example.test/page"),
			pageCacheKey(source = "source-b", pageId = 1L, pageUrl = "https://example.test/page"),
		)
	}

	@Test
	fun pageCacheKeySeparatesPagesWithSameUrlAndSourceButDifferentIds() {
		assertNotEquals(
			pageCacheKey(source = "source", pageId = 1L, pageUrl = "https://example.test/page"),
			pageCacheKey(source = "source", pageId = 2L, pageUrl = "https://example.test/page"),
		)
	}
}
