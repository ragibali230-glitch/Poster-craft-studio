package com.example.ui.screens

import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AspectFormat
import com.example.data.BrandProfile
import com.example.data.CardEditorState
import com.example.data.FestivalEditorState
import com.example.data.LogoEditorState
import com.example.data.LogoStyle
import com.example.data.LogoSymbol
import com.example.data.PosterEditorState
import com.example.data.TemplateSpec
import com.example.data.TemplatesCatalog
import com.example.data.ThumbnailEditorState
import com.example.ui.components.GlassCard
import com.example.ui.components.LabeledSlider
import com.example.ui.components.TemplateSwatchCarousel
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCyan
import com.example.ui.theme.StudioPanel
import com.example.ui.theme.StudioRose
import com.example.ui.theme.StudioTextPrimary
import com.example.ui.theme.StudioTextSecondary
import com.example.ui.theme.StudioViolet

@Composable
fun ThumbnailEditorControls(
    state: ThumbnailEditorState,
    templateThumbnails: Map<String, Bitmap>,
    unlockedIds: Set<String>,
    onUpdate: ((ThumbnailEditorState) -> ThumbnailEditorState) -> Unit,
    onSelectTemplate: (TemplateSpec) -> Unit,
    onPickPhoto: (Uri) -> Unit,
    onClearPhoto: () -> Unit,
) {
    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) onPickPhoto(uri)
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(AspectFormat.RATIO_16_9, AspectFormat.RATIO_9_16).forEach { fmt ->
                    FilterChip(
                        selected = state.format == fmt,
                        onClick = { onUpdate { it.copy(format = fmt) } },
                        label = { Text(fmt.label, style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = StudioViolet, selectedLabelColor = Color.White),
                    )
                }
            }
            FilterChip(
                selected = state.useHindiFont,
                onClick = { onUpdate { it.copy(useHindiFont = !it.useHindiFont) } },
                leadingIcon = { Icon(Icons.Filled.Translate, contentDescription = null, modifier = Modifier.size(16.dp)) },
                label = { Text("हिन्दी", style = MaterialTheme.typography.labelMedium) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = StudioCyan,
                    selectedLabelColor = Color(0xFF070C17),
                    selectedLeadingIconColor = Color(0xFF070C17),
                ),
            )
        }

        Column {
            Text("Real Template Previews (${TemplatesCatalog.thumbnailTemplates.size})", style = MaterialTheme.typography.titleSmall, color = StudioTextPrimary)
            Spacer(modifier = Modifier.height(6.dp))
            TemplateSwatchCarousel(
                templates = TemplatesCatalog.thumbnailTemplates,
                templateThumbnails = templateThumbnails,
                selectedId = state.templateId,
                unlockedIds = unlockedIds,
                onSelect = onSelectTemplate,
            )
        }

        GlassCard {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = state.headline,
                    onValueChange = { v -> onUpdate { it.copy(headline = v) } },
                    label = { Text("Headline Text (English or हिन्दी)") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth().testTag("thumbnail_headline_input"),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = state.badgeText,
                        onValueChange = { v -> onUpdate { it.copy(badgeText = v) } },
                        label = { Text("Badge Text") },
                        singleLine = true,
                        modifier = Modifier.weight(0.46f).testTag("thumbnail_badge_input"),
                    )
                    OutlinedTextField(
                        value = state.subText,
                        onValueChange = { v -> onUpdate { it.copy(subText = v) } },
                        label = { Text("Sub Hook") },
                        singleLine = true,
                        modifier = Modifier.weight(0.54f),
                    )
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = { photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                        modifier = Modifier.weight(1f).height(48.dp).testTag("upload_thumbnail_photo_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = StudioViolet),
                    ) {
                        Icon(Icons.Filled.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (state.photoPath != null) "Change Hero Photo" else "Upload Your Photo")
                    }
                    if (state.photoPath != null) {
                        IconButton(onClick = onClearPhoto) {
                            Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove photo", tint = StudioRose)
                        }
                    }
                }

                if (state.photoPath != null) {
                    LabeledSlider("Photo Brightness", "${(state.photoBrightness * 100).toInt()}%", state.photoBrightness, -0.35f..0.35f) { v -> onUpdate { it.copy(photoBrightness = v) } }
                    LabeledSlider("Photo Contrast", String.format("%.2fx", state.photoContrast), state.photoContrast, 0.7f..1.6f) { v -> onUpdate { it.copy(photoContrast = v) } }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Rim Light & Glow", style = MaterialTheme.typography.bodyMedium, color = StudioTextSecondary)
                        Switch(checked = state.photoGlow, onCheckedChange = { g -> onUpdate { it.copy(photoGlow = g) } }, colors = SwitchDefaults.colors(checkedTrackColor = StudioCyan))
                    }
                }
            }
        }
    }
}

@Composable
fun PosterEditorControls(
    state: PosterEditorState,
    brand: BrandProfile,
    templateThumbnails: Map<String, Bitmap>,
    unlockedIds: Set<String>,
    onUpdate: ((PosterEditorState) -> PosterEditorState) -> Unit,
    onSelectTemplate: (TemplateSpec) -> Unit,
    onPickPhoto: (Uri) -> Unit,
    onClearPhoto: () -> Unit,
    onOpenBrandDrawer: () -> Unit,
) {
    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) onPickPhoto(uri)
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(AspectFormat.RATIO_1_1, AspectFormat.RATIO_9_16).forEach { fmt ->
                    FilterChip(
                        selected = state.format == fmt,
                        onClick = { onUpdate { it.copy(format = fmt) } },
                        label = { Text(fmt.label, style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = StudioViolet, selectedLabelColor = Color.White),
                    )
                }
            }
            FilterChip(
                selected = state.useHindiFont,
                onClick = { onUpdate { it.copy(useHindiFont = !it.useHindiFont) } },
                leadingIcon = { Icon(Icons.Filled.Translate, contentDescription = null, modifier = Modifier.size(16.dp)) },
                label = { Text("हिन्दी", style = MaterialTheme.typography.labelMedium) },
                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = StudioCyan, selectedLabelColor = Color(0xFF070C17), selectedLeadingIconColor = Color(0xFF070C17)),
            )
        }

        OutlinedButton(
            onClick = onOpenBrandDrawer,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, StudioBorder),
        ) {
            Icon(Icons.Filled.Storefront, contentDescription = null, tint = StudioCyan, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Auto-filled: ${brand.shopName} · ${brand.phone}", color = StudioTextPrimary, maxLines = 1, modifier = Modifier.weight(1f))
            Icon(Icons.Filled.Edit, contentDescription = "Edit shop details", tint = StudioCyan, modifier = Modifier.size(16.dp))
        }

        Column {
            Text("Shop Offer Templates (${TemplatesCatalog.posterTemplates.size})", style = MaterialTheme.typography.titleSmall, color = StudioTextPrimary)
            Spacer(modifier = Modifier.height(6.dp))
            TemplateSwatchCarousel(
                templates = TemplatesCatalog.posterTemplates,
                templateThumbnails = templateThumbnails,
                selectedId = state.templateId,
                unlockedIds = unlockedIds,
                onSelect = onSelectTemplate,
            )
        }

        GlassCard {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(value = state.headline, onValueChange = { v -> onUpdate { it.copy(headline = v) } }, label = { Text("Offer Headline (e.g., FLAT 50% OFF)") }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("poster_headline_input"))
                OutlinedTextField(value = state.badgeText, onValueChange = { v -> onUpdate { it.copy(badgeText = v) } }, label = { Text("Offer Ribbon Badge") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = state.noteText, onValueChange = { v -> onUpdate { it.copy(noteText = v) } }, label = { Text("Short Note / Terms") }, maxLines = 2, modifier = Modifier.fillMaxWidth())

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = { photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                        modifier = Modifier.weight(1f).height(48.dp).testTag("upload_poster_photo_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = StudioViolet),
                    ) {
                        Icon(Icons.Filled.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (state.photoPath != null) "Change Product Photo" else "Upload Product Photo")
                    }
                    if (state.photoPath != null) {
                        IconButton(onClick = onClearPhoto) { Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove product photo", tint = StudioRose) }
                    }
                }
                if (state.photoPath != null) {
                    LabeledSlider("Product Brightness", "${(state.photoBrightness * 100).toInt()}%", state.photoBrightness, -0.35f..0.35f) { v -> onUpdate { it.copy(photoBrightness = v) } }
                    LabeledSlider("Product Contrast", String.format("%.2fx", state.photoContrast), state.photoContrast, 0.7f..1.6f) { v -> onUpdate { it.copy(photoContrast = v) } }
                }
            }
        }
    }
}

@Composable
fun FestivalEditorControls(
    state: FestivalEditorState,
    brand: BrandProfile,
    templateThumbnails: Map<String, Bitmap>,
    unlockedIds: Set<String>,
    onUpdate: ((FestivalEditorState) -> FestivalEditorState) -> Unit,
    onSelectTemplate: (TemplateSpec) -> Unit,
    onOpenBrandDrawer: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(AspectFormat.RATIO_1_1, AspectFormat.RATIO_9_16).forEach { fmt ->
                    FilterChip(
                        selected = state.format == fmt,
                        onClick = { onUpdate { it.copy(format = fmt) } },
                        label = { Text(fmt.label, style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = StudioViolet, selectedLabelColor = Color.White),
                    )
                }
            }
            FilterChip(
                selected = state.useHindiFont,
                onClick = { onUpdate { it.copy(useHindiFont = !it.useHindiFont) } },
                leadingIcon = { Icon(Icons.Filled.Translate, contentDescription = null, modifier = Modifier.size(16.dp)) },
                label = { Text("हिन्दी", style = MaterialTheme.typography.labelMedium) },
                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = StudioCyan, selectedLabelColor = Color(0xFF070C17), selectedLeadingIconColor = Color(0xFF070C17)),
            )
        }

        Column {
            Text("Islamic & Indian Celebrations (${TemplatesCatalog.festivalTemplates.size})", style = MaterialTheme.typography.titleSmall, color = StudioTextPrimary)
            Spacer(modifier = Modifier.height(6.dp))
            TemplateSwatchCarousel(
                templates = TemplatesCatalog.festivalTemplates,
                templateThumbnails = templateThumbnails,
                selectedId = state.templateId,
                unlockedIds = unlockedIds,
                onSelect = onSelectTemplate,
            )
        }

        OutlinedButton(
            onClick = onOpenBrandDrawer,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, StudioBorder),
        ) {
            Icon(Icons.Filled.Storefront, contentDescription = null, tint = StudioCyan, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Sender: ${brand.shopName} · ${brand.phone}", color = StudioTextPrimary, maxLines = 1, modifier = Modifier.weight(1f))
            Icon(Icons.Filled.Edit, contentDescription = "Edit sender brand", tint = StudioCyan, modifier = Modifier.size(16.dp))
        }

        GlassCard {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = state.greetingTitle,
                    onValueChange = { v -> onUpdate { it.copy(greetingTitle = v) } },
                    label = { Text("Greeting Title (e.g., Eid Mubarak / शुभ दीपावली)") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth().testTag("festival_title_input"),
                )
                OutlinedTextField(
                    value = state.badgeText,
                    onValueChange = { v -> onUpdate { it.copy(badgeText = v) } },
                    label = { Text("Occasion Ribbon") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = state.wishesNote,
                    onValueChange = { v -> onUpdate { it.copy(wishesNote = v) } },
                    label = { Text("Wishes / Greeting Message") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
fun CardEditorControls(
    state: CardEditorState,
    brand: BrandProfile,
    templateThumbnails: Map<String, Bitmap>,
    unlockedIds: Set<String>,
    onUpdate: ((CardEditorState) -> CardEditorState) -> Unit,
    onSelectTemplate: (TemplateSpec) -> Unit,
    onOpenBrandDrawer: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Column {
            Text("Executive Card Templates (${TemplatesCatalog.cardTemplates.size})", style = MaterialTheme.typography.titleSmall, color = StudioTextPrimary)
            Spacer(modifier = Modifier.height(6.dp))
            TemplateSwatchCarousel(
                templates = TemplatesCatalog.cardTemplates,
                templateThumbnails = templateThumbnails,
                selectedId = state.templateId,
                unlockedIds = unlockedIds,
                onSelect = onSelectTemplate,
            )
        }

        GlassCard {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Auto-Populated Card Profile", style = MaterialTheme.typography.titleSmall, color = StudioCyan)
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("${brand.ownerName} • ${brand.role}", style = MaterialTheme.typography.bodyLarge, color = StudioTextPrimary, fontWeight = FontWeight.SemiBold)
                    Text(brand.shopName, style = MaterialTheme.typography.bodyMedium, color = StudioTextSecondary)
                    Text("${brand.phone}  |  ${brand.emailOrSocial}", style = MaterialTheme.typography.bodyMedium, color = StudioTextSecondary)
                    Text(brand.address, style = MaterialTheme.typography.bodyMedium, color = StudioTextSecondary)
                }
                Button(
                    onClick = onOpenBrandDrawer,
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("edit_card_brand_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = StudioViolet),
                ) {
                    Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Edit Brand, Contact & Logo")
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Show Tagline", style = MaterialTheme.typography.bodyMedium, color = StudioTextSecondary)
                    Switch(checked = state.includeTagline, onCheckedChange = { v -> onUpdate { it.copy(includeTagline = v) } }, colors = SwitchDefaults.colors(checkedTrackColor = StudioCyan))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Show QR Corner Badge", style = MaterialTheme.typography.bodyMedium, color = StudioTextSecondary)
                    Switch(checked = state.showQrBadge, onCheckedChange = { v -> onUpdate { it.copy(showQrBadge = v) } }, colors = SwitchDefaults.colors(checkedTrackColor = StudioCyan))
                }
            }
        }
    }
}

@Composable
fun LogoStudioControls(
    state: LogoEditorState,
    onUpdate: ((LogoEditorState) -> LogoEditorState) -> Unit,
    onApplyAsBrandLogo: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // 8 Distinct Modern Vector Logo Styles
        Column {
            Text("8 Modern Vector Logo Styles", style = MaterialTheme.typography.titleSmall, color = StudioTextPrimary)
            Spacer(modifier = Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LogoStyle.entries) { style ->
                    val selected = state.style == style
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .border(
                                width = if (selected) 1.5.dp else 1.dp,
                                brush = if (selected) Brush.linearGradient(listOf(StudioViolet, StudioCyan))
                                else Brush.linearGradient(listOf(StudioBorder, StudioBorder)),
                                shape = RoundedCornerShape(12.dp),
                            )
                            .clickable { onUpdate { it.copy(style = style) } }
                            .testTag("logo_style_${style.name.lowercase()}"),
                        color = if (selected) StudioPanel else Color(0xFF0E1629),
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                            Text(
                                text = style.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) Color.White else StudioTextSecondary,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            )
                        }
                    }
                }
            }
        }

        GlassCard {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = state.brandName,
                    onValueChange = { v -> onUpdate { it.copy(brandName = v) } },
                    label = { Text("Brand / Shop Name (English or हिन्दी)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("logo_brand_name_input"),
                )
                OutlinedTextField(
                    value = state.slogan,
                    onValueChange = { v -> onUpdate { it.copy(slogan = v) } },
                    label = { Text("Subtext / Slogan") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )

                Text("Icon Symbol Picker", style = MaterialTheme.typography.labelMedium, color = StudioTextSecondary)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(LogoSymbol.entries) { sym ->
                        FilterChip(
                            selected = state.symbol == sym,
                            onClick = { onUpdate { it.copy(symbol = sym) } },
                            label = { Text(sym.label, style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = StudioViolet, selectedLabelColor = Color.White),
                        )
                    }
                }

                Text("Color Duo Palette", style = MaterialTheme.typography.labelMedium, color = StudioTextSecondary)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(TemplatesCatalog.logoColorPairs, key = { it.id }) { pair ->
                        val selected = state.colorPairId == pair.id
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(listOf(Color(pair.primary), Color(pair.secondary))))
                                .border(if (selected) 2.5.dp else 1.dp, if (selected) Color.White else StudioBorder, CircleShape)
                                .clickable { onUpdate { it.copy(colorPairId = pair.id) } },
                            contentAlignment = Alignment.Center,
                        ) {
                            if (selected) {
                                Icon(Icons.Filled.Check, contentDescription = pair.label, tint = Color(0xFF070C17), modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Transparency Checkerboard", style = MaterialTheme.typography.bodyMedium, color = StudioTextSecondary)
                    Switch(checked = state.showCheckerboard, onCheckedChange = { c -> onUpdate { it.copy(showCheckerboard = c) } }, colors = SwitchDefaults.colors(checkedTrackColor = StudioCyan))
                }

                Button(
                    onClick = onApplyAsBrandLogo,
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("apply_brand_logo_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = StudioViolet),
                ) {
                    Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Set as Active Brand Logo (Auto-fills Posters)", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
