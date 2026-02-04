package com.tower.energy.ascend.util

import android.app.Activity
import android.content.Context
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

class AdMobHelper(private val context: Context) {

    private var rewardedAd: RewardedAd? = null
    // 테스트용 보상형 광고 ID
    private val adUnitId = "ca-app-pub-3940256099942544/5224354917"

    init {
        MobileAds.initialize(context) {}
        loadRewardedAd()
    }

    fun loadRewardedAd() {
        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(context, adUnitId, adRequest, object : RewardedAdLoadCallback() {
            override fun onAdFailedToLoad(adError: LoadAdError) {
                rewardedAd = null
            }

            override fun onAdLoaded(ad: RewardedAd) {
                rewardedAd = ad
            }
        })
    }

    fun showRewardedAd(activity: Activity, onUserEarnedReward: () -> Unit) {
        rewardedAd?.let { ad ->
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdClicked() {}
                override fun onAdDismissedFullScreenContent() {
                    rewardedAd = null
                    loadRewardedAd()
                }
                override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                    rewardedAd = null
                }
                override fun onAdImpression() {}
                override fun onAdShowedFullScreenContent() {}
            }
            
            ad.show(activity) { rewardItem ->
                // 보상 지급 로직 실행
                onUserEarnedReward()
            }
        } ?: run {
            // 광고가 로드되지 않았을 때 처리 (다시 로드 시도 등)
            loadRewardedAd()
        }
    }
}
