package com.google.ads.mediation.unity

import android.app.Activity
import android.content.Context
import android.os.Bundle
import androidx.core.os.bundleOf
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.ads.mediation.adaptertestkit.FakeInitializationCompleteCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationAdLoadCallback
import com.google.ads.mediation.adaptertestkit.FakeSignalCallbacks
import com.google.ads.mediation.adaptertestkit.assertGetSdkVersion
import com.google.ads.mediation.adaptertestkit.assertThat
import com.google.ads.mediation.unity.UnityAdsAdapterUtils.getInitializationErrorCode
import com.google.ads.mediation.unity.UnityInterstitialAd.ERROR_MSG_INTERSTITIAL_INITIALIZATION_FAILED
import com.google.ads.mediation.unity.UnityMediationAdapter.ADAPTER_ERROR_DOMAIN
import com.google.ads.mediation.unity.UnityMediationAdapter.AD_TECHNOLOGY_PROVIDER_ID
import com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_BANNER_SIZE_MISMATCH
import com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS
import com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_MSG_INITIALIZATION_FAILURE
import com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_MSG_MISSING_PARAMETERS
import com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_TOKEN_GENERATION_FAILED
import com.google.ads.mediation.unity.UnityMediationAdapter.SDK_ERROR_DOMAIN
import com.google.ads.mediation.unity.UnityMediationBannerAd.ERROR_MSG_INITIALIZATION_FAILED_FOR_GAME_ID
import com.google.ads.mediation.unity.UnityMediationBannerAd.ERROR_MSG_NO_MATCHING_AD_SIZE
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdFormat
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.RequestConfiguration
import com.google.android.gms.ads.mediation.MediationBannerAd
import com.google.android.gms.ads.mediation.MediationBannerAdCallback
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration
import com.google.android.gms.ads.mediation.MediationConfiguration
import com.google.android.gms.ads.mediation.MediationInterstitialAd
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration
import com.google.android.gms.ads.mediation.MediationRewardedAd
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration
import com.google.android.gms.ads.mediation.rtb.RtbSignalData
import com.google.common.truth.Truth.assertThat
import com.unity3d.ads.BannerConfiguration
import com.unity3d.ads.IUnityAdsTokenListener
import com.unity3d.ads.InitializationConfiguration
import com.unity3d.ads.InitializationListener
import com.unity3d.ads.LoadConfiguration
import com.unity3d.ads.TokenConfiguration
import com.unity3d.ads.UnityAds
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mockito.mockStatic
import org.mockito.kotlin.any
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.eq
import org.mockito.kotlin.inOrder
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.spy
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.robolectric.Robolectric

/** Unit tests for [UnityMediationAdapter] */
@RunWith(AndroidJUnit4::class)
class UnityMediationAdapterTest {

  // Subject of tests
  private var unityMediationAdapter = UnityMediationAdapter()
  private var mediationConfigurations: List<MediationConfiguration> = emptyList()
  private var serverParameters: Bundle = Bundle()
  private var adSize: AdSize = AdSize.BANNER
  private lateinit var mediationBannerAdConfiguration: MediationBannerAdConfiguration
  private lateinit var mediationInterstitialAdConfiguration: MediationInterstitialAdConfiguration
  private lateinit var mediationRewardedAdConfiguration: MediationRewardedAdConfiguration

  private val activity: Activity = Robolectric.buildActivity(Activity::class.java).get()
  private val nonActivityContext: Context = ApplicationProvider.getApplicationContext()

  private val initializationCompleteCallback = FakeInitializationCompleteCallback()
  private val mediationBannerAdLoadCallback =
    FakeMediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback>()
  private val mediationInterstitialAdLoadCallback =
    FakeMediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback>()
  private val mediationRewardedAdLoadCallback =
    FakeMediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback>()
  private val unityAdsWrapper: UnityAdsWrapper = mock()
  private val unityInitializer: UnityInitializer = spy(UnityInitializer(unityAdsWrapper))
  private val unityAdsLoader: UnityAdsLoader = mock()
  private val signalCallbacks = FakeSignalCallbacks()
  private val mediationUtils: MediationUtilsWrapper = mock()
  private val initializationError = unityAdsError(TEST_UNITY_INIT_ERROR_CODE, TEST_ERROR_MESSAGE)

  @Before
  fun setUp() {
    unityMediationAdapter =
      UnityMediationAdapter(
        unityInitializer,
        unityAdsWrapper,
        unityAdsLoader,
        mediationUtils,
      )
    mediationConfigurations = emptyList()

    adSize = AdSize.BANNER
    serverParameters =
      bundleOf(
        UnityMediationAdapter.KEY_PLACEMENT_ID to TEST_PLACEMENT_ID,
        UnityMediationAdapter.KEY_GAME_ID to TEST_GAME_ID,
      )

    UnityMediationAdapter.setTestMode(false)
  }

  @Test
  fun setTestMode_updatesTestMode() {
    UnityMediationAdapter.setTestMode(true)

    assertThat(UnityMediationAdapter.isTestMode()).isTrue()

    UnityMediationAdapter.setTestMode(false)

    assertThat(UnityMediationAdapter.isTestMode()).isFalse()
  }

  @Test
  fun initialize_passesTestModeInInitializationConfiguration() {
    mediationConfigurations = listOf(MediationConfiguration(AdFormat.BANNER, serverParameters))

    UnityMediationAdapter.setTestMode(true)
    unityMediationAdapter.initialize(
      activity,
      initializationCompleteCallback,
      mediationConfigurations,
    )
    UnityMediationAdapter.setTestMode(false)
    unityMediationAdapter.initialize(
      activity,
      initializationCompleteCallback,
      mediationConfigurations,
    )

    val configurationCaptor = argumentCaptor<InitializationConfiguration>()
    verify(unityAdsWrapper, times(2)).initialize(configurationCaptor.capture(), any())
    assertThat(configurationCaptor.firstValue.isTestModeEnabled).isTrue()
    assertThat(configurationCaptor.secondValue.isTestModeEnabled).isFalse()
  }

  // region Version tests
  @Test
  fun getSDKVersionInfo_valid3Digits_returnsVersionInfo() {
    mockStatic(UnityAds::class.java).use {
      whenever(UnityAds.version) doReturn "4.19.0"

      unityMediationAdapter.assertGetSdkVersion(expectedValue = "4.19.0")
    }
  }

  @Test
  fun getSDKVersionInfo_invalidFormat_returnsZeros() {
    mockStatic(UnityAds::class.java).use {
      whenever(UnityAds.version) doReturn "4.19"

      unityMediationAdapter.assertGetSdkVersion(expectedValue = "0.0.0")
    }
  }

  // endregion

  @Test
  fun initialize_withEmptyParameters_callsOnInitializationFailed() {
    unityMediationAdapter.initialize(
      activity,
      initializationCompleteCallback,
      mediationConfigurations,
    )

    val adError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, "Missing or invalid Game ID.", ADAPTER_ERROR_DOMAIN)
    assertThat(initializationCompleteCallback).hasFailedWith(adError)
  }

  @Test
  fun initialize_withCorrectParametersAndSuccess_invokesOnInitializationSucceeded() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    mediationConfigurations = listOf(MediationConfiguration(AdFormat.BANNER, serverParameters))

    unityMediationAdapter.initialize(
      activity,
      initializationCompleteCallback,
      mediationConfigurations,
    )

    assertThat(initializationCompleteCallback).hasSucceeded()
  }

  @Test
  fun initialize_withCorrectParametersAndFailure_invokesOnInitializationFailed() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(initializationError)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    mediationConfigurations = listOf(MediationConfiguration(AdFormat.BANNER, serverParameters))
    val errorCode = getInitializationErrorCode(initializationError)
    val adError: AdError =
      AdError(
        errorCode,
        ERROR_MSG_INITIALIZATION_FAILURE.format(
          TEST_UNITY_INIT_ERROR_CODE,
          TEST_ERROR_MESSAGE,
        ),
        SDK_ERROR_DOMAIN,
      )

    unityMediationAdapter.initialize(
      activity,
      initializationCompleteCallback,
      mediationConfigurations,
    )

    assertThat(initializationCompleteCallback).hasFailedWith(adError)
  }

  @Test
  fun initialize_withCorrectParameters_passesGameIdContextAndMediationInfo() {
    mediationConfigurations = listOf(MediationConfiguration(AdFormat.BANNER, serverParameters))

    unityMediationAdapter.initialize(
      activity,
      initializationCompleteCallback,
      mediationConfigurations,
    )

    val configurationCaptor = argumentCaptor<InitializationConfiguration>()
    verify(unityAdsWrapper).initialize(configurationCaptor.capture(), any())
    val configuration = configurationCaptor.firstValue
    assertThat(configuration.gameId).isEqualTo(TEST_GAME_ID)
    assertThat(configuration.context).isEqualTo(activity.applicationContext)
    val mediationInfo = configuration.mediationInfo!!
    // MediationInfo lowercases the name.
    assertThat(mediationInfo.name).isEqualTo(UnityInitializer.ADMOB.lowercase())
    assertThat(mediationInfo.version)
      .isEqualTo(UnityAdsAdapterUtils.createMediationInfo().version)
    assertThat(mediationInfo.adapterVersion).isEqualTo(BuildConfig.ADAPTER_VERSION)
  }

  // region Additional Consent initialization tests
  @Test
  fun initialize_withUnknownACConsent_doesNotSetUserConsent() {
    mediationConfigurations = listOf(MediationConfiguration(AdFormat.BANNER, serverParameters))

    mockStatic(UnityAdsAdapterUtils::class.java).use {
      whenever(UnityAdsAdapterUtils.hasACConsent(any(), eq(AD_TECHNOLOGY_PROVIDER_ID))) doReturn
        UnityAdsAdapterUtils.ConsentResult.UNKNOWN

      unityMediationAdapter.initialize(
        activity,
        initializationCompleteCallback,
        mediationConfigurations,
      )

      verify(unityAdsWrapper, never()).setUserConsent(any())
    }
  }

  @Test
  fun initialize_withTrueACConsent_setsUserConsentTrueBeforeInitialization() {
    mediationConfigurations = listOf(MediationConfiguration(AdFormat.BANNER, serverParameters))

    mockStatic(UnityAdsAdapterUtils::class.java).use {
      whenever(UnityAdsAdapterUtils.hasACConsent(any(), eq(AD_TECHNOLOGY_PROVIDER_ID))) doReturn
        UnityAdsAdapterUtils.ConsentResult.TRUE

      unityMediationAdapter.initialize(
        activity,
        initializationCompleteCallback,
        mediationConfigurations,
      )

      inOrder(unityAdsWrapper) {
        verify(unityAdsWrapper).setUserConsent(true)
        verify(unityAdsWrapper).initialize(any(), any())
      }
    }
  }

  @Test
  fun initialize_withFalseACConsent_setsUserConsentFalseBeforeInitialization() {
    mediationConfigurations = listOf(MediationConfiguration(AdFormat.BANNER, serverParameters))

    mockStatic(UnityAdsAdapterUtils::class.java).use {
      whenever(UnityAdsAdapterUtils.hasACConsent(any(), eq(AD_TECHNOLOGY_PROVIDER_ID))) doReturn
        UnityAdsAdapterUtils.ConsentResult.FALSE

      unityMediationAdapter.initialize(
        activity,
        initializationCompleteCallback,
        mediationConfigurations,
      )

      inOrder(unityAdsWrapper) {
        verify(unityAdsWrapper).setUserConsent(false)
        verify(unityAdsWrapper).initialize(any(), any())
      }
    }
  }

  // endregion

  @Test
  fun collectSignals_forBannerFormatAndNonActivityContext_invokesSuccessCallback() {
    whenever(unityAdsWrapper.getToken(any(), any())) doAnswer
      { invocation ->
        val callback = invocation.arguments[1] as IUnityAdsTokenListener
        callback.onUnityAdsTokenReady(TEST_TOKEN)
      }

    val rtbSignalData =
      RtbSignalData(
        nonActivityContext,
        listOf(MediationConfiguration(AdFormat.BANNER, /* serverParameters= */ bundleOf())),
        /* networkExtras= */ bundleOf(),
        AdSize.BANNER,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasSucceededWith(TEST_TOKEN)
    val tokenConfigCaptor = argumentCaptor<TokenConfiguration>()
    verify(unityAdsWrapper).getToken(tokenConfigCaptor.capture(), any())
    assertEquals(com.unity3d.ads.AdFormat.BANNER, tokenConfigCaptor.firstValue.adFormat)
  }

  @Test
  fun collectSignals_forBannerFormatAndActivityContext_invokesSignalCallbacks() {
    whenever(unityAdsWrapper.getToken(any(), any())) doAnswer
      { invocation ->
        val callback = invocation.arguments[1] as IUnityAdsTokenListener
        callback.onUnityAdsTokenReady(TEST_TOKEN)
      }

    val rtbSignalData =
      RtbSignalData(
        activity,
        listOf(MediationConfiguration(AdFormat.BANNER, /* serverParameters= */ bundleOf())),
        /* networkExtras= */ bundleOf(),
        AdSize.BANNER,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasSucceededWith(TEST_TOKEN)
    val tokenConfigCaptor = argumentCaptor<TokenConfiguration>()
    verify(unityAdsWrapper).getToken(tokenConfigCaptor.capture(), any())
    assertEquals(com.unity3d.ads.AdFormat.BANNER, tokenConfigCaptor.firstValue.adFormat)
  }

  @Test
  fun collectSignals_forInterstitialFormat_invokesSignalCallbacks() {
    whenever(unityAdsWrapper.getToken(any(), any())) doAnswer
      { invocation ->
        val callback = invocation.arguments[1] as IUnityAdsTokenListener
        callback.onUnityAdsTokenReady(TEST_TOKEN)
      }

    val rtbSignalData =
      RtbSignalData(
        activity,
        listOf(MediationConfiguration(AdFormat.INTERSTITIAL, /* serverParameters= */ bundleOf())),
        /* networkExtras= */ bundleOf(),
        null,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasSucceededWith(TEST_TOKEN)
    val tokenConfigCaptor = argumentCaptor<TokenConfiguration>()
    verify(unityAdsWrapper).getToken(tokenConfigCaptor.capture(), any())
    assertEquals(com.unity3d.ads.AdFormat.INTERSTITIAL, tokenConfigCaptor.firstValue.adFormat)
  }

  @Test
  fun collectSignals_forRewardedFormat_invokesSignalCallbacks() {
    whenever(unityAdsWrapper.getToken(any(), any())) doAnswer
      { invocation ->
        val callback = invocation.arguments[1] as IUnityAdsTokenListener
        callback.onUnityAdsTokenReady(TEST_TOKEN)
      }

    val rtbSignalData =
      RtbSignalData(
        activity,
        listOf(MediationConfiguration(AdFormat.REWARDED, /* serverParameters= */ bundleOf())),
        /* networkExtras= */ bundleOf(),
        null,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasSucceededWith(TEST_TOKEN)
    val tokenConfigCaptor = argumentCaptor<TokenConfiguration>()
    verify(unityAdsWrapper).getToken(tokenConfigCaptor.capture(), any())
    assertEquals(com.unity3d.ads.AdFormat.REWARDED, tokenConfigCaptor.firstValue.adFormat)
  }

  @Test
  fun collectSignals_forRewardedInterstitialFormat_invokesSignalCallbacks() {
    whenever(unityAdsWrapper.getToken(any(), any())) doAnswer
      { invocation ->
        val callback = invocation.arguments[1] as IUnityAdsTokenListener
        callback.onUnityAdsTokenReady(TEST_TOKEN)
      }

    val rtbSignalData =
      RtbSignalData(
        activity,
        listOf(
          MediationConfiguration(AdFormat.REWARDED_INTERSTITIAL, /* serverParameters= */ bundleOf())
        ),
        /* networkExtras= */ bundleOf(),
        null,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasSucceededWith(TEST_TOKEN)
    val tokenConfigCaptor = argumentCaptor<TokenConfiguration>()
    verify(unityAdsWrapper).getToken(tokenConfigCaptor.capture(), any())
    // GMA's rewarded interstitial format is mapped to Unity Ads's rewarded format.
    assertEquals(com.unity3d.ads.AdFormat.REWARDED, tokenConfigCaptor.firstValue.adFormat)
  }

  @Test
  fun collectSignals_whenSdkReturnsNullToken_routesToOnFailure() {
    // Legacy SDK path: only onUnityAdsTokenReady is called, with null.
    whenever(unityAdsWrapper.getToken(any(), any())) doAnswer
      { invocation ->
        val callback = invocation.arguments[1] as IUnityAdsTokenListener
        callback.onUnityAdsTokenReady(null)
      }

    val rtbSignalData =
      RtbSignalData(
        activity,
        listOf(MediationConfiguration(AdFormat.INTERSTITIAL, /* serverParameters= */ bundleOf())),
        /* networkExtras= */ bundleOf(),
        null,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasFailedWith(ERROR_TOKEN_GENERATION_FAILED, ADAPTER_ERROR_DOMAIN)
  }

  @Test
  fun collectSignals_whenSdkReturnsEmptyToken_routesToOnFailure() {
    whenever(unityAdsWrapper.getToken(any(), any())) doAnswer
      { invocation ->
        val callback = invocation.arguments[1] as IUnityAdsTokenListener
        callback.onUnityAdsTokenReady("")
      }

    val rtbSignalData =
      RtbSignalData(
        activity,
        listOf(MediationConfiguration(AdFormat.INTERSTITIAL, /* serverParameters= */ bundleOf())),
        /* networkExtras= */ bundleOf(),
        null,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasFailedWith(ERROR_TOKEN_GENERATION_FAILED, ADAPTER_ERROR_DOMAIN)
  }

  @Test
  fun collectSignals_forUnsupportedFormat_invokesSignalCallbacks() {
    whenever(unityAdsWrapper.getToken(any(), any())) doAnswer
      { invocation ->
        val callback = invocation.arguments[1] as IUnityAdsTokenListener
        callback.onUnityAdsTokenReady(TEST_TOKEN)
      }

    val rtbSignalData =
      RtbSignalData(
        activity,
        listOf(MediationConfiguration(AdFormat.NATIVE, /* serverParameters= */ bundleOf())),
        /* networkExtras= */ bundleOf(),
        null,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    assertThat(signalCallbacks).hasSucceededWith(TEST_TOKEN)
    val tokenConfigCaptor = argumentCaptor<TokenConfiguration>()
    verify(unityAdsWrapper).getToken(tokenConfigCaptor.capture(), any())
    assertEquals(com.unity3d.ads.AdFormat.UNSPECIFIED, tokenConfigCaptor.firstValue.adFormat)
  }

  @Test
  fun collectSignals_forSupportedFormat_passesMediationInfoInTokenConfiguration() {
    assertCollectSignalsPassesMediationInfo(AdFormat.BANNER)
  }

  @Test
  fun collectSignals_forUnsupportedFormat_passesMediationInfoInTokenConfiguration() {
    assertCollectSignalsPassesMediationInfo(AdFormat.NATIVE)
  }

  private fun assertCollectSignalsPassesMediationInfo(adFormat: AdFormat) {
    val rtbSignalData =
      RtbSignalData(
        activity,
        listOf(MediationConfiguration(adFormat, /* serverParameters= */ bundleOf())),
        /* networkExtras= */ bundleOf(),
        AdSize.BANNER,
      )

    unityMediationAdapter.collectSignals(rtbSignalData, signalCallbacks)

    val tokenConfigCaptor = argumentCaptor<TokenConfiguration>()
    verify(unityAdsWrapper).getToken(tokenConfigCaptor.capture(), any())
    val mediationInfo = tokenConfigCaptor.firstValue.mediationInfo!!
    assertThat(mediationInfo.name).isEqualTo(UnityInitializer.ADMOB.lowercase())
    assertThat(mediationInfo.version)
      .isEqualTo(UnityAdsAdapterUtils.createMediationInfo().version)
    assertThat(mediationInfo.adapterVersion).isEqualTo(BuildConfig.ADAPTER_VERSION)
  }

  @Test
  fun initialize_afterUnityAdsInitialized_invokesOnInitializationSucceeded() {
    doReturn(true).whenever(unityAdsWrapper).isInitialized()
    mediationConfigurations = listOf(MediationConfiguration(AdFormat.BANNER, serverParameters))

    unityMediationAdapter.initialize(
      activity,
      initializationCompleteCallback,
      mediationConfigurations,
    )

    assertThat(initializationCompleteCallback).hasSucceeded()
    verify(unityAdsWrapper, never()).initialize(any(), any())
  }

  @Test
  fun loadBannerAd_withEmptyServerParameters_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_GAME_ID)
    serverParameters.remove(UnityMediationAdapter.KEY_PLACEMENT_ID)
    mediationBannerAdConfiguration = initializeBannerAd()

    unityMediationAdapter.loadBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationBannerAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadBannerAd_withInvalidGameId_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_GAME_ID)
    mediationBannerAdConfiguration = initializeBannerAd()

    unityMediationAdapter.loadBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationBannerAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadBannerAd_withInvalidPlacementId_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_PLACEMENT_ID)
    mediationBannerAdConfiguration = initializeBannerAd()

    unityMediationAdapter.loadBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationBannerAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadBannerAd_withIncompatibleSize_failsWithAdError() {
    adSize = AdSize.MEDIUM_RECTANGLE
    mediationBannerAdConfiguration = initializeBannerAd()

    unityMediationAdapter.loadBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    val expectedAdError =
      AdError(
        ERROR_BANNER_SIZE_MISMATCH,
        "${ERROR_MSG_NO_MATCHING_AD_SIZE}${adSize}",
        ADAPTER_ERROR_DOMAIN,
      )
    assertThat(mediationBannerAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadBannerAd_withNonActivityContext_callsInitializeUnityAds() {
    mediationBannerAdConfiguration = initializeBannerAd(nonActivityContext)
    whenever(
      mediationUtils.findClosestSize(eq(nonActivityContext), eq(AdSize.BANNER), any())
    ) doReturn AdSize.BANNER

    unityMediationAdapter.loadBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    verify(unityInitializer).initializeUnityAds(any(), any(), any())
  }

  @Test
  fun loadBannerAd_withCorrectParameters_callsInitializeUnityAds() {
    mediationBannerAdConfiguration = initializeBannerAd()
    whenever(mediationUtils.findClosestSize(eq(activity), eq(AdSize.BANNER), any())) doReturn
      AdSize.BANNER

    unityMediationAdapter.loadBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    verify(unityInitializer).initializeUnityAds(any(), any(), any())
  }

  @Test
  fun loadBannerAd_withCorrectParametersAndInitFailure_callsOnLoadFailed() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(initializationError)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    mediationBannerAdConfiguration = initializeBannerAd()
    whenever(mediationUtils.findClosestSize(eq(activity), eq(AdSize.BANNER), any())) doReturn
      AdSize.BANNER
    val errorCode = getInitializationErrorCode(initializationError)
    val expectedAdError =
      AdError(
        errorCode,
        ERROR_MSG_INITIALIZATION_FAILED_FOR_GAME_ID.format(TEST_GAME_ID, TEST_ERROR_MESSAGE),
        SDK_ERROR_DOMAIN,
      )

    unityMediationAdapter.loadBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    assertThat(mediationBannerAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadBannerAd_withCorrectParametersAndInitSuccess_invokesBannerViewLoad() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    mediationBannerAdConfiguration = initializeBannerAd()
    whenever(mediationUtils.findClosestSize(eq(activity), eq(AdSize.BANNER), any())) doReturn
      AdSize.BANNER

    unityMediationAdapter.loadBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    val bannerConfigurationCaptor = argumentCaptor<BannerConfiguration>()
    verify(unityAdsLoader).loadBannerAd(bannerConfigurationCaptor.capture(), any())
    val bannerConfiguration = bannerConfigurationCaptor.firstValue
    assertThat(bannerConfiguration.placementId).isEqualTo(TEST_PLACEMENT_ID)
    assertThat(bannerConfiguration.bannerSize.width).isEqualTo(AdSize.BANNER.width)
    assertThat(bannerConfiguration.bannerSize.height).isEqualTo(AdSize.BANNER.height)
    assertThat(bannerConfiguration.adMarkup).isEqualTo("")
    assertThat(bannerConfiguration.extras)
      .containsExactly(UnityMediationAdapter.KEY_WATERMARK, "watermark")
    assertThat(bannerConfiguration.mediationInfo?.name).isEqualTo("admob")
  }

  @Test
  fun loadRtbBannerAd_withCorrectParametersAndInitSuccess_invokesBannerViewLoadWithBidResponse() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    mediationBannerAdConfiguration = initializeBannerAd(activity, "testBidResponse")

    unityMediationAdapter.loadRtbBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    val bannerConfigurationCaptor = argumentCaptor<BannerConfiguration>()
    verify(unityAdsLoader).loadBannerAd(bannerConfigurationCaptor.capture(), any())
    val bannerConfiguration = bannerConfigurationCaptor.firstValue
    assertThat(bannerConfiguration.extras)
      .containsExactly(UnityMediationAdapter.KEY_WATERMARK, "watermark")
    assertThat(bannerConfiguration.adMarkup).isEqualTo("testBidResponse")
  }

  @Test
  fun loadRtbBannerAd_evenForNonStandardUnityBannerSize_loads() {
    // Medium rectangle is a "non-standard" size for Unity Ads SDK.
    adSize = AdSize.MEDIUM_RECTANGLE
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    mediationBannerAdConfiguration = initializeBannerAd(activity, "testBidResponse")

    unityMediationAdapter.loadRtbBannerAd(
      mediationBannerAdConfiguration,
      mediationBannerAdLoadCallback,
    )

    val bannerConfigurationCaptor = argumentCaptor<BannerConfiguration>()
    verify(unityAdsLoader).loadBannerAd(bannerConfigurationCaptor.capture(), any())
    val bannerSize = bannerConfigurationCaptor.firstValue.bannerSize
    assertThat(bannerSize.width).isEqualTo(AdSize.MEDIUM_RECTANGLE.width)
    assertThat(bannerSize.height).isEqualTo(AdSize.MEDIUM_RECTANGLE.height)
  }

  private fun initializeBannerAd(context: Context, bidResponse: String) =
    MediationBannerAdConfiguration(
      context,
      bidResponse,
      serverParameters,
      /*mediationExtras=*/ Bundle(),
      /*isTesting=*/ true,
      /*location=*/ null,
      RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED,
      RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED,
      /*maxAdContentRating=*/ "",
      adSize,
      /*watermark=*/ "watermark",
    )

  private fun initializeBannerAd(context: Context) = initializeBannerAd(context, bidResponse = "")

  private fun initializeBannerAd() = initializeBannerAd(activity)

  @Test
  fun loadInterstitialAd_withEmptyServerParameters_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_GAME_ID)
    serverParameters.remove(UnityMediationAdapter.KEY_PLACEMENT_ID)
    initializeInterstitialAd()

    unityMediationAdapter.loadInterstitialAd(
      mediationInterstitialAdConfiguration,
      mediationInterstitialAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationInterstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadInterstitialAd_withInvalidGameId_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_GAME_ID)
    initializeInterstitialAd()

    unityMediationAdapter.loadInterstitialAd(
      mediationInterstitialAdConfiguration,
      mediationInterstitialAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationInterstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadInterstitialAd_withInvalidPlacementId_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_PLACEMENT_ID)
    initializeInterstitialAd()

    unityMediationAdapter.loadInterstitialAd(
      mediationInterstitialAdConfiguration,
      mediationInterstitialAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationInterstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadInterstitialAd_withCorrectParameters_invokesInitializeUnityAds() {
    initializeInterstitialAd()

    unityMediationAdapter.loadInterstitialAd(
      mediationInterstitialAdConfiguration,
      mediationInterstitialAdLoadCallback,
    )

    verify(unityInitializer).initializeUnityAds(any(), any(), any())
  }

  @Test
  fun loadInterstitialAd_evenWithNonActivityContext_invokesInitializeUnityAds() {
    initializeInterstitialAd(ApplicationProvider.getApplicationContext())

    unityMediationAdapter.loadInterstitialAd(
      mediationInterstitialAdConfiguration,
      mediationInterstitialAdLoadCallback,
    )

    verify(unityInitializer).initializeUnityAds(any(), any(), any())
  }

  @Test
  fun loadInterstitialAd_withCorrectParametersAndInitFailure_callsOnLoadFailed() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(initializationError)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    initializeInterstitialAd()
    val errorCode = getInitializationErrorCode(initializationError)
    val expectedAdError =
      AdError(
        errorCode,
        ERROR_MSG_INTERSTITIAL_INITIALIZATION_FAILED.format(TEST_GAME_ID, TEST_ERROR_MESSAGE),
        SDK_ERROR_DOMAIN,
      )

    unityMediationAdapter.loadInterstitialAd(
      mediationInterstitialAdConfiguration,
      mediationInterstitialAdLoadCallback,
    )

    assertThat(mediationInterstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadInterstitialAd_withCorrectParametersAndInitSuccess_invokesUnityAdsLoad() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    initializeInterstitialAd()

    unityMediationAdapter.loadInterstitialAd(
      mediationInterstitialAdConfiguration,
      mediationInterstitialAdLoadCallback,
    )

    val loadConfigurationCaptor = argumentCaptor<LoadConfiguration>()
    verify(unityAdsLoader).loadInterstitialAd(loadConfigurationCaptor.capture(), any())
    assertThat(loadConfigurationCaptor.firstValue.placementId).isEqualTo(TEST_PLACEMENT_ID)
    assertThat(loadConfigurationCaptor.firstValue.adMarkup).isEqualTo("")
  }

  @Test
  fun loadRtbInterstitialAd_withCorrectParametersAndInitSuccess_invokesUnityAdsLoad() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    initializeInterstitialAd(activity, "testBidToken")

    unityMediationAdapter.loadRtbInterstitialAd(
      mediationInterstitialAdConfiguration,
      mediationInterstitialAdLoadCallback,
    )

    val loadConfigurationCaptor = argumentCaptor<LoadConfiguration>()
    verify(unityAdsLoader).loadInterstitialAd(loadConfigurationCaptor.capture(), any())
    assertThat(loadConfigurationCaptor.firstValue.adMarkup).isEqualTo("testBidToken")
  }

  private fun initializeInterstitialAd(context: Context, bidToken: String) {
    mediationInterstitialAdConfiguration =
      MediationInterstitialAdConfiguration(
        context,
        bidToken,
        serverParameters,
        /*mediationExtras=*/ Bundle(),
        /*isTesting=*/ true,
        /*location=*/ null,
        RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED,
        RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED,
        /*maxAdContentRating=*/ "",
        /*watermark=*/ "watermark",
      )
  }

  private fun initializeInterstitialAd(context: Context) {
    initializeInterstitialAd(context, bidToken = "")
  }

  private fun initializeInterstitialAd() {
    initializeInterstitialAd(activity)
  }

  @Test
  fun loadRewardedAd_withEmptyServerParameters_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_GAME_ID)
    serverParameters.remove(UnityMediationAdapter.KEY_PLACEMENT_ID)
    initializeRewardedAd()

    unityMediationAdapter.loadRewardedAd(
      mediationRewardedAdConfiguration,
      mediationRewardedAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationRewardedAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadRewardedAd_withInvalidGameId_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_GAME_ID)
    initializeRewardedAd()

    unityMediationAdapter.loadRewardedAd(
      mediationRewardedAdConfiguration,
      mediationRewardedAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationRewardedAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadRewardedAd_withInvalidPlacementId_failsWithAdError() {
    serverParameters.remove(UnityMediationAdapter.KEY_PLACEMENT_ID)
    initializeRewardedAd()

    unityMediationAdapter.loadRewardedAd(
      mediationRewardedAdConfiguration,
      mediationRewardedAdLoadCallback,
    )

    val expectedAdError =
      AdError(ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN)
    assertThat(mediationRewardedAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadRewardedAd_withCorrectParameters_invokesInitializeUnityAds() {
    initializeRewardedAd()

    unityMediationAdapter.loadRewardedAd(
      mediationRewardedAdConfiguration,
      mediationRewardedAdLoadCallback,
    )

    verify(unityInitializer).initializeUnityAds(any(), any(), any())
  }

  @Test
  fun loadRewardedAd_evenWithNonActivityContext_invokesInitializeUnityAds() {
    initializeRewardedAd(ApplicationProvider.getApplicationContext())

    unityMediationAdapter.loadRewardedAd(
      mediationRewardedAdConfiguration,
      mediationRewardedAdLoadCallback,
    )

    verify(unityInitializer).initializeUnityAds(any(), any(), any())
  }

  @Test
  fun loadRewardedAd_withCorrectParametersAndInitFailure_callsOnLoadFailed() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(initializationError)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    initializeRewardedAd()
    val errorCode = getInitializationErrorCode(initializationError)
    val expectedAdError =
      AdError(
        errorCode,
        ERROR_MSG_INTERSTITIAL_INITIALIZATION_FAILED.format(TEST_GAME_ID, TEST_ERROR_MESSAGE),
        SDK_ERROR_DOMAIN,
      )

    unityMediationAdapter.loadRewardedAd(
      mediationRewardedAdConfiguration,
      mediationRewardedAdLoadCallback,
    )

    assertThat(mediationRewardedAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun loadRewardedAd_withCorrectParametersAndInitSuccess_invokesUnityAdsLoad() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    initializeRewardedAd()

    unityMediationAdapter.loadRewardedAd(
      mediationRewardedAdConfiguration,
      mediationRewardedAdLoadCallback,
    )

    val loadConfigurationCaptor = argumentCaptor<LoadConfiguration>()
    verify(unityAdsLoader).loadRewardedAd(loadConfigurationCaptor.capture(), any())
    assertThat(loadConfigurationCaptor.firstValue.placementId).isEqualTo(TEST_PLACEMENT_ID)
    assertThat(loadConfigurationCaptor.firstValue.adMarkup).isEqualTo("")
  }

  @Test
  fun loadRtbRewardedAd_withCorrectParametersAndInitSuccess_invokesUnityAdsLoad() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    initializeRewardedAd(activity, "testBidToken")

    unityMediationAdapter.loadRtbRewardedAd(
      mediationRewardedAdConfiguration,
      mediationRewardedAdLoadCallback,
    )

    val loadConfigurationCaptor = argumentCaptor<LoadConfiguration>()
    verify(unityAdsLoader).loadRewardedAd(loadConfigurationCaptor.capture(), any())
    assertThat(loadConfigurationCaptor.firstValue.adMarkup).isEqualTo("testBidToken")
  }

  private fun initializeRewardedAd(context: Context, bidToken: String) {
    mediationRewardedAdConfiguration =
      MediationRewardedAdConfiguration(
        context,
        bidToken,
        serverParameters,
        /*mediationExtras=*/ Bundle(),
        /*isTesting=*/ true,
        /*location=*/ null,
        RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED,
        RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED,
        /*maxAdContentRating=*/ "",
        /*watermark=*/ "watermark",
      )
  }

  private fun initializeRewardedAd(context: Context) {
    initializeRewardedAd(context, bidToken = "")
  }

  private fun initializeRewardedAd() {
    initializeRewardedAd(activity)
  }

  companion object {
    const val TEST_ERROR_MESSAGE = "Test Error Message"
    const val TEST_GAME_ID = "gameId"
    const val TEST_PLACEMENT_ID = "placementId"
    const val TEST_TOKEN = "test_token"
    const val TEST_UNITY_INIT_ERROR_CODE = 52000
  }
}
