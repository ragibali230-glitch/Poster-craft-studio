package com.example.monetization

/**
 * Play Store policy compliant AdMob monetization hooks.
 * No direct UPI / ₹1 payment buttons — Pro templates unlock via a short rewarded ad.
 * Provides clean test-mode modal triggers ready for AdMob SDK wrapping.
 */
class AdManager(
    private val onShowRewardedModal: (templateId: String, templateName: String) -> Unit,
    private val onShowInterstitialModal: () -> Unit,
) {
    private var pendingRewardCallback: (() -> Unit)? = null
    private var exportCounter = 0

    fun showRewarded(templateId: String, templateName: String, onSuccess: () -> Unit) {
        pendingRewardCallback = onSuccess
        onShowRewardedModal(templateId, templateName)
    }

    fun completeRewarded() {
        val callback = pendingRewardCallback
        pendingRewardCallback = null
        callback?.invoke()
    }

    fun cancelRewarded() {
        pendingRewardCallback = null
    }

    fun showInterstitialIfEligible() {
        exportCounter += 1
        // Non-intrusive cadence: show brief test interstitial every 3rd export
        if (exportCounter % 3 == 0) {
            onShowInterstitialModal()
        }
    }
}
