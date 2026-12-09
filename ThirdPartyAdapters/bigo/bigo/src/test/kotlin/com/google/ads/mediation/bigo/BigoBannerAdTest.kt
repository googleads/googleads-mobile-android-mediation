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

package com.google.ads.mediation.bigo

import android.content.Context
import androidx.core.os.bundleOf
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.ads.mediation.adaptertestkit.AdapterTestKitConstants.TEST_BID_RESPONSE
import com.google.ads.mediation.adaptertestkit.AdapterTestKitConstants.TEST_WATERMARK
import com.google.ads.mediation.adaptertestkit.FakeMediationAdLoadCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationBannerAdCallback
import com.google.ads.mediation.adaptertestkit.assertThat
import com.google.ads.mediation.adaptertestkit.createMediationBannerAdConfiguration
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.ADAPTER_ERROR_DOMAIN
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.ERROR_CODE_INVALID_BANNER_SIZE
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.ERROR_MSG_INVALID_BANNER_SIZE
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.SDK_ERROR_DOMAIN
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.SLOT_ID_KEY
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.mediation.MediationBannerAd
import com.google.android.gms.ads.mediation.MediationBannerAdCallback
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.eq
import org.mockito.kotlin.inOrder
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import sg.bigo.ads.ad.banner.BigoAdView
import sg.bigo.ads.api.AdError as BigoAdError
import sg.bigo.ads.api.AdSize as BigoAdSize
import sg.bigo.ads.api.BannerAdRequest

@RunWith(AndroidJUnit4::class)
class BigoBannerAdTest {
  // Subject of testing
  private lateinit var bigoBannerAd: BigoBannerAd

  private val context = ApplicationProvider.getApplicationContext<Context>()
  private val bannerAdCallback = FakeMediationBannerAdCallback()
  private val adLoadCallback =
    FakeMediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback>(bannerAdCallback)
  private val mockBannerAdRequest = mock<BannerAdRequest>()
  private val mockBigoAdView = mock<BigoAdView>()
  private val mockBigoFactory =
    mock<SdkFactory> {
      on {
        createBannerAdRequest(
          eq(TEST_BID_RESPONSE),
          eq(TEST_SLOT_ID),
          eq(BigoAdSize.BANNER),
          eq(TEST_WATERMARK),
        )
      } doReturn mockBannerAdRequest
      on { createBigoAdView(context) } doReturn mockBigoAdView
    }
  private val mediationUtils: MediationUtilsWrapper = mock()

  @Before
  fun setUp() {
    val serverParams = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID)
    val adConfiguration =
      createMediationBannerAdConfiguration(
        context = context,
        bidResponse = TEST_BID_RESPONSE,
        serverParameters = serverParams,
        watermark = TEST_WATERMARK,
        adSize = AdSize.BANNER,
      )
    whenever(mediationUtils.findClosestSize(eq(context), eq(AdSize.BANNER), any())) doReturn
      AdSize.BANNER
    BigoFactory.delegate = mockBigoFactory
    BigoBannerAd.newInstance(adConfiguration, adLoadCallback, mediationUtils, isRtb = true)
      .onSuccess { bigoBannerAd = it }
  }

  @Test
  fun loadAd_waterfall_createsAdRequestWithoutBidResponseAndWatermark() {
    val waterfallAdRequest = mock<BannerAdRequest>()
    whenever(
      mockBigoFactory.createBannerAdRequest(
        eq(null),
        eq(TEST_SLOT_ID),
        eq(BigoAdSize.BANNER),
        eq(null),
      )
    ) doReturn waterfallAdRequest
    val waterfallAdConfiguration =
      createMediationBannerAdConfiguration(
        context = context,
        bidResponse = TEST_BID_RESPONSE,
        serverParameters = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID),
        watermark = TEST_WATERMARK,
        adSize = AdSize.BANNER,
      )
    lateinit var waterfallBannerAd: BigoBannerAd
    BigoBannerAd.newInstance(
        waterfallAdConfiguration,
        adLoadCallback,
        mediationUtils,
        isRtb = false,
      )
      .onSuccess { waterfallBannerAd = it }

    waterfallBannerAd.loadAd(TEST_VERSION_STRING)

    verify(mockBigoAdView).loadAd(waterfallAdRequest, TEST_VERSION_STRING)
  }

  @Test
  fun newInstance_waterfallWithUnsupportedSize_invokesOnFailure() {
    val waterfallAdLoadCallback =
      FakeMediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback>(bannerAdCallback)
    whenever(
      mediationUtils.findClosestSize(eq(context), eq(AdSize.WIDE_SKYSCRAPER), any())
    ) doReturn null
    val waterfallAdConfiguration =
      createMediationBannerAdConfiguration(
        context = context,
        serverParameters = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID),
        adSize = AdSize.WIDE_SKYSCRAPER,
      )
    val expectedAdError =
      AdError(ERROR_CODE_INVALID_BANNER_SIZE, ERROR_MSG_INVALID_BANNER_SIZE, ADAPTER_ERROR_DOMAIN)

    val result =
      BigoBannerAd.newInstance(
        waterfallAdConfiguration,
        waterfallAdLoadCallback,
        mediationUtils,
        isRtb = false,
      )

    assertThat(result.isFailure).isTrue()
    assertThat(waterfallAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadAd_invokesSetAdLoadListenerAndLoadAd() {
    bigoBannerAd.loadAd(TEST_VERSION_STRING)

    assertThat(bigoBannerAd.view).isEqualTo(mockBigoAdView)

    inOrder(mockBigoAdView) {
      verify(mockBigoAdView).setAdLoadListener(bigoBannerAd)
      verify(mockBigoAdView).loadAd(mockBannerAdRequest, TEST_VERSION_STRING)
    }
    verify(mockBigoAdView, never()).setAdInteractionListener(any())
  }

  @Test
  fun onAdLoaded_setsListenerAndInvokesOnSuccess() {
    bigoBannerAd.onAdLoaded(mockBigoAdView)

    verify(mockBigoAdView).setAdInteractionListener(bigoBannerAd)
    assertThat(adLoadCallback).hasSucceededWith(bigoBannerAd)
  }

  @Test
  fun onError_invokesOnFailure() {
    val expectedAdError = AdError(TEST_ERROR_CODE, TEST_ERROR_MSG, SDK_ERROR_DOMAIN)

    bigoBannerAd.onError(BigoAdError(TEST_ERROR_CODE, TEST_ERROR_MSG))

    assertThat(adLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun onAdError_throwsNoException() {
    bigoBannerAd.onAdError(BigoAdError(TEST_ERROR_CODE, TEST_ERROR_MSG))
  }

  @Test
  fun onAdImpression_invokesReportAdImpression() {
    bigoBannerAd.onAdLoaded(mock())

    bigoBannerAd.onAdImpression()

    assertThat(bannerAdCallback.isImpressionReported).isTrue()
  }

  @Test
  fun onAdClicked_invokesReportAdClicked() {
    bigoBannerAd.onAdLoaded(mock())

    bigoBannerAd.onAdClicked()

    assertThat(bannerAdCallback.isClicked).isTrue()
  }

  @Test
  fun onAdOpened_invokesOnAdOpened() {
    bigoBannerAd.onAdLoaded(mock())

    bigoBannerAd.onAdOpened()

    assertThat(bannerAdCallback.isOpened).isTrue()
  }

  @Test
  fun onAdClosed_invokesOnAdClosedAndDestroysAd() {
    bigoBannerAd.loadAd(TEST_VERSION_STRING)
    bigoBannerAd.onAdLoaded(mock())

    bigoBannerAd.onAdClosed()

    assertThat(bannerAdCallback.isClosed).isTrue()
    verify(mockBigoAdView).destroy()
  }

  private companion object {
    const val TEST_SLOT_ID = "testSlotId"
    const val TEST_ERROR_CODE = 123
    const val TEST_ERROR_MSG = "testError"
    const val TEST_VERSION_STRING = "testVersionString"
  }
}
