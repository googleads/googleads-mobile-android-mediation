package com.google.ads.mediation.unity

import android.app.Activity
import androidx.core.os.bundleOf
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.ads.mediation.adaptertestkit.FakeMediationAdLoadCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationInterstitialAdCallback
import com.google.ads.mediation.adaptertestkit.assertThat
import com.google.ads.mediation.unity.UnityAdsAdapterUtils.getLoadErrorCode
import com.google.ads.mediation.unity.UnityAdsAdapterUtils.getShowErrorCode
import com.google.ads.mediation.unity.UnityMediationAdapter.SDK_ERROR_DOMAIN
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.mediation.MediationInterstitialAd
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration
import com.google.common.truth.Truth.assertThat
import com.unity3d.ads.InitializationListener
import com.unity3d.ads.InterstitialAd
import com.unity3d.ads.LoadConfiguration
import com.unity3d.ads.ShowConfiguration
import com.unity3d.ads.ShowFinishState
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.any
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.eq
import org.mockito.kotlin.isNull
import org.mockito.kotlin.mock
import org.mockito.kotlin.spy
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.robolectric.Robolectric

@RunWith(AndroidJUnit4::class)
class UnityInterstitialAdTest {

  // Subject of tests
  private lateinit var unityInterstitialAd: UnityInterstitialAd

  private val activity: Activity = Robolectric.buildActivity(Activity::class.java).get()
  private val interstitialAdConfiguration: MediationInterstitialAdConfiguration = mock {
    on { watermark } doReturn TEST_WATERMARK
  }
  private val interstitialAdCallback = FakeMediationInterstitialAdCallback()
  private val interstitialAdLoadCallback =
    FakeMediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback>(
      interstitialAdCallback
    )
  private val unityAdsLoader: UnityAdsLoader = mock()
  private val unityInitializer: UnityInitializer = spy(UnityInitializer.getInstance())
  private val unityInterstitialAdObject: InterstitialAd = mock()

  @Before
  fun setUp() {
    unityInterstitialAd =
      UnityInterstitialAd(
        interstitialAdConfiguration,
        interstitialAdLoadCallback,
        unityInitializer,
        unityAdsLoader,
      )
  }

  @Test
  fun onAdLoaded_withAd_invokesOnSuccess() {
    unityInterstitialAd.onAdLoaded(unityInterstitialAdObject, null)

    assertThat(interstitialAdLoadCallback).hasSucceededWith(unityInterstitialAd)
  }

  @Test
  fun onAdLoaded_withError_invokesOnFailure() {
    val unityAdsError = unityAdsError(UNITY_ERROR_CODE_NO_FILL, ERROR_MESSAGE)

    unityInterstitialAd.onAdLoaded(null, unityAdsError)

    val expectedAdError =
      AdError(getLoadErrorCode(unityAdsError), ERROR_MESSAGE, SDK_ERROR_DOMAIN)
    assertThat(interstitialAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun onStarted_invokesOnAdOpenedAndReportsAdImpression() {
    unityInterstitialAd.onAdLoaded(unityInterstitialAdObject, null)

    unityInterstitialAd.onStarted(unityInterstitialAdObject)

    assertThat(interstitialAdCallback.isOpened).isTrue()
    assertThat(interstitialAdCallback.isImpressionReported).isTrue()
  }

  @Test
  fun onClicked_invokesReportAdClickedAndOnAdLeftApplication() {
    unityInterstitialAd.onAdLoaded(unityInterstitialAdObject, null)

    unityInterstitialAd.onClicked(unityInterstitialAdObject)

    assertThat(interstitialAdCallback.isClicked).isTrue()
    assertThat(interstitialAdCallback.isLeftApplication).isTrue()
  }

  @Test
  fun onCompleted_invokesOnAdClosed() {
    unityInterstitialAd.onAdLoaded(unityInterstitialAdObject, null)

    unityInterstitialAd.onCompleted(unityInterstitialAdObject, ShowFinishState.COMPLETED)

    assertThat(interstitialAdCallback.isClosed).isTrue()
  }

  @Test
  fun onFailed_invokesOnAdFailedToShow() {
    val unityAdsError = unityAdsError(UNITY_ERROR_CODE_SHOW_INTERNAL, ERROR_MESSAGE)
    unityInterstitialAd.onAdLoaded(unityInterstitialAdObject, null)

    unityInterstitialAd.onFailed(unityInterstitialAdObject, unityAdsError)

    val expectedAdError =
      AdError(getShowErrorCode(unityAdsError), ERROR_MESSAGE, SDK_ERROR_DOMAIN)
    assertThat(interstitialAdCallback.isFailedToShow).isTrue()
    assertThat(interstitialAdCallback.adFailedToShowError).isEqualTo(expectedAdError)
  }

  @Test
  fun showAd_withNonActivityContext_showsWithNullActivity() {
    unityInterstitialAd.onAdLoaded(unityInterstitialAdObject, null)

    unityInterstitialAd.showAd(ApplicationProvider.getApplicationContext())

    verify(unityInterstitialAdObject).show(isNull(), any(), eq(unityInterstitialAd))
  }

  @Test
  fun showAd_beforeLoad_doesNotShow() {
    unityInterstitialAd.showAd(activity)

    // The ad callback is only available after a successful load, so nothing is forwarded.
    assertThat(interstitialAdCallback.isFailedToShow).isFalse()
  }

  @Test
  fun loadAd_thenShowAd_loadsWithPlacementAndShowsWithWatermark() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    whenever(interstitialAdConfiguration.serverParameters) doReturn
      bundleOf(
        UnityMediationAdapter.KEY_PLACEMENT_ID to PLACEMENT_ID,
        UnityMediationAdapter.KEY_GAME_ID to TEST_GAME_ID,
      )
    whenever(interstitialAdConfiguration.context) doReturn activity
    whenever(interstitialAdConfiguration.bidResponse) doReturn TEST_BID_RESPONSE
    unityInterstitialAd.loadAd(interstitialAdConfiguration)
    val loadConfigurationCaptor = argumentCaptor<LoadConfiguration>()
    verify(unityAdsLoader).loadInterstitialAd(loadConfigurationCaptor.capture(), eq(unityInterstitialAd))
    assertThat(loadConfigurationCaptor.firstValue.placementId).isEqualTo(PLACEMENT_ID)
    assertThat(loadConfigurationCaptor.firstValue.adMarkup).isEqualTo(TEST_BID_RESPONSE)
    assertThat(loadConfigurationCaptor.firstValue.mediationInfo?.name).isEqualTo("admob")
    unityInterstitialAd.onAdLoaded(unityInterstitialAdObject, null)

    unityInterstitialAd.showAd(activity)

    val showConfigurationCaptor = argumentCaptor<ShowConfiguration>()
    verify(unityInterstitialAdObject)
      .show(eq(activity), showConfigurationCaptor.capture(), eq(unityInterstitialAd))
    assertThat(showConfigurationCaptor.firstValue.extras)
      .containsExactly(UnityMediationAdapter.KEY_WATERMARK, TEST_WATERMARK)
  }

  companion object {
    private const val PLACEMENT_ID = "test_placement_id"
    private const val TEST_GAME_ID = "test_game_id"
    private const val TEST_WATERMARK = "test_watermark"
    private const val TEST_BID_RESPONSE = "test_bid_response"
    private const val ERROR_MESSAGE = "test_error_message"
    private const val UNITY_ERROR_CODE_NO_FILL = 52100
    private const val UNITY_ERROR_CODE_SHOW_INTERNAL = 52202
  }
}
