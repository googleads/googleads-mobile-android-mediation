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
import android.widget.ImageView
import com.fyber.inneractive.sdk.external.InneractiveAdManager
import com.fyber.inneractive.sdk.external.InneractiveAdSpot
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager
import com.fyber.inneractive.sdk.external.InneractiveErrorCode
import com.fyber.inneractive.sdk.external.MediaView
import com.fyber.inneractive.sdk.external.NativeAdContent
import com.fyber.inneractive.sdk.external.NativeAdEventsListener
import com.fyber.inneractive.sdk.external.NativeAdView as DTExchangeNativeAdView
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

  private var mediationNativeAdCallback: MediationNativeAdCallback? = null
  private var nativeAdSpot: InneractiveAdSpot? = null
  private var adContent: NativeAdContent? = null
  private var nativeAdView: DTExchangeNativeAdView? = null
  private val wrappedChildViews = mutableListOf<WrappedChild>()

  fun loadAd(mediationNativeAdConfiguration: MediationNativeAdConfiguration) {
    InneractiveAdManager.setMediationName(FyberMediationAdapter.MEDIATOR_NAME)
    InneractiveAdManager.setMediationVersion(MobileAds.getVersion().toString())

    val bidResponse = mediationNativeAdConfiguration.bidResponse
    val watermark = mediationNativeAdConfiguration.watermark

    nativeAdSpot =
      InneractiveAdSpotManager.get().createSpot().apply {
        val controller = FyberFactory.createNativeAdUnitController()
        controller.setPrivacyIconPosition(
          mapAdChoicesPlacement(mediationNativeAdConfiguration.nativeAdOptions?.adChoicesPlacement)
        )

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

  override fun trackViews(
    containerView: View,
    clickableAssetViews: Map<String, View>,
    nonClickableAssetViews: Map<String, View>,
  ) {
    if (containerView !is ViewGroup) {
      Log.e(TAG, "Native ad containerView must be a ViewGroup.")
      return
    }

    unwrapNativeAdView()
    val content = adContent ?: return
    val dtNativeAdView =
      if (containerView is DTExchangeNativeAdView) {
        containerView
      } else {
        wrapContainerChildren(containerView)
      }

    dtNativeAdView.tag = NativeAdContent.ViewTag.ROOT
    content.mediaView?.tag = NativeAdContent.ViewTag.MEDIA_VIEW

    for ((nativeAdAssetName, view) in clickableAssetViews) {
      view.tag = mapAssetNameToViewTag(nativeAdAssetName)
    }

    val adIcon = clickableAssetViews[NativeAdAssetNames.ASSET_ICON] as? ImageView
    content.registerViewsForInteraction(
      dtNativeAdView,
      content.mediaView,
      adIcon,
      clickableAssetViews.values,
    )
  }

  override fun untrackView(view: View) {
    super.untrackView(view)
    unwrapNativeAdView()
  }

  private fun wrapContainerChildren(containerView: ViewGroup): DTExchangeNativeAdView {
    val dtNativeAdView = DTExchangeNativeAdView(containerView.context)
    val children = (0 until containerView.childCount).map { containerView.getChildAt(it) }
    for (child in children) {
      val originalParams = child.layoutParams
      containerView.removeView(child)
      // GMA's NativeAdView keeps its internal overlayFrame attached on removeView().
      // End any active view transition so animating children detach cleanly as well.
      if (child.parent != null) {
        containerView.endViewTransition(child)
      }
      if (child.parent == null) {
        if (originalParams != null) {
          dtNativeAdView.addView(child, originalParams)
        } else {
          dtNativeAdView.addView(child)
        }
        wrappedChildViews.add(WrappedChild(child, originalParams))
      }
    }
    val matchWidth = wrappedChildViews.any {
      it.layoutParams?.width == ViewGroup.LayoutParams.MATCH_PARENT
    }
    val matchHeight = wrappedChildViews.any {
      it.layoutParams?.height == ViewGroup.LayoutParams.MATCH_PARENT
    }
    containerView.addView(
      dtNativeAdView,
      ViewGroup.LayoutParams(
        if (matchWidth) ViewGroup.LayoutParams.MATCH_PARENT
        else ViewGroup.LayoutParams.WRAP_CONTENT,
        if (matchHeight) ViewGroup.LayoutParams.MATCH_PARENT
        else ViewGroup.LayoutParams.WRAP_CONTENT,
      ),
    )
    nativeAdView = dtNativeAdView
    return dtNativeAdView
  }

  private fun unwrapNativeAdView() {
    val dtNativeAdView = nativeAdView ?: return
    nativeAdView = null
    val parent = dtNativeAdView.parent as? ViewGroup
    val childrenToRestore = wrappedChildViews.toList()
    wrappedChildViews.clear()
    parent?.removeView(dtNativeAdView)
    for (wrappedChild in childrenToRestore) {
      val child = wrappedChild.view
      if (child.parent !== dtNativeAdView) continue
      dtNativeAdView.removeView(child)
      if (parent != null) {
        val originalParams = wrappedChild.layoutParams
        if (originalParams != null) {
          parent.addView(child, originalParams)
        } else {
          parent.addView(child)
        }
      }
    }
  }

  private fun mapAdChoicesPlacement(adChoicesPlacement: Int?): PrivacyIconPosition =
    when (adChoicesPlacement) {
      NativeAdOptions.ADCHOICES_TOP_LEFT -> PrivacyIconPosition.TOP_LEFT
      NativeAdOptions.ADCHOICES_TOP_RIGHT -> PrivacyIconPosition.TOP_RIGHT
      NativeAdOptions.ADCHOICES_BOTTOM_LEFT -> PrivacyIconPosition.BOTTOM_LEFT
      NativeAdOptions.ADCHOICES_BOTTOM_RIGHT -> PrivacyIconPosition.BOTTOM_RIGHT
      else -> PrivacyIconPosition.BOTTOM_LEFT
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
    unwrapNativeAdView()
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

  private data class WrappedChild(val view: View, val layoutParams: ViewGroup.LayoutParams?)

  private companion object {
    private const val TAG = "DTExchangeNativeAdMapper"
  }
}
