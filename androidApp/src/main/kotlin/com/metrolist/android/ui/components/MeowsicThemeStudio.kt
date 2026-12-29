/**
 * Meowsic Theme Studio — Interactive 6-Mode Theme Selector & Custom Image Wallpaper Customizer
 * Rendered inside Settings -> Appearance.
 */

package com.metrolist.android.ui.components

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metrolist.shared.settings.PlayerBackgroundStyle
import com.metrolist.shared.settings.Settings
import com.metrolist.shared.settings.ThemeMode
import com.metrolist.shared.settings.ThemePaletteStyle
import com.metrolist.shared.ui.components.MeowsicCatBadgeIcon
import com.metrolist.shared.ui.components.MeowsicPalette
import com.metrolist.shared.ui.theme.MeowsicThemePreset
import com.metrolist.shared.ui.theme.MeowsicWallpaperPosition
import com.metrolist.shared.ui.theme.currentMeowsicPreset
import kotlinx.coroutines.launch
import java.io.File
import kotlin.math.roundToInt

@Composable
fun MeowsicThemeStudioCard(modifier: Modifier = Modifier) {
    val settings = Settings.shared
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val currentPreset = settings.currentMeowsicPreset()
    val currentPos = MeowsicWallpaperPosition.fromId(settings.meowsicWallpaperPosition)

    val galleryPicker =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri == null) return@rememberLauncherForActivityResult
            scope.launch {
                val result = saveAndExtractMeowsicWallpaper(context, uri)
                if (result != null) {
                    val (path, seedColorLong) = result
                    settings.meowsicWallpaperPath = path
                    settings.meowsicWallpaperSeedColor = seedColorLong
                    settings.selectedThemeColor = seedColorLong
                    settings.meowsicWallpaperRevision = settings.meowsicWallpaperRevision + 1L
                    settings.meowsicThemePreset = MeowsicThemePreset.CUSTOM_IMAGE.id
                    settings.materialYouEnabled = false
                    settings.themeMode = ThemeMode.DARK
                    Toast.makeText(context, "Tema wallpaper Meowsic diterapkan!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Gagal memuat gambar dari galeri", Toast.LENGTH_SHORT).show()
                }
            }
        }

    fun applyPreset(preset: MeowsicThemePreset) {
        settings.meowsicThemePreset = preset.id
        when (preset) {
            MeowsicThemePreset.DEFAULT_PASTEL -> {
                settings.materialYouEnabled = false
                settings.dynamicTheme = false
                settings.selectedThemeColor = 0L
                settings.themeMode = ThemeMode.AUTO
                settings.themePaletteStyle = ThemePaletteStyle.EXPRESSIVE
                settings.playerBackgroundStyle = PlayerBackgroundStyle.GRADIENT
            }

            MeowsicThemePreset.DARK -> {
                settings.materialYouEnabled = false
                settings.dynamicTheme = false
                settings.themeMode = ThemeMode.DARK
                settings.themePaletteStyle = ThemePaletteStyle.EXPRESSIVE
                settings.playerBackgroundStyle = PlayerBackgroundStyle.GRADIENT
            }

            MeowsicThemePreset.AMOLED -> {
                settings.materialYouEnabled = false
                settings.dynamicTheme = false
                settings.themeMode = ThemeMode.PURE_BLACK
                settings.playerBackgroundStyle = PlayerBackgroundStyle.SOLID
            }

            MeowsicThemePreset.GLASS -> {
                settings.materialYouEnabled = false
                settings.dynamicTheme = true
                settings.themeMode = ThemeMode.DARK
                settings.floatingNavBar = true
                settings.floatingTopBar = true
                settings.playerBackgroundStyle = PlayerBackgroundStyle.GRADIENT
            }

            MeowsicThemePreset.DYNAMIC_ARTWORK -> {
                settings.materialYouEnabled = true
                settings.dynamicTheme = true
                settings.themePaletteStyle = ThemePaletteStyle.DYNAMIC
                settings.playerBackgroundStyle = PlayerBackgroundStyle.GRADIENT
            }

            MeowsicThemePreset.CUSTOM_IMAGE -> {
                settings.materialYouEnabled = false
                settings.themeMode = ThemeMode.DARK
                settings.floatingNavBar = true
                settings.floatingTopBar = true
                if (settings.meowsicWallpaperSeedColor != 0L) {
                    settings.selectedThemeColor = settings.meowsicWallpaperSeedColor
                }
                if (settings.meowsicWallpaperPath.isBlank()) {
                    galleryPicker.launch("image/*")
                }
            }
        }
    }

    val shape = RoundedCornerShape(22.dp)
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clip(shape)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.92f))
                .border(1.dp, MeowsicPalette.GlassBorderWarm, shape)
                .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                modifier =
                    Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Brush.linearGradient(listOf(MeowsicPalette.WarmCoral, MeowsicPalette.ChampagneGold))),
                contentAlignment = Alignment.Center,
            ) {
                MeowsicCatBadgeIcon(size = 22.dp, tint = Color(0xFF1C1412), cutoutColor = MeowsicPalette.ChampagneGold)
            }
            Column {
                Text(
                    text = "Meowsic Theme Studio",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = "Pilih gaya tema atau pasang wallpaper galeri",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // 2x3 Grid of 6 Meowsic Theme Modes
        val rows = MeowsicThemePreset.entries.chunked(2)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            rows.forEach { pair ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pair.forEach { preset ->
                        ThemePresetChip(
                            preset = preset,
                            selected = preset == currentPreset,
                            onClick = { applyPreset(preset) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }

        // Glass Transparency slider when Glass mode is active
        if (currentPreset == MeowsicThemePreset.GLASS) {
            MeowsicSliderRow(
                title = "Transparansi Kaca",
                valueLabel = "${(settings.meowsicWallpaperTransparency * 100).roundToInt()}%",
                value = settings.meowsicWallpaperTransparency,
                range = 0.25f..0.92f,
                onValueChange = { settings.meowsicWallpaperTransparency = it },
            )
        }

        // Full Custom Image Wallpaper Controls & Live Preview
        if (currentPreset == MeowsicThemePreset.CUSTOM_IMAGE) {
            // Live Preview Card
            if (settings.meowsicWallpaperPath.isNotBlank()) {
                val previewShape = RoundedCornerShape(18.dp)
                Box(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(previewShape)
                            .border(1.dp, MeowsicPalette.GlassBorderWarm, previewShape),
                ) {
                    MeowsicWallpaperBackdrop(
                        wallpaperPath = settings.meowsicWallpaperPath,
                        revision = settings.meowsicWallpaperRevision,
                        blurDp = settings.meowsicWallpaperBlurDp,
                        darkOverlay = settings.meowsicWallpaperDarkOverlay,
                        saturation = settings.meowsicWallpaperSaturation,
                        position = currentPos,
                        modifier = Modifier.fillMaxSize(),
                    )
                    // Mini sample glass player card on top of preview
                    Box(
                        modifier =
                            Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .padding(12.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Color(0xFF1F1715).copy(alpha = settings.meowsicWallpaperTransparency.coerceIn(0.25f, 0.92f)),
                                ).border(1.dp, MeowsicPalette.GlassBorderWarm, RoundedCornerShape(14.dp))
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier =
                                    Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(MeowsicPalette.SpotifyEmerald),
                            )
                            Text(
                                text = "Preview Meowsic Glass Player",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = Color.White,
                            )
                        }
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { galleryPicker.launch("image/*") },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = MeowsicPalette.WarmCoral, contentColor = Color.White),
                ) {
                    Text(if (settings.meowsicWallpaperPath.isBlank()) "Pilih Gambar Galeri" else "Ganti Wallpaper")
                }
                if (settings.meowsicWallpaperPath.isNotBlank()) {
                    OutlinedButton(
                        onClick = {
                            runCatching { File(settings.meowsicWallpaperPath).delete() }
                            settings.meowsicWallpaperPath = ""
                            settings.meowsicWallpaperSeedColor = 0L
                            settings.meowsicThemePreset = MeowsicThemePreset.DEFAULT_PASTEL.id
                        },
                    ) {
                        Text("Hapus")
                    }
                }
            }

            if (settings.meowsicWallpaperPath.isNotBlank()) {
                MeowsicSliderRow(
                    title = "Background Blur",
                    valueLabel = "${settings.meowsicWallpaperBlurDp.roundToInt()} dp",
                    value = settings.meowsicWallpaperBlurDp,
                    range = 0f..32f,
                    onValueChange = { settings.meowsicWallpaperBlurDp = it },
                )
                MeowsicSliderRow(
                    title = "Transparansi UI",
                    valueLabel = "${(settings.meowsicWallpaperTransparency * 100).roundToInt()}%",
                    value = settings.meowsicWallpaperTransparency,
                    range = 0.25f..0.92f,
                    onValueChange = { settings.meowsicWallpaperTransparency = it },
                )
                MeowsicSliderRow(
                    title = "Dark Overlay",
                    valueLabel = "${(settings.meowsicWallpaperDarkOverlay * 100).roundToInt()}%",
                    value = settings.meowsicWallpaperDarkOverlay,
                    range = 0.15f..0.85f,
                    onValueChange = { settings.meowsicWallpaperDarkOverlay = it },
                )
                MeowsicSliderRow(
                    title = "Saturasi Warna",
                    valueLabel = "${(settings.meowsicWallpaperSaturation * 100).roundToInt()}%",
                    value = settings.meowsicWallpaperSaturation,
                    range = 0f..1.5f,
                    onValueChange = { settings.meowsicWallpaperSaturation = it },
                )

                // Background Position Selector
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Posisi",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.width(4.dp))
                    MeowsicWallpaperPosition.entries.forEach { pos ->
                        val isSelected = pos == currentPos
                        Box(
                            modifier =
                                Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (isSelected) {
                                            MeowsicPalette.WarmCoral
                                        } else {
                                            MaterialTheme.colorScheme.surfaceContainerHighest
                                        },
                                    ).clickable { settings.meowsicWallpaperPosition = pos.id }
                                    .padding(vertical = 7.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = pos.label,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ThemePresetChip(
    preset: MeowsicThemePreset,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val swatch =
        when (preset) {
            MeowsicThemePreset.DEFAULT_PASTEL -> listOf(Color(0xFFFFF5EC), MeowsicPalette.WarmCoral)
            MeowsicThemePreset.DARK -> listOf(Color(0xFF1F1715), MeowsicPalette.ChampagneGold)
            MeowsicThemePreset.AMOLED -> listOf(Color.Black, Color(0xFFE07A5F))
            MeowsicThemePreset.GLASS -> listOf(Color(0x883A2D28), MeowsicPalette.SpotifyEmerald)
            MeowsicThemePreset.DYNAMIC_ARTWORK -> listOf(Color(0xFF4A3B5C), MeowsicPalette.SoftPeach)
            MeowsicThemePreset.CUSTOM_IMAGE -> listOf(Color(0xFF2D3A3A), MeowsicPalette.ChampagneGold)
        }
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier =
            modifier
                .clip(shape)
                .background(
                    if (selected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceContainer
                    },
                ).border(
                    width = if (selected) 1.5.dp else 1.dp,
                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                    shape = shape,
                ).clickable(onClick = onClick)
                .padding(horizontal = 10.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier =
                Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(swatch))
                    .border(1.dp, Color.White.copy(alpha = 0.35f), CircleShape),
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = preset.displayName,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, fontSize = 12.sp),
                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = preset.subtitle,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun MeowsicSliderRow(
    title: String,
    valueLabel: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(
                text = valueLabel,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary,
            )
        }
        Slider(
            value = value.coerceIn(range.start, range.endInclusive),
            onValueChange = onValueChange,
            valueRange = range,
            modifier = Modifier.fillMaxWidth().height(32.dp),
        )
    }
}
