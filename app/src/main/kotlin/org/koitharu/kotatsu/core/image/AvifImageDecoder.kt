package org.koitharu.kotatsu.core.image

import android.graphics.Bitmap
import androidx.core.graphics.createBitmap
import coil3.ImageLoader
import coil3.asImage
import coil3.decode.DecodeResult
import coil3.decode.DecodeUtils
import coil3.decode.Decoder
import coil3.decode.ImageSource
import coil3.fetch.SourceFetchResult
import coil3.request.Options
import coil3.request.maxBitmapSize
import coil3.util.component1
import coil3.util.component2
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeException
import kotlinx.coroutines.runInterruptible
import org.aomedia.avif.android.AvifDecoder
import org.koitharu.kotatsu.core.util.ext.readByteBuffer

class AvifImageDecoder(
	private val source: ImageSource,
	private val options: Options,
) : Decoder {

	override suspend fun decode(): DecodeResult = runInterruptible {
		val bytes = source.source().readByteBuffer()
		val info = AvifDecoder.Info()
		if (!AvifDecoder.getInfo(bytes.duplicate(), bytes.remaining(), info)) {
			throw ImageDecodeException(
				uri = source.fileOrNull()?.toString(),
				format = "avif",
				message = "Requested to decode byte buffer which cannot be handled by AvifDecoder",
			)
		}
		val (dstWidth, dstHeight) = DecodeUtils.computeDstSize(
			srcWidth = info.width,
			srcHeight = info.height,
			targetSize = options.size,
			scale = options.scale,
			maxSize = options.maxBitmapSize,
		)
		val config = if (info.depth == 8 || info.alphaPresent) {
			Bitmap.Config.ARGB_8888
		} else {
			Bitmap.Config.RGB_565
		}
		val bitmap = createBitmap(dstWidth, dstHeight, config)
		if (!AvifDecoder.decode(bytes.duplicate(), bytes.remaining(), bitmap, 0)) {
			bitmap.recycle()
			throw ImageDecodeException(
				uri = source.fileOrNull()?.toString(),
				format = "avif",
				message = "Failed to decode AVIF image",
			)
		}
		DecodeResult(
			image = bitmap.asImage(),
			isSampled = dstWidth < info.width || dstHeight < info.height,
		)
	}

	class Factory : Decoder.Factory {

		override fun create(
			result: SourceFetchResult,
			options: Options,
			imageLoader: ImageLoader
		): Decoder? = if (isApplicable(result)) {
			AvifImageDecoder(result.source, options)
		} else {
			null
		}

		override fun equals(other: Any?) = other is Factory

		override fun hashCode() = javaClass.hashCode()

		private fun isApplicable(result: SourceFetchResult): Boolean {
			return result.mimeType == "image/avif"
		}
	}
}
