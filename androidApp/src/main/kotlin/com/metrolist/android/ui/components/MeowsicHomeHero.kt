/**
 * Meowsic — Adaptive Warm Pastel & Glassmorphic HomeScreen Studio Hero Card
 */

package com.metrolist.android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metrolist.shared.ui.components.MeowsicCatBadgeIcon
import com.metrolist.shared.ui.components.MeowsicPalette
import com.metrolist.shared.ui.components.images.AsyncImage
import com.metrolist.shared.ui.icons.MetrolistIcons
import com.metrolist.shared.ui.theme.LocalMeowsicGlassActive
import com.metrolist.shared.ui.theme.LocalMeowsicGlassAlpha
import java.util.Calendar

@Composable
fun MeowsicHomeHeroCard(
    nowPlayingTitle: String?,
    nowPlayingArtist: String?,
    nowPlayingArtworkUrl: String?,
    isPlaying: Boolean,
    onShuffleMix: () -> Unit,
    onRecognizeMusic: () -> Unit,
    onOpenLibrary: () -> Unit,
    onOpenPlaylists: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val greeting =
        remember {
            when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
                in 4..10 -> "Meow, Selamat Pagi"
                in 11..14 -> "Meow, Selamat Siang"
                in 15..18 -> "Meow, Selamat Sore"
                else -> "Meow, Selamat Malam"
            }
        }

    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.surface.luminance() < 0.5f
    val glassActive = LocalMeowsicGlassActive.current
    val glassAlpha = LocalMeowsicGlassAlpha.current
    val cardShape = RoundedCornerShape(24.dp)

    val cardAlpha = if (glassActive) glassAlpha.coerceIn(0.45f, 0.92f) else 1f
    val bgBrush =
        if (isDark || glassActive) {
            Brush.linearGradient(
                colors =
                    listOf(
                        Color(0xFF27222E).copy(alpha = cardAlpha),
                        Color(0xFF1E1A24).copy(alpha = cardAlpha),
                        Color(0xFF141118).copy(alpha = cardAlpha),
                    ),
            )
        } else {
            Brush.linearGradient(
                colors =
                    listOf(
                        Color(0xFFFFF5EC),
                        Color(0xFFFFE8D6),
                        Color(0xFFFFD8BC),
                    ),
            )
        }

    val primaryText = if (isDark || glassActive) Color(0xFFF5F0EB) else Color(0xFF2D1E18)
    val secondaryText = if (isDark || glassActive) MeowsicPalette.ChampagneGold.copy(alpha = 0.88f) else Color(0xFF7B5444)
    val pillBg = if (isDark || glassActive) Color.White.copy(alpha = 0.08f) else Color(0xFF2D1E18).copy(alpha = 0.06f)
    val pillBorder = if (isDark || glassActive) Color.White.copy(alpha = 0.14f) else Color(0xFF2D1E18).copy(alpha = 0.10f)
    val cardBorder = if (isDark || glassActive) MeowsicPalette.GlassBorderWarm else Color(0xFFE5BFA6)

    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clip(cardShape)
                .background(bgBrush)
                .border(1.dp, cardBorder, cardShape)
                .padding(16.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Box(
                        modifier =
                            Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Brush.linearGradient(
                                        listOf(scheme.primary, MeowsicPalette.ChampagneGold),
                                    ),
                                ),
                        contentAlignment = Alignment.Center,
                    ) {
                        MeowsicCatBadgeIcon(
                            size = 28.dp,
                            tint = Color(0xFF1C1412),
                            cutoutColor = MeowsicPalette.ChampagneGold,
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = greeting,
                            style =
                                MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = (-0.2).sp,
                                ),
                            color = primaryText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = "Meowsic • Warm Hi-Fi Studio",
                            style = MaterialTheme.typography.labelSmall,
                            color = secondaryText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                Row(
                    modifier =
                        Modifier
                            .clip(RoundedCornerShape(50))
                            .background(pillBg)
                            .border(1.dp, pillBorder, RoundedCornerShape(50))
                            .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    Box(
                        modifier =
                            Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(if (isPlaying) MeowsicPalette.SpotifyEmerald else scheme.primary),
                    )
                    Text(
                        text = if (isPlaying) "LIVE" else "MEOW",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold, fontSize = 10.sp),
                        color = primaryText,
                    )
                }
            }

            if (!nowPlayingTitle.isNullOrBlank()) {
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(pillBg)
                            .border(1.dp, pillBorder, RoundedCornerShape(14.dp))
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (!nowPlayingArtworkUrl.isNullOrBlank()) {
                        AsyncImage(
                            url = nowPlayingArtworkUrl,
                            contentDescription = null,
                            modifier = Modifier.size(34.dp).clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop,
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = nowPlayingTitle,
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = primaryText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (!nowPlayingArtist.isNullOrBlank()) {
                            Text(
                                text = nowPlayingArtist,
                                style = MaterialTheme.typography.labelSmall,
                                color = secondaryText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    Box(
                        modifier =
                            Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(if (isPlaying) MeowsicPalette.SpotifyEmerald else scheme.primary),
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                MeowsicQuickPill(
                    label = "Mix Acak",
                    icon = MetrolistIcons.Rounded.Shuffle,
                    accent = if (isDark || glassActive) MeowsicPalette.SpotifyEmerald else Color(0xFF1AA34A),
                    textColor = primaryText,
                    bgColor = pillBg,
                    borderColor = pillBorder,
                    onClick = onShuffleMix,
                    modifier = Modifier.weight(1f),
                )
                MeowsicQuickPill(
                    label = "Kenali",
                    icon = MetrolistIcons.Rounded.Mic,
                    accent = MeowsicPalette.WarmCoral,
                    textColor = primaryText,
                    bgColor = pillBg,
                    borderColor = pillBorder,
                    onClick = onRecognizeMusic,
                    modifier = Modifier.weight(1f),
                )
                MeowsicQuickPill(
                    label = "Koleksi",
                    icon = MetrolistIcons.Filled.LibraryMusic,
                    accent = if (isDark || glassActive) MeowsicPalette.ChampagneGold else Color(0xFFB56E3A),
                    textColor = primaryText,
                    bgColor = pillBg,
                    borderColor = pillBorder,
                    onClick = onOpenLibrary,
                    modifier = Modifier.weight(1f),
                )
                MeowsicQuickPill(
                    label = "Playlist",
                    icon = MetrolistIcons.Rounded.Favorite,
                    accent = if (isDark || glassActive) MeowsicPalette.SoftPeach else Color(0xFFC95B5B),
                    textColor = primaryText,
                    bgColor = pillBg,
                    borderColor = pillBorder,
                    onClick = onOpenPlaylists,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun MeowsicQuickPill(
    label: String,
    icon: ImageVector,
    accent: Color,
    textColor: Color,
    bgColor: Color,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier =
            modifier
                .clip(shape)
                .background(bgColor)
                .border(1.dp, borderColor, shape)
                .clickable(onClick = onClick)
                .padding(vertical = 10.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = accent,
            modifier = Modifier.size(20.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold, fontSize = 11.sp),
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
