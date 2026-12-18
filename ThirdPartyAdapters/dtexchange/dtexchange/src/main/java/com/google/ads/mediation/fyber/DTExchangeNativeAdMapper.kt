// Copyright 2025 Google LLC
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

package com.google.ads.mediation.fyber

import android.content.Context
import android.net.Uri
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import com.fyber.inneractive.sdk.external.InneractiveAdManager
import com.fyber.inneractive.sdk.external.InneractiveAdSpot
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager
import com.fyber.inneractive.sdk.external.InneractiveErrorCode
import com.fyber.inneractive.sdk.external.MediaView
import com.fyber.inneractive.sdk.external.NativeAdContent
import com.fyber.inneractive.sdk.external.NativeAdEventsListener
import com.fyber.inneractive.sdk.external.NativeAdView
import com.fyber.inneractive.sdk.external.PrivacyIconPosition
import com.fyber.inneractive.sdk.external.VideoContentListener
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.mediation.MediationAdLoadCallback
import com.google.android.gms.ads.mediation.MediationNativeAdCallback
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration
import com.google.android.gms.ads.mediation.NativeAdMapper
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdAssetNames
import com.google.android.gms.ads.nativead.NativeAdOptions

class DTExchangeNativeAdMapper(
  private val adLoadCallback: MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback>
) : NativeAdMapper() {

  private val DEFAULT_PRIVACY_ICON_POSITION: PrivacyIconPosition = PrivacyIconPosition.BOTTOM_LEFT
  private var mediationNativeAdCallback: MediationNativeAdCallback? = null
  private var nativeAdSpot: InneractiveAdSpot? = null
  private var adContent: NativeAdContent? = null

  fun loadAd(mediationNativeAdConfiguration: MediationNativeAdConfiguration) {
    InneractiveAdManager.setMediationName(FyberMediationAdapter.MEDIATOR_NAME)
    InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString())

    val bidResponse = mediationNativeAdConfiguration.bidResponse
    val watermark = mediationNativeAdConfiguration.watermark

    nativeAdSpot =
      InneractiveAdSpotManager.get().createSpot().apply {
        val controller = FyberFactory.createNativeAdUnitController()

        val nativeAdVideoContentController = FyberFactory.createNativeAdVideoContentController()
        nativeAdVideoContentController.eventsListener =
          object : VideoContentListener {
            override fun onProgress(totalDurationInMsec: Int, positionInMsec: Int) {}

            override fun onCompleted() {
              mediationNativeAdCallback?.onVideoComplete()
            }

            @Deprecated("Deprecated in Java") override fun onPlayerError() {}
          }

        controller.addContentController(nativeAdVideoContentController)

        controller.eventsListener =
          object : NativeAdEventsListener() {
            override fun onAdImpression(adSpot: InneractiveAdSpot) {
              mediationNativeAdCallback?.reportAdImpression()
            }

            override fun onAdClicked(adSpot: InneractiveAdSpot) {
              mediationNativeAdCallback?.reportAdClicked()
              mediationNativeAdCallback?.onAdOpened()
            }

            override fun onAdWillCloseInternalBrowser(adSpot: InneractiveAdSpot) {}

            override fun onAdWillOpenExternalApp(adSpot: InneractiveAdSpot) {
              mediationNativeAdCallback?.onAdLeftApplication()
            }
          }
        controller.setPrivacyIconPosition(
          mapPrivacyIconPosition(mediationNativeAdConfiguration.nativeAdOptions?.adChoicesPlacement)
        )
        addUnitController(controller)
        setRequestListener(
          object : InneractiveAdSpot.NativeAdRequestListener() {
            override fun onInneractiveFailedAdRequest(
              adSpot: InneractiveAdSpot?,
              errorCode: InneractiveErrorCode?,
            ) {
              reportErrorAndDestroy("onInneractiveFailedAdRequest error: $errorCode", errorCode)
            }

            override fun onInneractiveSuccessfulNativeAdRequest(
              adSpot: InneractiveAdSpot?,
              content: NativeAdContent?,
            ) {
              if (content == null) {
                reportErrorAndDestroy(
                  "content is NOT NativeAdContent",
                  InneractiveErrorCode.SDK_INTERNAL_ERROR,
                )
                return
              }

              mapNativeAd(mediationNativeAdConfiguration.context, content)
              mediationNativeAdCallback = adLoadCallback.onSuccess(this@DTExchangeNativeAdMapper)
            }
          }
        )
        FyberAdapterUtils.updateFyberExtraParams(mediationNativeAdConfiguration.mediationExtras)
        loadAd(bidResponse, watermark)
      }
  }

  private fun mapPrivacyIconPosition(adChoicesPlacement: Int?): PrivacyIconPosition {
    return when (adChoicesPlacement) {
      NativeAdOptions.ADCHOICES_TOP_LEFT -> PrivacyIconPosition.TOP_LEFT
      NativeAdOptions.ADCHOICES_BOTTOM_RIGHT -> PrivacyIconPosition.BOTTOM_RIGHT
      NativeAdOptions.ADCHOICES_TOP_RIGHT -> PrivacyIconPosition.TOP_RIGHT
      NativeAdOptions.ADCHOICES_BOTTOM_LEFT -> PrivacyIconPosition.BOTTOM_LEFT
      // Digital Turbine's default placement
      else -> DEFAULT_PRIVACY_ICON_POSITION
    }
  }

  override fun trackViews(
    containerView: View,
    clickableAssetViews: Map<String, View>,
    nonClickableAssetViews: Map<String, View>,
  ) {
    // AdMob's container is its NativeAdView, a FrameLayout
    val nativeAdView = wrapInNativeAdView(containerView as FrameLayout)
    containerView.tag = NativeAdContent.ViewTag.ROOT
    nativeAdView.tag = NativeAdContent.ViewTag.ROOT
    adContent?.mediaView?.tag = NativeAdContent.ViewTag.MEDIA_VIEW

    for ((nativeAdAssetName, view) in clickableAssetViews) {
      view.tag = mapAssetNameToViewTag(nativeAdAssetName)
    }

    adContent?.registerViewsForInteraction(
      nativeAdView,
      adContent?.mediaView,
      clickableAssetViews[NativeAdAssetNames.ASSET_ICON] as? ImageView,
      clickableAssetViews.values,
    )
  }

  /**
   * The container is AdMob's own view, so it cannot be a DT Exchange [NativeAdView]: the container's children
   * are moved into one. The asset views stay descendants of the container, so AdMob keeps working with them.
   * The NativeAdView asks for the size the moved children asked for (match_parent where one of them did, else
   * wrap_content), so they are measured as before. The views AdMob keeps in the container do not count: its
   * overlay is match_parent, and a match_parent wrapper bounds a wrap_content layout's height on the container's
   * second measure pass, so a video MediaView took all of it.
   * Reused if the container is already wrapped (trackViews can be called again).
   */
  private fun wrapInNativeAdView(container: FrameLayout): NativeAdView {
    for (i in 0 until container.childCount) {
      val child = container.getChildAt(i)
      if (child is NativeAdView) {
        return child
      }
    }
    val children = (0 until container.childCount).map { container.getChildAt(it) }
    val nativeAdView = NativeAdView(container.context)
    children.forEach { child ->
      container.removeView(child)
      // AdMob's container keeps some views of its own (it refuses to remove them): they stay where they are.
      // A child which is animating keeps its parent until the transition ends: end it first
      if (child.parent != null) {
        container.endViewTransition(child)
      }
      if (child.parent == null) {
        nativeAdView.addView(child)
      }
    }
    val moved = children.filter { it.parent === nativeAdView }
    val matchWidth = moved.any { it.layoutParams?.width == ViewGroup.LayoutParams.MATCH_PARENT }
    val matchHeight = moved.any { it.layoutParams?.height == ViewGroup.LayoutParams.MATCH_PARENT }
    container.addView(
      nativeAdView,
      FrameLayout.LayoutParams(
        if (matchWidth) ViewGroup.LayoutParams.MATCH_PARENT else ViewGroup.LayoutParams.WRAP_CONTENT,
        if (matchHeight) ViewGroup.LayoutParams.MATCH_PARENT else ViewGroup.LayoutParams.WRAP_CONTENT,
      ),
    )
    return nativeAdView
  }

  private fun mapAssetNameToViewTag(nativeAdAssetName: String): String {
    return when (nativeAdAssetName) {
      NativeAdAssetNames.ASSET_CALL_TO_ACTION -> NativeAdContent.ViewTag.CTA
      NativeAdAssetNames.ASSET_HEADLINE -> NativeAdContent.ViewTag.AD_TITLE
      NativeAdAssetNames.ASSET_BODY -> NativeAdContent.ViewTag.AD_DESCRIPTION
      NativeAdAssetNames.ASSET_ICON -> NativeAdContent.ViewTag.AD_ICON
      NativeAdAssetNames.ASSET_STAR_RATING -> NativeAdContent.ViewTag.RATING
      else -> NativeAdContent.ViewTag.OTHER
    }
  }

  private fun reportErrorAndDestroy(message: String, errorCode: InneractiveErrorCode?) {
    Log.e(TAG, message)
    adLoadCallback.onFailure(
      DTExchangeErrorCodes.getAdError(errorCode ?: InneractiveErrorCode.SDK_INTERNAL_ERROR)
    )
    nativeAdSpot?.destroy()
    nativeAdSpot = null
  }

  private fun mapNativeAd(context: Context, nativeAdContent: NativeAdContent) {
    val mediaView = MediaView(context)

    nativeAdContent.bindMediaView(mediaView)
    adContent = nativeAdContent

    nativeAdContent.adTitle?.let { headline = it }
    nativeAdContent.adDescription?.let { body = it }
    nativeAdContent.appIcon?.let { icon = NativeMappedImage(it) }
    nativeAdContent.adCallToAction?.let { callToAction = it }

    nativeAdContent.mediaView?.let { setMediaView(it) }
    nativeAdContent.rating?.let { starRating = it.toDouble() }
    nativeAdContent.mediaAspectRatio?.let { mediaContentAspectRatio = it }

    overrideClickHandling = true
    overrideImpressionRecording = true
  }

  override fun destroy() {
    super.destroy()
    nativeAdSpot?.destroy()
    nativeAdSpot = null
    adContent = null

    mediationNativeAdCallback = null
  }

  class NativeMappedImage(private val uri: Uri) : NativeAd.Image() {

    override fun getDrawable() = null

    override fun getUri() = uri

    override fun getScale() = 1.0
  }

  private companion object {
    private const val TAG = "DTExchangeNativeAdMapper"
  }
}
