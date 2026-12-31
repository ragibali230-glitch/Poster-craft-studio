package com.example

import android.graphics.Bitmap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.ExportFormat
import com.example.data.StudioType
import com.example.ui.StudioViewModel
import com.example.ui.components.AdBannerPlaceholder
import com.example.ui.components.AdjustLayoutPanel
import com.example.ui.components.BrandProfileSheet
import com.example.ui.components.PinnedLiveCanvas
import com.example.ui.components.RewardedAdDialog
import com.example.ui.components.StudioToast
import com.example.ui.screens.CardEditorControls
import com.example.ui.screens.FestivalEditorControls
import com.example.ui.screens.LogoStudioControls
import com.example.ui.screens.PosterEditorControls
import com.example.ui.screens.ThumbnailEditorControls
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.StudioBg
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCyan
import com.example.ui.theme.StudioPanel
import com.example.ui.theme.StudioSurface
import com.example.ui.theme.StudioSurfaceElevated
import com.example.ui.theme.StudioTextPrimary
import com.example.ui.theme.StudioTextSecondary
import com.example.ui.theme.StudioViolet

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                PosterCraftStudioApp()
            }
        }
    }
}

@Composable
fun PosterCraftStudioApp(viewModel: StudioViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val activeFormat = viewModel.activeExportFormat()
    val previewAspect = activeFormat.exportW.toFloat() / activeFormat.exportH.toFloat()
    val previewW = if (previewAspect >= 1f) 900 else 540
    val previewH = (previewW / previewAspect).toInt()

    val previewBitmap = remember(
        state.previewVersion,
        state.activeStudio,
        state.thumbnailState,
        state.posterState,
        state.festivalState,
        state.cardState,
        state.logoEditorState,
        state.brand,
        state.logoBitmap,
        state.thumbnailPhotoBitmap,
        state.posterPhotoBitmap,
        state.activeAdjustments,
    ) {
        viewModel.renderCurrentDesign(
            width = previewW,
            height = previewH,
            showGuides = state.activeAdjustments.adjustModeEnabled && state.activeStudio != StudioType.LOGO,
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF0D1528), StudioBg, Color(0xFF060913)))),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars),
        ) {
            StudioTopBar(
                shopName = state.brand.shopName,
                logoBitmap = state.logoBitmap,
                onOpenBrandDrawer = { viewModel.openBrandDrawer(true) },
            )

            // Pinned High-DPI Live Canvas Preview at the top
            PinnedLiveCanvas(
                previewBitmap = previewBitmap,
                aspectRatio = previewAspect,
                adjustModeEnabled = state.activeAdjustments.adjustModeEnabled && state.activeStudio != StudioType.LOGO,
                resolutionLabel = if (state.activeStudio == StudioType.LOGO) "1080×1080 PNG" else "${activeFormat.exportW}×${activeFormat.exportH} HD",
                showCheckerboard = state.activeStudio == StudioType.LOGO && state.logoEditorState.showCheckerboard,
                onDragStart = viewModel::startDragSnapshot,
                onDragDelta = viewModel::dragSelectedElement,
                modifier = Modifier.padding(horizontal = 14.dp),
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Scrollable Studio Editor Controls + Real Visual Previews
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                when (state.activeStudio) {
                    StudioType.THUMBNAIL -> ThumbnailEditorControls(
                        state = state.thumbnailState,
                        templateThumbnails = state.templateThumbnails,
                        unlockedIds = state.unlockedTemplateIds,
                        onUpdate = viewModel::updateThumbnailState,
                        onSelectTemplate = viewModel::selectTemplate,
                        onPickPhoto = viewModel::importThumbnailPhoto,
                        onClearPhoto = viewModel::clearThumbnailPhoto,
                    )
                    StudioType.POSTER -> PosterEditorControls(
                        state = state.posterState,
                        brand = state.brand,
                        templateThumbnails = state.templateThumbnails,
                        unlockedIds = state.unlockedTemplateIds,
                        onUpdate = viewModel::updatePosterState,
                        onSelectTemplate = viewModel::selectTemplate,
                        onPickPhoto = viewModel::importPosterPhoto,
                        onClearPhoto = viewModel::clearPosterPhoto,
                        onOpenBrandDrawer = { viewModel.openBrandDrawer(true) },
                    )
                    StudioType.FESTIVAL -> FestivalEditorControls(
                        state = state.festivalState,
                        brand = state.brand,
                        templateThumbnails = state.templateThumbnails,
                        unlockedIds = state.unlockedTemplateIds,
                        onUpdate = viewModel::updateFestivalState,
                        onSelectTemplate = viewModel::selectTemplate,
                        onOpenBrandDrawer = { viewModel.openBrandDrawer(true) },
                    )
                    StudioType.CARD -> CardEditorControls(
                        state = state.cardState,
                        brand = state.brand,
                        templateThumbnails = state.templateThumbnails,
                        unlockedIds = state.unlockedTemplateIds,
                        onUpdate = viewModel::updateCardState,
                        onSelectTemplate = viewModel::selectTemplate,
                        onOpenBrandDrawer = { viewModel.openBrandDrawer(true) },
                    )
                    StudioType.LOGO -> LogoStudioControls(
                        state = state.logoEditorState,
                        onUpdate = viewModel::updateLogoEditorState,
                        onApplyAsBrandLogo = viewModel::applyLogoStudioAsBrandLogo,
                    )
                }

                // Pro Power Controls (Optional Adjust Layout Mode) on poster/thumbnail/festival/card studios
                if (state.activeStudio != StudioType.LOGO) {
                    AdjustLayoutPanel(
                        adjustments = state.activeAdjustments,
                        canUndo = state.canUndo,
                        onToggleAdjust = viewModel::toggleAdjustMode,
                        onSelectElement = viewModel::selectCanvasElement,
                        onScaleChange = viewModel::updateSelectedScale,
                        onStrokeChange = { viewModel.updateStrokeAndShadow(strokeWidth = it) },
                        onShadowChange = { viewModel.updateStrokeAndShadow(shadowDepth = it) },
                        onSelectColorOverride = { id ->
                            viewModel.updateStrokeAndShadow(colorOverrideId = id, clearColor = id == null)
                        },
                        onUndo = viewModel::undoLayout,
                        onReset = viewModel::resetLayout,
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))
            }

            // One-Tap HD Export Bar
            ExportActionBar(
                isLogoTab = state.activeStudio == StudioType.LOGO,
                isExporting = state.isExporting,
                onExportPng = { viewModel.exportDesign(ExportFormat.PNG) },
                onExportJpg = { viewModel.exportDesign(ExportFormat.JPG) },
                onShare = viewModel::shareCurrentDesign,
            )

            // Clean 5-Tab Bottom Navigation Bar
            StudioBottomNavBar(
                activeStudio = state.activeStudio,
                onSelect = viewModel::selectStudio,
            )

            // Play Store Compliant Thin Bottom Ad Banner Placeholder
            AdBannerPlaceholder()
        }

        if (state.showBrandDrawer) {
            BrandProfileSheet(
                brand = state.brand,
                logoBitmap = state.logoBitmap,
                onSave = viewModel::saveBrandProfile,
                onGenerateLogo = viewModel::generateSmartLogo,
                onUploadLogo = viewModel::uploadCustomLogo,
                onDismiss = { viewModel.openBrandDrawer(false) },
            )
        }

        RewardedAdDialog(
            state = state.adModal,
            onWatchAd = viewModel::startRewardedAdPlayback,
            onDismiss = viewModel::dismissAdModal,
        )

        StudioToast(
            message = state.toastMessage,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(top = 60.dp, start = 16.dp, end = 16.dp),
        )
    }
}

@Composable
private fun StudioTopBar(
    shopName: String,
    logoBitmap: Bitmap?,
    onOpenBrandDrawer: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Brush.linearGradient(listOf(StudioViolet, StudioCyan))),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = "PosterCraft Studio emblem", tint = Color.White, modifier = Modifier.size(19.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text("PosterCraft Studio", style = MaterialTheme.typography.titleMedium, color = StudioTextPrimary, fontWeight = FontWeight.ExtraBold)
                Text("Offline HD • Zero Watermark", style = MaterialTheme.typography.labelSmall, color = StudioCyan)
            }
        }

        Surface(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .border(1.dp, StudioBorder, RoundedCornerShape(999.dp))
                .clickable(onClick = onOpenBrandDrawer)
                .testTag("open_brand_drawer_button"),
            color = StudioSurfaceElevated,
        ) {
            Row(
                modifier = Modifier
                    .height(48.dp)
                    .padding(start = 6.dp, end = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(StudioPanel),
                    contentAlignment = Alignment.Center,
                ) {
                    if (logoBitmap != null) {
                        Image(bitmap = logoBitmap.asImageBitmap(), contentDescription = "My shop logo", contentScale = ContentScale.Fit, modifier = Modifier.fillMaxSize())
                    } else {
                        Icon(Icons.Filled.Storefront, contentDescription = null, tint = StudioCyan, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("My Shop", style = MaterialTheme.typography.labelMedium, color = StudioTextPrimary, fontWeight = FontWeight.Bold)
                    Text(shopName.take(10), style = MaterialTheme.typography.labelSmall, color = StudioTextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}

@Composable
private fun StudioBottomNavBar(
    activeStudio: StudioType,
    onSelect: (StudioType) -> Unit,
) {
    Surface(
        color = StudioSurface,
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 0.5.dp, color = StudioBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            BottomNavTab("Thumbs", Icons.Filled.PlayCircle, activeStudio == StudioType.THUMBNAIL, "tab_thumbnails", Modifier.weight(1f)) { onSelect(StudioType.THUMBNAIL) }
            BottomNavTab("Shop", Icons.Filled.Campaign, activeStudio == StudioType.POSTER, "tab_posters", Modifier.weight(1f)) { onSelect(StudioType.POSTER) }
            BottomNavTab("Festivals", Icons.Filled.Celebration, activeStudio == StudioType.FESTIVAL, "tab_festivals", Modifier.weight(1f)) { onSelect(StudioType.FESTIVAL) }
            BottomNavTab("Card", Icons.Filled.Badge, activeStudio == StudioType.CARD, "tab_cards", Modifier.weight(1f)) { onSelect(StudioType.CARD) }
            BottomNavTab("Logo", Icons.Filled.Brush, activeStudio == StudioType.LOGO, "tab_logo", Modifier.weight(1f)) { onSelect(StudioType.LOGO) }
        }
    }
}

@Composable
private fun BottomNavTab(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .height(52.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (selected) StudioViolet.copy(alpha = 0.22f) else Color.Transparent)
            .clickable(onClick = onClick)
            .testTag(testTag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) StudioCyan else StudioTextSecondary,
            modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontSize = 10.sp,
            color = if (selected) Color.White else StudioTextSecondary,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
        )
    }
}

@Composable
private fun ExportActionBar(
    isLogoTab: Boolean,
    isExporting: Boolean,
    onExportPng: () -> Unit,
    onExportJpg: () -> Unit,
    onShare: () -> Unit,
) {
    Surface(
        color = StudioSurface.copy(alpha = 0.96f),
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 0.5.dp, color = StudioBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Button(
                onClick = onExportPng,
                enabled = !isExporting,
                modifier = Modifier
                    .weight(if (isLogoTab) 1.6f else 1.3f)
                    .height(48.dp)
                    .testTag("export_png_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = StudioCyan, contentColor = Color(0xFF070C17)),
            ) {
                if (isExporting) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = Color(0xFF070C17))
                } else {
                    Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (isLogoTab) "Transparent PNG" else "HD PNG", fontWeight = FontWeight.ExtraBold)
                }
            }

            if (!isLogoTab) {
                OutlinedButton(
                    onClick = onExportJpg,
                    enabled = !isExporting,
                    modifier = Modifier.weight(0.85f).height(48.dp).testTag("export_jpg_button"),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Text("JPG", fontWeight = FontWeight.Bold, color = StudioTextPrimary)
                }
            }

            OutlinedButton(
                onClick = onShare,
                enabled = !isExporting,
                modifier = Modifier.weight(0.95f).height(48.dp).testTag("share_design_button"),
                shape = RoundedCornerShape(12.dp),
            ) {
                Icon(Icons.Filled.Share, contentDescription = "Share design", tint = StudioCyan, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(5.dp))
                Text("Share", fontWeight = FontWeight.Bold, color = StudioTextPrimary)
            }
        }
    }
}
