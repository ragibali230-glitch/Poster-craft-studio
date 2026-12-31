package com.example.data

enum class StudioType(val label: String) {
    THUMBNAIL("Thumbs"),
    POSTER("Shop"),
    FESTIVAL("Festivals"),
    CARD("Card"),
    LOGO("Logo"),
}

enum class AspectFormat(val label: String, val exportW: Int, val exportH: Int) {
    RATIO_16_9("16:9 YouTube", 1920, 1080),
    RATIO_9_16("9:16 Reels", 1080, 1920),
    RATIO_1_1("1:1 Square", 1600, 1600),
    CARD_LANDSCAPE("1050×600 HD", 2100, 1200),
    LOGO_SQUARE("1080×1080 PNG", 1080, 1080),
}

enum class LogoStyle(val label: String, val shortLabel: String) {
    STOREFRONT_EMBLEM("Storefront Roof", "Shop"),
    ROYAL_SHIELD("Royal Shield Crest", "Shield"),
    HEXAGON_TECH("Hexagon Tech Badge", "Hexagon"),
    LUXURY_ARCH("Luxury Gold Arch", "Arch"),
    MODERN_RIBBON("Modern Ribbon Banner", "Ribbon"),
    MINIMAL_STAMP("Minimal Type Stamp", "Minimal"),
    FLAME_CREATOR("Flame Creator Icon", "Flame"),
    CRESCENT_HERITAGE("Crescent Heritage", "Crescent"),
}

enum class LogoSymbol(val label: String) {
    NONE("None"),
    CROWN("Crown"),
    SPARK("Spark"),
    STAR("Star"),
    SHOP("Shop"),
    CRESCENT("Moon"),
    BOLT("Bolt"),
    DIAMOND("Gem"),
    HEART("Heart"),
    BAG("Bag"),
    FLAME("Flame"),
    SHIELD("Check"),
}

data class LogoColorPair(
    val id: String,
    val label: String,
    val primary: Int,
    val secondary: Int,
    val textColor: Int,
    val bgDark: Int,
)

enum class BgPattern {
    DIAGONAL_STRIPES,
    HALFTONE_DOTS,
    RADIAL_BURST,
    CYBER_GRID,
    FESTIVE_MANDALA,
    BOKEH_GLOW,
    SPLIT_SLASH,
    EDITORIAL_FRAME,
    WAVES,
    CIRCUIT_LINES,
}

enum class FestivalMotif {
    NONE,
    RAMADAN,
    EID_FITR,
    EID_ADHA,
    SHAB_E_BARAT,
    JUMMAH,
    MILAD,
    DIWALI,
    HOLI,
    NEW_YEAR,
    INDEPENDENCE_DAY,
    REPUBLIC_DAY,
}

enum class ShopIllustration {
    STOREFRONT,
    GIFT_BOX,
    SHOPPING_BAG,
    BAKERY_CAKE,
    TECH_PHONE,
    SALON_CROWN,
    FASHION_HANGER,
    GROCERY_BASKET,
    VIP_DIAMOND,
    MEGAPHONE,
}

enum class TemplateFont {
    MONTSERRAT,
    OSWALD,
    POPPINS,
    DEVANAGARI,
}

enum class PhotoStyle {
    EDITORIAL_CUTOUT,
    SLANTED_FRAME,
    SHOWCASE_CARD,
    ARCH_HERO,
    SPLIT_PANEL,
}

data class BrandProfile(
    val shopName: String = "Apex Digital Studio",
    val tagline: String = "Quality Design • Fast Delivery",
    val phone: String = "+91 98765 43210",
    val address: String = "MG Road, New Delhi",
    val ownerName: String = "Aarav Sharma",
    val role: String = "Founder & Creative Head",
    val emailOrSocial: String = "@apexdigital.in",
    val logoStyle: LogoStyle = LogoStyle.ROYAL_SHIELD,
    val customLogoPath: String? = null,
    val generatedLogoPath: String? = null,
)

data class TemplateSpec(
    val id: String,
    val name: String,
    val studioType: StudioType,
    val isPro: Boolean,
    val bgStart: Int,
    val bgMid: Int,
    val bgEnd: Int,
    val accentPrimary: Int,
    val accentSecondary: Int,
    val headlineColor: Int,
    val subTextColor: Int,
    val badgeBg: Int,
    val badgeText: Int,
    val strokeColor: Int,
    val pattern: BgPattern,
    val font: TemplateFont,
    val photoStyle: PhotoStyle = PhotoStyle.EDITORIAL_CUTOUT,
    val isLightSurface: Boolean = false,
    val heroOnLeft: Boolean = false,
    val sampleHeadline: String = "BIG SECRET\nREVEALED!",
    val sampleBadge: String = "LIVE UPDATE",
    val sampleSub: String = "Watch till end • 2026",
    val festivalMotif: FestivalMotif = FestivalMotif.NONE,
    val shopIllustration: ShopIllustration = ShopIllustration.STOREFRONT,
)

enum class CanvasElementId(val label: String) {
    HEADLINE("Headline"),
    BADGE("Badge"),
    NOTE("Note / Sub"),
    PHOTO("Photo / Art"),
    BRAND("Logo / Footer"),
}

data class ElementTransform(
    val offsetX: Float = 0f,
    val offsetY: Float = 0f,
    val scale: Float = 1f,
)

data class ColorThemeOverride(
    val id: String,
    val label: String,
    val bgStart: Int,
    val bgEnd: Int,
    val accent: Int,
)

data class LayoutAdjustments(
    val adjustModeEnabled: Boolean = false,
    val selectedElement: CanvasElementId = CanvasElementId.HEADLINE,
    val transforms: Map<CanvasElementId, ElementTransform> = emptyMap(),
    val textStrokeWidth: Float = 1f,
    val shadowDepth: Float = 1f,
    val colorOverrideId: String? = null,
) {
    fun transformOf(id: CanvasElementId): ElementTransform = transforms[id] ?: ElementTransform()
}

data class ThumbnailEditorState(
    val format: AspectFormat = AspectFormat.RATIO_16_9,
    val templateId: String = "thumb_fire",
    val headline: String = "BIG SECRET\nREVEALED!",
    val badgeText: String = "LIVE UPDATE",
    val subText: String = "Step-by-step pro guide • 2026",
    val photoPath: String? = null,
    val photoBrightness: Float = 0f,
    val photoContrast: Float = 1.08f,
    val photoGlow: Boolean = true,
    val useHindiFont: Boolean = false,
)

data class PosterEditorState(
    val format: AspectFormat = AspectFormat.RATIO_1_1,
    val templateId: String = "poster_mega_sale",
    val headline: String = "FLAT 50% OFF",
    val badgeText: String = "LIMITED OFFER",
    val noteText: String = "Special Deals on All New Arrivals. Visit Today!",
    val photoPath: String? = null,
    val photoBrightness: Float = 0f,
    val photoContrast: Float = 1.05f,
    val useHindiFont: Boolean = false,
)

data class FestivalEditorState(
    val format: AspectFormat = AspectFormat.RATIO_1_1,
    val templateId: String = "fest_ramadan",
    val greetingTitle: String = "Ramadan Kareem",
    val badgeText: String = "BLESSED MONTH",
    val wishesNote: String = "May this holy month bring peace, prosperity & countless blessings to your home.",
    val useHindiFont: Boolean = false,
)

data class CardEditorState(
    val templateId: String = "card_corporate_white",
    val includeTagline: Boolean = true,
    val showQrBadge: Boolean = true,
)

data class LogoEditorState(
    val brandName: String = "Apex Digital",
    val slogan: String = "EST. 2026 • STUDIO",
    val style: LogoStyle = LogoStyle.ROYAL_SHIELD,
    val symbol: LogoSymbol = LogoSymbol.CROWN,
    val colorPairId: String = "royal_gold",
    val showCheckerboard: Boolean = true,
)

enum class ExportFormat(val extension: String, val mimeType: String, val label: String) {
    PNG("png", "image/png", "HD PNG"),
    JPG("jpg", "image/jpeg", "JPG"),
}

data class AdModalState(
    val isVisible: Boolean = false,
    val templateName: String = "",
    val templateId: String = "",
    val isPlaying: Boolean = false,
    val secondsRemaining: Int = 3,
    val isInterstitial: Boolean = false,
)
