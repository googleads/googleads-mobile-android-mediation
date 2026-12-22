package com.google.ads.mediation.inmobi

import android.content.Context
import android.os.Bundle
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.ads.mediation.adaptertestkit.FakeInitializationCompleteCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationAdLoadCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationBannerAdCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationInterstitialAdCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationNativeAdCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationRewardedAdCallback
import com.google.ads.mediation.adaptertestkit.FakeSignalCallbacks
import com.google.ads.mediation.adaptertestkit.assertThat
import com.google.ads.mediation.inmobi.InMobiInitializer.Listener
import com.google.ads.mediation.inmobi.rtb.InMobiRtbBannerAd
import com.google.ads.mediation.inmobi.waterfall.InMobiWaterfallBannerAd
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.mediation.MediationAdConfiguration
import com.google.android.gms.ads.mediation.MediationBannerAd
import com.google.android.gms.ads.mediation.MediationBannerAdCallback
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration
import com.google.android.gms.ads.mediation.MediationConfiguration
import com.google.android.gms.ads.mediation.MediationInterstitialAd
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration
import com.google.android.gms.ads.mediation.MediationNativeAdCallback
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration
import com.google.android.gms.ads.mediation.MediationRewardedAd
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
import com.google.android.gms.ads.mediation.rtb.RtbSignalData
import com.google.common.truth.Truth.assertThat
import com.inmobi.ads.InMobiBanner
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.ArgumentMatchers.anyString
import org.mockito.ArgumentMatchers.eq
import org.mockito.kotlin.any
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@RunWith(AndroidJUnit4::class)
class InMobiMediationAdapterTest {

  private val mediationConfiguration: MediationConfiguration = mock()
  private val initializationCompleteCallback = FakeInitializationCompleteCallback()
  private val context = ApplicationProvider.getApplicationContext<Context>()
  private val rtbSignalData = mock<RtbSignalData>() { on { context } doReturn context }
  private val signalCallbacks = FakeSignalCallbacks()
  private val inMobiInitializer = mock<InMobiInitializer>()
  private val inMobiAdFactory = mock<InMobiAdFactory>()
  private val bannerAdConfiguration = mock<MediationBannerAdConfiguration>()
  // The banner size to be returned by bannerAdConfiguration. For effective testing, let it be an ad
  // size that's close to but not exactly a banner size that's supported by InMobi.
  private val originalBannerSize = AdSize(417, 65)
  // The banner size that's expected to be passed to InMobi for the above original banner size.
  private val expectedMediationBannerSize = AdSize(320, 50)
  private val inMobiBannerWrapper = mock<InMobiBannerWrapper>()
  private val inMobiAdViewHolder = mock<InMobiAdViewHolder>()
  private val inMobiSdkWrapper = mock<InMobiSdkWrapper>()
  private val bannerAdCallback = FakeMediationBannerAdCallback()
  private val bannerAdLoadCallback =
    FakeMediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback>(bannerAdCallback)
  private val interstitialAdConfiguration = mock<MediationInterstitialAdConfiguration>()
  private val interstitialAdCallback = FakeMediationInterstitialAdCallback()
  private val interstitialAdLoadCallback =
    FakeMediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback>(
      interstitialAdCallback
    )
  private val inMobiInterstitialWrapper = mock<InMobiInterstitialWrapper>()
  private val rewardedAdConfiguration = mock<MediationRewardedAdConfiguration>()
  private val rewardedAdCallback = FakeMediationRewardedAdCallback()
  private val rewardedAdLoadCallback =
    FakeMediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback>(
      rewardedAdCallback
    )
  private val nativeAdConfiguration = mock<MediationNativeAdConfiguration>()
  private val nativeAdCallback = FakeMediationNativeAdCallback()
  private val nativeAdLoadCallback =
    FakeMediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback>(nativeAdCallback)
  private val inMobiNativeWrapper = mock<InMobiNativeWrapper>()
  private val mediationUtils: MediationUtilsWrapper = mock()

  lateinit var serverParameters: Bundle
  lateinit var adapter: InMobiMediationAdapter

  @Before
  fun setUp() {
    serverParameters = Bundle()
    serverParameters.putString(InMobiAdapterUtils.KEY_ACCOUNT_ID, accountId)
    serverParameters.putString(InMobiAdapterUtils.KEY_PLACEMENT_ID, "67890")

    setupMockAdConfiguration(bannerAdConfiguration)
    whenever(bannerAdConfiguration.adSize).thenReturn(originalBannerSize)
    whenever(
      mediationUtils.findClosestSize(
        org.mockito.kotlin.eq(context),
        org.mockito.kotlin.eq(originalBannerSize),
        org.mockito.kotlin.any(),
      )
    ) doReturn expectedMediationBannerSize
    whenever(inMobiAdFactory.createInMobiBannerWrapper(any(), any()))
      .thenReturn(inMobiBannerWrapper)
    whenever(inMobiAdFactory.createInMobiAdViewHolder(any())).thenReturn(inMobiAdViewHolder)
    whenever(inMobiAdViewHolder.addView(any())).doAnswer { null }

    setupMockAdConfiguration(interstitialAdConfiguration)
    whenever(inMobiAdFactory.createInMobiInterstitialWrapper(any(), any(), any()))
      .thenReturn(inMobiInterstitialWrapper)

    setupMockAdConfiguration(rewardedAdConfiguration)
    setupMockAdConfiguration(nativeAdConfiguration)
    whenever(inMobiAdFactory.createInMobiNativeWrapper(any(), any(), any()))
      .thenReturn(inMobiNativeWrapper)

    adapter =
      InMobiMediationAdapter(inMobiInitializer, inMobiAdFactory, inMobiSdkWrapper, mediationUtils)
  }

  private fun setupMockAdConfiguration(config: MediationAdConfiguration) {
    whenever(config.context).thenReturn(context)
    whenever(config.serverParameters).thenReturn(serverParameters)
    whenever(config.watermark).thenReturn(TEST_WATERMARK)
  }

  @Test
  fun getVersionInfo_ifAdapterVersionIsValid_returnsTheSameVersion() {
    // set a valid version string.
    val adapterVersion = "10.5.4.1"

    val versionInfo = adapter.getVersionInfo(adapterVersion)

    assertThat(versionInfo.majorVersion).isEqualTo(10)
    assertThat(versionInfo.minorVersion).isEqualTo(5)
    assertThat(versionInfo.microVersion).isEqualTo(401)
  }

  @Test
  fun getVersionInfo_ifAdapterVersionIsInvalid_returnsZeros() {
    // set an invalid version string.
    val adapterVersion = "10.1.2"

    val versionInfo = adapter.getVersionInfo(adapterVersion)

    assertThat(versionInfo.majorVersion).isEqualTo(0)
    assertThat(versionInfo.minorVersion).isEqualTo(0)
    assertThat(versionInfo.microVersion).isEqualTo(0)
  }

  @Test
  fun getSDKVersionInfo_ifInMobiSDKVersionIsValid_returnSameVersion() {
    // set a valid InMobi SDK version.
    whenever(inMobiSdkWrapper.version).thenReturn("10.5.4")

    val versionInfo = adapter.sdkVersionInfo

    assertThat(versionInfo.majorVersion).isEqualTo(10)
    assertThat(versionInfo.minorVersion).isEqualTo(5)
    assertThat(versionInfo.microVersion).isEqualTo(4)
  }

  @Test
  fun getSDKVersionInfo_ifInMobiSDKVersionIsInvalid_returnsZeros() {
    // set an invalid InMobi SDK version
    whenever(inMobiSdkWrapper.version).thenReturn("10.4")

    val versionInfo = adapter.sdkVersionInfo

    assertThat(versionInfo.majorVersion).isEqualTo(0)
    assertThat(versionInfo.minorVersion).isEqualTo(0)
    assertThat(versionInfo.microVersion).isEqualTo(0)
  }

  @Test
  fun initialize_ifInMobiSDKInitialized_invokesOnInitializationSucceededCallback() {
    whenever(inMobiSdkWrapper.isSDKInitialized).thenReturn(true)

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    assertThat(initializationCompleteCallback).hasSucceeded()
  }

  @Test
  fun initialize_ifInvalidAccountID_invokesOnInitializationFailedCallback() {
    whenever(inMobiSdkWrapper.isSDKInitialized).thenReturn(false)
    val invalidServerParameters = Bundle()
    invalidServerParameters.putString(InMobiAdapterUtils.KEY_ACCOUNT_ID, "")
    whenever(mediationConfiguration.serverParameters).thenReturn(invalidServerParameters)
    // Create an AdError object so that it can be verified that this object's toString() matches the
    // error string that's passed to the initialization callback.
    val adError =
      InMobiConstants.createAdapterError(
        InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
        InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID,
      )

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    assertThat(initializationCompleteCallback).hasFailedWith(adError)
  }

  @Test
  fun initialize_ifInMobiSDKNotInitialized_invokesInitOnInMobiInitializer() {
    whenever(inMobiSdkWrapper.isSDKInitialized).thenReturn(false)
    whenever(mediationConfiguration.serverParameters).thenReturn(serverParameters)

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    verify(inMobiInitializer).init(eq(context), eq(accountId), any())
  }

  @Test
  fun initialize_ifInMobiInitializerInitSucceeded_invokesOnInitializationSucceededCallback() {
    whenever(inMobiSdkWrapper.isSDKInitialized).thenReturn(false)
    whenever(mediationConfiguration.serverParameters).thenReturn(serverParameters)
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    assertThat(initializationCompleteCallback).hasSucceeded()
  }

  @Test
  fun initialize_ifInMobiInitializerInitFailed_invokesOnInitializationFailedCallback() {
    whenever(inMobiSdkWrapper.isSDKInitialized).thenReturn(false)
    whenever(mediationConfiguration.serverParameters).thenReturn(serverParameters)
    // Create an adError that InMobiInitializer will send when InMobi SDK initialization has failed.
    val adError =
      InMobiConstants.createAdapterError(
        InMobiConstants.ERROR_INMOBI_FAILED_INITIALIZATION,
        "InMobi SDK initialization failed",
      )
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeError(adError)
    }

    adapter.initialize(context, initializationCompleteCallback, listOf(mediationConfiguration))

    assertThat(initializationCompleteCallback).hasFailedWith(adError)
  }

  @Test
  fun initialize_withMultipleAccountIds_invokesInitWithOneAccountId() {
    whenever(inMobiSdkWrapper.isSDKInitialized).thenReturn(false)
    val config1 = mock<MediationConfiguration>()
    val bundle1 = Bundle().apply { putString(InMobiAdapterUtils.KEY_ACCOUNT_ID, "12345") }
    whenever(config1.serverParameters).thenReturn(bundle1)

    val config2 = mock<MediationConfiguration>()
    val bundle2 = Bundle().apply { putString(InMobiAdapterUtils.KEY_ACCOUNT_ID, "67890") }
    whenever(config2.serverParameters).thenReturn(bundle2)

    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }

    adapter.initialize(context, initializationCompleteCallback, listOf(config1, config2))

    val accountIdCaptor = argumentCaptor<String>()
    verify(inMobiInitializer).init(eq(context), accountIdCaptor.capture(), any())
    assertThat(accountIdCaptor.firstValue).isIn(listOf("12345", "67890"))
    assertThat(initializationCompleteCallback).hasSucceeded()
  }

  @Test
  fun collectSignals_invokesOnSuccessCallbackWithBiddingToken() {
    val biddingToken = "inMobiToken"
    whenever(inMobiSdkWrapper.isSDKInitialized).thenReturn(true)
    whenever(inMobiSdkWrapper.getToken(any(), any())).thenReturn(biddingToken)

    adapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasSucceededWith(biddingToken)
  }

  @Test
  fun collectSignals_ifInMobiSdkNotInitialized_invokesOnFailureCallback() {
    whenever(inMobiSdkWrapper.isSDKInitialized).thenReturn(false)
    val adError =
      InMobiConstants.createAdapterError(
        InMobiConstants.ERROR_INMOBI_NOT_INITIALIZED,
        "InMobi SDK is not initialized.",
      )

    adapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasFailedWith(adError)
    verify(inMobiSdkWrapper, never()).getToken(any(), any())
  }

  @Test
  fun loadBannerAd_invalidBannerSize_invokesFailureCallback() {
    whenever(bannerAdConfiguration.adSize).thenReturn(AdSize(350, 100))

    adapter.loadBannerAd(bannerAdConfiguration, bannerAdLoadCallback)

    assertFailureCallbackAdError(InMobiConstants.ERROR_BANNER_SIZE_MISMATCH, bannerAdLoadCallback)
  }

  @Test
  fun loadBannerAd_withoutAccountId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_ACCOUNT_ID)

    adapter.loadBannerAd(bannerAdConfiguration, bannerAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      bannerAdLoadCallback,
    )
  }

  @Test
  fun loadBannerAd_withoutPlacementId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_PLACEMENT_ID)

    adapter.loadBannerAd(bannerAdConfiguration, bannerAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      bannerAdLoadCallback,
    )
  }

  @Test
  fun loadBannerAd_invalidPlacementId_invokesFailureCallback() {
    serverParameters.putString(InMobiAdapterUtils.KEY_PLACEMENT_ID, "-12345")

    adapter.loadBannerAd(bannerAdConfiguration, bannerAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      bannerAdLoadCallback,
    )
  }

  @Test
  fun loadBannerAd_InMobiSDKInitializationFailed_invokesFailureCallback() {
    val error =
      InMobiConstants.createAdapterError(
        InMobiConstants.ERROR_INMOBI_FAILED_INITIALIZATION,
        "InMobi SDK initialization failed",
      )

    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeError(error)
    }

    adapter.loadBannerAd(bannerAdConfiguration, bannerAdLoadCallback)

    assertThat(bannerAdLoadCallback).hasFailedWith(error)
  }

  @Test
  fun loadBannerAd_ifInMobiSDKInitialized_loadsBannerAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }

    adapter.loadBannerAd(bannerAdConfiguration, bannerAdLoadCallback)

    verify(inMobiBannerWrapper).setEnableAutoRefresh(eq(false))
    verify(inMobiBannerWrapper).setAnimationType(eq(InMobiBanner.AnimationType.ANIMATION_OFF))
    verify(inMobiBannerWrapper).setListener(any<InMobiWaterfallBannerAd>())
    val frameLayoutParamsCaptor = argumentCaptor<FrameLayout.LayoutParams>()
    verify(inMobiAdViewHolder).setLayoutParams(frameLayoutParamsCaptor.capture())
    frameLayoutParamsCaptor.firstValue.apply {
      assertThat(width).isEqualTo(expectedMediationBannerSize.getWidthInPixels(context))
      assertThat(height).isEqualTo(expectedMediationBannerSize.getHeightInPixels(context))
    }
    val linearLayoutParamsCaptor = argumentCaptor<LinearLayout.LayoutParams>()
    verify(inMobiBannerWrapper).setLayoutParams(linearLayoutParamsCaptor.capture())
    linearLayoutParamsCaptor.firstValue.apply {
      assertThat(width).isEqualTo(expectedMediationBannerSize.getWidthInPixels(context))
      assertThat(height).isEqualTo(expectedMediationBannerSize.getHeightInPixels(context))
    }
    verify(inMobiAdViewHolder).addView(eq(inMobiBannerWrapper))
    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiBannerWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_WATERFALL)
    verify(inMobiBannerWrapper).setKeywords(anyString())
    verify(inMobiBannerWrapper).load()
  }

  @Test
  fun loadRtbBannerAd_ifInMobiSDKInitialized_loadsBannerAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }
    whenever(bannerAdConfiguration.bidResponse).thenReturn(biddingToken)

    adapter.loadRtbBannerAd(bannerAdConfiguration, bannerAdLoadCallback)

    verify(inMobiBannerWrapper).setEnableAutoRefresh(eq(false))
    verify(inMobiBannerWrapper).setAnimationType(eq(InMobiBanner.AnimationType.ANIMATION_OFF))
    verify(inMobiBannerWrapper).setListener(any<InMobiRtbBannerAd>())
    val frameLayoutParamsCaptor = argumentCaptor<FrameLayout.LayoutParams>()
    verify(inMobiAdViewHolder).setLayoutParams(frameLayoutParamsCaptor.capture())
    frameLayoutParamsCaptor.firstValue.apply {
      assertThat(width).isEqualTo(expectedMediationBannerSize.getWidthInPixels(context))
      assertThat(height).isEqualTo(expectedMediationBannerSize.getHeightInPixels(context))
    }
    val linearLayoutParamsCaptor = argumentCaptor<LinearLayout.LayoutParams>()
    verify(inMobiBannerWrapper).setLayoutParams(linearLayoutParamsCaptor.capture())
    linearLayoutParamsCaptor.firstValue.apply {
      assertThat(width).isEqualTo(expectedMediationBannerSize.getWidthInPixels(context))
      assertThat(height).isEqualTo(expectedMediationBannerSize.getHeightInPixels(context))
    }
    verify(inMobiBannerWrapper).setWatermarkData(any())
    verify(inMobiAdViewHolder).addView(eq(inMobiBannerWrapper))
    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiBannerWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_RTB)
    verify(inMobiBannerWrapper).setKeywords(anyString())
    val tokenCaptor = argumentCaptor<ByteArray>()
    verify(inMobiBannerWrapper).load(tokenCaptor.capture())
    assertThat(tokenCaptor.firstValue).isEqualTo(biddingToken.toByteArray())
  }

  @Test
  fun loadInterstitialAd_withoutAccountId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_ACCOUNT_ID)

    adapter.loadInterstitialAd(interstitialAdConfiguration, interstitialAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      interstitialAdLoadCallback,
    )
  }

  @Test
  fun loadInterstitialAd_withoutPlacementId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_PLACEMENT_ID)

    adapter.loadInterstitialAd(interstitialAdConfiguration, interstitialAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      interstitialAdLoadCallback,
    )
  }

  @Test
  fun loadInterstitialAd_invalidPlacementId_invokesFailureCallback() {
    serverParameters.putString(InMobiAdapterUtils.KEY_PLACEMENT_ID, "-12345")

    adapter.loadInterstitialAd(interstitialAdConfiguration, interstitialAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      interstitialAdLoadCallback,
    )
  }

  @Test
  fun loadInterstitialAd_InMobiSDKInitializationFailed_invokesFailureCallback() {
    val error =
      InMobiConstants.createAdapterError(
        InMobiConstants.ERROR_INMOBI_FAILED_INITIALIZATION,
        "InMobi SDK initialization failed",
      )

    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeError(error)
    }

    adapter.loadInterstitialAd(interstitialAdConfiguration, interstitialAdLoadCallback)

    assertThat(interstitialAdLoadCallback).hasFailedWith(error)
  }

  @Test
  fun loadInterstitialAd_ifInMobiSDKInitialized_loadsInterstitialAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }

    adapter.loadInterstitialAd(interstitialAdConfiguration, interstitialAdLoadCallback)

    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiInterstitialWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_WATERFALL)
    verify(inMobiInterstitialWrapper).setKeywords(anyString())
    verify(inMobiInterstitialWrapper).load()
  }

  @Test
  fun loadRtbInterstitialAd_ifInMobiSDKInitialized_loadsInterstitialAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }
    whenever(interstitialAdConfiguration.bidResponse).thenReturn(biddingToken)

    adapter.loadRtbInterstitialAd(interstitialAdConfiguration, interstitialAdLoadCallback)

    verify(inMobiInterstitialWrapper).setWatermarkData(any())
    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiInterstitialWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_RTB)
    verify(inMobiInterstitialWrapper).setKeywords(anyString())
    val tokenCaptor = argumentCaptor<ByteArray>()
    verify(inMobiInterstitialWrapper).load(tokenCaptor.capture())
    assertThat(tokenCaptor.firstValue).isEqualTo(biddingToken.toByteArray())
  }

  @Test
  fun loadRewardedAd_withoutAccountId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_ACCOUNT_ID)

    adapter.loadRewardedAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      rewardedAdLoadCallback,
    )
  }

  @Test
  fun loadRewardedAd_withoutPlacementId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_PLACEMENT_ID)

    adapter.loadRewardedAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      rewardedAdLoadCallback,
    )
  }

  @Test
  fun loadRewardedAd_invalidPlacementId_invokesFailureCallback() {
    serverParameters.putString(InMobiAdapterUtils.KEY_PLACEMENT_ID, "-12345")

    adapter.loadRewardedAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      rewardedAdLoadCallback,
    )
  }

  @Test
  fun loadRewardedAd_InMobiSDKInitializationFailed_invokesFailureCallback() {
    val error =
      InMobiConstants.createAdapterError(
        InMobiConstants.ERROR_INMOBI_FAILED_INITIALIZATION,
        "InMobi SDK initialization failed",
      )

    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeError(error)
    }

    adapter.loadRewardedAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    assertThat(rewardedAdLoadCallback).hasFailedWith(error)
  }

  @Test
  fun loadRewardedAd_ifInMobiSDKInitialized_loadsRewardedAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }

    adapter.loadRewardedAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiInterstitialWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_WATERFALL)
    verify(inMobiInterstitialWrapper).setKeywords(anyString())
    verify(inMobiInterstitialWrapper).load()
  }

  @Test
  fun loadRtbRewardedAd_ifInMobiSDKInitialized_loadsRewardedAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }
    whenever(rewardedAdConfiguration.bidResponse).thenReturn(biddingToken)

    adapter.loadRtbRewardedAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    verify(inMobiInterstitialWrapper).setWatermarkData(any())
    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiInterstitialWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_RTB)
    verify(inMobiInterstitialWrapper).setKeywords(anyString())
    val tokenCaptor = argumentCaptor<ByteArray>()
    verify(inMobiInterstitialWrapper).load(tokenCaptor.capture())
    assertThat(tokenCaptor.firstValue).isEqualTo(biddingToken.toByteArray())
  }

  @Test
  fun loadRewardedInterstitialAd_withoutAccountId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_ACCOUNT_ID)

    adapter.loadRewardedInterstitialAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      rewardedAdLoadCallback,
    )
  }

  @Test
  fun loadRewardedInterstitialAd_withoutPlacementId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_PLACEMENT_ID)

    adapter.loadRewardedInterstitialAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      rewardedAdLoadCallback,
    )
  }

  @Test
  fun loadRewardedInterstitialAd_invalidPlacementId_invokesFailureCallback() {
    serverParameters.putString(InMobiAdapterUtils.KEY_PLACEMENT_ID, "-12345")

    adapter.loadRewardedInterstitialAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      rewardedAdLoadCallback,
    )
  }

  @Test
  fun loadRewardedInterstitialAd_InMobiSDKInitializationFailed_invokesFailureCallback() {
    val error =
      InMobiConstants.createAdapterError(
        InMobiConstants.ERROR_INMOBI_FAILED_INITIALIZATION,
        "InMobi SDK initialization failed",
      )

    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeError(error)
    }

    adapter.loadRewardedInterstitialAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    assertThat(rewardedAdLoadCallback).hasFailedWith(error)
  }

  @Test
  fun loadRewardedInterstitialAd_ifInMobiSDKInitialized_loadsRewardedInterstitialAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }

    adapter.loadRewardedInterstitialAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiInterstitialWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_WATERFALL)
    verify(inMobiInterstitialWrapper).setKeywords(anyString())
    verify(inMobiInterstitialWrapper).load()
  }

  @Test
  fun loadRtbRewardedInterstitialAd_ifInMobiSDKInitialized_loadsRewardedInterstitialAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }
    whenever(rewardedAdConfiguration.bidResponse).thenReturn(biddingToken)

    adapter.loadRtbRewardedInterstitialAd(rewardedAdConfiguration, rewardedAdLoadCallback)

    verify(inMobiInterstitialWrapper).setWatermarkData(any())
    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiInterstitialWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_RTB)
    verify(inMobiInterstitialWrapper).setKeywords(anyString())
    val tokenCaptor = argumentCaptor<ByteArray>()
    verify(inMobiInterstitialWrapper).load(tokenCaptor.capture())
    assertThat(tokenCaptor.firstValue).isEqualTo(biddingToken.toByteArray())
  }

  @Test
  fun loadNativeAd_withoutAccountId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_ACCOUNT_ID)

    adapter.loadNativeAd(nativeAdConfiguration, nativeAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      nativeAdLoadCallback,
    )
  }

  @Test
  fun loadNativeAd_withoutPlacementId_invokesFailureCallback() {
    serverParameters.remove(InMobiAdapterUtils.KEY_PLACEMENT_ID)

    adapter.loadNativeAd(nativeAdConfiguration, nativeAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      nativeAdLoadCallback,
    )
  }

  @Test
  fun loadNativeAd_invalidPlacementId_invokesFailureCallback() {
    serverParameters.putString(InMobiAdapterUtils.KEY_PLACEMENT_ID, "-12345")

    adapter.loadNativeAd(nativeAdConfiguration, nativeAdLoadCallback)

    assertFailureCallbackAdError(
      InMobiConstants.ERROR_INVALID_SERVER_PARAMETERS,
      nativeAdLoadCallback,
    )
  }

  @Test
  fun loadNativeAd_InMobiSDKInitializationFailed_invokesFailureCallback() {
    val error =
      InMobiConstants.createAdapterError(
        InMobiConstants.ERROR_INMOBI_FAILED_INITIALIZATION,
        "InMobi SDK initialization failed",
      )

    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeError(error)
    }

    adapter.loadNativeAd(nativeAdConfiguration, nativeAdLoadCallback)

    assertThat(nativeAdLoadCallback).hasFailedWith(error)
  }

  @Test
  fun loadNativeAd_ifInMobiSDkInitialized_loadsNativeAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }

    adapter.loadNativeAd(nativeAdConfiguration, nativeAdLoadCallback)

    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiNativeWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_WATERFALL)
    verify(inMobiNativeWrapper).setKeywords(anyString())
    verify(inMobiNativeWrapper).load()
  }

  @Test
  fun loadRtbNativeAd_ifInMobiSDkInitialized_loadsNativeAd() {
    whenever(inMobiInitializer.init(any(), any(), any())).doAnswer {
      val listener = it.arguments[2] as Listener
      listener.onInitializeSuccess()
    }
    whenever(nativeAdConfiguration.bidResponse).thenReturn(biddingToken)

    adapter.loadRtbNativeAd(nativeAdConfiguration, nativeAdLoadCallback)

    val extrasCaptor = argumentCaptor<Map<String, String>>()
    verify(inMobiNativeWrapper).setExtras(extrasCaptor.capture())
    assertThat(extrasCaptor.firstValue["tp"]).isEqualTo(InMobiAdapterUtils.PROTOCOL_RTB)
    verify(inMobiNativeWrapper).setKeywords(anyString())
    val tokenCaptor = argumentCaptor<ByteArray>()
    verify(inMobiNativeWrapper).load(tokenCaptor.capture())
    assertThat(tokenCaptor.firstValue).isEqualTo(biddingToken.toByteArray())
  }

  private fun <MediationAdT : Any, MediationAdCallbackT : Any> assertFailureCallbackAdError(
    error: Int,
    adLoadCallback: FakeMediationAdLoadCallback<MediationAdT, MediationAdCallbackT>,
  ) {
    assertThat(adLoadCallback).hasFailedWith(error, InMobiConstants.ERROR_DOMAIN)
  }

  companion object {
    private const val biddingToken = "BiddingToken"
    private const val accountId = "12345"
    private const val TEST_WATERMARK = "WATERMARK"
  }
}
