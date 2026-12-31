package com.example.canvas

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import com.example.data.ShopIllustration

/**
 * Editorial sample hero silhouette for YouTube Thumbnails (NO boring round circles!)
 * and crisp modern vector product showcase illustrations for Shop Posters.
 */
object EditorialFramingArtwork {

    fun drawCreatorSilhouette(
        canvas: Canvas,
        bounds: RectF,
        accent: Int,
        secondary: Int,
        isLightBg: Boolean,
    ) {
        val cx = bounds.centerX()
        val w = bounds.width()
        val h = bounds.height()
        val top = bounds.top
        val bottom = bounds.bottom

        // Dramatic rim-light aura behind the creator figure
        val halo = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = RadialGradient(
                cx, top + h * 0.36f, w * 0.62f,
                intArrayOf(adjustAlpha(accent, 0.55f), adjustAlpha(secondary, 0.22f), Color.TRANSPARENT),
                null, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawCircle(cx, top + h * 0.36f, w * 0.62f, halo)

        val silColorStart = if (isLightBg) 0xFF1E293B.toInt() else 0xFF1E293B.toInt()
        val silColorEnd = if (isLightBg) 0xFF0F172A.toInt() else 0xFF070C17.toInt()
        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(cx, top + h * 0.1f, cx, bottom, silColorStart, silColorEnd, Shader.TileMode.CLAMP)
            setShadowLayer(w * 0.08f, 0f, h * 0.02f, 0x99000000.toInt())
        }
        val rimPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = w * 0.022f
            shader = LinearGradient(bounds.left, top, bounds.right, bottom, accent, secondary, Shader.TileMode.CLAMP)
        }

        // Stylized head + shoulders half-body cutout silhouette
        val headR = w * 0.20f
        val headCy = top + h * 0.28f

        val shoulders = Path().apply {
            moveTo(cx - w * 0.44f, bottom)
            cubicTo(
                cx - w * 0.42f, top + h * 0.62f,
                cx - w * 0.24f, top + h * 0.52f,
                cx - w * 0.10f, top + h * 0.50f,
            )
            lineTo(cx + w * 0.10f, top + h * 0.50f)
            cubicTo(
                cx + w * 0.24f, top + h * 0.52f,
                cx + w * 0.42f, top + h * 0.62f,
                cx + w * 0.44f, bottom,
            )
            close()
        }
        canvas.drawPath(shoulders, bodyPaint)
        canvas.drawPath(shoulders, rimPaint)

        // Collar jacket V-accent for crisp editorial look
        val lapelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = w * 0.016f
            color = adjustAlpha(accent, 0.85f)
        }
        val vPath = Path().apply {
            moveTo(cx - w * 0.12f, top + h * 0.52f)
            lineTo(cx, top + h * 0.72f)
            lineTo(cx + w * 0.12f, top + h * 0.52f)
        }
        canvas.drawPath(vPath, lapelPaint)

        // Head
        canvas.drawCircle(cx, headCy, headR, bodyPaint)
        canvas.drawCircle(cx, headCy, headR, rimPaint)

        // Tiny subtle hair highlight arc for realism
        val hairPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = adjustAlpha(accent, 0.25f)
            style = Paint.Style.STROKE
            strokeWidth = w * 0.018f
            strokeCap = Paint.Cap.ROUND
        }
        canvas.drawArc(
            RectF(cx - headR * 0.82f, headCy - headR * 0.82f, cx + headR * 0.82f, headCy + headR * 0.82f),
            205f, 95f, false, hairPaint,
        )
    }

    fun drawShopIllustration(
        canvas: Canvas,
        rect: RectF,
        illustration: ShopIllustration,
        accent: Int,
        secondary: Int,
        isLightBg: Boolean,
    ) {
        val cx = rect.centerX()
        val cy = rect.centerY()
        val s = minOf(rect.width(), rect.height()) * 0.56f
        val primaryPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(cx - s, cy - s, cx + s, cy + s, accent, secondary, Shader.TileMode.CLAMP)
        }
        val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = s * 0.08f
            color = if (isLightBg) 0xFF0F172A.toInt() else Color.WHITE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        val darkInk = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = if (isLightBg) 0xFF0F172A.toInt() else Color.WHITE }

        when (illustration) {
            ShopIllustration.STOREFRONT -> {
                // Shop building + striped awning
                canvas.drawRoundRect(RectF(cx - s * 0.65f, cy - s * 0.1f, cx + s * 0.65f, cy + s * 0.65f), s * 0.08f, s * 0.08f, strokePaint)
                val awning = Path().apply {
                    moveTo(cx - s * 0.78f, cy - s * 0.1f)
                    lineTo(cx - s * 0.58f, cy - s * 0.55f)
                    lineTo(cx + s * 0.58f, cy - s * 0.55f)
                    lineTo(cx + s * 0.78f, cy - s * 0.1f)
                    close()
                }
                canvas.drawPath(awning, primaryPaint)
                canvas.drawRoundRect(RectF(cx - s * 0.18f, cy + s * 0.18f, cx + s * 0.18f, cy + s * 0.65f), s * 0.04f, s * 0.04f, primaryPaint)
            }
            ShopIllustration.GIFT_BOX -> {
                val box = RectF(cx - s * 0.58f, cy - s * 0.18f, cx + s * 0.58f, cy + s * 0.62f)
                canvas.drawRoundRect(box, s * 0.1f, s * 0.1f, primaryPaint)
                canvas.drawRoundRect(RectF(cx - s * 0.66f, cy - s * 0.36f, cx + s * 0.66f, cy - s * 0.10f), s * 0.06f, s * 0.06f, darkInk)
                canvas.drawRect(cx - s * 0.09f, cy - s * 0.36f, cx + s * 0.09f, cy + s * 0.62f, darkInk)
                canvas.drawCircle(cx - s * 0.22f, cy - s * 0.48f, s * 0.16f, strokePaint)
                canvas.drawCircle(cx + s * 0.22f, cy - s * 0.48f, s * 0.16f, strokePaint)
            }
            ShopIllustration.SHOPPING_BAG -> {
                val bag = Path().apply {
                    moveTo(cx - s * 0.50f, cy - s * 0.25f)
                    lineTo(cx + s * 0.50f, cy - s * 0.25f)
                    lineTo(cx + s * 0.64f, cy + s * 0.62f)
                    lineTo(cx - s * 0.64f, cy + s * 0.62f)
                    close()
                }
                canvas.drawPath(bag, primaryPaint)
                canvas.drawArc(RectF(cx - s * 0.28f, cy - s * 0.62f, cx + s * 0.28f, cy - s * 0.06f), 180f, 180f, false, strokePaint)
                canvas.drawCircle(cx, cy + s * 0.2f, s * 0.14f, darkInk)
            }
            ShopIllustration.BAKERY_CAKE -> {
                canvas.drawRoundRect(RectF(cx - s * 0.62f, cy + s * 0.10f, cx + s * 0.62f, cy + s * 0.58f), s * 0.10f, s * 0.10f, primaryPaint)
                canvas.drawRoundRect(RectF(cx - s * 0.42f, cy - s * 0.28f, cx + s * 0.42f, cy + s * 0.14f), s * 0.10f, s * 0.10f, darkInk)
                canvas.drawLine(cx, cy - s * 0.28f, cx, cy - s * 0.54f, strokePaint)
                canvas.drawCircle(cx, cy - s * 0.64f, s * 0.10f, primaryPaint)
            }
            ShopIllustration.TECH_PHONE -> {
                canvas.drawRoundRect(RectF(cx - s * 0.36f, cy - s * 0.64f, cx + s * 0.36f, cy + s * 0.64f), s * 0.12f, s * 0.12f, strokePaint)
                canvas.drawRoundRect(RectF(cx - s * 0.26f, cy - s * 0.46f, cx + s * 0.26f, cy + s * 0.38f), s * 0.06f, s * 0.06f, primaryPaint)
                canvas.drawCircle(cx, cy + s * 0.50f, s * 0.05f, darkInk)
            }
            ShopIllustration.SALON_CROWN -> {
                val crown = Path().apply {
                    moveTo(cx - s * 0.62f, cy + s * 0.38f)
                    lineTo(cx - s * 0.72f, cy - s * 0.22f)
                    lineTo(cx - s * 0.28f, cy + s * 0.08f)
                    lineTo(cx, cy - s * 0.48f)
                    lineTo(cx + s * 0.28f, cy + s * 0.08f)
                    lineTo(cx + s * 0.72f, cy - s * 0.22f)
                    lineTo(cx + s * 0.62f, cy + s * 0.38f)
                    close()
                }
                canvas.drawPath(crown, primaryPaint)
                canvas.drawRoundRect(RectF(cx - s * 0.60f, cy + s * 0.42f, cx + s * 0.60f, cy + s * 0.56f), s * 0.06f, s * 0.06f, darkInk)
            }
            ShopIllustration.FASHION_HANGER -> {
                val hanger = Path().apply {
                    moveTo(cx - s * 0.68f, cy + s * 0.38f)
                    lineTo(cx, cy - s * 0.18f)
                    lineTo(cx + s * 0.68f, cy + s * 0.38f)
                    close()
                }
                canvas.drawPath(hanger, strokePaint)
                canvas.drawArc(RectF(cx - s * 0.16f, cy - s * 0.58f, cx + s * 0.16f, cy - s * 0.22f), 180f, 250f, false, strokePaint)
                FestivalArtwork.drawStar(canvas, cx + s * 0.52f, cy - s * 0.38f, s * 0.18f, accent)
            }
            ShopIllustration.GROCERY_BASKET -> {
                val basket = Path().apply {
                    moveTo(cx - s * 0.66f, cy - s * 0.08f)
                    lineTo(cx + s * 0.66f, cy - s * 0.08f)
                    lineTo(cx + s * 0.48f, cy + s * 0.56f)
                    lineTo(cx - s * 0.48f, cy + s * 0.56f)
                    close()
                }
                canvas.drawPath(basket, primaryPaint)
                canvas.drawLine(cx - s * 0.42f, cy - s * 0.08f, cx - s * 0.18f, cy - s * 0.52f, strokePaint)
                canvas.drawLine(cx + s * 0.42f, cy - s * 0.08f, cx + s * 0.18f, cy - s * 0.52f, strokePaint)
            }
            ShopIllustration.VIP_DIAMOND -> {
                val gem = Path().apply {
                    moveTo(cx - s * 0.42f, cy - s * 0.38f)
                    lineTo(cx + s * 0.42f, cy - s * 0.38f)
                    lineTo(cx + s * 0.68f, cy - s * 0.04f)
                    lineTo(cx, cy + s * 0.64f)
                    lineTo(cx - s * 0.68f, cy - s * 0.04f)
                    close()
                }
                canvas.drawPath(gem, primaryPaint)
                canvas.drawPath(gem, strokePaint)
            }
            ShopIllustration.MEGAPHONE -> {
                val horn = Path().apply {
                    moveTo(cx - s * 0.52f, cy - s * 0.08f)
                    lineTo(cx + s * 0.46f, cy - s * 0.48f)
                    lineTo(cx + s * 0.46f, cy + s * 0.36f)
                    lineTo(cx - s * 0.52f, cy + s * 0.10f)
                    close()
                }
                canvas.drawPath(horn, primaryPaint)
                canvas.drawRoundRect(RectF(cx - s * 0.32f, cy + s * 0.12f, cx - s * 0.12f, cy + s * 0.56f), s * 0.05f, s * 0.05f, darkInk)
            }
        }
    }

    private fun adjustAlpha(color: Int, factor: Float): Int {
        val alpha = (255 * factor).toInt().coerceIn(0, 255)
        return Color.argb(alpha, Color.red(color), Color.green(color), Color.blue(color))
    }
}
