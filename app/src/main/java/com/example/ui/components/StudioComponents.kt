package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.AdModalState
import com.example.data.StudioType
import com.example.data.TemplateSpec
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCyan
import com.example.ui.theme.StudioEmerald
import com.example.ui.theme.StudioGold
import com.example.ui.theme.StudioPanel
import com.example.ui.theme.StudioSurfaceElevated
import com.example.ui.theme.StudioTextPrimary
import com.example.ui.theme.StudioTextSecondary
import com.example.ui.theme.StudioViolet

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, StudioBorder.copy(alpha = 0.7f), RoundedCornerShape(18.dp)),
        shape = RoundedCornerShape(18.dp),
        color = StudioSurfaceElevated.copy(alpha = 0.92f),
        tonalElevation = 4.dp,
    ) {
        Box(modifier = Modifier.padding(14.dp)) { content() }
    }
}

@Composable
fun PinnedLiveCanvas(
    previewBitmap: Bitmap,
    aspectRatio: Float,
    adjustModeEnabled: Boolean,
    resolutionLabel: String,
    showCheckerboard: Boolean = false,
    onDragStart: () -> Unit,
    onDragDelta: (Float, Float) -> Unit,
    modifier: Modifier = Modifier,
) {
    val imageBitmap = remember(previewBitmap) { previewBitmap.asImageBitmap() }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(max = 250.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF050811))
            .border(
                width = if (adjustModeEnabled) 1.5.dp else 1.dp,
                brush = if (adjustModeEnabled) Brush.linearGradient(listOf(StudioCyan, StudioViolet))
                else Brush.linearGradient(listOf(StudioBorder, StudioBorder)),
                shape = RoundedCornerShape(16.dp),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .padding(6.dp)
                .aspectRatio(aspectRatio)
                .clip(RoundedCornerShape(10.dp))
                .pointerInput(adjustModeEnabled) {
                    if (adjustModeEnabled) {
                        detectDragGestures(
                            onDragStart = { onDragStart() },
                            onDrag = { change, dragAmount ->
                                change.consume()
                                if (size.width > 0 && size.height > 0) {
                                    onDragDelta(dragAmount.x / size.width.toFloat(), dragAmount.y / size.height.toFloat())
                                }
                            },
                        )
                    }
                },
        ) {
            if (showCheckerboard) {
                TransparencyCheckerboard(modifier = Modifier.fillMaxSize())
            }
            Image(
                bitmap = imageBitmap,
                contentDescription = "Live high-DPI design preview",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize(),
            )
        }

        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(10.dp),
            shape = RoundedCornerShape(999.dp),
            color = Color(0xCC070C17),
        ) {
            Text(
                text = if (adjustModeEnabled) "DRAG ACTIVE" else resolutionLabel,
                style = MaterialTheme.typography.labelSmall,
                color = if (adjustModeEnabled) StudioCyan else StudioTextSecondary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }
    }
}

@Composable
fun TransparencyCheckerboard(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val tile = 18f
        val light = Color(0xFF334155)
        val dark = Color(0xFF1E293B)
        var y = 0f
        var row = 0
        while (y < size.height) {
            var x = 0f
            var col = 0
            while (x < size.width) {
                drawRect(
                    color = if ((row + col) % 2 == 0) light else dark,
                    topLeft = Offset(x, y),
                    size = Size(tile, tile),
                )
                x += tile
                col++
            }
            y += tile
            row++
        }
    }
}

/**
 * REAL Visual Template Preview Carousel — displays actual miniature rendered template bitmaps
 * showing layout, headline, vector festival artwork, creator silhouette, and product cards!
 */
@Composable
fun TemplateSwatchCarousel(
    templates: List<TemplateSpec>,
    templateThumbnails: Map<String, Bitmap>,
    selectedId: String,
    unlockedIds: Set<String>,
    onSelect: (TemplateSpec) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(templates, key = { it.id }) { template ->
            val isSelected = template.id == selectedId
            val isLocked = template.isPro && template.id !in unlockedIds
            val realThumb = templateThumbnails[template.id]
            TemplatePreviewCard(
                template = template,
                thumbnail = realThumb,
                isSelected = isSelected,
                isLocked = isLocked,
                onClick = { onSelect(template) },
            )
        }
    }
}

@Composable
private fun TemplatePreviewCard(
    template: TemplateSpec,
    thumbnail: Bitmap?,
    isSelected: Boolean,
    isLocked: Boolean,
    onClick: () -> Unit,
) {
    val cardWidth = when (template.studioType) {
        StudioType.POSTER, StudioType.FESTIVAL -> 104.dp
        else -> 136.dp
    }
    val previewHeight = when (template.studioType) {
        StudioType.POSTER, StudioType.FESTIVAL -> 92.dp
        else -> 78.dp
    }

    Column(
        modifier = Modifier
            .width(cardWidth)
            .clip(RoundedCornerShape(14.dp))
            .background(if (isSelected) StudioPanel else StudioSurfaceElevated)
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                brush = if (isSelected) Brush.linearGradient(listOf(StudioViolet, StudioCyan))
                else Brush.linearGradient(listOf(StudioBorder, StudioBorder)),
                shape = RoundedCornerShape(14.dp),
            )
            .clickable(onClick = onClick)
            .testTag("template_${template.id}")
            .padding(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(previewHeight)
                .clip(RoundedCornerShape(9.dp))
                .background(Color(template.bgStart)),
        ) {
            if (thumbnail != null) {
                val imgBmp = remember(thumbnail) { thumbnail.asImageBitmap() }
                Image(
                    bitmap = imgBmp,
                    contentDescription = "${template.name} preview",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
            } else {
                // Brief gradient fallback while offscreen miniature finishes (first ~50ms)
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(Color(template.bgStart), Color(template.bgMid), Color(template.bgEnd)),
                        ),
                    )
                }
            }

            if (template.isPro) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp),
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xEE070C17),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        androidx.compose.material3.Icon(
                            imageVector = if (isLocked) Icons.Filled.Lock else Icons.Filled.WorkspacePremium,
                            contentDescription = if (isLocked) "Pro template locked" else "Pro unlocked",
                            tint = StudioGold,
                            modifier = Modifier.size(10.dp),
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text("PRO", style = MaterialTheme.typography.labelSmall, color = StudioGold, fontSize = 8.sp)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = template.name,
            style = MaterialTheme.typography.labelMedium,
            color = if (isSelected) StudioTextPrimary else StudioTextSecondary,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun AdBannerPlaceholder(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(38.dp)
            .border(width = 0.5.dp, color = StudioBorder),
        color = Color(0xFF0A1020),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Surface(shape = RoundedCornerShape(4.dp), color = StudioBorder) {
                Text(
                    text = "AD",
                    style = MaterialTheme.typography.labelSmall,
                    color = StudioTextSecondary,
                    fontSize = 9.sp,
                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp),
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "PosterCraft · Ad",
                style = MaterialTheme.typography.labelMedium,
                color = StudioTextSecondary,
            )
        }
    }
}

@Composable
fun RewardedAdDialog(
    state: AdModalState,
    onWatchAd: () -> Unit,
    onDismiss: () -> Unit,
) {
    if (!state.isVisible) return
    Dialog(onDismissRequest = { if (!state.isPlaying) onDismiss() }) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = StudioSurfaceElevated,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, StudioGold.copy(alpha = 0.5f), RoundedCornerShape(22.dp)),
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(StudioGold, Color(0xFFEA580C)))),
                    contentAlignment = Alignment.Center,
                ) {
                    androidx.compose.material3.Icon(
                        imageVector = if (state.isPlaying) Icons.Filled.PlayArrow else Icons.Filled.WorkspacePremium,
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.size(30.dp),
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = if (state.isInterstitial) "PosterCraft Sponsor Preview"
                    else if (state.isPlaying) "Unlocking HD Design..."
                    else "Watch 1 Short Ad to Unlock This HD Design",
                    style = MaterialTheme.typography.titleMedium,
                    color = StudioTextPrimary,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (state.isPlaying) "Test-mode ad preview · Continuing in ${state.secondsRemaining}s"
                    else "Unlock \"${state.templateName}\" permanently on this device with zero watermark.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = StudioTextSecondary,
                )
                Spacer(modifier = Modifier.height(18.dp))
                if (state.isPlaying) {
                    LinearProgressIndicator(
                        progress = { ((3 - state.secondsRemaining).coerceAtLeast(0) + 1) / 3f },
                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(999.dp)),
                        color = StudioGold,
                        trackColor = StudioBorder,
                    )
                } else {
                    Button(
                        onClick = onWatchAd,
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("watch_rewarded_ad_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = StudioGold, contentColor = Color(0xFF0B1120)),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        androidx.compose.material3.Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Watch Ad & Unlock", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    TextButton(onClick = onDismiss, modifier = Modifier.heightIn(min = 48.dp)) {
                        Text("Maybe Later", color = StudioTextSecondary)
                    }
                }
            }
        }
    }
}

@Composable
fun StudioToast(message: String?, modifier: Modifier = Modifier) {
    AnimatedVisibility(
        visible = message != null,
        enter = slideInVertically { -it } + fadeIn(),
        exit = slideOutVertically { -it } + fadeOut(),
        modifier = modifier,
    ) {
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = Color(0xF00B1120),
            modifier = Modifier.border(1.dp, StudioEmerald.copy(alpha = 0.7f), RoundedCornerShape(999.dp)),
            shadowElevation = 8.dp,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                androidx.compose.material3.Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = StudioEmerald, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = message.orEmpty(), style = MaterialTheme.typography.labelLarge, color = StudioTextPrimary)
            }
        }
    }
}
