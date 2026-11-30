package com.google.ads.mediation.unity

import android.app.Activity
import android.view.View
import androidx.core.os.bundleOf
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.ads.mediation.adaptertestkit.FakeMediationAdLoadCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationBannerAdCallback
import com.google.ads.mediation.adaptertestkit.assertThat
import com.google.ads.mediation.unity.UnityAdsAdapterUtils.getBannerErrorCode
import com.google.ads.mediation.unity.UnityMediationAdapter.SDK_ERROR_DOMAIN
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.mediation.MediationBannerAd
import com.google.android.gms.ads.mediation.MediationBannerAdCallback
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration
import com.google.common.truth.Truth.assertThat
import com.unity3d.ads.BannerAd
import com.unity3d.ads.InitializationListener
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.any
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.eq
import org.mockito.kotlin.mock
import org.mockito.kotlin.spy
import org.mockito.kotlin.whenever
import org.robolectric.Robolectric

@RunWith(AndroidJUnit4::class)
class UnityMediationBannerAdTest {
  // Subject of tests
  private lateinit var unityMediationBannerAd: UnityMediationBannerAd

  private val activity: Activity = Robolectric.buildActivity(Activity::class.java).get()
  private val bannerView = View(activity)
  private val bannerAd: BannerAd = mock { on { view } doReturn bannerView }
  private val bannerAdConfiguration: MediationBannerAdConfiguration = mock()
  private val bannerAdCallback = FakeMediationBannerAdCallback()
  private val bannerAdLoadCallback =
    FakeMediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback>(bannerAdCallback)
  private val adSize: AdSize = AdSize.BANNER
  private val unityAdsLoader: UnityAdsLoader = mock()
  private val unityInitializer: UnityInitializer = spy(UnityInitializer.getInstance())
  private val mediationUtils: MediationUtilsWrapper = mock()

  @Before
  fun setUp() {
    whenever(mediationUtils.findClosestSize(eq(activity), eq(AdSize.BANNER), any())) doReturn
      AdSize.BANNER
    unityMediationBannerAd =
      UnityMediationBannerAd(bannerAdLoadCallback, unityInitializer, unityAdsLoader)
  }

  @Test
  fun getView_returnsBannerAdView() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    whenever(unityAdsLoader.loadBannerAd(any(), any())) doAnswer
      {
        unityMediationBannerAd.onAdLoaded(bannerAd, null)
      }
    whenever(bannerAdConfiguration.serverParameters) doReturn
      bundleOf(
        UnityMediationAdapter.KEY_PLACEMENT_ID to TEST_PLACEMENT_ID,
        UnityMediationAdapter.KEY_GAME_ID to TEST_GAME_ID,
      )
    whenever(bannerAdConfiguration.context) doReturn activity
    whenever(bannerAdConfiguration.adSize) doReturn adSize
    unityMediationBannerAd.loadAd(bannerAdConfiguration, mediationUtils)

    val actualBannerView = unityMediationBannerAd.getView()

    assertThat(actualBannerView).isEqualTo(bannerView)
  }

  @Test
  fun onAdLoaded_withAd_invokesOnSuccess() {
    unityMediationBannerAd.onAdLoaded(bannerAd, null)

    assertThat(bannerAdLoadCallback).hasSucceededWith(unityMediationBannerAd)
  }

  @Test
  fun onClicked_invokesReportAdClickedAndOnAdOpened() {
    // Simulate a successful Banner load to instantiate bannerAdCallback
    unityMediationBannerAd.onAdLoaded(bannerAd, null)

    unityMediationBannerAd.onClicked(bannerAd)

    assertThat(bannerAdCallback.isClicked).isTrue()
    assertThat(bannerAdCallback.isOpened).isTrue()
  }

  @Test
  fun onAdLoaded_withError_invokesOnFailure() {
    val unityAdsError = unityAdsError(UNITY_ERROR_CODE_NO_FILL, ERROR_MESSAGE)

    unityMediationBannerAd.onAdLoaded(null, unityAdsError)

    val expectedAdError =
      AdError(getBannerErrorCode(unityAdsError), ERROR_MESSAGE, SDK_ERROR_DOMAIN)
    assertThat(bannerAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun onImpression_invokesReportAdImpression() {
    // Simulate a successful Banner load to instantiate bannerAdCallback
    unityMediationBannerAd.onAdLoaded(bannerAd, null)

    unityMediationBannerAd.onImpression(bannerAd)

    assertThat(bannerAdCallback.isImpressionReported).isTrue()
  }

  @Test
  fun onFailedToShow_doesNotInvokeAnyCallbackMethod() {
    unityMediationBannerAd.onAdLoaded(bannerAd, null)

    unityMediationBannerAd.onFailedToShow(bannerAd, unityAdsError(52202, ERROR_MESSAGE))

    assertThat(bannerAdCallback.isClicked).isFalse()
    assertThat(bannerAdCallback.isImpressionReported).isFalse()
  }

  companion object {
    private const val TEST_PLACEMENT_ID = "test_placement_id"
    private const val TEST_GAME_ID = "test_game_id"
    private const val ERROR_MESSAGE = "test_error_message"
    private const val UNITY_ERROR_CODE_NO_FILL = 52100
  }
}
