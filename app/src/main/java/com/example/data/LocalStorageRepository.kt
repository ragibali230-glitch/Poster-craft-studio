package com.example.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

/**
 * 100% offline-first on-device storage matching localStorage semantics.
 * All brand profiles, unlocked template IDs, and logo/photo assets stay strictly on-device.
 */
class LocalStorageRepository(private val context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val assetsDir = File(context.filesDir, "studio_assets").apply { mkdirs() }

    fun loadBrandProfile(): BrandProfile {
        val styleName = prefs.getString(KEY_LOGO_STYLE, LogoStyle.ROYAL_SHIELD.name)
        val style = LogoStyle.entries.firstOrNull { it.name == styleName } ?: LogoStyle.ROYAL_SHIELD
        return BrandProfile(
            shopName = prefs.getString(KEY_SHOP_NAME, "Apex Digital Studio") ?: "Apex Digital Studio",
            tagline = prefs.getString(KEY_TAGLINE, "Quality Design • Fast Delivery") ?: "Quality Design • Fast Delivery",
            phone = prefs.getString(KEY_PHONE, "+91 98765 43210") ?: "+91 98765 43210",
            address = prefs.getString(KEY_ADDRESS, "MG Road, New Delhi") ?: "MG Road, New Delhi",
            ownerName = prefs.getString(KEY_OWNER_NAME, "Aarav Sharma") ?: "Aarav Sharma",
            role = prefs.getString(KEY_ROLE, "Founder & Creative Head") ?: "Founder & Creative Head",
            emailOrSocial = prefs.getString(KEY_EMAIL_SOCIAL, "@apexdigital.in") ?: "@apexdigital.in",
            logoStyle = style,
            customLogoPath = prefs.getString(KEY_CUSTOM_LOGO_PATH, null)?.takeIf { File(it).exists() },
            generatedLogoPath = prefs.getString(KEY_GENERATED_LOGO_PATH, null)?.takeIf { File(it).exists() },
        )
    }

    fun saveBrandProfile(profile: BrandProfile) {
        prefs.edit()
            .putString(KEY_SHOP_NAME, profile.shopName)
            .putString(KEY_TAGLINE, profile.tagline)
            .putString(KEY_PHONE, profile.phone)
            .putString(KEY_ADDRESS, profile.address)
            .putString(KEY_OWNER_NAME, profile.ownerName)
            .putString(KEY_ROLE, profile.role)
            .putString(KEY_EMAIL_SOCIAL, profile.emailOrSocial)
            .putString(KEY_LOGO_STYLE, profile.logoStyle.name)
            .putString(KEY_CUSTOM_LOGO_PATH, profile.customLogoPath)
            .putString(KEY_GENERATED_LOGO_PATH, profile.generatedLogoPath)
            .apply()
    }

    fun loadUnlockedTemplates(): Set<String> {
        return prefs.getStringSet(KEY_UNLOCKED_TEMPLATES, emptySet())?.toSet() ?: emptySet()
    }

    fun unlockTemplate(templateId: String) {
        val updated = loadUnlockedTemplates() + templateId
        prefs.edit().putStringSet(KEY_UNLOCKED_TEMPLATES, updated).apply()
    }

    fun saveBitmapAsset(fileName: String, bitmap: Bitmap): String {
        val outFile = File(assetsDir, fileName)
        FileOutputStream(outFile).use { stream ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        }
        return outFile.absolutePath
    }

    fun importPhotoFromUri(uri: Uri, targetFileName: String, maxDimension: Int = 1440): String? {
        return try {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream, null, bounds)
            }
            var sampleSize = 1
            while (bounds.outWidth / sampleSize > maxDimension || bounds.outHeight / sampleSize > maxDimension) {
                sampleSize *= 2
            }
            val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
            val decoded = context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream, null, decodeOpts)
            } ?: return null

            val outFile = File(assetsDir, targetFileName)
            FileOutputStream(outFile).use { stream ->
                decoded.compress(Bitmap.CompressFormat.PNG, 95, stream)
            }
            decoded.recycle()
            outFile.absolutePath
        } catch (_: Exception) {
            null
        }
    }

    fun loadBitmap(path: String?): Bitmap? {
        if (path.isNullOrBlank()) return null
        val file = File(path)
        if (!file.exists()) return null
        return try {
            BitmapFactory.decodeFile(file.absolutePath)
        } catch (_: Exception) {
            null
        }
    }

    companion object {
        private const val PREFS_NAME = "postercraft_studio_prefs"
        private const val KEY_SHOP_NAME = "shop_name"
        private const val KEY_TAGLINE = "tagline"
        private const val KEY_PHONE = "phone"
        private const val KEY_ADDRESS = "address"
        private const val KEY_OWNER_NAME = "owner_name"
        private const val KEY_ROLE = "role"
        private const val KEY_EMAIL_SOCIAL = "email_social"
        private const val KEY_LOGO_STYLE = "logo_style"
        private const val KEY_CUSTOM_LOGO_PATH = "custom_logo_path"
        private const val KEY_GENERATED_LOGO_PATH = "generated_logo_path"
        private const val KEY_UNLOCKED_TEMPLATES = "unlocked_templates"
    }
}
