package com.example.canvas

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import com.example.data.FestivalMotif
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Handcrafted pure-Canvas vector artwork for Islamic & Indian festivals.
 * Zero external image URLs — razor-sharp at any resolution (including 2x HD export).
 */
object FestivalArtwork {

    fun drawMotif(
        canvas: Canvas,
        w: Float,
        h: Float,
        motif: FestivalMotif,
        accent: Int,
        secondaryAccent: Int,
    ) {
        when (motif) {
            FestivalMotif.RAMADAN -> {
                drawTwinklingStars(canvas, w, h, secondaryAccent)
                drawArabesqueArch(canvas, w, h, accent)
                drawHangingLantern(canvas, w * 0.14f, 0f, h * 0.25f, min(w, h) * 0.055f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.86f, 0f, h * 0.28f, min(w, h) * 0.06f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.26f, 0f, h * 0.15f, min(w, h) * 0.036f, accent, secondaryAccent)
                drawCrescentMoon(canvas, w * 0.50f, h * 0.22f, min(w, h) * 0.095f, secondaryAccent, accent)
                drawMosqueSilhouette(canvas, w, h * 0.875f, h * 0.16f, adjustAlpha(0xFF01120E.toInt(), 0.72f), accent)
            }
            FestivalMotif.EID_FITR -> {
                drawTwinklingStars(canvas, w, h, secondaryAccent)
                drawArabesqueArch(canvas, w, h, accent)
                drawHangingLantern(canvas, w * 0.16f, 0f, h * 0.24f, min(w, h) * 0.056f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.84f, 0f, h * 0.24f, min(w, h) * 0.056f, accent, secondaryAccent)
                drawCrescentMoon(canvas, w * 0.50f, h * 0.20f, min(w, h) * 0.105f, secondaryAccent, accent)
                drawMosqueSilhouette(canvas, w, h * 0.875f, h * 0.20f, adjustAlpha(0xFF042026.toInt(), 0.78f), accent)
            }
            FestivalMotif.EID_ADHA -> {
                drawTwinklingStars(canvas, w, h, secondaryAccent)
                drawArabesqueArch(canvas, w, h, accent)
                drawHangingLantern(canvas, w * 0.13f, 0f, h * 0.27f, min(w, h) * 0.056f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.87f, 0f, h * 0.27f, min(w, h) * 0.056f, accent, secondaryAccent)
                drawCrescentMoon(canvas, w * 0.74f, h * 0.20f, min(w, h) * 0.095f, secondaryAccent, accent)
                drawMosqueSilhouette(canvas, w, h * 0.875f, h * 0.19f, adjustAlpha(0xFF1F040C.toInt(), 0.82f), accent)
            }
            FestivalMotif.SHAB_E_BARAT -> {
                drawTwinklingStars(canvas, w, h, 0xFFFFFFFF.toInt())
                drawFullMoonGlow(canvas, w * 0.50f, h * 0.22f, min(w, h) * 0.105f)
                drawHangingLantern(canvas, w * 0.18f, 0f, h * 0.22f, min(w, h) * 0.048f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.82f, 0f, h * 0.22f, min(w, h) * 0.048f, accent, secondaryAccent)
                drawMosqueSilhouette(canvas, w, h * 0.875f, h * 0.16f, adjustAlpha(0xFF090826.toInt(), 0.85f), accent)
            }
            FestivalMotif.JUMMAH -> {
                drawArabesqueArch(canvas, w, h, accent)
                drawGoldenSunRays(canvas, w * 0.5f, h * 0.20f, min(w, h) * 0.45f, accent)
                drawCrescentMoon(canvas, w * 0.50f, h * 0.19f, min(w, h) * 0.078f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.14f, 0f, h * 0.21f, min(w, h) * 0.046f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.86f, 0f, h * 0.21f, min(w, h) * 0.046f, accent, secondaryAccent)
                drawMosqueSilhouette(canvas, w, h * 0.875f, h * 0.18f, adjustAlpha(0xFF022015.toInt(), 0.78f), accent)
            }
            FestivalMotif.MILAD -> {
                drawTwinklingStars(canvas, w, h, secondaryAccent)
                drawArabesqueArch(canvas, w, h, accent)
                drawCrescentMoon(canvas, w * 0.50f, h * 0.20f, min(w, h) * 0.088f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.15f, 0f, h * 0.26f, min(w, h) * 0.052f, accent, secondaryAccent)
                drawHangingLantern(canvas, w * 0.85f, 0f, h * 0.26f, min(w, h) * 0.052f, accent, secondaryAccent)
                drawMosqueSilhouette(canvas, w, h * 0.875f, h * 0.21f, adjustAlpha(0xFF062614.toInt(), 0.80f), accent)
            }
            FestivalMotif.DIWALI -> {
                drawSparklerBurst(canvas, w * 0.20f, h * 0.22f, min(w, h) * 0.13f, accent)
                drawSparklerBurst(canvas, w * 0.80f, h * 0.20f, min(w, h) * 0.14f, secondaryAccent)
                drawDiwaliRangoli(canvas, w * 0.50f, h * 0.45f, min(w, h) * 0.34f, accent, secondaryAccent)
                drawDiya(canvas, w * 0.22f, h * 0.80f, min(w, h) * 0.09f)
                drawDiya(canvas, w * 0.50f, h * 0.81f, min(w, h) * 0.115f)
                drawDiya(canvas, w * 0.78f, h * 0.80f, min(w, h) * 0.09f)
            }
            FestivalMotif.HOLI -> {
                drawHoliSplash(canvas, w * 0.14f, h * 0.18f, min(w, h) * 0.18f, 0xFFF43F5E.toInt())
                drawHoliSplash(canvas, w * 0.86f, h * 0.20f, min(w, h) * 0.17f, 0xFF22D3EE.toInt())
                drawHoliSplash(canvas, w * 0.18f, h * 0.76f, min(w, h) * 0.15f, 0xFFFACC15.toInt())
                drawHoliSplash(canvas, w * 0.84f, h * 0.74f, min(w, h) * 0.16f, 0xFF4ADE80.toInt())
                drawHoliSplash(canvas, w * 0.50f, h * 0.14f, min(w, h) * 0.11f, 0xFFFB923C.toInt())
            }
            FestivalMotif.NEW_YEAR -> {
                drawSparklerBurst(canvas, w * 0.18f, h * 0.20f, min(w, h) * 0.15f, accent)
                drawSparklerBurst(canvas, w * 0.82f, h * 0.22f, min(w, h) * 0.17f, secondaryAccent)
                drawSparklerBurst(canvas, w * 0.52f, h * 0.16f, min(w, h) * 0.11f, 0xFFFFFFFF.toInt())
                drawSparklerBurst(canvas, w * 0.24f, h * 0.76f, min(w, h) * 0.10f, accent)
                drawSparklerBurst(canvas, w * 0.78f, h * 0.75f, min(w, h) * 0.12f, secondaryAccent)
            }
            FestivalMotif.INDEPENDENCE_DAY, FestivalMotif.REPUBLIC_DAY -> {
                drawTricolorRibbons(canvas, w, h)
                drawAshokaWheel(canvas, w * 0.50f, h * 0.22f, min(w, h) * 0.088f)
                drawSparklerBurst(canvas, w * 0.18f, h * 0.24f, min(w, h) * 0.08f, 0xFFEA580C.toInt())
                drawSparklerBurst(canvas, w * 0.82f, h * 0.24f, min(w, h) * 0.08f, 0xFF15803D.toInt())
            }
            FestivalMotif.NONE -> Unit
        }
    }

    private fun drawArabesqueArch(canvas: Canvas, w: Float, h: Float, accent: Int) {
        val margin = min(w, h) * 0.055f
        val archBottom = h * 0.855f
        val archTop = h * 0.055f
        val springY = h * 0.30f
        val path = Path().apply {
            moveTo(margin, archBottom)
            lineTo(margin, springY)
            cubicTo(margin, archTop + h * 0.08f, w * 0.34f, archTop + h * 0.05f, w * 0.5f, archTop)
            cubicTo(w * 0.66f, archTop + h * 0.05f, w - margin, archTop + h * 0.08f, w - margin, springY)
            lineTo(w - margin, archBottom)
        }
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = min(w, h) * 0.008f
            color = adjustAlpha(accent, 0.72f)
        }
        canvas.drawPath(path, paint)

        val innerM = margin + min(w, h) * 0.024f
        val innerPath = Path().apply {
            moveTo(innerM, archBottom)
            lineTo(innerM, springY + h * 0.01f)
            cubicTo(innerM, archTop + h * 0.10f, w * 0.36f, archTop + h * 0.07f, w * 0.5f, archTop + h * 0.028f)
            cubicTo(w * 0.64f, archTop + h * 0.07f, w - innerM, archTop + h * 0.10f, w - innerM, springY + h * 0.01f)
            lineTo(w - innerM, archBottom)
        }
        val thinPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = min(w, h) * 0.003f
            color = adjustAlpha(accent, 0.42f)
        }
        canvas.drawPath(innerPath, thinPaint)
    }

    private fun drawHangingLantern(
        canvas: Canvas,
        cx: Float,
        topY: Float,
        cordLen: Float,
        radius: Float,
        frameColor: Int,
        glowColor: Int,
    ) {
        val cordPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = adjustAlpha(frameColor, 0.85f)
            strokeWidth = radius * 0.075f
        }
        val bodyTop = topY + cordLen
        canvas.drawLine(cx, topY, cx, bodyTop, cordPaint)

        // Warm outer halo glow
        val bodyCy = bodyTop + radius * 1.15f
        val halo = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx, bodyCy, radius * 2.1f,
                intArrayOf(adjustAlpha(glowColor, 0.42f), Color.TRANSPARENT),
                null, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(cx, bodyCy, radius * 2.1f, halo)

        // Lantern dome cap
        val framePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = frameColor }
        val capPath = Path().apply {
            moveTo(cx, bodyTop - radius * 0.25f)
            lineTo(cx + radius * 0.7f, bodyTop + radius * 0.42f)
            lineTo(cx - radius * 0.7f, bodyTop + radius * 0.42f)
            close()
        }
        canvas.drawPath(capPath, framePaint)

        // Glowing glass core
        val bodyRect = RectF(cx - radius * 0.62f, bodyTop + radius * 0.40f, cx + radius * 0.62f, bodyTop + radius * 1.75f)
        val glassPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                bodyRect.left, bodyRect.top, bodyRect.right, bodyRect.bottom,
                intArrayOf(0xFFFFFBEB.toInt(), glowColor, frameColor),
                null, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRoundRect(bodyRect, radius * 0.22f, radius * 0.22f, glassPaint)

        // Lantern lattice bars
        val ribPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = radius * 0.08f
            color = frameColor
        }
        canvas.drawRoundRect(bodyRect, radius * 0.22f, radius * 0.22f, ribPaint)
        canvas.drawLine(cx, bodyRect.top, cx, bodyRect.bottom, ribPaint)

        // Bottom tassel tip
        val tipPath = Path().apply {
            moveTo(cx - radius * 0.45f, bodyRect.bottom)
            lineTo(cx + radius * 0.45f, bodyRect.bottom)
            lineTo(cx, bodyRect.bottom + radius * 0.55f)
            close()
        }
        canvas.drawPath(tipPath, framePaint)
    }

    private fun drawCrescentMoon(canvas: Canvas, cx: Float, cy: Float, r: Float, color: Int, glowColor: Int) {
        val halo = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx, cy, r * 1.9f,
                intArrayOf(adjustAlpha(glowColor, 0.36f), Color.TRANSPARENT),
                null, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(cx, cy, r * 1.9f, halo)

        val outer = Path().apply { addCircle(cx, cy, r, Path.Direction.CW) }
        val inner = Path().apply { addCircle(cx + r * 0.34f, cy - r * 0.16f, r * 0.84f, Path.Direction.CW) }
        outer.op(inner, Path.Op.DIFFERENCE)

        val moonPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(cx - r, cy - r, cx + r, cy + r, 0xFFFFFBEB.toInt(), color, Shader.TileMode.CLAMP)
        }
        canvas.drawPath(outer, moonPaint)

        // Little companion 5-point star inside the crescent arc
        drawStar(canvas, cx + r * 0.42f, cy - r * 0.08f, r * 0.22f, 0xFFFFFBEB.toInt())
    }

    private fun drawFullMoonGlow(canvas: Canvas, cx: Float, cy: Float, r: Float) {
        val halo = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx, cy, r * 2.5f,
                intArrayOf(0x66FEF9C3, 0x22A5B4FC, Color.TRANSPARENT),
                null, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(cx, cy, r * 2.5f, halo)
        val moon = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx - r * 0.25f, cy - r * 0.25f, r * 1.2f,
                intArrayOf(0xFFFFFFFF.toInt(), 0xFFFEF08A.toInt(), 0xFFFDE047.toInt()),
                null, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(cx, cy, r, moon)
    }

    private fun drawMosqueSilhouette(
        canvas: Canvas,
        w: Float,
        baseY: Float,
        maxH: Float,
        fillColor: Int,
        rimColor: Int,
    ) {
        val path = Path().apply {
            moveTo(0f, baseY)
            // Left minaret
            lineTo(w * 0.08f, baseY)
            lineTo(w * 0.085f, baseY - maxH * 0.90f)
            lineTo(w * 0.10f, baseY - maxH * 1.08f)
            lineTo(w * 0.115f, baseY - maxH * 0.90f)
            lineTo(w * 0.12f, baseY - maxH * 0.30f)
            // Small left dome
            lineTo(w * 0.20f, baseY - maxH * 0.30f)
            cubicTo(w * 0.20f, baseY - maxH * 0.65f, w * 0.34f, baseY - maxH * 0.65f, w * 0.34f, baseY - maxH * 0.30f)
            // Main grand central dome
            lineTo(w * 0.37f, baseY - maxH * 0.30f)
            cubicTo(w * 0.37f, baseY - maxH * 0.96f, w * 0.63f, baseY - maxH * 0.96f, w * 0.63f, baseY - maxH * 0.30f)
            // Small right dome
            lineTo(w * 0.66f, baseY - maxH * 0.30f)
            cubicTo(w * 0.66f, baseY - maxH * 0.65f, w * 0.80f, baseY - maxH * 0.65f, w * 0.80f, baseY - maxH * 0.30f)
            // Right minaret
            lineTo(w * 0.88f, baseY - maxH * 0.30f)
            lineTo(w * 0.885f, baseY - maxH * 0.90f)
            lineTo(w * 0.90f, baseY - maxH * 1.08f)
            lineTo(w * 0.915f, baseY - maxH * 0.90f)
            lineTo(w * 0.92f, baseY)
            lineTo(w, baseY)
            lineTo(w, baseY + maxH * 0.18f)
            lineTo(0f, baseY + maxH * 0.18f)
            close()
        }
        val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = fillColor }
        canvas.drawPath(path, fillPaint)
        val rimPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = maxH * 0.025f
            color = adjustAlpha(rimColor, 0.55f)
        }
        canvas.drawPath(path, rimPaint)
    }

    private fun drawGoldenSunRays(canvas: Canvas, cx: Float, cy: Float, radius: Float, rayColor: Int) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = adjustAlpha(rayColor, 0.12f) }
        for (i in 0 until 16 step 2) {
            val a1 = i * PI / 8.0
            val a2 = (i + 0.8) * PI / 8.0
            val path = Path().apply {
                moveTo(cx, cy)
                lineTo(cx + (cos(a1) * radius).toFloat(), cy + (sin(a1) * radius).toFloat())
                lineTo(cx + (cos(a2) * radius).toFloat(), cy + (sin(a2) * radius).toFloat())
                close()
            }
            canvas.drawPath(path, p)
        }
    }

    private fun drawDiwaliRangoli(canvas: Canvas, cx: Float, cy: Float, r: Float, accent: Int, secondary: Int) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = r * 0.014f
            color = adjustAlpha(accent, 0.25f)
        }
        canvas.drawCircle(cx, cy, r, p)
        canvas.drawCircle(cx, cy, r * 0.76f, p)
        val petalPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = r * 0.014f
            color = adjustAlpha(secondary, 0.28f)
        }
        for (i in 0 until 12) {
            val a = i * (PI / 6.0)
            val px = cx + (cos(a) * r * 0.72f).toFloat()
            val py = cy + (sin(a) * r * 0.72f).toFloat()
            canvas.drawCircle(px, py, r * 0.22f, petalPaint)
        }
    }

    private fun drawDiya(canvas: Canvas, cx: Float, cy: Float, size: Float) {
        // Warm glow around flame
        val flameCy = cy - size * 0.42f
        val halo = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx, flameCy, size * 1.15f,
                intArrayOf(0x99FDE047.toInt(), 0x44EA580C, Color.TRANSPARENT),
                null, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(cx, flameCy, size * 1.15f, halo)

        // Outer orange flame
        val outerFlame = Path().apply {
            moveTo(cx, cy - size * 0.85f)
            cubicTo(cx + size * 0.34f, cy - size * 0.35f, cx + size * 0.25f, cy - size * 0.05f, cx, cy - size * 0.02f)
            cubicTo(cx - size * 0.25f, cy - size * 0.05f, cx - size * 0.34f, cy - size * 0.35f, cx, cy - size * 0.85f)
            close()
        }
        canvas.drawPath(outerFlame, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFFF97316.toInt() })

        // Inner bright yellow flame
        val innerFlame = Path().apply {
            moveTo(cx, cy - size * 0.62f)
            cubicTo(cx + size * 0.16f, cy - size * 0.30f, cx + size * 0.14f, cy - size * 0.10f, cx, cy - size * 0.06f)
            cubicTo(cx - size * 0.14f, cy - size * 0.10f, cx - size * 0.16f, cy - size * 0.30f, cx, cy - size * 0.62f)
            close()
        }
        canvas.drawPath(innerFlame, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFFFEF08A.toInt() })

        // Terracotta lamp bowl
        val bowl = Path().apply {
            moveTo(cx - size * 0.65f, cy)
            lineTo(cx + size * 0.65f, cy)
            cubicTo(cx + size * 0.56f, cy + size * 0.48f, cx - size * 0.56f, cy + size * 0.48f, cx - size * 0.65f, cy)
            close()
        }
        val bowlPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(cx, cy, cx, cy + size * 0.45f, 0xFFEA580C.toInt(), 0xFF7C2D12.toInt(), Shader.TileMode.CLAMP)
        }
        canvas.drawPath(bowl, bowlPaint)

        // Gold rim highlight
        val rimPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFFACC15.toInt()
            strokeWidth = size * 0.07f
            strokeCap = Paint.Cap.ROUND
        }
        canvas.drawLine(cx - size * 0.62f, cy + size * 0.03f, cx + size * 0.62f, cy + size * 0.03f, rimPaint)
    }

    private fun drawHoliSplash(canvas: Canvas, cx: Float, cy: Float, r: Float, color: Int) {
        val core = Paint(Paint.ANTI_ALIAS_FLAG).apply { this.color = adjustAlpha(color, 0.42f) }
        canvas.drawCircle(cx, cy, r * 0.72f, core)
        for (i in 0 until 9) {
            val a = i * (2.0 * PI / 9.0)
            val dist = r * (0.72f + (i % 3) * 0.16f)
            val dotR = r * (0.12f + (i % 2) * 0.08f)
            canvas.drawCircle(cx + (cos(a) * dist).toFloat(), cy + (sin(a) * dist).toFloat(), dotR, core)
        }
    }

    private fun drawSparklerBurst(canvas: Canvas, cx: Float, cy: Float, r: Float, color: Int) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.color = adjustAlpha(color, 0.75f)
            strokeWidth = r * 0.03f
            strokeCap = Paint.Cap.ROUND
        }
        val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { this.color = color }
        for (i in 0 until 14) {
            val a = i * (2.0 * PI / 14.0)
            val innerR = r * 0.22f
            val outerR = r * (if (i % 2 == 0) 1.0f else 0.68f)
            canvas.drawLine(
                cx + (cos(a) * innerR).toFloat(), cy + (sin(a) * innerR).toFloat(),
                cx + (cos(a) * outerR).toFloat(), cy + (sin(a) * outerR).toFloat(),
                paint,
            )
            canvas.drawCircle(cx + (cos(a) * outerR).toFloat(), cy + (sin(a) * outerR).toFloat(), r * 0.045f, dotPaint)
        }
    }

    private fun drawTricolorRibbons(canvas: Canvas, w: Float, h: Float) {
        val saffron = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xE6FF9933.toInt() }
        val green = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xE6138808.toInt() }
        val topWave = Path().apply {
            moveTo(0f, 0f)
            lineTo(w, 0f)
            lineTo(w, h * 0.14f)
            cubicTo(w * 0.68f, h * 0.06f, w * 0.34f, h * 0.22f, 0f, h * 0.12f)
            close()
        }
        canvas.drawPath(topWave, saffron)

        val bottomWave = Path().apply {
            moveTo(0f, h * 0.88f)
            lineTo(w, h * 0.88f)
            lineTo(w, h * 0.74f)
            cubicTo(w * 0.68f, h * 0.84f, w * 0.32f, h * 0.70f, 0f, h * 0.80f)
            close()
        }
        canvas.drawPath(bottomWave, green)
    }

    private fun drawAshokaWheel(canvas: Canvas, cx: Float, cy: Float, r: Float) {
        val navy = 0xFF1E3A8A.toInt()
        val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = r * 0.11f
            color = navy
        }
        canvas.drawCircle(cx, cy, r, ring)
        val spoke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            strokeWidth = r * 0.04f
            color = navy
        }
        for (i in 0 until 24) {
            val a = i * (2.0 * PI / 24.0)
            canvas.drawLine(cx, cy, cx + (cos(a) * r).toFloat(), cy + (sin(a) * r).toFloat(), spoke)
        }
        canvas.drawCircle(cx, cy, r * 0.16f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = navy })
    }

    private fun drawTwinklingStars(canvas: Canvas, w: Float, h: Float, color: Int) {
        val coords = listOf(
            0.12f to 0.12f, 0.24f to 0.30f, 0.36f to 0.10f,
            0.64f to 0.12f, 0.78f to 0.28f, 0.90f to 0.14f,
            0.09f to 0.44f, 0.92f to 0.46f, 0.32f to 0.22f, 0.68f to 0.24f,
        )
        coords.forEachIndexed { idx, (fx, fy) ->
            val sr = min(w, h) * (if (idx % 3 == 0) 0.018f else 0.011f)
            drawStar(canvas, w * fx, h * fy, sr, adjustAlpha(color, if (idx % 2 == 0) 0.9f else 0.6f))
        }
    }

    fun drawStar(canvas: Canvas, cx: Float, cy: Float, r: Float, color: Int) {
        val path = Path()
        for (i in 0 until 8) {
            val rad = if (i % 2 == 0) r else r * 0.32f
            val a = i * PI / 4.0 - PI / 2.0
            val px = cx + (cos(a) * rad).toFloat()
            val py = cy + (sin(a) * rad).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        canvas.drawPath(path, Paint(Paint.ANTI_ALIAS_FLAG).apply { this.color = color })
    }

    private fun adjustAlpha(color: Int, factor: Float): Int {
        val alpha = (255 * factor).toInt().coerceIn(0, 255)
        return Color.argb(alpha, Color.red(color), Color.green(color), Color.blue(color))
    }
}
