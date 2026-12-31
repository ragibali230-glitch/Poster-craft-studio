package com.example.canvas

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.AspectFormat
import com.example.data.BgPattern
import com.example.data.BrandProfile
import com.example.data.CanvasElementId
import com.example.data.CardEditorState
import com.example.data.FestivalEditorState
import com.example.data.LayoutAdjustments
import com.example.data.PhotoStyle
import com.example.data.PosterEditorState
import com.example.data.StudioType
import com.example.data.TemplateFont
import com.example.data.TemplateSpec
import com.example.data.TemplatesCatalog
import com.example.data.ThumbnailEditorState
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

object PosterCanvasRenderer {

    private fun resolveTypeface(context: Context, font: TemplateFont, text: String): Typeface {
        val hasDevanagari = text.any { it in '\u0900'..'\u097F' }
        val resId = when {
            hasDevanagari || font == TemplateFont.DEVANAGARI -> R.font.noto_sans_devanagari
            font == TemplateFont.OSWALD -> R.font.oswald
            font == TemplateFont.MONTSERRAT -> R.font.montserrat
            else -> R.font.poppins
        }
        val base = try {
            ResourcesCompat.getFont(context, resId)
        } catch (_: Exception) {
            null
        } ?: Typeface.DEFAULT_BOLD
        return Typeface.create(base, Typeface.BOLD)
    }

    private fun applyColorOverride(template: TemplateSpec, adjustments: LayoutAdjustments): TemplateSpec {
        val override = adjustments.colorOverrideId?.let { id ->
            TemplatesCatalog.colorOverrides.firstOrNull { it.id == id }
        } ?: return template
        return template.copy(
            bgStart = override.bgStart,
            bgMid = blendColors(override.bgStart, override.bgEnd, 0.5f),
            bgEnd = override.bgEnd,
            accentPrimary = override.accent,
            badgeBg = override.accent,
            headlineColor = Color.WHITE,
            subTextColor = blendColors(Color.WHITE, override.accent, 0.25f),
            badgeText = 0xFF070C17.toInt(),
            isLightSurface = false,
        )
    }

    /**
     * Generates a REAL miniature visual preview of any complete template for the picker carousel.
     */
    fun renderTemplateThumbnail(
        context: Context,
        template: TemplateSpec,
        brand: BrandProfile,
        logoBitmap: Bitmap?,
    ): Bitmap {
        return when (template.studioType) {
            StudioType.THUMBNAIL -> renderThumbnail(
                context = context,
                state = ThumbnailEditorState(
                    format = AspectFormat.RATIO_16_9,
                    templateId = template.id,
                    headline = template.sampleHeadline,
                    badgeText = template.sampleBadge,
                    subText = template.sampleSub,
                ),
                brand = brand,
                templateBase = template,
                adjustments = LayoutAdjustments(),
                userPhoto = null,
                logoBitmap = logoBitmap,
                width = 320,
                height = 180,
                showSelectionGuides = false,
            )
            StudioType.POSTER -> renderPoster(
                context = context,
                state = PosterEditorState(
                    format = AspectFormat.RATIO_1_1,
                    templateId = template.id,
                    headline = template.sampleHeadline,
                    badgeText = template.sampleBadge,
                    noteText = template.sampleSub,
                ),
                brand = brand,
                templateBase = template,
                adjustments = LayoutAdjustments(),
                userPhoto = null,
                logoBitmap = logoBitmap,
                width = 240,
                height = 240,
                showSelectionGuides = false,
            )
            StudioType.FESTIVAL -> renderFestival(
                context = context,
                state = FestivalEditorState(
                    format = AspectFormat.RATIO_1_1,
                    templateId = template.id,
                    greetingTitle = template.sampleHeadline,
                    badgeText = template.sampleBadge,
                    wishesNote = template.sampleSub,
                ),
                brand = brand,
                templateBase = template,
                adjustments = LayoutAdjustments(),
                logoBitmap = logoBitmap,
                width = 240,
                height = 240,
                showSelectionGuides = false,
            )
            StudioType.CARD -> renderBusinessCard(
                context = context,
                state = CardEditorState(templateId = template.id),
                brand = brand,
                templateBase = template,
                adjustments = LayoutAdjustments(),
                logoBitmap = logoBitmap,
                width = 315,
                height = 180,
                showSelectionGuides = false,
            )
            StudioType.LOGO -> Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)
        }
    }

    fun renderThumbnail(
        context: Context,
        state: ThumbnailEditorState,
        brand: BrandProfile,
        templateBase: TemplateSpec,
        adjustments: LayoutAdjustments,
        userPhoto: Bitmap?,
        logoBitmap: Bitmap?,
        width: Int,
        height: Int,
        showSelectionGuides: Boolean = false,
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val t = applyColorOverride(templateBase, adjustments)
        val w = width.toFloat()
        val h = height.toFloat()
        val isPortrait = state.format == AspectFormat.RATIO_9_16
        val heroOnLeft = t.heroOnLeft && !isPortrait

        drawRichBackground(canvas, w, h, t)

        // Dramatic half-body / cutout-style editorial hero zone (NO boring circles!)
        val photoT = adjustments.transformOf(CanvasElementId.PHOTO)
        val baseRect = if (isPortrait) {
            RectF(w * 0.14f, h * 0.44f, w * 0.86f, h * 0.94f)
        } else if (heroOnLeft) {
            RectF(w * 0.02f, h * 0.08f, w * 0.44f, h * 0.99f)
        } else {
            RectF(w * 0.56f, h * 0.08f, w * 0.98f, h * 0.99f)
        }
        val bw = baseRect.width() * photoT.scale
        val bh = baseRect.height() * photoT.scale
        val bcx = baseRect.centerX() + photoT.offsetX * w
        val bcy = baseRect.centerY() + photoT.offsetY * h
        val heroRect = RectF(bcx - bw / 2f, bcy - bh / 2f, bcx + bw / 2f, bcy + bh / 2f)

        drawEditorialHeroPhoto(
            canvas = canvas,
            rect = heroRect,
            photo = userPhoto,
            style = t.photoStyle,
            accent = t.accentPrimary,
            secondary = t.accentSecondary,
            brightness = state.photoBrightness,
            contrast = state.photoContrast,
            glowEnabled = state.photoGlow,
            isLightBg = t.isLightSurface,
            shadowScale = adjustments.shadowDepth,
            heroOnLeft = heroOnLeft,
        )
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.PHOTO) {
            drawSelectionBox(canvas, heroRect)
        }

        // Text column anchors cleanly away from the hero side
        val textAnchorX = when {
            isPortrait -> w * 0.5f
            heroOnLeft -> w * 0.47f
            else -> w * 0.055f
        }
        val textMaxW = if (isPortrait) w * 0.88f else w * 0.48f

        // Badge
        val badgeT = adjustments.transformOf(CanvasElementId.BADGE)
        if (state.badgeText.isNotBlank()) {
            val badgeFont = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else TemplateFont.MONTSERRAT, state.badgeText)
            val bRect = drawPillBadge(
                canvas = canvas,
                text = state.badgeText.uppercase(),
                cx = textAnchorX + badgeT.offsetX * w,
                cy = (if (isPortrait) h * 0.11f else h * 0.17f) + badgeT.offsetY * h,
                fontSize = (if (isPortrait) w * 0.045f else h * 0.062f) * badgeT.scale,
                bgColor = t.badgeBg,
                textColor = t.badgeText,
                typeface = badgeFont,
                alignLeft = !isPortrait,
                shadowScale = adjustments.shadowDepth,
            )
            if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.BADGE) {
                drawSelectionBox(canvas, bRect)
            }
        }

        // Headline
        val headT = adjustments.transformOf(CanvasElementId.HEADLINE)
        val headFont = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else t.font, state.headline)
        val headSize = (if (isPortrait) w * 0.11f else h * 0.155f) * headT.scale
        val headRect = drawWrappedHeadline(
            canvas = canvas,
            text = state.headline,
            x = textAnchorX + headT.offsetX * w,
            y = (if (isPortrait) h * 0.17f else h * 0.27f) + headT.offsetY * h,
            maxWidth = textMaxW,
            fontSize = headSize,
            fillColor = t.headlineColor,
            strokeColor = t.strokeColor,
            strokeWidth = headSize * 0.075f * adjustments.textStrokeWidth,
            typeface = headFont,
            centered = isPortrait,
            shadowScale = adjustments.shadowDepth,
        )
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.HEADLINE) {
            drawSelectionBox(canvas, headRect)
        }

        // Subtitle
        val noteT = adjustments.transformOf(CanvasElementId.NOTE)
        if (state.subText.isNotBlank()) {
            val subFont = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else TemplateFont.POPPINS, state.subText)
            val subSize = (if (isPortrait) w * 0.042f else h * 0.056f) * noteT.scale
            val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = subFont
                textSize = subSize
                color = t.subTextColor
                textAlign = if (isPortrait) Paint.Align.CENTER else Paint.Align.LEFT
                if (adjustments.shadowDepth > 0f) {
                    setShadowLayer(subSize * 0.18f * adjustments.shadowDepth, 0f, subSize * 0.08f, 0x99000000.toInt())
                }
            }
            val subRect = drawMultilineSimple(
                canvas, state.subText,
                textAnchorX + noteT.offsetX * w,
                (if (isPortrait) h * 0.34f else h * 0.72f) + noteT.offsetY * h,
                textMaxW, subPaint, centered = isPortrait,
            )
            if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.NOTE) {
                drawSelectionBox(canvas, subRect)
            }
        }

        // Brand pill watermark
        val brandT = adjustments.transformOf(CanvasElementId.BRAND)
        val brandRect = drawBrandCornerBadge(
            canvas = canvas, context = context, brand = brand, logo = logoBitmap,
            x = (if (isPortrait) w * 0.5f else textAnchorX) + brandT.offsetX * w,
            y = (if (isPortrait) h * 0.90f else h * 0.85f) + brandT.offsetY * h,
            scale = brandT.scale * (if (isPortrait) 1.0f else 0.88f),
            w = w, h = h, isLightBg = t.isLightSurface, accent = t.accentPrimary, centered = isPortrait,
        )
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.BRAND) {
            drawSelectionBox(canvas, brandRect)
        }

        // Crisp accent edge bar
        canvas.drawRect(
            0f, h - h * 0.016f, w, h,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(0f, h, w, h, t.accentPrimary, t.accentSecondary, Shader.TileMode.CLAMP)
            },
        )
        return bitmap
    }

    fun renderPoster(
        context: Context,
        state: PosterEditorState,
        brand: BrandProfile,
        templateBase: TemplateSpec,
        adjustments: LayoutAdjustments,
        userPhoto: Bitmap?,
        logoBitmap: Bitmap?,
        width: Int,
        height: Int,
        showSelectionGuides: Boolean = false,
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val t = applyColorOverride(templateBase, adjustments)
        val w = width.toFloat()
        val h = height.toFloat()
        val isTall = state.format == AspectFormat.RATIO_9_16

        drawRichBackground(canvas, w, h, t)

        // Editorial border frame
        val frameMargin = min(w, h) * 0.036f
        canvas.drawRoundRect(
            RectF(frameMargin, frameMargin, w - frameMargin, h - h * 0.14f),
            min(w, h) * 0.032f, min(w, h) * 0.032f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                strokeWidth = min(w, h) * 0.005f
                color = adjustAlpha(t.accentPrimary, 0.48f)
            },
        )

        // Brand Header
        val brandT = adjustments.transformOf(CanvasElementId.BRAND)
        val headerY = h * 0.055f + brandT.offsetY * h
        val logoSize = min(w, h) * 0.088f * brandT.scale
        val headerX = w * 0.06f + brandT.offsetX * w
        if (logoBitmap != null) {
            drawLogoSquareOrRound(canvas, logoBitmap, RectF(headerX, headerY, headerX + logoSize, headerY + logoSize), t.accentPrimary)
        }
        val shopX = headerX + if (logoBitmap != null) logoSize + w * 0.025f else 0f
        canvas.drawText(
            brand.shopName.ifBlank { "Your Shop" },
            shopX, headerY + logoSize * 0.48f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = resolveTypeface(context, TemplateFont.MONTSERRAT, brand.shopName)
                textSize = min(w, h) * 0.042f * brandT.scale
                color = if (t.isLightSurface) 0xFF0F172A.toInt() else Color.WHITE
            },
        )
        canvas.drawText(
            brand.tagline.ifBlank { "Best Deals Everyday" },
            shopX, headerY + logoSize * 0.84f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = resolveTypeface(context, TemplateFont.POPPINS, brand.tagline)
                textSize = min(w, h) * 0.023f * brandT.scale
                color = t.subTextColor
            },
        )

        // Badge ribbon
        val badgeT = adjustments.transformOf(CanvasElementId.BADGE)
        if (state.badgeText.isNotBlank()) {
            val bRect = drawPillBadge(
                canvas = canvas,
                text = state.badgeText.uppercase(),
                cx = w * 0.5f + badgeT.offsetX * w,
                cy = (if (isTall) h * 0.175f else h * 0.21f) + badgeT.offsetY * h,
                fontSize = min(w, h) * 0.042f * badgeT.scale,
                bgColor = t.badgeBg,
                textColor = t.badgeText,
                typeface = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else TemplateFont.OSWALD, state.badgeText),
                alignLeft = false,
                shadowScale = adjustments.shadowDepth,
            )
            if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.BADGE) drawSelectionBox(canvas, bRect)
        }

        // Bold Offer Headline
        val headT = adjustments.transformOf(CanvasElementId.HEADLINE)
        val headSize = min(w, h) * (if (isTall) 0.12f else 0.108f) * headT.scale
        val headRect = drawWrappedHeadline(
            canvas = canvas,
            text = state.headline,
            x = w * 0.5f + headT.offsetX * w,
            y = (if (isTall) h * 0.23f else h * 0.26f) + headT.offsetY * h,
            maxWidth = w * 0.86f,
            fontSize = headSize,
            fillColor = t.headlineColor,
            strokeColor = t.strokeColor,
            strokeWidth = headSize * 0.06f * adjustments.textStrokeWidth,
            typeface = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else t.font, state.headline),
            centered = true,
            shadowScale = adjustments.shadowDepth,
        )
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.HEADLINE) drawSelectionBox(canvas, headRect)

        // Modern floating RECTANGULAR product showcase card (NO boring circles!)
        val photoT = adjustments.transformOf(CanvasElementId.PHOTO)
        val cardW = w * (if (isTall) 0.72f else 0.56f) * photoT.scale
        val cardH = h * (if (isTall) 0.30f else 0.31f) * photoT.scale
        val cardCx = w * 0.5f + photoT.offsetX * w
        val cardCy = (if (isTall) h * 0.55f else h * 0.565f) + photoT.offsetY * h
        val cardRect = RectF(cardCx - cardW / 2f, cardCy - cardH / 2f, cardCx + cardW / 2f, cardCy + cardH / 2f)

        drawShowcaseProductCard(
            canvas = canvas,
            rect = cardRect,
            photo = userPhoto,
            illustration = t.shopIllustration,
            accent = t.accentPrimary,
            secondary = t.accentSecondary,
            brightness = state.photoBrightness,
            contrast = state.photoContrast,
            isLightBg = t.isLightSurface,
            shadowScale = adjustments.shadowDepth,
        )
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.PHOTO) drawSelectionBox(canvas, cardRect)

        // Offer Short Note
        val noteT = adjustments.transformOf(CanvasElementId.NOTE)
        if (state.noteText.isNotBlank()) {
            val notePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else TemplateFont.POPPINS, state.noteText)
                textSize = min(w, h) * 0.036f * noteT.scale
                color = t.subTextColor
                textAlign = Paint.Align.CENTER
            }
            val nRect = drawMultilineSimple(
                canvas, state.noteText,
                w * 0.5f + noteT.offsetX * w,
                (if (isTall) h * 0.74f else h * 0.74f) + noteT.offsetY * h,
                w * 0.80f, notePaint, centered = true,
            )
            if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.NOTE) drawSelectionBox(canvas, nRect)
        }

        // Gilded Auto-Populated Shop Footer
        val footerRect = drawBrandFooterBar(canvas, context, w, h, brand, logoBitmap, t.accentPrimary, t.accentSecondary, t.isLightSurface)
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.BRAND) drawSelectionBox(canvas, footerRect)

        return bitmap
    }

    fun renderFestival(
        context: Context,
        state: FestivalEditorState,
        brand: BrandProfile,
        templateBase: TemplateSpec,
        adjustments: LayoutAdjustments,
        logoBitmap: Bitmap?,
        width: Int,
        height: Int,
        showSelectionGuides: Boolean = false,
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val t = applyColorOverride(templateBase, adjustments)
        val w = width.toFloat()
        val h = height.toFloat()
        val isTall = state.format == AspectFormat.RATIO_9_16

        drawRichBackground(canvas, w, h, t)

        // Rich handcrafted Islamic & Indian festival vector artwork!
        FestivalArtwork.drawMotif(canvas, w, h, t.festivalMotif, t.accentPrimary, t.accentSecondary)

        // Badge pill
        val badgeT = adjustments.transformOf(CanvasElementId.BADGE)
        if (state.badgeText.isNotBlank()) {
            val bRect = drawPillBadge(
                canvas = canvas,
                text = state.badgeText.uppercase(),
                cx = w * 0.5f + badgeT.offsetX * w,
                cy = (if (isTall) h * 0.34f else h * 0.36f) + badgeT.offsetY * h,
                fontSize = min(w, h) * 0.036f * badgeT.scale,
                bgColor = t.badgeBg,
                textColor = t.badgeText,
                typeface = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else TemplateFont.MONTSERRAT, state.badgeText),
                alignLeft = false,
                shadowScale = adjustments.shadowDepth,
            )
            if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.BADGE) drawSelectionBox(canvas, bRect)
        }

        // Greeting Title (e.g., Ramadan Kareem, Eid Mubarak, Happy Diwali)
        val headT = adjustments.transformOf(CanvasElementId.HEADLINE)
        val headSize = min(w, h) * (if (isTall) 0.105f else 0.10f) * headT.scale
        val headRect = drawWrappedHeadline(
            canvas = canvas,
            text = state.greetingTitle,
            x = w * 0.5f + headT.offsetX * w,
            y = (if (isTall) h * 0.40f else h * 0.415f) + headT.offsetY * h,
            maxWidth = w * 0.84f,
            fontSize = headSize,
            fillColor = t.headlineColor,
            strokeColor = t.strokeColor,
            strokeWidth = headSize * 0.045f * adjustments.textStrokeWidth,
            typeface = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else t.font, state.greetingTitle),
            centered = true,
            shadowScale = adjustments.shadowDepth,
        )
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.HEADLINE) drawSelectionBox(canvas, headRect)

        // Heartfelt wishes note
        val noteT = adjustments.transformOf(CanvasElementId.NOTE)
        if (state.wishesNote.isNotBlank()) {
            val notePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = resolveTypeface(context, if (state.useHindiFont) TemplateFont.DEVANAGARI else TemplateFont.POPPINS, state.wishesNote)
                textSize = min(w, h) * 0.036f * noteT.scale
                color = t.subTextColor
                textAlign = Paint.Align.CENTER
                if (!t.isLightSurface) {
                    setShadowLayer(4f, 0f, 2f, 0x99000000.toInt())
                }
            }
            val nRect = drawMultilineSimple(
                canvas, state.wishesNote,
                w * 0.5f + noteT.offsetX * w,
                (if (isTall) h * 0.61f else h * 0.64f) + noteT.offsetY * h,
                w * 0.78f, notePaint, centered = true,
            )
            if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.NOTE) drawSelectionBox(canvas, nRect)
        }

        // Auto-populated Brand / Sender Footer (Logo + Shop Name + Phone) for WhatsApp Status sharing
        val footerRect = drawBrandFooterBar(canvas, context, w, h, brand, logoBitmap, t.accentPrimary, t.accentSecondary, t.isLightSurface)
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.BRAND) drawSelectionBox(canvas, footerRect)

        return bitmap
    }

    fun renderBusinessCard(
        context: Context,
        state: CardEditorState,
        brand: BrandProfile,
        templateBase: TemplateSpec,
        adjustments: LayoutAdjustments,
        logoBitmap: Bitmap?,
        width: Int,
        height: Int,
        showSelectionGuides: Boolean = false,
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val t = applyColorOverride(templateBase, adjustments)
        val w = width.toFloat()
        val h = height.toFloat()

        drawRichBackground(canvas, w, h, t)

        canvas.drawRect(
            0f, 0f, w * 0.024f, h,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(0f, 0f, 0f, h, t.accentPrimary, t.accentSecondary, Shader.TileMode.CLAMP)
            },
        )

        val panelPath = Path().apply {
            moveTo(w * 0.64f, 0f); lineTo(w, 0f); lineTo(w, h); lineTo(w * 0.55f, h); close()
        }
        canvas.drawPath(
            panelPath,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = adjustAlpha(if (t.isLightSurface) t.accentPrimary else Color.BLACK, if (t.isLightSurface) 0.08f else 0.28f)
            },
        )

        // Logo + Shop Name (Right side)
        val brandT = adjustments.transformOf(CanvasElementId.BRAND)
        val logoSize = h * 0.36f * brandT.scale
        val logoCx = w * 0.80f + brandT.offsetX * w
        val logoCy = h * 0.36f + brandT.offsetY * h
        if (logoBitmap != null) {
            drawLogoSquareOrRound(
                canvas, logoBitmap,
                RectF(logoCx - logoSize / 2f, logoCy - logoSize / 2f, logoCx + logoSize / 2f, logoCy + logoSize / 2f),
                t.accentPrimary,
            )
        }
        canvas.drawText(
            brand.shopName.ifBlank { "Shop Name" },
            logoCx, logoCy + logoSize / 2f + h * 0.095f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = resolveTypeface(context, TemplateFont.MONTSERRAT, brand.shopName)
                textSize = h * 0.068f * brandT.scale
                textAlign = Paint.Align.CENTER
                color = if (t.isLightSurface) 0xFF0F172A.toInt() else Color.WHITE
            },
        )
        if (state.includeTagline && brand.tagline.isNotBlank()) {
            canvas.drawText(
                brand.tagline,
                logoCx, logoCy + logoSize / 2f + h * 0.155f,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    typeface = resolveTypeface(context, TemplateFont.POPPINS, brand.tagline)
                    textSize = h * 0.036f * brandT.scale
                    textAlign = Paint.Align.CENTER
                    color = t.subTextColor
                },
            )
        }
        if (showSelectionGuides && adjustments.selectedElement == CanvasElementId.BRAND) {
            drawSelectionBox(canvas, RectF(logoCx - logoSize * 0.7f, logoCy - logoSize / 2f, logoCx + logoSize * 0.7f, logoCy + logoSize * 0.9f))
        }

        // Owner Name & Role
        val headT = adjustments.transformOf(CanvasElementId.HEADLINE)
        val leftX = w * 0.08f + headT.offsetX * w
        val nameY = h * 0.25f + headT.offsetY * h
        canvas.drawText(
            brand.ownerName.ifBlank { "Owner Name" },
            leftX, nameY,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = resolveTypeface(context, t.font, brand.ownerName)
                textSize = h * 0.11f * headT.scale
                color = t.headlineColor
            },
        )

        val roleT = adjustments.transformOf(CanvasElementId.BADGE)
        drawPillBadge(
            canvas = canvas,
            text = brand.role.ifBlank { "DIRECTOR" }.uppercase(),
            cx = leftX + roleT.offsetX * w,
            cy = nameY + h * 0.09f + roleT.offsetY * h,
            fontSize = h * 0.038f * roleT.scale,
            bgColor = t.badgeBg,
            textColor = t.badgeText,
            typeface = resolveTypeface(context, TemplateFont.POPPINS, brand.role),
            alignLeft = true,
            shadowScale = adjustments.shadowDepth * 0.5f,
        )

        canvas.drawLine(leftX, h * 0.45f, w * 0.44f, h * 0.45f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = t.accentPrimary; strokeWidth = h * 0.006f
        })

        // Contact details
        val noteT = adjustments.transformOf(CanvasElementId.NOTE)
        val infoPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = resolveTypeface(context, TemplateFont.POPPINS, brand.address)
            textSize = h * 0.048f * noteT.scale
            color = if (t.isLightSurface) 0xFF1E293B.toInt() else 0xFFF1F5F9.toInt()
        }
        val infoX = leftX + noteT.offsetX * w
        val infoStartY = h * 0.57f + noteT.offsetY * h
        val stepY = h * 0.11f * noteT.scale
        canvas.drawText("📞  ${brand.phone.ifBlank { "+91 00000 00000" }}", infoX, infoStartY, infoPaint)
        canvas.drawText("✉  ${brand.emailOrSocial.ifBlank { "@yourbrand" }}", infoX, infoStartY + stepY, infoPaint)
        canvas.drawText("📍  ${brand.address.ifBlank { "City, State" }}", infoX, infoStartY + stepY * 2f, infoPaint)

        if (state.showQrBadge) {
            val qrSize = h * 0.18f
            drawMiniQrGraphic(canvas, RectF(w * 0.94f - qrSize, h * 0.92f - qrSize, w * 0.94f, h * 0.92f), t.isLightSurface)
        }
        return bitmap
    }

    private fun drawEditorialHeroPhoto(
        canvas: Canvas,
        rect: RectF,
        photo: Bitmap?,
        style: PhotoStyle,
        accent: Int,
        secondary: Int,
        brightness: Float,
        contrast: Float,
        glowEnabled: Boolean,
        isLightBg: Boolean,
        shadowScale: Float,
        heroOnLeft: Boolean,
    ) {
        val slant = rect.width() * 0.10f
        val path = Path().apply {
            when (style) {
                PhotoStyle.SLANTED_FRAME -> {
                    if (heroOnLeft) {
                        moveTo(rect.left, rect.top)
                        lineTo(rect.right - slant, rect.top)
                        lineTo(rect.right, rect.bottom)
                        lineTo(rect.left, rect.bottom)
                    } else {
                        moveTo(rect.left + slant, rect.top)
                        lineTo(rect.right, rect.top)
                        lineTo(rect.right, rect.bottom)
                        lineTo(rect.left, rect.bottom)
                    }
                    close()
                }
                PhotoStyle.ARCH_HERO -> addRoundRect(
                    rect,
                    floatArrayOf(rect.width() * 0.45f, rect.width() * 0.45f, rect.width() * 0.45f, rect.width() * 0.45f, 16f, 16f, 16f, 16f),
                    Path.Direction.CW,
                )
                PhotoStyle.SPLIT_PANEL -> addRoundRect(rect, 18f, 18f, Path.Direction.CW)
                else -> addRoundRect(rect, rect.width() * 0.12f, rect.width() * 0.12f, Path.Direction.CW)
            }
        }

        if (photo != null) {
            if (glowEnabled) {
                canvas.drawPath(
                    path,
                    Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = adjustAlpha(accent, 0.30f)
                        setShadowLayer(rect.width() * 0.12f * shadowScale.coerceAtLeast(0.5f), 0f, rect.height() * 0.02f, accent)
                    },
                )
            }
            val saveCount = canvas.save()
            canvas.clipPath(path)
            drawFilteredCenterCrop(canvas, photo, rect, brightness, contrast)
            canvas.restoreToCount(saveCount)

            canvas.drawPath(
                path,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    this.style = Paint.Style.STROKE
                    strokeWidth = rect.width() * 0.022f
                    shader = LinearGradient(rect.left, rect.top, rect.right, rect.bottom, accent, secondary, Shader.TileMode.CLAMP)
                },
            )
        } else {
            // Sleek editorial vector creator figure (NO plain round circle!)
            if (style == PhotoStyle.SLANTED_FRAME || style == PhotoStyle.ARCH_HERO || style == PhotoStyle.SPLIT_PANEL) {
                canvas.drawPath(
                    path,
                    Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = if (isLightBg) 0x220F172A else 0x33050811
                    },
                )
                val save = canvas.save()
                canvas.clipPath(path)
                EditorialFramingArtwork.drawCreatorSilhouette(canvas, rect, accent, secondary, isLightBg)
                canvas.restoreToCount(save)
                canvas.drawPath(
                    path,
                    Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        this.style = Paint.Style.STROKE
                        strokeWidth = rect.width() * 0.018f
                        shader = LinearGradient(rect.left, rect.top, rect.right, rect.bottom, accent, secondary, Shader.TileMode.CLAMP)
                    },
                )
            } else {
                EditorialFramingArtwork.drawCreatorSilhouette(canvas, rect, accent, secondary, isLightBg)
            }
        }
    }

    private fun drawShowcaseProductCard(
        canvas: Canvas,
        rect: RectF,
        photo: Bitmap?,
        illustration: com.example.data.ShopIllustration,
        accent: Int,
        secondary: Int,
        brightness: Float,
        contrast: Float,
        isLightBg: Boolean,
        shadowScale: Float,
    ) {
        val corner = rect.height() * 0.12f
        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = if (isLightBg) 0xEEFFFFFF.toInt() else 0x880B1120.toInt()
            setShadowLayer(rect.height() * 0.12f * shadowScale.coerceAtLeast(0.4f), 0f, rect.height() * 0.05f, 0x88000000.toInt())
        }
        canvas.drawRoundRect(rect, corner, corner, bgPaint)

        if (photo != null) {
            val save = canvas.save()
            val clip = Path().apply { addRoundRect(rect, corner, corner, Path.Direction.CW) }
            canvas.clipPath(clip)
            drawFilteredCenterCrop(canvas, photo, rect, brightness, contrast)
            canvas.restoreToCount(save)
        } else {
            EditorialFramingArtwork.drawShopIllustration(canvas, rect, illustration, accent, secondary, isLightBg)
        }

        // Crisp glowing frame border
        canvas.drawRoundRect(
            rect, corner, corner,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                strokeWidth = rect.height() * 0.02f
                shader = LinearGradient(rect.left, rect.top, rect.right, rect.bottom, accent, secondary, Shader.TileMode.CLAMP)
            },
        )
    }

    private fun drawBrandFooterBar(
        canvas: Canvas,
        context: Context,
        w: Float,
        h: Float,
        brand: BrandProfile,
        logo: Bitmap?,
        accent: Int,
        secondary: Int,
        isLightBg: Boolean,
    ): RectF {
        val footerH = h * 0.125f
        val footerTop = h - footerH
        val footerRect = RectF(0f, footerTop, w, h)
        canvas.drawRect(
            footerRect,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = if (isLightBg) 0xF00F172A.toInt() else 0xE6050914.toInt()
            },
        )
        canvas.drawRect(
            0f, footerTop, w, footerTop + min(w, h) * 0.008f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(0f, footerTop, w, footerTop, accent, secondary, Shader.TileMode.CLAMP)
            },
        )
        val logoSize = footerH * 0.68f
        val logoX = w * 0.045f
        val logoY = footerTop + (footerH - logoSize) / 2f
        if (logo != null) {
            drawLogoSquareOrRound(canvas, logo, RectF(logoX, logoY, logoX + logoSize, logoY + logoSize), accent)
        }
        val textX = logoX + if (logo != null) logoSize + w * 0.026f else 0f
        canvas.drawText(
            brand.shopName.ifBlank { "Your Shop Name" }.take(22),
            textX, footerTop + footerH * 0.44f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = resolveTypeface(context, TemplateFont.MONTSERRAT, brand.shopName)
                textSize = footerH * 0.28f
                color = Color.WHITE
            },
        )
        canvas.drawText(
            brand.address.ifBlank { "Wishing You All The Best" }.take(30),
            textX, footerTop + footerH * 0.78f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = resolveTypeface(context, TemplateFont.POPPINS, brand.address)
                textSize = footerH * 0.19f
                color = 0xFFCBD5E1.toInt()
            },
        )
        if (brand.phone.isNotBlank()) {
            canvas.drawText(
                brand.phone,
                w * 0.955f, footerTop + footerH * 0.58f,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    typeface = resolveTypeface(context, TemplateFont.OSWALD, brand.phone)
                    textSize = footerH * 0.24f
                    color = accent
                    textAlign = Paint.Align.RIGHT
                },
            )
        }
        return footerRect
    }

    private fun drawFilteredCenterCrop(canvas: Canvas, photo: Bitmap, dst: RectF, brightness: Float, contrast: Float) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        val c = contrast.coerceIn(0.6f, 1.8f)
        val b = brightness * 255f
        paint.colorFilter = ColorMatrixColorFilter(
            ColorMatrix(
                floatArrayOf(
                    c, 0f, 0f, 0f, b,
                    0f, c, 0f, 0f, b,
                    0f, 0f, c, 0f, b,
                    0f, 0f, 0f, 1f, 0f,
                ),
            ),
        )
        val srcW = photo.width.toFloat()
        val srcH = photo.height.toFloat()
        val scale = maxOf(dst.width() / srcW, dst.height() / srcH)
        val drawW = srcW * scale
        val drawH = srcH * scale
        canvas.drawBitmap(photo, null, RectF(dst.centerX() - drawW / 2f, dst.centerY() - drawH / 2f, dst.centerX() + drawW / 2f, dst.centerY() + drawH / 2f), paint)
    }

    private fun drawLogoSquareOrRound(canvas: Canvas, logo: Bitmap, dst: RectF, borderColor: Int) {
        val r = min(dst.width(), dst.height()) * 0.16f
        val clip = Path().apply { addRoundRect(dst, r, r, Path.Direction.CW) }
        val count = canvas.save()
        canvas.clipPath(clip)
        canvas.drawBitmap(logo, null, dst, Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG))
        canvas.restoreToCount(count)
        canvas.drawRoundRect(
            dst, r, r,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE; strokeWidth = min(dst.width(), dst.height()) * 0.045f; color = borderColor
            },
        )
    }

    private fun drawRichBackground(canvas: Canvas, w: Float, h: Float, t: TemplateSpec) {
        canvas.drawRect(
            0f, 0f, w, h,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = LinearGradient(0f, 0f, w, h, intArrayOf(t.bgStart, t.bgMid, t.bgEnd), floatArrayOf(0f, 0.52f, 1f), Shader.TileMode.CLAMP)
            },
        )
        canvas.drawRect(
            0f, 0f, w, h,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = RadialGradient(w * 0.72f, h * 0.42f, min(w, h) * 0.85f, intArrayOf(adjustAlpha(t.accentPrimary, 0.24f), Color.TRANSPARENT), null, Shader.TileMode.CLAMP)
            },
        )
        when (t.pattern) {
            BgPattern.RADIAL_BURST -> drawRadialBurst(canvas, w, h, t.accentPrimary)
            BgPattern.CYBER_GRID -> drawCyberGrid(canvas, w, h, t.accentPrimary)
            BgPattern.FESTIVE_MANDALA -> drawFestiveMandala(canvas, w, h, t.accentPrimary)
            BgPattern.BOKEH_GLOW -> drawBokehGlow(canvas, w, h, t.accentPrimary, t.accentSecondary)
            BgPattern.DIAGONAL_STRIPES -> drawDiagonalStripes(canvas, w, h, t.accentPrimary)
            BgPattern.HALFTONE_DOTS -> drawHalftoneDots(canvas, w, h, t.accentPrimary)
            BgPattern.SPLIT_SLASH -> drawSplitSlash(canvas, w, h, t.accentPrimary, t.accentSecondary)
            BgPattern.EDITORIAL_FRAME -> drawEditorialAccent(canvas, w, h, t.accentPrimary)
            BgPattern.WAVES -> drawWaves(canvas, w, h, t.accentPrimary, t.accentSecondary)
            BgPattern.CIRCUIT_LINES -> drawCircuitLines(canvas, w, h, t.accentPrimary)
        }
        if (!t.isLightSurface) {
            canvas.drawRect(
                0f, 0f, w, h,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    shader = RadialGradient(w * 0.5f, h * 0.5f, maxOf(w, h) * 0.78f, intArrayOf(Color.TRANSPARENT, 0x66000000), floatArrayOf(0.5f, 1f), Shader.TileMode.CLAMP)
                },
            )
        }
    }

    private fun drawRadialBurst(canvas: Canvas, w: Float, h: Float, accent: Int) {
        val cx = w * 0.5f; val cy = h * 0.48f; val radius = maxOf(w, h) * 1.1f
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent, 0.11f) }
        for (i in 0 until 18 step 2) {
            val a1 = (i.toDouble() / 18) * 2.0 * PI
            val a2 = ((i + 0.8) / 18) * 2.0 * PI
            val path = Path().apply {
                moveTo(cx, cy)
                lineTo(cx + (cos(a1) * radius).toFloat(), cy + (sin(a1) * radius).toFloat())
                lineTo(cx + (cos(a2) * radius).toFloat(), cy + (sin(a2) * radius).toFloat())
                close()
            }
            canvas.drawPath(path, p)
        }
    }

    private fun drawCyberGrid(canvas: Canvas, w: Float, h: Float, accent: Int) {
        val step = min(w, h) * 0.08f
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent, 0.13f); strokeWidth = 2f }
        var x = 0f; while (x <= w) { canvas.drawLine(x, 0f, x, h, p); x += step }
        var y = 0f; while (y <= h) { canvas.drawLine(0f, y, w, y, p); y += step }
    }

    private fun drawFestiveMandala(canvas: Canvas, w: Float, h: Float, accent: Int) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = min(w, h) * 0.004f; color = adjustAlpha(accent, 0.22f) }
        val r = min(w, h) * 0.36f
        canvas.drawCircle(w * 0.5f, h * 0.48f, r, p)
        canvas.drawCircle(w * 0.5f, h * 0.48f, r * 0.78f, p)
        for (i in 0 until 12) {
            val a = i * (PI / 6.0)
            canvas.drawCircle(w * 0.5f + (cos(a) * r * 0.86f).toFloat(), h * 0.48f + (sin(a) * r * 0.86f).toFloat(), r * 0.12f, p)
        }
    }

    private fun drawBokehGlow(canvas: Canvas, w: Float, h: Float, accent1: Int, accent2: Int) {
        listOf(Triple(0.18f, 0.22f, 0.18f), Triple(0.84f, 0.25f, 0.22f), Triple(0.32f, 0.78f, 0.16f), Triple(0.75f, 0.72f, 0.20f))
            .forEachIndexed { idx, (fx, fy, fr) ->
                canvas.drawCircle(w * fx, h * fy, min(w, h) * fr, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = adjustAlpha(if (idx % 2 == 0) accent1 else accent2, 0.14f)
                })
            }
    }

    private fun drawDiagonalStripes(canvas: Canvas, w: Float, h: Float, accent: Int) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent, 0.10f); strokeWidth = min(w, h) * 0.045f }
        var x = -h; while (x < w + h) { canvas.drawLine(x, 0f, x + h * 0.6f, h, p); x += min(w, h) * 0.13f }
    }

    private fun drawHalftoneDots(canvas: Canvas, w: Float, h: Float, accent: Int) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent, 0.14f) }
        val step = min(w, h) * 0.055f
        var y = step * 0.5f
        while (y < h) {
            var x = step * 0.5f
            while (x < w) {
                canvas.drawCircle(x, y, step * 0.15f * (0.4f + 0.6f * (x / w)), p)
                x += step
            }
            y += step
        }
    }

    private fun drawSplitSlash(canvas: Canvas, w: Float, h: Float, accent1: Int, accent2: Int) {
        canvas.drawPath(Path().apply { moveTo(w * 0.56f, 0f); lineTo(w * 0.63f, 0f); lineTo(w * 0.48f, h); lineTo(w * 0.41f, h); close() }, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent1, 0.16f) })
        canvas.drawPath(Path().apply { moveTo(w * 0.64f, 0f); lineTo(w * 0.66f, 0f); lineTo(w * 0.51f, h); lineTo(w * 0.49f, h); close() }, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent2, 0.22f) })
    }

    private fun drawEditorialAccent(canvas: Canvas, w: Float, h: Float, accent: Int) {
        val m = min(w, h) * 0.045f
        canvas.drawRect(m, m, w - m, h - m, Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = min(w, h) * 0.004f; color = adjustAlpha(accent, 0.40f) })
        val cl = min(w, h) * 0.06f
        val cp = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accent; strokeWidth = min(w, h) * 0.012f }
        canvas.drawLine(m, m, m + cl, m, cp); canvas.drawLine(m, m, m, m + cl, cp)
        canvas.drawLine(w - m, h - m, w - m - cl, h - m, cp); canvas.drawLine(w - m, h - m, w - m, h - m - cl, cp)
    }

    private fun drawWaves(canvas: Canvas, w: Float, h: Float, accent1: Int, accent2: Int) {
        canvas.drawPath(Path().apply { moveTo(0f, h * 0.72f); cubicTo(w * 0.28f, h * 0.56f, w * 0.66f, h * 0.88f, w, h * 0.64f); lineTo(w, h); lineTo(0f, h); close() }, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent1, 0.14f) })
        canvas.drawPath(Path().apply { moveTo(0f, h * 0.18f); cubicTo(w * 0.35f, h * 0.30f, w * 0.70f, h * 0.02f, w, h * 0.22f); lineTo(w, 0f); lineTo(0f, 0f); close() }, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent2, 0.12f) })
    }

    private fun drawCircuitLines(canvas: Canvas, w: Float, h: Float, accent: Int) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent, 0.20f); strokeWidth = min(w, h) * 0.005f; style = Paint.Style.STROKE }
        val dot = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(accent, 0.35f) }
        listOf(0.18f, 0.34f, 0.68f, 0.82f).forEachIndexed { idx, fy ->
            val y = h * fy; val midX = w * (0.25f + idx * 0.18f)
            canvas.drawLine(0f, y, midX, y, p)
            canvas.drawLine(midX, y, midX + h * 0.08f, y + (if (idx % 2 == 0) h * 0.06f else -h * 0.06f), p)
            canvas.drawCircle(midX, y, min(w, h) * 0.012f, dot)
        }
    }

    private fun drawPillBadge(
        canvas: Canvas, text: String, cx: Float, cy: Float, fontSize: Float,
        bgColor: Int, textColor: Int, typeface: Typeface, alignLeft: Boolean, shadowScale: Float,
    ): RectF {
        val tp = Paint(Paint.ANTI_ALIAS_FLAG).apply { this.typeface = typeface; textSize = fontSize; color = textColor; letterSpacing = 0.06f }
        val textW = tp.measureText(text)
        val padH = fontSize * 0.82f; val padV = fontSize * 0.38f
        val left = if (alignLeft) cx else cx - textW / 2f - padH
        val rect = RectF(left, cy - fontSize * 0.52f - padV, left + textW + padH * 2f, cy + fontSize * 0.44f + padV)
        canvas.drawRoundRect(
            rect, rect.height() * 0.35f, rect.height() * 0.35f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = bgColor
                if (shadowScale > 0f) setShadowLayer(fontSize * 0.25f * shadowScale, 0f, fontSize * 0.1f, 0x66000000)
            },
        )
        canvas.drawText(text, rect.left + padH, rect.centerY() + fontSize * 0.34f, tp)
        return rect
    }

    private fun drawWrappedHeadline(
        canvas: Canvas, text: String, x: Float, y: Float, maxWidth: Float, fontSize: Float,
        fillColor: Int, strokeColor: Int, strokeWidth: Float, typeface: Typeface, centered: Boolean, shadowScale: Float,
    ): RectF {
        val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface; textSize = fontSize; color = fillColor
            textAlign = if (centered) Paint.Align.CENTER else Paint.Align.LEFT
            if (shadowScale > 0f) setShadowLayer(fontSize * 0.14f * shadowScale, 0f, fontSize * 0.06f, 0xB3000000.toInt())
        }
        val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface; textSize = fontSize; color = strokeColor; style = Paint.Style.STROKE
            this.strokeWidth = strokeWidth; strokeJoin = Paint.Join.ROUND
            textAlign = if (centered) Paint.Align.CENTER else Paint.Align.LEFT
        }
        val lines = wrapText(text.ifBlank { "YOUR TITLE" }, fillPaint, maxWidth, 3)
        val lineHeight = fontSize * 1.12f
        var curY = y + fontSize * 0.85f
        var maxLineW = 0f
        lines.forEach { line ->
            val lw = fillPaint.measureText(line)
            if (lw > maxLineW) maxLineW = lw
            if (strokeWidth > 0.5f) canvas.drawText(line, x, curY, strokePaint)
            canvas.drawText(line, x, curY, fillPaint)
            curY += lineHeight
        }
        val left = if (centered) x - maxLineW / 2f - 10f else x - 6f
        return RectF(left, y, if (centered) x + maxLineW / 2f + 10f else x + maxLineW + 10f, y + lines.size * lineHeight + 8f)
    }

    private fun drawMultilineSimple(canvas: Canvas, text: String, x: Float, y: Float, maxWidth: Float, paint: Paint, centered: Boolean): RectF {
        val lines = wrapText(text, paint, maxWidth, 3)
        val lineH = paint.textSize * 1.28f
        var curY = y + paint.textSize
        var maxW = 0f
        lines.forEach { line ->
            val lw = paint.measureText(line); if (lw > maxW) maxW = lw
            canvas.drawText(line, x, curY, paint); curY += lineH
        }
        val left = if (centered) x - maxW / 2f - 8f else x - 6f
        return RectF(left, y, if (centered) x + maxW / 2f + 8f else x + maxW + 8f, y + lines.size * lineH + 6f)
    }

    private fun drawBrandCornerBadge(
        canvas: Canvas, context: Context, brand: BrandProfile, logo: Bitmap?,
        x: Float, y: Float, scale: Float, w: Float, h: Float, isLightBg: Boolean, accent: Int, centered: Boolean,
    ): RectF {
        val label = brand.shopName.ifBlank { "PosterCraft" }.take(18)
        val textSize = min(w, h) * 0.030f * scale
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = resolveTypeface(context, TemplateFont.POPPINS, label); this.textSize = textSize
            color = if (isLightBg) 0xFF0F172A.toInt() else Color.WHITE
        }
        val logoDim = if (logo != null) textSize * 1.75f else 0f
        val totalW = logoDim + (if (logo != null) textSize * 0.45f else 0f) + p.measureText(label) + textSize * 1.2f
        val height = textSize * 2.25f
        val left = if (centered) x - totalW / 2f else x
        val rect = RectF(left, y - height * 0.15f, left + totalW, y - height * 0.15f + height)
        canvas.drawRoundRect(rect, height / 2f, height / 2f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = if (isLightBg) 0xDDF8FAFC.toInt() else 0xA60F172A.toInt() })
        canvas.drawRoundRect(rect, height / 2f, height / 2f, Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = 2f; color = adjustAlpha(accent, 0.55f) })
        if (logo != null) {
            val lTop = rect.centerY() - logoDim / 2f
            drawLogoSquareOrRound(canvas, logo, RectF(rect.left + textSize * 0.36f, lTop, rect.left + textSize * 0.36f + logoDim, lTop + logoDim), accent)
        }
        canvas.drawText(label, rect.left + textSize * 0.52f + (if (logo != null) logoDim + textSize * 0.35f else 0f), rect.centerY() + textSize * 0.35f, p)
        return rect
    }

    private fun drawMiniQrGraphic(canvas: Canvas, rect: RectF, isLightBg: Boolean) {
        canvas.drawRoundRect(rect, rect.width() * 0.12f, rect.width() * 0.12f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE })
        val ink = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFF0F172A.toInt() }
        val pad = rect.width() * 0.14f
        val cell = (rect.width() - pad * 2f) / 7f
        arrayOf("1110111", "1010101", "1110111", "0011010", "1110101", "1011011", "1110110").forEachIndexed { r, row ->
            row.forEachIndexed { c, ch ->
                if (ch == '1') {
                    val left = rect.left + pad + c * cell; val top = rect.top + pad + r * cell
                    canvas.drawRect(left, top, left + cell * 0.9f, top + cell * 0.9f, ink)
                }
            }
        }
        if (isLightBg) {
            canvas.drawRoundRect(rect, rect.width() * 0.12f, rect.width() * 0.12f, Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = 2f; color = 0xFFCBD5E1.toInt() })
        }
    }

    private fun drawSelectionBox(canvas: Canvas, rect: RectF) {
        canvas.drawRoundRect(
            rect, 12f, 12f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE; strokeWidth = 4f; color = 0xFF22D3EE.toInt()
                pathEffect = DashPathEffect(floatArrayOf(14f, 8f), 0f)
            },
        )
        val dot = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFF22D3EE.toInt() }
        listOf(rect.left to rect.top, rect.right to rect.top, rect.left to rect.bottom, rect.right to rect.bottom)
            .forEach { (cx, cy) -> canvas.drawCircle(cx, cy, 7f, dot) }
    }

    private fun wrapText(text: String, paint: Paint, maxWidth: Float, maxLines: Int): List<String> {
        val result = mutableListOf<String>()
        text.split("\n").forEach { paragraph ->
            val words = paragraph.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
            if (words.isEmpty()) return@forEach
            var line = words.first()
            for (i in 1 until words.size) {
                val candidate = "$line ${words[i]}"
                if (paint.measureText(candidate) <= maxWidth) line = candidate else { result.add(line); line = words[i] }
            }
            result.add(line)
        }
        return result.take(maxLines).ifEmpty { listOf("") }
    }

    private fun adjustAlpha(color: Int, factor: Float): Int = Color.argb((255 * factor).toInt().coerceIn(0, 255), Color.red(color), Color.green(color), Color.blue(color))

    private fun blendColors(c1: Int, c2: Int, ratio: Float): Int {
        val r = ratio.coerceIn(0f, 1f); val inv = 1f - r
        return Color.rgb((Color.red(c1) * inv + Color.red(c2) * r).toInt(), (Color.green(c1) * inv + Color.green(c2) * r).toInt(), (Color.blue(c1) * inv + Color.blue(c2) * r).toInt())
    }
}
