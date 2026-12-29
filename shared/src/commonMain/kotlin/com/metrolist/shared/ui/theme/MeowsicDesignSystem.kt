/**
 * Meowsic Design System & Dynamic Theme State
 * Warm Pastel default, Dark, AMOLED, Glass/Transparent, Dynamic Artwork, and Custom Image Wallpaper.
 */

package com.metrolist.shared.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import com.metrolist.shared.settings.Settings

enum class MeowsicThemePreset(
    val id: String,
    val displayName: String,
    val subtitle: String,
) {
    DEFAULT_PASTEL("DEFAULT_PASTEL", "Warm Pastel", "Peach, cream & espresso"),
    DARK("DARK", "Dark", "Velvet malam yang nyaman"),
    AMOLED("AMOLED", "AMOLED", "Hitam pekat hemat daya"),
    GLASS("GLASS", "Glass", "Transparan & efek kaca"),
    DYNAMIC_ARTWORK("DYNAMIC_ARTWORK", "Dynamic Art", "Ikuti warna cover lagu"),
    CUSTOM_IMAGE("CUSTOM_IMAGE", "Wallpaper", "Tema dari gambar galeri"),
    ;

    companion object {
        fun fromId(id: String): MeowsicThemePreset = entries.firstOrNull { it.id == id } ?: DEFAULT_PASTEL
    }
}

enum class MeowsicWallpaperPosition(
    val id: String,
    val label: String,
) {
    TOP("TOP", "Atas"),
    CENTER("CENTER", "Tengah"),
    BOTTOM("BOTTOM", "Bawah"),
    ;

    companion object {
        fun fromId(id: String): MeowsicWallpaperPosition = entries.firstOrNull { it.id == id } ?: CENTER
    }
}

/** Whether selective glass/translucent surfaces are currently active (Glass or Custom Image theme). */
val LocalMeowsicGlassActive = compositionLocalOf { false }

/** Surface opacity factor (0.15f..1.0f) for translucent navigation bars, top bars, mini player, and cards. */
val LocalMeowsicGlassAlpha = compositionLocalOf { 1f }

/** Platform-provided Theme Studio UI slot injected into Settings -> Appearance. */
val LocalMeowsicThemeStudioSlot = compositionLocalOf<(@Composable () -> Unit)?> { null }

fun Settings.currentMeowsicPreset(): MeowsicThemePreset = MeowsicThemePreset.fromId(meowsicThemePreset)

fun Settings.isMeowsicGlassOrWallpaper(): Boolean {
    val preset = currentMeowsicPreset()
    return preset == MeowsicThemePreset.GLASS ||
        (preset == MeowsicThemePreset.CUSTOM_IMAGE && meowsicWallpaperPath.isNotBlank())
}

fun meowsicGlassContainer(
    base: Color,
    glassActive: Boolean,
    glassAlpha: Float,
    minAlpha: Float = 0.42f,
): Color = if (glassActive) base.copy(alpha = glassAlpha.coerceIn(minAlpha, 0.94f)) else base
