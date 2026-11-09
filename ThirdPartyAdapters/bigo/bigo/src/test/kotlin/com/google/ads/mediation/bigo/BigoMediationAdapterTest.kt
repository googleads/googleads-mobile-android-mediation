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
import android.os.Looper
import androidx.core.os.bundleOf
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.ads.mediation.adaptertestkit.AdapterTestKitConstants.TEST_APP_ID
import com.google.ads.mediation.adaptertestkit.AdapterTestKitConstants.TEST_BID_RESPONSE
import com.google.ads.mediation.adaptertestkit.FakeInitializationCompleteCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationAdLoadCallback
import com.google.ads.mediation.adaptertestkit.FakeSignalCallbacks
import com.google.ads.mediation.adaptertestkit.assertGetSdkVersion
import com.google.ads.mediation.adaptertestkit.assertGetVersionInfo
import com.google.ads.mediation.adaptertestkit.assertThat
import com.google.ads.mediation.adaptertestkit.createMediationAppOpenAdConfiguration
import com.google.ads.mediation.adaptertestkit.createMediationBannerAdConfiguration
import com.google.ads.mediation.adaptertestkit.createMediationConfiguration
import com.google.ads.mediation.adaptertestkit.createMediationInterstitialAdConfiguration
import com.google.ads.mediation.adaptertestkit.createMediationNativeAdConfiguration
import com.google.ads.mediation.adaptertestkit.createMediationRewardedAdConfiguration
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.ADAPTER_ERROR_DOMAIN
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.APP_ID_KEY
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.ERROR_CODE_MISSING_APP_ID
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.ERROR_CODE_MISSING_SLOT_ID
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.ERROR_MSG_MISSING_APP_ID
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.ERROR_MSG_MISSING_SLOT_ID
import com.google.ads.mediation.bigo.BigoMediationAdapter.Companion.SLOT_ID_KEY
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdFormat
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AgeRestrictedTreatment
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration
import com.google.android.gms.ads.mediation.MediationAppOpenAd
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback
import com.google.android.gms.ads.mediation.MediationBannerAd
import com.google.android.gms.ads.mediation.MediationBannerAdCallback
import com.google.android.gms.ads.mediation.MediationConfiguration
import com.google.android.gms.ads.mediation.MediationInterstitialAd
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback
import com.google.android.gms.ads.mediation.MediationNativeAdCallback
import com.google.android.gms.ads.mediation.MediationRewardedAd
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback
import com.google.android.gms.ads.mediation.NativeAdMapper
import com.google.android.gms.ads.mediation.rtb.RtbSignalData
import com.google.common.truth.Truth.assertThat
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.MockedStatic
import org.mockito.Mockito.mockStatic
import org.mockito.kotlin.any
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.eq
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.robolectric.Shadows.shadowOf
import sg.bigo.ads.BigoAdSdk
import sg.bigo.ads.ConsentOptions
import sg.bigo.ads.ad.banner.BigoAdView
import sg.bigo.ads.api.AdSize as BigoAdSize

@RunWith(AndroidJUnit4::class)
class BigoMediationAdapterTest {
  // Subject of testing
  private lateinit var adapter: BigoMediationAdapter
  private lateinit var mockBigoSdk: MockedStatic<BigoAdSdk>

  private val context = ApplicationProvider.getApplicationContext<Context>()
  private val initializationCompleteCallback = FakeInitializationCompleteCallback()
  private val bannerAdLoadCallback =
    FakeMediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback>()
  private val interstitialAdLoadCallback =
    FakeMediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback>()
  private val rewardedAdLoadCallback =
    FakeMediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback>()
  private val rewardedInterstitialAdLoadCallback =
    FakeMediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback>()
  private val appOpenAdLoadCallback =
    FakeMediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback>()
  private val nativeAdLoadCallback =
    FakeMediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback>()
  private val mediationUtils: MediationUtilsWrapper = mock()

  @Before
  fun setUp() {
    mockBigoSdk = mockStatic(BigoAdSdk::class.java)
    adapter = BigoMediationAdapter(mediationUtils)
    BigoMediationAdapter.bigoSdkVersionDelegate = null
    BigoMediationAdapter.adapterVersionDelegate = null
    MobileAds.setRequestConfiguration(RequestConfiguration.Builder().build())
  }

  @After
  fun tearDown() {
    mockBigoSdk.close()
  }

  // region Version tests
  @Test
  fun getSDKVersionInfo_returnsValidVersionInfo() {
    BigoMediationAdapter.bigoSdkVersionDelegate = "1.2.3"

    adapter.assertGetSdkVersion(expectedValue = "1.2.3")
  }

  @Test
  fun getSDKVersionInfo_withInvalidVersion_returnsZeros() {
    BigoMediationAdapter.bigoSdkVersionDelegate = "invalid"

    adapter.assertGetSdkVersion(expectedValue = "0.0.0")
  }

  @Test
  fun getVersionInfo_returnsValidVersionInfo() {
    BigoMediationAdapter.adapterVersionDelegate = "1.2.3.1"

    adapter.assertGetVersionInfo(expectedValue = "1.2.301")
  }

  @Test
  fun getVersionInfo_with5Digits_returnsValidVersionInfo() {
    BigoMediationAdapter.adapterVersionDelegate = "1.2.3.4.5"

    adapter.assertGetVersionInfo(expectedValue = "1.2.304")
  }

  @Test
  fun getVersionInfo_withInvalidVersion_returnsZeros() {
    BigoMediationAdapter.adapterVersionDelegate = "invalid"

    adapter.assertGetVersionInfo(expectedValue = "0.0.0")
  }

  // endregion

  // region Initialize tests
  @Test
  fun initialize_whenAlreadyInitialized_invokesOnInitializationSucceededImmediately() {
    whenever(BigoAdSdk.isInitialized()) doReturn true
    val mediationConfiguration =
      MediationConfiguration(
        AdFormat.BANNER,
        /* serverParameters= */ bundleOf(APP_ID_KEY to TEST_APP_ID),
      )

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    assertThat(initializationCompleteCallback).hasSucceeded()
    mockBigoSdk.verify({ BigoAdSdk.initialize(any(), any(), any()) }, never())
  }

  @Test
  fun initialize_withEmptyConfiguration_invokesOnInitializationFailed() {
    adapter.initialize(context, initializationCompleteCallback, mediationConfigurations = listOf())

    val expectedAdError =
      AdError(ERROR_CODE_MISSING_APP_ID, ERROR_MSG_MISSING_APP_ID, ADAPTER_ERROR_DOMAIN)
    assertThat(initializationCompleteCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun initialize_withoutAnySourceId_invokesOnInitializationFailed() {
    val mediationConfiguration =
      MediationConfiguration(AdFormat.BANNER, /* serverParameters= */ bundleOf())

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    val expectedAdError =
      AdError(ERROR_CODE_MISSING_APP_ID, ERROR_MSG_MISSING_APP_ID, ADAPTER_ERROR_DOMAIN)
    assertThat(initializationCompleteCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun initialize_withEmptySourceId_invokesOnInitializationFailed() {
    val mediationConfiguration =
      MediationConfiguration(AdFormat.BANNER, /* serverParameters= */ bundleOf(APP_ID_KEY to ""))

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    val expectedAdError =
      AdError(ERROR_CODE_MISSING_APP_ID, ERROR_MSG_MISSING_APP_ID, ADAPTER_ERROR_DOMAIN)
    assertThat(initializationCompleteCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun initialize_tagForChildTrue_invokesOnInitializationSucceededAndBigoCoppaToFalse() {
    val mediationConfiguration =
      MediationConfiguration(
        AdFormat.BANNER,
        /* serverParameters= */ bundleOf(APP_ID_KEY to TEST_APP_ID),
      )
    MobileAds.setRequestConfiguration(
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .build()
    )
    val callbackCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), callbackCaptor.capture()) }
    callbackCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    assertThat(initializationCompleteCallback).hasSucceeded()
    mockBigoSdk.verify {
      BigoAdSdk.setUserConsent(eq(context), eq(ConsentOptions.COPPA), eq(false))
    }
  }

  @Test
  fun initialize_tagForUnderAgeTrue_invokesOnInitializationSucceededAndBigoCoppaToFalse() {
    val mediationConfiguration =
      MediationConfiguration(
        AdFormat.BANNER,
        /* serverParameters= */ bundleOf(APP_ID_KEY to TEST_APP_ID),
      )
    MobileAds.setRequestConfiguration(
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE)
        .build()
    )
    val callbackCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), callbackCaptor.capture()) }
    callbackCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    assertThat(initializationCompleteCallback).hasSucceeded()
    mockBigoSdk.verify {
      BigoAdSdk.setUserConsent(eq(context), eq(ConsentOptions.COPPA), eq(false))
    }
  }

  @Test
  fun initialize_ageRestrictedTreatmentChild_invokesOnInitializationSucceededAndBigoCoppaToFalse() {
    val mediationConfiguration =
      MediationConfiguration(
        AdFormat.BANNER,
        /* serverParameters= */ bundleOf(APP_ID_KEY to TEST_APP_ID),
      )
    MobileAds.setRequestConfiguration(
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .setAgeRestrictedTreatment(AgeRestrictedTreatment.CHILD)
        .build()
    )
    val callbackCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), callbackCaptor.capture()) }
    callbackCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    assertThat(initializationCompleteCallback).hasSucceeded()
    mockBigoSdk.verify {
      BigoAdSdk.setUserConsent(eq(context), eq(ConsentOptions.COPPA), eq(false))
    }
  }

  @Test
  fun initialize_tagForChildFalse_setBigoCoppaToTrue() {
    val mediationConfiguration =
      MediationConfiguration(
        AdFormat.BANNER,
        /* serverParameters= */ bundleOf(APP_ID_KEY to TEST_APP_ID),
      )
    MobileAds.setRequestConfiguration(
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .build()
    )

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    mockBigoSdk.verify { BigoAdSdk.setUserConsent(eq(context), eq(ConsentOptions.COPPA), eq(true)) }
  }

  @Test
  fun initialize_tagForUnderAgeFalse_setBigoCoppaToTrue() {
    val mediationConfiguration =
      MediationConfiguration(
        AdFormat.BANNER,
        /* serverParameters= */ bundleOf(APP_ID_KEY to TEST_APP_ID),
      )
    MobileAds.setRequestConfiguration(
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE)
        .build()
    )

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    mockBigoSdk.verify { BigoAdSdk.setUserConsent(eq(context), eq(ConsentOptions.COPPA), eq(true)) }
  }

  @Test
  fun initialize_tagForChildAndUnderAgeUnspecified_doesNotModifyBigoCoppa() {
    val mediationConfiguration =
      MediationConfiguration(
        AdFormat.BANNER,
        /* serverParameters= */ bundleOf(APP_ID_KEY to TEST_APP_ID),
      )
    MobileAds.setRequestConfiguration(
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .build()
    )

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    mockBigoSdk.verify(
      { BigoAdSdk.setUserConsent(eq(context), eq(ConsentOptions.COPPA), any()) },
      never(),
    )
  }

  // endregion

  // region Collect Signals tests
  @Test
  fun collectSignals_invokesOnSuccess() {
    whenever(BigoAdSdk.getBidderToken()) doReturn TEST_BID_RESPONSE
    val configuration =
      createMediationConfiguration(AdFormat.INTERSTITIAL, /* serverParameters= */ bundleOf())
    val signalData =
      RtbSignalData(
        context,
        /* configurations = */ listOf(configuration),
        /* networkExtras = */ bundleOf(),
        /* adSize = */ null,
      )
    val signalCallbacks = FakeSignalCallbacks()

    adapter.collectSignals(signalData, signalCallbacks)

    mockBigoSdk.verify { BigoAdSdk.getBidderToken() }
    assertThat(signalCallbacks).hasSucceededWith(TEST_BID_RESPONSE)
  }

  @Test
  fun collectSignals_withNullSginals_invokesOnSuccessWithEmptySignals() {
    whenever(BigoAdSdk.getBidderToken()) doReturn null
    val configuration =
      createMediationConfiguration(AdFormat.INTERSTITIAL, /* serverParameters= */ bundleOf())
    val signalData =
      RtbSignalData(
        context,
        /* configurations = */ listOf(configuration),
        /* networkExtras = */ bundleOf(),
        /* adSize = */ null,
      )
    val signalCallbacks = FakeSignalCallbacks()

    adapter.collectSignals(signalData, signalCallbacks)

    mockBigoSdk.verify { BigoAdSdk.getBidderToken() }
    assertThat(signalCallbacks).hasSucceededWith("")
  }

  // endregion

  // region Banner tests
  @Test
  fun loadRtbBannerAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationBannerAdConfiguration(context, adSize = AdSize.BANNER)
    whenever(mediationUtils.findClosestSize(eq(context), eq(AdSize.BANNER), any())) doReturn
      AdSize.BANNER
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadRtbBannerAd(adConfiguration, bannerAdLoadCallback)

    assertThat(bannerAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadBannerAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationBannerAdConfiguration(context, adSize = AdSize.BANNER)
    whenever(mediationUtils.findClosestSize(eq(context), eq(AdSize.BANNER), any())) doReturn
      AdSize.BANNER
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadBannerAd(adConfiguration, bannerAdLoadCallback)

    assertThat(bannerAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadBannerAd_whenSdkNotInitialized_initializesThenLoadsAd() {
    whenever(BigoAdSdk.isInitialized()) doReturn false
    val mockBigoAdView = mock<BigoAdView>()
    BigoFactory.delegate =
      mock<SdkFactory> {
        on { createBigoAdView(any()) } doReturn mockBigoAdView
        on {
          createBannerAdRequest(eq(null), eq(TEST_SLOT_ID), eq(BigoAdSize.BANNER), eq(null))
        } doReturn mock()
      }
    whenever(mediationUtils.findClosestSize(eq(context), eq(AdSize.BANNER), any())) doReturn
      AdSize.BANNER
    val adConfiguration =
      createMediationBannerAdConfiguration(
        context,
        serverParameters = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID, APP_ID_KEY to TEST_APP_ID),
        adSize = AdSize.BANNER,
      )
    val initListenerCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.loadBannerAd(adConfiguration, bannerAdLoadCallback)

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), initListenerCaptor.capture()) }
    verify(mockBigoAdView, never()).loadAd(any(), any())
    initListenerCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    verify(mockBigoAdView).loadAd(any(), any())
  }

  // endregion

  // region Interstitial tests
  @Test
  fun loadRtbInterstitialAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationInterstitialAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadRtbInterstitialAd(adConfiguration, interstitialAdLoadCallback)

    assertThat(interstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadInterstitialAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationInterstitialAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadInterstitialAd(adConfiguration, interstitialAdLoadCallback)

    assertThat(interstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadInterstitialAd_whenSdkNotInitialized_initializesThenLoadsAd() {
    whenever(BigoAdSdk.isInitialized()) doReturn false
    val mockAdLoader = mock<BigoInterstitialAdLoaderWrapper>()
    BigoFactory.delegate =
      mock<SdkFactory> {
        on { createInterstitialAdRequest(eq(null), eq(TEST_SLOT_ID), eq(null)) } doReturn mock()
        on { createInterstitialAdLoader() } doReturn mockAdLoader
      }
    val adConfiguration =
      createMediationInterstitialAdConfiguration(
        context,
        serverParameters = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID, APP_ID_KEY to TEST_APP_ID),
      )
    val initListenerCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.loadInterstitialAd(adConfiguration, interstitialAdLoadCallback)

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), initListenerCaptor.capture()) }
    verify(mockAdLoader, never()).loadAd(any())
    initListenerCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    verify(mockAdLoader).loadAd(any())
  }

  // endregion

  // region Rewarded tests
  @Test
  fun loadRtbRewardedAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationRewardedAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadRtbRewardedAd(adConfiguration, rewardedAdLoadCallback)

    assertThat(rewardedAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadRewardedAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationRewardedAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadRewardedAd(adConfiguration, rewardedAdLoadCallback)

    assertThat(rewardedAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadRewardedAd_whenSdkNotInitialized_initializesThenLoadsAd() {
    whenever(BigoAdSdk.isInitialized()) doReturn false
    val mockAdLoader = mock<BigoRewardVideoAdLoaderWrapper>()
    BigoFactory.delegate =
      mock<SdkFactory> {
        on { createRewardVideoAdRequest(eq(null), eq(TEST_SLOT_ID), eq(null)) } doReturn mock()
        on { createRewardVideoAdLoader() } doReturn mockAdLoader
      }
    val adConfiguration =
      createMediationRewardedAdConfiguration(
        context,
        serverParameters = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID, APP_ID_KEY to TEST_APP_ID),
      )
    val initListenerCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.loadRewardedAd(adConfiguration, rewardedAdLoadCallback)

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), initListenerCaptor.capture()) }
    verify(mockAdLoader, never()).loadAd(any())
    initListenerCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    verify(mockAdLoader).loadAd(any())
  }

  // endregion

  // region Rewarded Interstitial tests
  @Test
  fun loadRtbRewardedInterstitialAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationRewardedAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadRtbRewardedInterstitialAd(adConfiguration, rewardedInterstitialAdLoadCallback)

    assertThat(rewardedInterstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadRewardedInterstitialAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationRewardedAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadRewardedInterstitialAd(adConfiguration, rewardedInterstitialAdLoadCallback)

    assertThat(rewardedInterstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadRewardedInterstitialAd_whenSdkNotInitialized_initializesThenLoadsAd() {
    whenever(BigoAdSdk.isInitialized()) doReturn false
    val mockAdLoader = mock<BigoRewardVideoAdLoaderWrapper>()
    BigoFactory.delegate =
      mock<SdkFactory> {
        on { createRewardVideoAdRequest(eq(null), eq(TEST_SLOT_ID), eq(null)) } doReturn mock()
        on { createRewardVideoAdLoader() } doReturn mockAdLoader
      }
    val adConfiguration =
      createMediationRewardedAdConfiguration(
        context,
        serverParameters = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID, APP_ID_KEY to TEST_APP_ID),
      )
    val initListenerCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.loadRewardedInterstitialAd(adConfiguration, rewardedInterstitialAdLoadCallback)

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), initListenerCaptor.capture()) }
    verify(mockAdLoader, never()).loadAd(any())
    initListenerCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    verify(mockAdLoader).loadAd(any())
  }

  // endregion

  // region AppOpen tests
  @Test
  fun loadRtbAppOpenAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationAppOpenAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadRtbAppOpenAd(adConfiguration, appOpenAdLoadCallback)

    assertThat(appOpenAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadAppOpenAd_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationAppOpenAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadAppOpenAd(adConfiguration, appOpenAdLoadCallback)

    assertThat(appOpenAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadAppOpenAd_whenSdkNotInitialized_initializesThenLoadsAd() {
    whenever(BigoAdSdk.isInitialized()) doReturn false
    val mockAdLoader = mock<BigoSplashAdLoaderWrapper>()
    BigoFactory.delegate =
      mock<SdkFactory> {
        on { createSplashAdRequest(eq(null), eq(TEST_SLOT_ID), eq(null)) } doReturn mock()
        on { createSplashAdLoader() } doReturn mockAdLoader
      }
    val adConfiguration =
      createMediationAppOpenAdConfiguration(
        context,
        serverParameters = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID, APP_ID_KEY to TEST_APP_ID),
      )
    val initListenerCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.loadAppOpenAd(adConfiguration, appOpenAdLoadCallback)

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), initListenerCaptor.capture()) }
    verify(mockAdLoader, never()).loadAd(any())
    initListenerCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    verify(mockAdLoader).loadAd(any())
  }

  // endregion

  // region Native tests
  @Test
  fun loadRtbNativeAdMapper_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationNativeAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadRtbNativeAdMapper(adConfiguration, nativeAdLoadCallback)

    assertThat(nativeAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadNativeAdMapper_withEmptySlotId_invokesOnFailure() {
    val adConfiguration = createMediationNativeAdConfiguration(context)
    val expectedAdError =
      AdError(ERROR_CODE_MISSING_SLOT_ID, ERROR_MSG_MISSING_SLOT_ID, ADAPTER_ERROR_DOMAIN)

    adapter.loadNativeAdMapper(adConfiguration, nativeAdLoadCallback)

    assertThat(nativeAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadNativeAdMapper_whenSdkNotInitialized_initializesThenLoadsAd() {
    whenever(BigoAdSdk.isInitialized()) doReturn false
    val mockAdLoader = mock<BigoNativeAdLoaderWrapper>()
    BigoFactory.delegate =
      mock<SdkFactory> {
        on { createNativeAdRequest(eq(null), eq(TEST_SLOT_ID), eq(null)) } doReturn mock()
        on { createNativeAdLoader() } doReturn mockAdLoader
      }
    val adConfiguration =
      createMediationNativeAdConfiguration(
        context,
        serverParameters = bundleOf(SLOT_ID_KEY to TEST_SLOT_ID, APP_ID_KEY to TEST_APP_ID),
      )
    val initListenerCaptor = argumentCaptor<BigoAdSdk.InitListener>()

    adapter.loadNativeAdMapper(adConfiguration, nativeAdLoadCallback)

    mockBigoSdk.verify { BigoAdSdk.initialize(eq(context), any(), initListenerCaptor.capture()) }
    verify(mockAdLoader, never()).loadAd(any())
    initListenerCaptor.firstValue.onInitialized()
    shadowOf(Looper.getMainLooper()).idle()
    verify(mockAdLoader).loadAd(any())
  }

  // endregion

  private companion object {
    const val TEST_SLOT_ID = "testSlotId"
  }
}
