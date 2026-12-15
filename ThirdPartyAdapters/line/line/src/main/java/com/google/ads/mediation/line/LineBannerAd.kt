// Copyright 2023 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.ads.mediation.line

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.View.MeasureSpec
import android.view.ViewGroup
import android.widget.FrameLayout
import com.five_corp.ad.AdLoader
import com.five_corp.ad.BidData
import com.five_corp.ad.FiveAdCustomLayout
import com.five_corp.ad.FiveAdCustomLayoutEventListener
import com.five_corp.ad.FiveAdErrorCode
import com.google.ads.mediation.line.LineExtras.Companion.KEY_ENABLE_AD_SOUND
import com.google.ads.mediation.line.LineMediationAdapter.Companion.SDK_ERROR_DOMAIN
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.mediation.MediationAdLoadCallback
import com.google.android.gms.ads.mediation.MediationBannerAd
import com.google.android.gms.ads.mediation.MediationBannerAdCallback
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration
import kotlin.math.roundToInt

/**
 * Used to load Line banner ads and mediate callbacks between Google Mobile Ads SDK and FiveAd SDK.
 */
class LineBannerAd
private constructor(
  private val appId: String,
  private val slotId: String?,
  private val bidResponse: String,
  private val watermark: String,
  private val mediationAdLoadCallback:
    MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback>,
  private val adSize: AdSize,
  private val networkExtras: Bundle?,
  private val mediationUtils: MediationUtilsWrapper,
) : MediationBannerAd, FiveAdCustomLayoutEventListener {

  private var mediationBannerAdCallback: MediationBannerAdCallback? = null
  private lateinit var bannerContainer: LineBannerContainer

  private fun createBannerContainer(fiveAdCustomLayout: FiveAdCustomLayout): LineBannerContainer {
    val context = fiveAdCustomLayout.context
    val container =
      LineBannerContainer(
        context,
        maxWidthPx = adSize.getWidthInPixels(context),
        maxHeightPx = adSize.getHeightInPixels(context),
      )
    container.addView(
      fiveAdCustomLayout,
      FrameLayout.LayoutParams(
        ViewGroup.LayoutParams.WRAP_CONTENT,
        ViewGroup.LayoutParams.WRAP_CONTENT,
        Gravity.CENTER,
      ),
    )
    return container
  }

  private fun onBannerLoaded(
    container: LineBannerContainer,
    fiveAdCustomLayout: FiveAdCustomLayout,
  ) {
    bannerContainer = container
    if (networkExtras != null) {
      fiveAdCustomLayout.enableSound(networkExtras.getBoolean(KEY_ENABLE_AD_SOUND, false))
    }
    fiveAdCustomLayout.setEventListener(this)
    mediationBannerAdCallback = mediationAdLoadCallback.onSuccess(this)
  }

  fun loadAd(context: Context) {
    if (slotId.isNullOrEmpty()) {
      val adError =
        AdError(
          LineMediationAdapter.ERROR_CODE_MISSING_SLOT_ID,
          LineMediationAdapter.ERROR_MSG_MISSING_SLOT_ID,
          LineMediationAdapter.ADAPTER_ERROR_DOMAIN,
        )
      mediationAdLoadCallback.onFailure(adError)
      return
    }
    LineInitializer.initialize(context, appId)
    val fiveAdConfig = LineInitializer.getFiveAdConfig(appId)
    val adLoader = LineSdkFactory.delegate.createAdLoader(context, fiveAdConfig)
    if (adLoader == null) {
      val adError =
        AdError(
          LineMediationAdapter.ERROR_CODE_NULL_AD_LOADER,
          LineMediationAdapter.ERROR_MSG_NULL_AD_LOADER,
          LineMediationAdapter.ADAPTER_ERROR_DOMAIN,
        )
      Log.w(TAG, adError.message)
      mediationAdLoadCallback.onFailure(adError)
      return
    }
    val slotConfig = LineInitializer.getAdSlotConfig(slotId)
    // Pass width 0 so FiveAd fits the creative within LineBannerContainer's bounds while keeping
    // its aspect ratio. Passing a non-zero width makes FiveAd size the banner as
    // width / aspect ratio and ignore parent height constraints.
    adLoader.loadBannerAd(
      slotConfig,
      /* width= */ 0,
      object : AdLoader.LoadBannerAdCallback {
        override fun onLoad(fiveAdCustomLayout: FiveAdCustomLayout) {
          Log.d(TAG, "Finished loading Line Banner Ad for slotId: ${fiveAdCustomLayout.slotId}")
          val container = createBannerContainer(fiveAdCustomLayout)
          container.measure(
            MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED),
            MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED),
          )
          // Transforming ad size from pixels to dips
          val density = fiveAdCustomLayout.context.resources.displayMetrics.density
          val returnedAdSize =
            AdSize(
              (container.measuredWidth / density).roundToInt(),
              (container.measuredHeight / density).roundToInt(),
            )
          Log.d(
            TAG,
            "Received Banner Ad dimensions: ${returnedAdSize.width} x ${returnedAdSize.height}",
          )
          val closestSize =
            mediationUtils.findClosestSize(
              fiveAdCustomLayout.context,
              adSize,
              listOf(returnedAdSize),
            )
          if (closestSize == null) {
            val logMessage =
              LineMediationAdapter.ERROR_MSG_MISMATCH_AD_SIZE.format(
                adSize.width,
                adSize.height,
                returnedAdSize.width,
                returnedAdSize.height,
              )
            Log.w(TAG, logMessage)
            val adError =
              AdError(
                LineMediationAdapter.ERROR_CODE_MISMATCH_AD_SIZE,
                logMessage,
                LineMediationAdapter.ADAPTER_ERROR_DOMAIN,
              )
            mediationAdLoadCallback.onFailure(adError)
            return
          }
          onBannerLoaded(container, fiveAdCustomLayout)
        }

        override fun onError(adErrorCode: FiveAdErrorCode) {
          val adError =
            AdError(
              adErrorCode.value,
              String.format(LineMediationAdapter.ERROR_MSG_AD_LOADING, adErrorCode.name),
              SDK_ERROR_DOMAIN,
            )
          Log.w(TAG, adError.message)
          mediationAdLoadCallback.onFailure(adError)
        }
      },
    )
  }

  fun loadRtbAd(context: Context) {
    val fiveAdConfig = LineInitializer.getFiveAdConfig(appId)
    val adLoader = LineSdkFactory.delegate.createAdLoader(context, fiveAdConfig) ?: return
    val bidData = BidData(bidResponse, watermark)
    // See the comment in loadAd() for why width is 0.
    adLoader.loadBannerAd(
      bidData,
      /* width= */ 0,
      object : AdLoader.LoadBannerAdCallback {
        override fun onLoad(fiveAdCustomLayout: FiveAdCustomLayout) {
          onBannerLoaded(createBannerContainer(fiveAdCustomLayout), fiveAdCustomLayout)
        }

        override fun onError(adErrorCode: FiveAdErrorCode) {
          val adError = AdError(adErrorCode.value, adErrorCode.name, SDK_ERROR_DOMAIN)
          mediationAdLoadCallback.onFailure(adError)
        }
      },
    )
  }

  override fun getView(): View = bannerContainer

  override fun onViewError(
    fiveAdCustomLayout: FiveAdCustomLayout,
    fiveAdErrorCode: FiveAdErrorCode,
  ) {
    Log.w(TAG, "There was an error displaying the ad.")
    // Google Mobile Ads SDK doesn't have a matching event.
  }

  /** Called when banner is clicked */
  override fun onClick(fiveAdCustomLayout: FiveAdCustomLayout) {
    Log.d(TAG, "Line banner ad did record a click.")
    mediationBannerAdCallback?.apply {
      reportAdClicked()
      onAdLeftApplication()
    }
  }

  override fun onRemove(fiveAdCustomLayout: FiveAdCustomLayout) {
    Log.d(TAG, "Line banner ad removed")
    // Google Mobile Ads SDK doesn't have a matching event.
  }

  /** Called when the loaded banner ad is a video and it starts playing. */
  override fun onPlay(fiveAdCustomLayout: FiveAdCustomLayout) {
    Log.d(TAG, "Line banner ad played")
    // Google Mobile Ads SDK doesn't have a matching event.
  }

  /**
   * Called when the loaded banner ad is a video, it hasn't finished and the app moves out from the
   * Foreground.
   */
  override fun onPause(fiveAdCustomLayout: FiveAdCustomLayout) {
    Log.d(TAG, "Line banner ad paused")
    // Google Mobile Ads SDK doesn't have a matching event.
  }

  /** Called when the loaded banner ad is a video and it finishes playing it completely. */
  override fun onViewThrough(fiveAdCustomLayout: FiveAdCustomLayout) {
    Log.d(TAG, "Line banner ad viewed")
    // Google Mobile Ads SDK doesn't have a matching event.
  }

  /** Called when a new banner ad appears. */
  override fun onImpression(fiveAdCustomLayout: FiveAdCustomLayout) {
    Log.d(TAG, "Line banner ad recorded an impression.")
    mediationBannerAdCallback?.reportAdImpression()
  }

  companion object {
    private val TAG = LineBannerAd::class.simpleName

    fun newInstance(
      mediationBannerAdConfiguration: MediationBannerAdConfiguration,
      mediationAdLoadCallback:
        MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback>,
      mediationUtils: MediationUtilsWrapper,
    ): Result<LineBannerAd> {
      val serverParameters = mediationBannerAdConfiguration.serverParameters
      val adSize = mediationBannerAdConfiguration.adSize

      val appId = serverParameters.getString(LineMediationAdapter.KEY_APP_ID)
      if (appId.isNullOrEmpty()) {
        val adError =
          AdError(
            LineMediationAdapter.ERROR_CODE_MISSING_APP_ID,
            LineMediationAdapter.ERROR_MSG_MISSING_APP_ID,
            LineMediationAdapter.ADAPTER_ERROR_DOMAIN,
          )
        mediationAdLoadCallback.onFailure(adError)
        return Result.failure(NoSuchElementException(adError.message))
      }

      val slotId = serverParameters.getString(LineMediationAdapter.KEY_SLOT_ID)
      val bidResponse = mediationBannerAdConfiguration.bidResponse
      val watermark = mediationBannerAdConfiguration.watermark

      return Result.success(
        LineBannerAd(
          appId,
          slotId,
          bidResponse,
          watermark,
          mediationAdLoadCallback,
          adSize,
          mediationBannerAdConfiguration.mediationExtras,
          mediationUtils,
        )
      )
    }
  }
}
