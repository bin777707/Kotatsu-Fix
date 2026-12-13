package org.koitharu.kotatsu.local.data

import org.koitharu.kotatsu.parsers.model.MangaPage

internal fun MangaPage.pageCacheKey(pageUrl: String): String =
	pageCacheKey(source.name, id, pageUrl)

internal fun pageCacheKey(source: String, pageId: Long, pageUrl: String): String =
	"page:${source.length}:$source:$pageId:${pageUrl.length}:$pageUrl"
