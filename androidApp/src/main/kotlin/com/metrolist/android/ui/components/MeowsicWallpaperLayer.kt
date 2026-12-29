/**
 * Meowsic — Memory-safe Custom Image Wallpaper Layer & Dominant Color Extractor
 */

package com.metrolist.android.ui.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.metrolist.shared.ui.theme.MeowsicWallpaperPosition
import com.metrolist.shared.ui.theme.ThemeColorExtractor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

private const val MAX_WALLPAPER_DIM = 1440

/**
 * Decodes a user-selected gallery URI safely with subsampling (<= 1440px),
 * saves a persistent JPEG copy in app private storage, and extracts its dominant accent color.
 */
suspend fun saveAndExtractMeowsicWallpaper(
    context: Context,
    uri: Uri,
): Pair<String, Long>? =
    withContext(Dispatchers.IO) {
        runCatching {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream, null, bounds)
            }
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return@runCatching null

            var sampleSize = 1
            while ((bounds.outWidth / sampleSize) > MAX_WALLPAPER_DIM || (bounds.outHeight / sampleSize) > MAX_WALLPAPER_DIM) {
                sampleSize *= 2
            }
            val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
            val bitmap =
                context.contentResolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream, null, decodeOpts)
                } ?: return@runCatching null

            val targetFile = File(context.filesDir, "meowsic_wallpaper.jpg")
            FileOutputStream(targetFile).use { out ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 88, out)
            }

            val seedColor = ThemeColorExtractor().extractSeedColor(bitmap)
            val seedLong = (seedColor.toArgb().toLong() and 0xFFFFFFFFL)
            bitmap.recycle()
            targetFile.absolutePath to seedLong
        }.getOrNull()
    }

@Composable
fun MeowsicWallpaperBackdrop(
    wallpaperPath: String,
    revision: Long,
    blurDp: Float,
    darkOverlay: Float,
    saturation: Float,
    position: MeowsicWallpaperPosition,
    modifier: Modifier = Modifier,
) {
    if (wallpaperPath.isBlank()) return
    var imageBitmap by remember(wallpaperPath, revision) { mutableStateOf<ImageBitmap?>(null) }

    LaunchedEffect(wallpaperPath, revision) {
        imageBitmap =
            withContext(Dispatchers.IO) {
                runCatching {
                    val file = File(wallpaperPath)
                    if (!file.exists()) return@runCatching null
                    BitmapFactory.decodeFile(file.absolutePath)?.asImageBitmap()
                }.getOrNull()
            }
    }

    val bmp = imageBitmap ?: return
    val alignment =
        when (position) {
            MeowsicWallpaperPosition.TOP -> Alignment.TopCenter
            MeowsicWallpaperPosition.CENTER -> Alignment.Center
            MeowsicWallpaperPosition.BOTTOM -> Alignment.BottomCenter
        }
    val colorFilter =
        remember(saturation) {
            ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(saturation.coerceIn(0f, 1.5f)) })
        }

    Box(modifier = modifier.fillMaxSize()) {
        Image(
            bitmap = bmp,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alignment = alignment,
            colorFilter = colorFilter,
            modifier =
                Modifier
                    .fillMaxSize()
                    .then(
                        if (blurDp > 0.5f && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                            Modifier.blur(blurDp.coerceIn(0f, 32f).dp)
                        } else {
                            Modifier
                        },
                    ),
        )
        // Contrast-protecting dark overlay scrim
        val effectiveOverlay =
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S && blurDp > 0.5f) {
                (darkOverlay + 0.12f).coerceIn(0.2f, 0.88f)
            } else {
                darkOverlay.coerceIn(0.15f, 0.85f)
            }
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = effectiveOverlay)),
        )
    }
}
