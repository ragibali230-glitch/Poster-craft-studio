package com.example.ui

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.canvas.MediaExportHelper
import com.example.canvas.PosterCanvasRenderer
import com.example.canvas.SmartLogoGenerator
import com.example.data.AdModalState
import com.example.data.AspectFormat
import com.example.data.BrandProfile
import com.example.data.CanvasElementId
import com.example.data.CardEditorState
import com.example.data.ExportFormat
import com.example.data.FestivalEditorState
import com.example.data.LayoutAdjustments
import com.example.data.LocalStorageRepository
import com.example.data.LogoEditorState
import com.example.data.LogoStyle
import com.example.data.PosterEditorState
import com.example.data.StudioType
import com.example.data.TemplateSpec
import com.example.data.TemplatesCatalog
import com.example.data.ThumbnailEditorState
import com.example.monetization.AdManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class StudioUiState(
    val activeStudio: StudioType = StudioType.THUMBNAIL,
    val brand: BrandProfile = BrandProfile(),
    val logoBitmap: Bitmap? = null,
    val thumbnailState: ThumbnailEditorState = ThumbnailEditorState(),
    val thumbnailPhotoBitmap: Bitmap? = null,
    val posterState: PosterEditorState = PosterEditorState(),
    val posterPhotoBitmap: Bitmap? = null,
    val festivalState: FestivalEditorState = FestivalEditorState(),
    val cardState: CardEditorState = CardEditorState(),
    val logoEditorState: LogoEditorState = LogoEditorState(),
    val adjustmentsByStudio: Map<StudioType, LayoutAdjustments> = emptyMap(),
    val canUndo: Boolean = false,
    val unlockedTemplateIds: Set<String> = emptySet(),
    val templateThumbnails: Map<String, Bitmap> = emptyMap(),
    val showBrandDrawer: Boolean = false,
    val adModal: AdModalState = AdModalState(),
    val isExporting: Boolean = false,
    val toastMessage: String? = null,
    val previewVersion: Int = 0,
) {
    val activeAdjustments: LayoutAdjustments
        get() = adjustmentsByStudio[activeStudio] ?: LayoutAdjustments()

    val activeTemplate: TemplateSpec
        get() = when (activeStudio) {
            StudioType.THUMBNAIL -> TemplatesCatalog.findById(thumbnailState.templateId)
            StudioType.POSTER -> TemplatesCatalog.findById(posterState.templateId)
            StudioType.FESTIVAL -> TemplatesCatalog.findById(festivalState.templateId)
            StudioType.CARD -> TemplatesCatalog.findById(cardState.templateId)
            StudioType.LOGO -> TemplatesCatalog.thumbnailTemplates.first()
        }
}

class StudioViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = LocalStorageRepository(application)
    private val undoStacks = mutableMapOf<StudioType, ArrayDeque<LayoutAdjustments>>()
    private var toastJob: Job? = null
    private var adTimerJob: Job? = null

    private val adManager = AdManager(
        onShowRewardedModal = { templateId, templateName ->
            _uiState.update {
                it.copy(
                    adModal = AdModalState(
                        isVisible = true,
                        templateId = templateId,
                        templateName = templateName,
                        isPlaying = false,
                        secondsRemaining = 3,
                        isInterstitial = false,
                    ),
                )
            }
        },
        onShowInterstitialModal = {
            _uiState.update {
                it.copy(
                    adModal = AdModalState(
                        isVisible = true,
                        templateName = "Sponsor Break",
                        isPlaying = true,
                        secondsRemaining = 2,
                        isInterstitial = true,
                    ),
                )
            }
            startAdCountdown(isRewarded = false)
        },
    )

    private val _uiState = MutableStateFlow(StudioUiState())
    val uiState: StateFlow<StudioUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val savedBrand = repo.loadBrandProfile()
            val unlocked = repo.loadUnlockedTemplates()
            var activeLogo = withContext(Dispatchers.IO) {
                repo.loadBitmap(savedBrand.customLogoPath ?: savedBrand.generatedLogoPath)
            }
            var finalBrand = savedBrand
            if (activeLogo == null) {
                val generated = withContext(Dispatchers.Default) {
                    SmartLogoGenerator.generateLogoBitmap(application, savedBrand.shopName, savedBrand.logoStyle)
                }
                val savedPath = withContext(Dispatchers.IO) {
                    repo.saveBitmapAsset("smart_logo_${savedBrand.logoStyle.name.lowercase()}.png", generated)
                }
                finalBrand = savedBrand.copy(generatedLogoPath = savedPath)
                repo.saveBrandProfile(finalBrand)
                activeLogo = generated
            }
            _uiState.update {
                it.copy(
                    brand = finalBrand,
                    logoBitmap = activeLogo,
                    logoEditorState = it.logoEditorState.copy(
                        brandName = finalBrand.shopName,
                        slogan = finalBrand.tagline.take(22),
                        style = finalBrand.logoStyle,
                    ),
                    unlockedTemplateIds = unlocked,
                    previewVersion = it.previewVersion + 1,
                )
            }
            // Pre-render REAL miniature template previews offscreen for all tabs
            generateAllTemplatePreviews(finalBrand, activeLogo)
        }
    }

    private fun generateAllTemplatePreviews(brand: BrandProfile, logo: Bitmap?) {
        viewModelScope.launch(Dispatchers.Default) {
            val app = getApplication<Application>()
            val allTemplates = TemplatesCatalog.thumbnailTemplates +
                TemplatesCatalog.posterTemplates +
                TemplatesCatalog.festivalTemplates +
                TemplatesCatalog.cardTemplates
            val generated = mutableMapOf<String, Bitmap>()
            allTemplates.forEach { tpl ->
                val bmp = PosterCanvasRenderer.renderTemplateThumbnail(app, tpl, brand, logo)
                generated[tpl.id] = bmp
                if (generated.size % 4 == 0) {
                    val snapshot = generated.toMap()
                    _uiState.update { it.copy(templateThumbnails = snapshot) }
                }
            }
            _uiState.update { it.copy(templateThumbnails = generated.toMap()) }
        }
    }

    fun selectStudio(studio: StudioType) {
        _uiState.update {
            it.copy(
                activeStudio = studio,
                canUndo = undoStacks[studio]?.isNotEmpty() == true,
                previewVersion = it.previewVersion + 1,
            )
        }
    }

    fun openBrandDrawer(open: Boolean) {
        _uiState.update { it.copy(showBrandDrawer = open) }
    }

    fun saveBrandProfile(updated: BrandProfile) {
        repo.saveBrandProfile(updated)
        _uiState.update { it.copy(brand = updated, previewVersion = it.previewVersion + 1) }
        generateAllTemplatePreviews(updated, _uiState.value.logoBitmap)
        showToast("Brand profile saved offline ✓")
    }

    fun generateSmartLogo(shopName: String, style: LogoStyle) {
        viewModelScope.launch {
            val app = getApplication<Application>()
            val bitmap = withContext(Dispatchers.Default) {
                SmartLogoGenerator.generateLogoBitmap(app, shopName.trim().ifEmpty { "PC" }, style)
            }
            val savedPath = withContext(Dispatchers.IO) {
                repo.saveBitmapAsset("smart_logo_${System.currentTimeMillis()}.png", bitmap)
            }
            val updatedBrand = _uiState.value.brand.copy(
                shopName = shopName,
                logoStyle = style,
                customLogoPath = null,
                generatedLogoPath = savedPath,
            )
            repo.saveBrandProfile(updatedBrand)
            _uiState.update {
                it.copy(brand = updatedBrand, logoBitmap = bitmap, previewVersion = it.previewVersion + 1)
            }
            showToast("${style.label} logo generated!")
        }
    }

    fun applyLogoStudioAsBrandLogo() {
        viewModelScope.launch {
            val app = getApplication<Application>()
            val logoState = _uiState.value.logoEditorState
            val bitmap = withContext(Dispatchers.Default) {
                SmartLogoGenerator.generateFromEditorState(app, logoState, size = 1080)
            }
            val savedPath = withContext(Dispatchers.IO) {
                repo.saveBitmapAsset("pro_logo_${System.currentTimeMillis()}.png", bitmap)
            }
            val updatedBrand = _uiState.value.brand.copy(
                shopName = logoState.brandName.ifBlank { _uiState.value.brand.shopName },
                logoStyle = logoState.style,
                customLogoPath = null,
                generatedLogoPath = savedPath,
            )
            repo.saveBrandProfile(updatedBrand)
            _uiState.update {
                it.copy(brand = updatedBrand, logoBitmap = bitmap, previewVersion = it.previewVersion + 1)
            }
            generateAllTemplatePreviews(updatedBrand, bitmap)
            showToast("Applied as active Brand Logo across all studios ✓")
        }
    }

    fun uploadCustomLogo(uri: Uri) {
        viewModelScope.launch {
            val path = withContext(Dispatchers.IO) {
                repo.importPhotoFromUri(uri, "custom_logo_${System.currentTimeMillis()}.png", maxDimension = 768)
            }
            if (path == null) {
                showToast("Could not load selected logo image")
                return@launch
            }
            val bitmap = withContext(Dispatchers.IO) { repo.loadBitmap(path) }
            val updated = _uiState.value.brand.copy(customLogoPath = path)
            repo.saveBrandProfile(updated)
            _uiState.update { it.copy(brand = updated, logoBitmap = bitmap, previewVersion = it.previewVersion + 1) }
            showToast("Custom PNG logo applied!")
        }
    }

    fun selectTemplate(template: TemplateSpec) {
        val state = _uiState.value
        val isUnlocked = !template.isPro || template.id in state.unlockedTemplateIds
        if (!isUnlocked) {
            adManager.showRewarded(template.id, template.name) {
                repo.unlockTemplate(template.id)
                _uiState.update { current -> current.copy(unlockedTemplateIds = current.unlockedTemplateIds + template.id) }
                applyTemplateId(template)
                showToast("Unlocked \"${template.name}\" in HD!")
            }
            return
        }
        applyTemplateId(template)
    }

    private fun applyTemplateId(template: TemplateSpec) {
        _uiState.update { current ->
            when (template.studioType) {
                StudioType.THUMBNAIL -> current.copy(
                    thumbnailState = current.thumbnailState.copy(templateId = template.id),
                    previewVersion = current.previewVersion + 1,
                )
                StudioType.POSTER -> current.copy(
                    posterState = current.posterState.copy(templateId = template.id),
                    previewVersion = current.previewVersion + 1,
                )
                StudioType.FESTIVAL -> current.copy(
                    festivalState = current.festivalState.copy(
                        templateId = template.id,
                        greetingTitle = template.sampleHeadline,
                        badgeText = template.sampleBadge,
                        wishesNote = template.sampleSub,
                    ),
                    previewVersion = current.previewVersion + 1,
                )
                StudioType.CARD -> current.copy(
                    cardState = current.cardState.copy(templateId = template.id),
                    previewVersion = current.previewVersion + 1,
                )
                StudioType.LOGO -> current
            }
        }
    }

    fun startRewardedAdPlayback() {
        _uiState.update { it.copy(adModal = it.adModal.copy(isPlaying = true, secondsRemaining = 3)) }
        startAdCountdown(isRewarded = true)
    }

    private fun startAdCountdown(isRewarded: Boolean) {
        adTimerJob?.cancel()
        adTimerJob = viewModelScope.launch {
            for (sec in 3 downTo 1) {
                _uiState.update { it.copy(adModal = it.adModal.copy(secondsRemaining = sec)) }
                delay(850L)
            }
            _uiState.update { it.copy(adModal = AdModalState()) }
            if (isRewarded) adManager.completeRewarded()
        }
    }

    fun dismissAdModal() {
        adTimerJob?.cancel()
        adManager.cancelRewarded()
        _uiState.update { it.copy(adModal = AdModalState()) }
    }

    // --- Editor State Updaters ---
    fun updateThumbnailState(transform: (ThumbnailEditorState) -> ThumbnailEditorState) {
        _uiState.update { it.copy(thumbnailState = transform(it.thumbnailState), previewVersion = it.previewVersion + 1) }
    }

    fun importThumbnailPhoto(uri: Uri) {
        viewModelScope.launch {
            val path = withContext(Dispatchers.IO) { repo.importPhotoFromUri(uri, "thumb_photo_${System.currentTimeMillis()}.png") }
            if (path == null) { showToast("Could not load photo"); return@launch }
            val bmp = withContext(Dispatchers.IO) { repo.loadBitmap(path) }
            _uiState.update { it.copy(thumbnailState = it.thumbnailState.copy(photoPath = path), thumbnailPhotoBitmap = bmp, previewVersion = it.previewVersion + 1) }
            showToast("Photo added to thumbnail!")
        }
    }

    fun clearThumbnailPhoto() {
        _uiState.update { it.copy(thumbnailState = it.thumbnailState.copy(photoPath = null), thumbnailPhotoBitmap = null, previewVersion = it.previewVersion + 1) }
    }

    fun updatePosterState(transform: (PosterEditorState) -> PosterEditorState) {
        _uiState.update { it.copy(posterState = transform(it.posterState), previewVersion = it.previewVersion + 1) }
    }

    fun importPosterPhoto(uri: Uri) {
        viewModelScope.launch {
            val path = withContext(Dispatchers.IO) { repo.importPhotoFromUri(uri, "poster_photo_${System.currentTimeMillis()}.png") }
            if (path == null) { showToast("Could not load product photo"); return@launch }
            val bmp = withContext(Dispatchers.IO) { repo.loadBitmap(path) }
            _uiState.update { it.copy(posterState = it.posterState.copy(photoPath = path), posterPhotoBitmap = bmp, previewVersion = it.previewVersion + 1) }
            showToast("Product photo added!")
        }
    }

    fun clearPosterPhoto() {
        _uiState.update { it.copy(posterState = it.posterState.copy(photoPath = null), posterPhotoBitmap = null, previewVersion = it.previewVersion + 1) }
    }

    fun updateFestivalState(transform: (FestivalEditorState) -> FestivalEditorState) {
        _uiState.update { it.copy(festivalState = transform(it.festivalState), previewVersion = it.previewVersion + 1) }
    }

    fun updateCardState(transform: (CardEditorState) -> CardEditorState) {
        _uiState.update { it.copy(cardState = transform(it.cardState), previewVersion = it.previewVersion + 1) }
    }

    fun updateLogoEditorState(transform: (LogoEditorState) -> LogoEditorState) {
        _uiState.update { it.copy(logoEditorState = transform(it.logoEditorState), previewVersion = it.previewVersion + 1) }
    }

    // --- Pro Layout Adjustments & Undo ---
    private fun pushUndoSnapshot(studio: StudioType, current: LayoutAdjustments) {
        val stack = undoStacks.getOrPut(studio) { ArrayDeque() }
        if (stack.size >= 25) stack.removeFirst()
        stack.addLast(current)
    }

    fun toggleAdjustMode(enabled: Boolean) {
        val studio = _uiState.value.activeStudio
        _uiState.update { state ->
            val updated = state.activeAdjustments.copy(adjustModeEnabled = enabled)
            state.copy(adjustmentsByStudio = state.adjustmentsByStudio + (studio to updated), previewVersion = state.previewVersion + 1)
        }
    }

    fun selectCanvasElement(element: CanvasElementId) {
        val studio = _uiState.value.activeStudio
        _uiState.update { state ->
            state.copy(adjustmentsByStudio = state.adjustmentsByStudio + (studio to state.activeAdjustments.copy(selectedElement = element)), previewVersion = state.previewVersion + 1)
        }
    }

    fun startDragSnapshot() {
        val state = _uiState.value
        pushUndoSnapshot(state.activeStudio, state.activeAdjustments)
        _uiState.update { it.copy(canUndo = true) }
    }

    fun dragSelectedElement(deltaXFraction: Float, deltaYFraction: Float) {
        val studio = _uiState.value.activeStudio
        _uiState.update { state ->
            val curr = state.activeAdjustments
            val el = curr.selectedElement
            val oldT = curr.transformOf(el)
            val newT = oldT.copy(
                offsetX = (oldT.offsetX + deltaXFraction).coerceIn(-0.45f, 0.45f),
                offsetY = (oldT.offsetY + deltaYFraction).coerceIn(-0.45f, 0.45f),
            )
            state.copy(adjustmentsByStudio = state.adjustmentsByStudio + (studio to curr.copy(transforms = curr.transforms + (el to newT))), previewVersion = state.previewVersion + 1)
        }
    }

    fun updateSelectedScale(scale: Float) {
        val studio = _uiState.value.activeStudio
        _uiState.update { state ->
            val curr = state.activeAdjustments
            val el = curr.selectedElement
            val newT = curr.transformOf(el).copy(scale = scale.coerceIn(0.5f, 1.9f))
            state.copy(adjustmentsByStudio = state.adjustmentsByStudio + (studio to curr.copy(transforms = curr.transforms + (el to newT))), previewVersion = state.previewVersion + 1)
        }
    }

    fun updateStrokeAndShadow(strokeWidth: Float? = null, shadowDepth: Float? = null, colorOverrideId: String? = null, clearColor: Boolean = false) {
        val studio = _uiState.value.activeStudio
        _uiState.update { state ->
            val curr = state.activeAdjustments
            pushUndoSnapshot(studio, curr)
            val updated = curr.copy(
                textStrokeWidth = strokeWidth ?: curr.textStrokeWidth,
                shadowDepth = shadowDepth ?: curr.shadowDepth,
                colorOverrideId = if (clearColor) null else (colorOverrideId ?: curr.colorOverrideId),
            )
            state.copy(adjustmentsByStudio = state.adjustmentsByStudio + (studio to updated), canUndo = true, previewVersion = state.previewVersion + 1)
        }
    }

    fun undoLayout() {
        val studio = _uiState.value.activeStudio
        val stack = undoStacks[studio] ?: return
        if (stack.isEmpty()) return
        val previous = stack.removeLast()
        _uiState.update { state ->
            state.copy(
                adjustmentsByStudio = state.adjustmentsByStudio + (studio to previous.copy(adjustModeEnabled = state.activeAdjustments.adjustModeEnabled)),
                canUndo = stack.isNotEmpty(),
                previewVersion = state.previewVersion + 1,
            )
        }
        showToast("Undid last layout change")
    }

    fun resetLayout() {
        val studio = _uiState.value.activeStudio
        val curr = _uiState.value.activeAdjustments
        pushUndoSnapshot(studio, curr)
        _uiState.update { state ->
            state.copy(adjustmentsByStudio = state.adjustmentsByStudio + (studio to LayoutAdjustments(adjustModeEnabled = curr.adjustModeEnabled)), canUndo = true, previewVersion = state.previewVersion + 1)
        }
        showToast("Layout reset to default")
    }

    fun renderCurrentDesign(width: Int, height: Int, showGuides: Boolean): Bitmap {
        val state = _uiState.value
        val app = getApplication<Application>()
        return when (state.activeStudio) {
            StudioType.THUMBNAIL -> PosterCanvasRenderer.renderThumbnail(
                app, state.thumbnailState, state.brand, state.activeTemplate, state.activeAdjustments,
                state.thumbnailPhotoBitmap, state.logoBitmap, width, height, showGuides,
            )
            StudioType.POSTER -> PosterCanvasRenderer.renderPoster(
                app, state.posterState, state.brand, state.activeTemplate, state.activeAdjustments,
                state.posterPhotoBitmap, state.logoBitmap, width, height, showGuides,
            )
            StudioType.FESTIVAL -> PosterCanvasRenderer.renderFestival(
                app, state.festivalState, state.brand, state.activeTemplate, state.activeAdjustments,
                state.logoBitmap, width, height, showGuides,
            )
            StudioType.CARD -> PosterCanvasRenderer.renderBusinessCard(
                app, state.cardState, state.brand, state.activeTemplate, state.activeAdjustments,
                state.logoBitmap, width, height, showGuides,
            )
            StudioType.LOGO -> SmartLogoGenerator.generateFromEditorState(app, state.logoEditorState, size = minOf(width, height))
        }
    }

    fun activeExportFormat(): AspectFormat {
        val state = _uiState.value
        return when (state.activeStudio) {
            StudioType.THUMBNAIL -> state.thumbnailState.format
            StudioType.POSTER -> state.posterState.format
            StudioType.FESTIVAL -> state.festivalState.format
            StudioType.CARD -> AspectFormat.CARD_LANDSCAPE
            StudioType.LOGO -> AspectFormat.LOGO_SQUARE
        }
    }

    fun exportDesign(format: ExportFormat) {
        if (_uiState.value.isExporting) return
        viewModelScope.launch {
            _uiState.update { it.copy(isExporting = true) }
            val fmt = activeExportFormat()
            val baseName = "PosterCraft_${_uiState.value.activeStudio.name.lowercase()}"
            val result = withContext(Dispatchers.Default) {
                val hdBitmap = renderCurrentDesign(fmt.exportW, fmt.exportH, showGuides = false)
                val saveRes = MediaExportHelper.saveToGallery(getApplication(), hdBitmap, baseName, format)
                hdBitmap.recycle()
                saveRes
            }
            _uiState.update { it.copy(isExporting = false) }
            result.onSuccess {
                val label = if (_uiState.value.activeStudio == StudioType.LOGO && format == ExportFormat.PNG) {
                    "Saved Transparent ${fmt.exportW}×${fmt.exportH} PNG ✓"
                } else {
                    "Saved ${fmt.exportW}×${fmt.exportH} ${format.label} to Gallery ✓"
                }
                showToast(label)
                adManager.showInterstitialIfEligible()
            }.onFailure { err ->
                showToast("Export failed: ${err.localizedMessage ?: "error"}")
            }
        }
    }

    fun shareCurrentDesign() {
        if (_uiState.value.isExporting) return
        viewModelScope.launch {
            _uiState.update { it.copy(isExporting = true) }
            val fmt = activeExportFormat()
            val baseName = "PosterCraft_${_uiState.value.activeStudio.name.lowercase()}"
            val hdBitmap = withContext(Dispatchers.Default) {
                renderCurrentDesign(fmt.exportW, fmt.exportH, showGuides = false)
            }
            val result = withContext(Dispatchers.IO) {
                MediaExportHelper.shareImage(getApplication(), hdBitmap, baseName, ExportFormat.PNG)
            }
            hdBitmap.recycle()
            _uiState.update { it.copy(isExporting = false) }
            result.onFailure { showToast("Unable to open share sheet") }
        }
    }

    private fun showToast(message: String) {
        toastJob?.cancel()
        _uiState.update { it.copy(toastMessage = message) }
        toastJob = viewModelScope.launch {
            delay(2800L)
            _uiState.update { it.copy(toastMessage = null) }
        }
    }
}
