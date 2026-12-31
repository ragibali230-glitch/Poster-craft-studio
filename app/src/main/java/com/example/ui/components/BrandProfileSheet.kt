package com.example.ui.components

import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BrandProfile
import com.example.data.LogoStyle
import com.example.ui.theme.StudioBorder
import com.example.ui.theme.StudioCyan
import com.example.ui.theme.StudioPanel
import com.example.ui.theme.StudioSurface
import com.example.ui.theme.StudioTextPrimary
import com.example.ui.theme.StudioTextSecondary
import com.example.ui.theme.StudioViolet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrandProfileSheet(
    brand: BrandProfile,
    logoBitmap: Bitmap?,
    onSave: (BrandProfile) -> Unit,
    onGenerateLogo: (String, LogoStyle) -> Unit,
    onUploadLogo: (Uri) -> Unit,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var shopName by remember(brand.shopName) { mutableStateOf(brand.shopName) }
    var tagline by remember(brand.tagline) { mutableStateOf(brand.tagline) }
    var phone by remember(brand.phone) { mutableStateOf(brand.phone) }
    var address by remember(brand.address) { mutableStateOf(brand.address) }
    var ownerName by remember(brand.ownerName) { mutableStateOf(brand.ownerName) }
    var role by remember(brand.role) { mutableStateOf(brand.role) }
    var emailSocial by remember(brand.emailOrSocial) { mutableStateOf(brand.emailOrSocial) }
    var selectedStyle by remember(brand.logoStyle) { mutableStateOf(brand.logoStyle) }

    val logoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri -> if (uri != null) onUploadLogo(uri) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = StudioSurface,
        contentColor = StudioTextPrimary,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text("My Shop / Brand", style = MaterialTheme.typography.headlineMedium, color = StudioTextPrimary)
                    Text("Auto-fills every poster, festival card & visiting card", style = MaterialTheme.typography.bodyMedium, color = StudioTextSecondary)
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Close brand drawer", tint = StudioTextSecondary)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            GlassCard {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(76.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFF0A1020))
                                .border(2.dp, Brush.linearGradient(listOf(StudioViolet, StudioCyan)), RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center,
                        ) {
                            TransparencyCheckerboard(modifier = Modifier.matchParentSize())
                            if (logoBitmap != null) {
                                Image(
                                    bitmap = logoBitmap.asImageBitmap(),
                                    contentDescription = "Saved brand PNG logo",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.size(66.dp),
                                )
                            } else {
                                Text("LOGO", style = MaterialTheme.typography.labelSmall, color = StudioTextSecondary)
                            }
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { onGenerateLogo(shopName, selectedStyle) },
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("generate_smart_logo_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = StudioViolet),
                            ) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Quick Smart Logo", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = {
                                    logoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                                },
                                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("upload_custom_logo_button"),
                                shape = RoundedCornerShape(12.dp),
                            ) {
                                Icon(Icons.Filled.Upload, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Upload Own PNG")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text("8 Modern Vector Styles (or use Logo Studio tab)", style = MaterialTheme.typography.labelMedium, color = StudioTextSecondary)
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(LogoStyle.entries) { style ->
                            val selected = style == selectedStyle
                            Surface(
                                modifier = Modifier
                                    .height(48.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .border(if (selected) 1.5.dp else 1.dp, if (selected) StudioCyan else StudioBorder, RoundedCornerShape(10.dp))
                                    .clickable {
                                        selectedStyle = style
                                        onGenerateLogo(shopName, style)
                                    },
                                color = if (selected) StudioPanel else Color(0xFF0C1324),
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp)) {
                                    Text(style.shortLabel, style = MaterialTheme.typography.labelMedium, color = if (selected) StudioCyan else StudioTextSecondary)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            OutlinedTextField(value = shopName, onValueChange = { shopName = it }, label = { Text("Shop / Channel Name") }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("brand_shop_name_input"))
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = tagline, onValueChange = { tagline = it }, label = { Text("Tagline") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone / WhatsApp Number") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Address / City") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(14.dp))
            Text("Digital Visiting Card Details", style = MaterialTheme.typography.titleSmall, color = StudioCyan)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(value = ownerName, onValueChange = { ownerName = it }, label = { Text("Owner Name") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = role, onValueChange = { role = it }, label = { Text("Role / Title") }, singleLine = true, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = emailSocial, onValueChange = { emailSocial = it }, label = { Text("Email / Instagram / Website") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(18.dp))
            Button(
                onClick = {
                    onSave(
                        brand.copy(
                            shopName = shopName.trim(),
                            tagline = tagline.trim(),
                            phone = phone.trim(),
                            address = address.trim(),
                            ownerName = ownerName.trim(),
                            role = role.trim(),
                            emailOrSocial = emailSocial.trim(),
                            logoStyle = selectedStyle,
                        ),
                    )
                    onDismiss()
                },
                modifier = Modifier.fillMaxWidth().height(50.dp).testTag("save_brand_profile_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = StudioCyan, contentColor = Color(0xFF070C17)),
            ) {
                Text("Save Brand Profile", fontWeight = FontWeight.Bold)
            }
        }
    }
}
