package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import com.example.data.CanvasElementId
import com.example.data.LayoutAdjustments
import com.example.data.TemplatesCatalog
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCyan
import com.example.ui.theme.StudioPanel
import com.example.ui.theme.StudioTextPrimary
import com.example.ui.theme.StudioTextSecondary
import com.example.ui.theme.StudioViolet

@Composable
fun AdjustLayoutPanel(
    adjustments: LayoutAdjustments,
    canUndo: Boolean,
    onToggleAdjust: (Boolean) -> Unit,
    onSelectElement: (CanvasElementId) -> Unit,
    onScaleChange: (Float) -> Unit,
    onStrokeChange: (Float) -> Unit,
    onShadowChange: (Float) -> Unit,
    onSelectColorOverride: (String?) -> Unit,
    onUndo: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier,
) {
    GlassCard(modifier = modifier) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Tune, contentDescription = null, tint = StudioCyan, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text("Adjust Layout", style = MaterialTheme.typography.titleSmall, color = StudioTextPrimary)
                        Text(
                            text = if (adjustments.adjustModeEnabled) "Drag directly on preview above" else "Toggle ON for drag, resize & glow",
                            style = MaterialTheme.typography.labelMedium,
                            color = StudioTextSecondary,
                        )
                    }
                }
                Switch(
                    checked = adjustments.adjustModeEnabled,
                    onCheckedChange = onToggleAdjust,
                    modifier = Modifier.testTag("adjust_layout_toggle"),
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = StudioCyan,
                    ),
                )
            }

            AnimatedVisibility(visible = adjustments.adjustModeEnabled) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    Text("Select Layer to Drag / Resize", style = MaterialTheme.typography.labelMedium, color = StudioTextSecondary)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(CanvasElementId.entries) { el ->
                            val selected = adjustments.selectedElement == el
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectElement(el) },
                                label = { Text(el.label, style = MaterialTheme.typography.labelMedium) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = StudioViolet,
                                    selectedLabelColor = Color.White,
                                ),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    val activeTransform = adjustments.transformOf(adjustments.selectedElement)
                    LabeledSlider(
                        label = "${adjustments.selectedElement.label} Size",
                        valueText = "${(activeTransform.scale * 100).toInt()}%",
                        value = activeTransform.scale,
                        valueRange = 0.5f..1.8f,
                        onValueChange = onScaleChange,
                    )
                    LabeledSlider(
                        label = "Text Stroke / Outline",
                        valueText = String.format("%.1fx", adjustments.textStrokeWidth),
                        value = adjustments.textStrokeWidth,
                        valueRange = 0f..2.4f,
                        onValueChange = onStrokeChange,
                    )
                    LabeledSlider(
                        label = "Shadow Depth",
                        valueText = String.format("%.1fx", adjustments.shadowDepth),
                        value = adjustments.shadowDepth,
                        valueRange = 0f..2.4f,
                        onValueChange = onShadowChange,
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Theme Gradient Override", style = MaterialTheme.typography.labelMedium, color = StudioTextSecondary)
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        item {
                            Surface(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .border(
                                        width = if (adjustments.colorOverrideId == null) 2.dp else 1.dp,
                                        color = if (adjustments.colorOverrideId == null) StudioCyan else StudioBorder,
                                        shape = CircleShape,
                                    )
                                    .clickable { onSelectColorOverride(null) },
                                color = StudioPanel,
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("Auto", style = MaterialTheme.typography.labelSmall, color = StudioTextPrimary)
                                }
                            }
                        }
                        items(TemplatesCatalog.colorOverrides, key = { it.id }) { theme ->
                            val selected = adjustments.colorOverrideId == theme.id
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.linearGradient(listOf(Color(theme.bgStart), Color(theme.bgEnd), Color(theme.accent))),
                                    )
                                    .border(
                                        width = if (selected) 2.5.dp else 1.dp,
                                        color = if (selected) Color.White else StudioBorder,
                                        shape = CircleShape,
                                    )
                                    .clickable { onSelectColorOverride(theme.id) },
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        OutlinedButton(
                            onClick = onUndo,
                            enabled = canUndo,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("undo_layout_button"),
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Undo", fontWeight = FontWeight.SemiBold)
                        }
                        OutlinedButton(
                            onClick = onReset,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("reset_layout_button"),
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Icon(Icons.Filled.RestartAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Reset Layout", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LabeledSlider(
    label: String,
    valueText: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = StudioTextSecondary)
            Text(valueText, style = MaterialTheme.typography.labelMedium, color = StudioCyan, fontWeight = FontWeight.Bold)
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            colors = SliderDefaults.colors(
                thumbColor = StudioCyan,
                activeTrackColor = StudioViolet,
                inactiveTrackColor = StudioBorder,
            ),
        )
    }
}
