package com.example.canvas

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.LogoColorPair
import com.example.data.LogoEditorState
import com.example.data.LogoStyle
import com.example.data.LogoSymbol
import com.example.data.TemplatesCatalog
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Pro Logo Studio — Generates crisp 1080×1080 (or preview-size) transparent PNG emblems
 * in 8 distinct modern geometric vector styles with 12 selectable symbols & 8 color pairs.
 */
object SmartLogoGenerator {

    fun generateLogoBitmap(
        context: Context,
        shopName: String,
        style: LogoStyle,
        slogan: String = "STUDIO • 2026",
        symbol: LogoSymbol = LogoSymbol.CROWN,
        colorPair: LogoColorPair = TemplatesCatalog.logoColorPairs.first(),
        size: Int = 512,
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val cleanName = shopName.trim().ifEmpty { "PosterCraft" }
        val initials = extractInitials(cleanName)
        val cx = size / 2f
        val cy = size / 2f
        val s = size.toFloat()

        val hasDevanagari = cleanName.any { it in '\u0900'..'\u097F' } || slogan.any { it in '\u0900'..'\u097F' }
        val baseFont = try {
            ResourcesCompat.getFont(context, if (hasDevanagari) R.font.noto_sans_devanagari else R.font.montserrat)
        } catch (_: Exception) {
            null
        } ?: Typeface.DEFAULT_BOLD
        val boldFont = Typeface.create(baseFont, Typeface.BOLD)
        val primaryGrad = LinearGradient(s * 0.1f, s * 0.1f, s * 0.9f, s * 0.9f, colorPair.primary, colorPair.secondary, Shader.TileMode.CLAMP)

        when (style) {
            LogoStyle.STOREFRONT_EMBLEM -> drawStorefrontEmblem(canvas, cx, cy, s, initials, cleanName, slogan, symbol, colorPair, primaryGrad, boldFont)
            LogoStyle.ROYAL_SHIELD -> drawRoyalShield(canvas, cx, cy, s, initials, cleanName, slogan, symbol, colorPair, primaryGrad, boldFont)
            LogoStyle.HEXAGON_TECH -> drawHexagonTech(canvas, cx, cy, s, initials, cleanName, slogan, symbol, colorPair, primaryGrad, boldFont)
            LogoStyle.LUXURY_ARCH -> drawLuxuryArch(canvas, cx, cy, s, initials, cleanName, slogan, symbol, colorPair, primaryGrad, boldFont)
            LogoStyle.MODERN_RIBBON -> drawModernRibbon(canvas, cx, cy, s, initials, cleanName, slogan, symbol, colorPair, primaryGrad, boldFont)
            LogoStyle.MINIMAL_STAMP -> drawMinimalStamp(canvas, cx, cy, s, initials, cleanName, slogan, symbol, colorPair, primaryGrad, boldFont)
            LogoStyle.FLAME_CREATOR -> drawFlameCreator(canvas, cx, cy, s, initials, cleanName, slogan, symbol, colorPair, primaryGrad, boldFont)
            LogoStyle.CRESCENT_HERITAGE -> drawCrescentHeritage(canvas, cx, cy, s, initials, cleanName, slogan, symbol, colorPair, primaryGrad, boldFont)
        }

        return bitmap
    }

    fun generateFromEditorState(context: Context, state: LogoEditorState, size: Int = 1080): Bitmap {
        val pair = TemplatesCatalog.logoColorPair(state.colorPairId)
        return generateLogoBitmap(
            context = context,
            shopName = state.brandName,
            style = state.style,
            slogan = state.slogan,
            symbol = state.symbol,
            colorPair = pair,
            size = size,
        )
    }

    private fun extractInitials(name: String): String {
        val words = name.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        if (words.isEmpty()) return "PC"
        if (name.any { it in '\u0900'..'\u097F' }) return words.first().take(2)
        return if (words.size >= 2) {
            "${words[0].first().uppercaseChar()}${words[1].first().uppercaseChar()}"
        } else {
            words[0].take(2).uppercase()
        }
    }

    private fun drawStorefrontEmblem(
        canvas: Canvas, cx: Float, cy: Float, s: Float,
        initials: String, name: String, slogan: String, symbol: LogoSymbol,
        pair: LogoColorPair, grad: Shader, font: Typeface,
    ) {
        val roof = Path().apply {
            moveTo(cx - s * 0.38f, cy - s * 0.08f)
            lineTo(cx, cy - s * 0.36f)
            lineTo(cx + s * 0.38f, cy - s * 0.08f)
            lineTo(cx + s * 0.28f, cy - s * 0.08f)
            lineTo(cx, cy - s * 0.28f)
            lineTo(cx - s * 0.28f, cy - s * 0.08f)
            close()
        }
        canvas.drawPath(roof, Paint(Paint.ANTI_ALIAS_FLAG).apply { shader = grad })
        val frame = RectF(cx - s * 0.30f, cy - s * 0.06f, cx + s * 0.30f, cy + s * 0.28f)
        canvas.drawRoundRect(frame, s * 0.04f, s * 0.04f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = pair.bgDark })
        canvas.drawRoundRect(frame, s * 0.04f, s * 0.04f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; strokeWidth = s * 0.02f; shader = grad
        })
        if (symbol != LogoSymbol.NONE) {
            drawLogoSymbol(canvas, cx, cy - s * 0.17f, s * 0.065f, symbol, pair.secondary)
        }
        drawCenteredText(canvas, initials, cx, cy + s * 0.17f, s * 0.21f, font, grad)
        drawBrandFooterText(canvas, name, slogan, cx, cy + s * 0.36f, s, font, pair)
    }

    private fun drawRoyalShield(
        canvas: Canvas, cx: Float, cy: Float, s: Float,
        initials: String, name: String, slogan: String, symbol: LogoSymbol,
        pair: LogoColorPair, grad: Shader, font: Typeface,
    ) {
        val shield = Path().apply {
            moveTo(cx, cy - s * 0.38f)
            lineTo(cx + s * 0.30f, cy - s * 0.28f)
            cubicTo(cx + s * 0.32f, cy + s * 0.06f, cx + s * 0.18f, cy + s * 0.25f, cx, cy + s * 0.34f)
            cubicTo(cx - s * 0.18f, cy + s * 0.25f, cx - s * 0.32f, cy + s * 0.06f, cx - s * 0.30f, cy - s * 0.28f)
            close()
        }
        canvas.drawPath(shield, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = pair.bgDark })
        canvas.drawPath(shield, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; strokeWidth = s * 0.028f; shader = grad
        })
        if (symbol != LogoSymbol.NONE) {
            drawLogoSymbol(canvas, cx, cy - s * 0.19f, s * 0.075f, symbol, pair.secondary)
        }
        drawCenteredText(canvas, initials, cx, cy + s * 0.11f, s * 0.24f, font, grad)
        drawBrandFooterText(canvas, name, slogan, cx, cy + s * 0.41f, s, font, pair)
    }

    private fun drawHexagonTech(
        canvas: Canvas, cx: Float, cy: Float, s: Float,
        initials: String, name: String, slogan: String, symbol: LogoSymbol,
        pair: LogoColorPair, grad: Shader, font: Typeface,
    ) {
        val r = s * 0.32f
        val hex = Path()
        for (i in 0..5) {
            val a = Math.toRadians((i * 60 - 30).toDouble())
            val px = cx + r * cos(a).toFloat()
            val py = cy - s * 0.05f + r * sin(a).toFloat()
            if (i == 0) hex.moveTo(px, py) else hex.lineTo(px, py)
        }
        hex.close()
        canvas.drawPath(hex, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = pair.bgDark })
        canvas.drawPath(hex, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; strokeWidth = s * 0.032f; shader = grad
        })
        val innerR = r * 0.80f
        val innerHex = Path()
        for (i in 0..5) {
            val a = Math.toRadians((i * 60 - 30).toDouble())
            val px = cx + innerR * cos(a).toFloat()
            val py = cy - s * 0.05f + innerR * sin(a).toFloat()
            if (i == 0) innerHex.moveTo(px, py) else innerHex.lineTo(px, py)
        }
        innerHex.close()
        canvas.drawPath(innerHex, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; strokeWidth = s * 0.008f; color = adjustAlpha(pair.secondary, 0.55f)
        })
        if (symbol != LogoSymbol.NONE) {
            drawLogoSymbol(canvas, cx, cy - s * 0.21f, s * 0.068f, symbol, pair.secondary)
        }
        drawCenteredText(canvas, initials, cx, cy + s * 0.08f, s * 0.24f, font, grad)
        drawBrandFooterText(canvas, name, slogan, cx, cy + s * 0.36f, s, font, pair)
    }

    private fun drawLuxuryArch(
        canvas: Canvas, cx: Float, cy: Float, s: Float,
        initials: String, name: String, slogan: String, symbol: LogoSymbol,
        pair: LogoColorPair, grad: Shader, font: Typeface,
    ) {
        val rect = RectF(cx - s * 0.28f, cy - s * 0.34f, cx + s * 0.28f, cy + s * 0.24f)
        val arch = Path().apply {
            addRoundRect(
                rect,
                floatArrayOf(s * 0.28f, s * 0.28f, s * 0.28f, s * 0.28f, s * 0.04f, s * 0.04f, s * 0.04f, s * 0.04f),
                Path.Direction.CW,
            )
        }
        canvas.drawPath(arch, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = pair.bgDark })
        canvas.drawPath(arch, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; strokeWidth = s * 0.025f; shader = grad
        })
        if (symbol != LogoSymbol.NONE) {
            drawLogoSymbol(canvas, cx, cy - s * 0.17f, s * 0.072f, symbol, pair.secondary)
        }
        drawCenteredText(canvas, initials, cx, cy + s * 0.10f, s * 0.24f, font, grad)
        drawBrandFooterText(canvas, name, slogan, cx, cy + s * 0.34f, s, font, pair)
    }

    private fun drawModernRibbon(
        canvas: Canvas, cx: Float, cy: Float, s: Float,
        initials: String, name: String, slogan: String, symbol: LogoSymbol,
        pair: LogoColorPair, grad: Shader, font: Typeface,
    ) {
        val badge = RectF(cx - s * 0.24f, cy - s * 0.35f, cx + s * 0.24f, cy + s * 0.11f)
        canvas.drawRoundRect(badge, s * 0.10f, s * 0.10f, Paint(Paint.ANTI_ALIAS_FLAG).apply { shader = grad })
        if (symbol != LogoSymbol.NONE) {
            drawLogoSymbol(canvas, cx, cy - s * 0.24f, s * 0.06f, symbol, pair.bgDark)
        }
        drawCenteredTextColor(canvas, initials, cx, cy + s * 0.02f, s * 0.20f, font, pair.bgDark)

        val rib = RectF(cx - s * 0.42f, cy + s * 0.12f, cx + s * 0.42f, cy + s * 0.29f)
        canvas.drawRoundRect(rib, s * 0.03f, s * 0.03f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = pair.bgDark })
        canvas.drawRoundRect(rib, s * 0.03f, s * 0.03f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; strokeWidth = s * 0.012f; shader = grad
        })
        drawCenteredTextColor(canvas, name.take(15).uppercase(), cx, rib.centerY() + s * 0.026f, s * 0.068f, font, pair.textColor)
        if (slogan.isNotBlank()) {
            drawCenteredTextColor(canvas, slogan.take(22).uppercase(), cx, cy + s * 0.38f, s * 0.038f, font, pair.secondary)
        }
    }

    private fun drawMinimalStamp(
        canvas: Canvas, cx: Float, cy: Float, s: Float,
        initials: String, name: String, slogan: String, symbol: LogoSymbol,
        pair: LogoColorPair, grad: Shader, font: Typeface,
    ) {
        val bar = Paint(Paint.ANTI_ALIAS_FLAG).apply { shader = grad; strokeWidth = s * 0.022f; strokeCap = Paint.Cap.ROUND }
        canvas.drawLine(cx - s * 0.34f, cy - s * 0.20f, cx + s * 0.34f, cy - s * 0.20f, bar)
        canvas.drawLine(cx - s * 0.34f, cy + s * 0.22f, cx + s * 0.34f, cy + s * 0.22f, bar)
        if (symbol != LogoSymbol.NONE) {
            drawLogoSymbol(canvas, cx, cy - s * 0.30f, s * 0.068f, symbol, pair.primary)
        }
        drawCenteredText(canvas, initials, cx, cy + s * 0.09f, s * 0.28f, font, grad)
        drawBrandFooterText(canvas, name, slogan, cx, cy + s * 0.32f, s, font, pair)
    }

    private fun drawFlameCreator(
        canvas: Canvas, cx: Float, cy: Float, s: Float,
        initials: String, name: String, slogan: String, symbol: LogoSymbol,
        pair: LogoColorPair, grad: Shader, font: Typeface,
    ) {
        val flame = Path().apply {
            moveTo(cx, cy - s * 0.40f)
            cubicTo(cx + s * 0.36f, cy - s * 0.14f, cx + s * 0.34f, cy + s * 0.26f, cx, cy + s * 0.28f)
            cubicTo(cx - s * 0.34f, cy + s * 0.26f, cx - s * 0.36f, cy - s * 0.14f, cx, cy - s * 0.40f)
            close()
        }
        canvas.drawPath(flame, Paint(Paint.ANTI_ALIAS_FLAG).apply { shader = grad })
        val inner = Path().apply {
            moveTo(cx, cy - s * 0.22f)
            cubicTo(cx + s * 0.22f, cy - s * 0.04f, cx + s * 0.20f, cy + s * 0.20f, cx, cy + s * 0.22f)
            cubicTo(cx - s * 0.20f, cy + s * 0.20f, cx - s * 0.22f, cy - s * 0.04f, cx, cy - s * 0.22f)
            close()
        }
        canvas.drawPath(inner, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = pair.bgDark })
        drawCenteredTextColor(canvas, initials, cx, cy + s * 0.12f, s * 0.17f, font, pair.secondary)
        if (symbol != LogoSymbol.NONE) {
            drawLogoSymbol(canvas, cx, cy - s * 0.04f, s * 0.045f, symbol, pair.textColor)
        }
        drawBrandFooterText(canvas, name, slogan, cx, cy + s * 0.37f, s, font, pair)
    }

    private fun drawCrescentHeritage(
        canvas: Canvas, cx: Float, cy: Float, s: Float,
        initials: String, name: String, slogan: String, symbol: LogoSymbol,
        pair: LogoColorPair, grad: Shader, font: Typeface,
    ) {
        val outerR = s * 0.32f
        val baseY = cy - s * 0.05f
        val moon = Path().apply { addCircle(cx, baseY, outerR, Path.Direction.CW) }
        val cut = Path().apply { addCircle(cx + outerR * 0.28f, baseY - outerR * 0.22f, outerR * 0.78f, Path.Direction.CW) }
        moon.op(cut, Path.Op.DIFFERENCE)
        canvas.drawPath(moon, Paint(Paint.ANTI_ALIAS_FLAG).apply { shader = grad })
        if (symbol != LogoSymbol.NONE) {
            drawLogoSymbol(canvas, cx + outerR * 0.36f, baseY - outerR * 0.22f, s * 0.07f, symbol, pair.secondary)
        }
        val dashRing = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; strokeWidth = s * 0.008f; color = adjustAlpha(pair.secondary, 0.45f)
            pathEffect = DashPathEffect(floatArrayOf(s * 0.025f, s * 0.018f), 0f)
        }
        canvas.drawCircle(cx, baseY, outerR * 1.12f, dashRing)
        drawCenteredTextColor(canvas, initials, cx + outerR * 0.14f, baseY + outerR * 0.22f, s * 0.16f, font, pair.textColor)
        drawBrandFooterText(canvas, name, slogan, cx, cy + s * 0.37f, s, font, pair)
    }

    private fun drawLogoSymbol(canvas: Canvas, cx: Float, cy: Float, r: Float, symbol: LogoSymbol, color: Int) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { this.color = color }
        when (symbol) {
            LogoSymbol.NONE -> Unit
            LogoSymbol.STAR -> FestivalArtwork.drawStar(canvas, cx, cy, r, color)
            LogoSymbol.SPARK -> FestivalArtwork.drawStar(canvas, cx, cy, r * 1.1f, color)
            LogoSymbol.CROWN -> {
                val path = Path().apply {
                    moveTo(cx - r, cy + r * 0.65f)
                    lineTo(cx - r * 1.1f, cy - r * 0.45f)
                    lineTo(cx - r * 0.42f, cy + r * 0.1f)
                    lineTo(cx, cy - r * 0.78f)
                    lineTo(cx + r * 0.42f, cy + r * 0.1f)
                    lineTo(cx + r * 1.1f, cy - r * 0.45f)
                    lineTo(cx + r, cy + r * 0.65f)
                    close()
                }
                canvas.drawPath(path, p)
            }
            LogoSymbol.CRESCENT -> {
                val o = Path().apply { addCircle(cx, cy, r, Path.Direction.CW) }
                val i = Path().apply { addCircle(cx + r * 0.36f, cy - r * 0.2f, r * 0.85f, Path.Direction.CW) }
                o.op(i, Path.Op.DIFFERENCE)
                canvas.drawPath(o, p)
            }
            LogoSymbol.DIAMOND -> {
                val d = Path().apply {
                    moveTo(cx, cy - r); lineTo(cx + r * 0.9f, cy); lineTo(cx, cy + r); lineTo(cx - r * 0.9f, cy); close()
                }
                canvas.drawPath(d, p)
            }
            LogoSymbol.BOLT -> {
                val b = Path().apply {
                    moveTo(cx + r * 0.2f, cy - r); lineTo(cx - r * 0.65f, cy + r * 0.12f)
                    lineTo(cx, cy + r * 0.12f); lineTo(cx - r * 0.2f, cy + r)
                    lineTo(cx + r * 0.65f, cy - r * 0.12f); lineTo(cx, cy - r * 0.12f); close()
                }
                canvas.drawPath(b, p)
            }
            LogoSymbol.FLAME -> {
                val f = Path().apply {
                    moveTo(cx, cy - r)
                    cubicTo(cx + r, cy - r * 0.1f, cx + r * 0.8f, cy + r, cx, cy + r)
                    cubicTo(cx - r * 0.8f, cy + r, cx - r, cy - r * 0.1f, cx, cy - r)
                    close()
                }
                canvas.drawPath(f, p)
            }
            LogoSymbol.SHOP -> {
                canvas.drawRect(cx - r * 0.8f, cy - r * 0.1f, cx + r * 0.8f, cy + r * 0.8f, p)
                val roof = Path().apply {
                    moveTo(cx - r, cy - r * 0.1f); lineTo(cx, cy - r * 0.9f); lineTo(cx + r, cy - r * 0.1f); close()
                }
                canvas.drawPath(roof, p)
            }
            LogoSymbol.BAG -> {
                canvas.drawRoundRect(RectF(cx - r * 0.72f, cy - r * 0.35f, cx + r * 0.72f, cy + r * 0.85f), r * 0.16f, r * 0.16f, p)
                canvas.drawArc(
                    RectF(cx - r * 0.42f, cy - r * 0.88f, cx + r * 0.42f, cy - r * 0.10f), 180f, 180f, false,
                    Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = r * 0.18f; this.color = color },
                )
            }
            LogoSymbol.HEART -> {
                val h = Path().apply {
                    moveTo(cx, cy + r * 0.85f)
                    cubicTo(cx - r * 1.2f, cy + r * 0.1f, cx - r * 0.9f, cy - r * 0.9f, cx, cy - r * 0.25f)
                    cubicTo(cx + r * 0.9f, cy - r * 0.9f, cx + r * 1.2f, cy + r * 0.1f, cx, cy + r * 0.85f)
                    close()
                }
                canvas.drawPath(h, p)
            }
            LogoSymbol.SHIELD -> {
                val sh = Path().apply {
                    moveTo(cx, cy - r); lineTo(cx + r * 0.85f, cy - r * 0.55f)
                    cubicTo(cx + r * 0.85f, cy + r * 0.35f, cx + r * 0.35f, cy + r * 0.75f, cx, cy + r)
                    cubicTo(cx - r * 0.35f, cy + r * 0.75f, cx - r * 0.85f, cy + r * 0.35f, cx - r * 0.85f, cy - r * 0.55f)
                    close()
                }
                canvas.drawPath(sh, p)
            }
        }
    }

    private fun drawCenteredText(canvas: Canvas, text: String, cx: Float, y: Float, size: Float, font: Typeface, shader: Shader) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = font; textSize = size; textAlign = Paint.Align.CENTER; this.shader = shader
        }
        canvas.drawText(text, cx, y, p)
    }

    private fun drawCenteredTextColor(canvas: Canvas, text: String, cx: Float, y: Float, size: Float, font: Typeface, color: Int) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = font; textSize = size; textAlign = Paint.Align.CENTER; this.color = color
        }
        canvas.drawText(text, cx, y, p)
    }

    private fun drawBrandFooterText(canvas: Canvas, name: String, slogan: String, cx: Float, y: Float, s: Float, font: Typeface, pair: LogoColorPair) {
        drawCenteredTextColor(canvas, name.take(18).uppercase(), cx, y, s * 0.068f, font, pair.textColor)
        if (slogan.isNotBlank()) {
            drawCenteredTextColor(canvas, slogan.take(24).uppercase(), cx, y + s * 0.056f, s * 0.036f, font, pair.secondary)
        }
    }

    private fun adjustAlpha(color: Int, factor: Float): Int {
        val alpha = (255 * factor).toInt().coerceIn(0, 255)
        return Color.argb(alpha, Color.red(color), Color.green(color), Color.blue(color))
    }
}
