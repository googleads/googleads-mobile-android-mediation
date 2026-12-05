package com.google.ads.mediation.unity

import android.app.Activity
import androidx.core.os.bundleOf
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.ads.mediation.adaptertestkit.FakeMediationAdLoadCallback
import com.google.ads.mediation.adaptertestkit.FakeMediationRewardedAdCallback
import com.google.ads.mediation.adaptertestkit.assertThat
import com.google.ads.mediation.unity.UnityAdsAdapterUtils.getLoadErrorCode
import com.google.ads.mediation.unity.UnityAdsAdapterUtils.getShowErrorCode
import com.google.ads.mediation.unity.UnityMediationAdapter.SDK_ERROR_DOMAIN
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.mediation.MediationRewardedAd
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration
import com.google.common.truth.Truth.assertThat
import com.unity3d.ads.InitializationListener
import com.unity3d.ads.LoadConfiguration
import com.unity3d.ads.RewardedAd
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
import org.mockito.kotlin.never
import org.mockito.kotlin.spy
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.robolectric.Robolectric

@RunWith(AndroidJUnit4::class)
class UnityRewardedAdTest {

  // Subject of tests
  private lateinit var unityRewardedAd: UnityRewardedAd

  private val activity: Activity = Robolectric.buildActivity(Activity::class.java).get()
  private val rewardedAdConfiguration: MediationRewardedAdConfiguration = mock {
    on { watermark } doReturn TEST_WATERMARK
  }
  private val rewardedAdCallback = FakeMediationRewardedAdCallback()
  private val rewardedAdLoadCallback =
    FakeMediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback>(
      rewardedAdCallback
    )
  private val unityAdsLoader: UnityAdsLoader = mock()
  private val unityInitializer: UnityInitializer = spy(UnityInitializer.getInstance())
  private val unityRewardedAdObject: RewardedAd = mock()

  @Before
  fun setUp() {
    unityRewardedAd =
      UnityRewardedAd(
        rewardedAdConfiguration,
        rewardedAdLoadCallback,
        unityInitializer,
        unityAdsLoader,
      )
  }

  @Test
  fun onAdLoaded_withAd_invokesOnSuccess() {
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    assertThat(rewardedAdLoadCallback).hasSucceededWith(unityRewardedAd)
  }

  @Test
  fun onAdLoaded_withError_invokesOnFailure() {
    val unityAdsError = unityAdsError(UNITY_ERROR_CODE_NO_FILL, TEST_ERROR_MESSAGE)
    val expectedAdError =
      AdError(getLoadErrorCode(unityAdsError), TEST_ERROR_MESSAGE, SDK_ERROR_DOMAIN)

    unityRewardedAd.unityLoadListener.onAdLoaded(null, unityAdsError)

    assertThat(rewardedAdLoadCallback).hasFailedWith(expectedAdError)
  }

  @Test
  fun onStarted_invokesOnAdOpenedReportAdImpressionAndOnVideoStart() {
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    unityRewardedAd.unityShowListener.onStarted(unityRewardedAdObject)

    assertThat(rewardedAdCallback.isOpened).isTrue()
    assertThat(rewardedAdCallback.isImpressionReported).isTrue()
    assertThat(rewardedAdCallback.isVideoStarted).isTrue()
  }

  @Test
  fun onStarted_withNullAdCallback_doesNotInvokeAnyCallbackMethod() {
    unityRewardedAd.unityShowListener.onStarted(unityRewardedAdObject)

    assertThat(rewardedAdCallback.isOpened).isFalse()
    assertThat(rewardedAdCallback.isImpressionReported).isFalse()
    assertThat(rewardedAdCallback.isVideoStarted).isFalse()
  }

  @Test
  fun onClicked_invokesReportAdClicked() {
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    unityRewardedAd.unityShowListener.onClicked(unityRewardedAdObject)

    assertThat(rewardedAdCallback.isClicked).isTrue()
  }

  @Test
  fun onClicked_withNullAdCallback_doesNotInvokeReportAdClicked() {
    unityRewardedAd.unityShowListener.onClicked(unityRewardedAdObject)

    assertThat(rewardedAdCallback.isClicked).isFalse()
  }

  @Test
  fun onRewarded_doesNotInvokeOnUserEarnedReward() {
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    unityRewardedAd.unityShowListener.onRewarded(unityRewardedAdObject)

    assertThat(rewardedAdCallback.isUserEarnedReward).isFalse()
  }

  @Test
  fun onCompleted_withStateCompleted_invokesOnVideoCompleteOnUserEarnedRewardAndOnAdClosed() {
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    unityRewardedAd.unityShowListener.onCompleted(unityRewardedAdObject, ShowFinishState.COMPLETED)

    assertThat(rewardedAdCallback.isVideoCompleted).isTrue()
    assertThat(rewardedAdCallback.isUserEarnedReward).isTrue()
    assertThat(rewardedAdCallback.isClosed).isTrue()
  }

  @Test
  fun onCompleted_withStateSkipped_invokesOnlyOnAdClosed() {
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    unityRewardedAd.unityShowListener.onCompleted(unityRewardedAdObject, ShowFinishState.SKIPPED)

    assertThat(rewardedAdCallback.isVideoCompleted).isFalse()
    assertThat(rewardedAdCallback.isUserEarnedReward).isFalse()
    assertThat(rewardedAdCallback.isClosed).isTrue()
  }

  @Test
  fun onCompleted_withNullAdCallback_doesNotInvokeAnyCallbackMethod() {
    unityRewardedAd.unityShowListener.onCompleted(unityRewardedAdObject, ShowFinishState.COMPLETED)

    assertThat(rewardedAdCallback.isVideoCompleted).isFalse()
    assertThat(rewardedAdCallback.isUserEarnedReward).isFalse()
    assertThat(rewardedAdCallback.isClosed).isFalse()
  }

  @Test
  fun onFailed_invokesOnAdFailedToShow() {
    val unityAdsError = unityAdsError(UNITY_ERROR_CODE_SHOW_INTERNAL, TEST_ERROR_MESSAGE)
    val expectedAdError =
      AdError(getShowErrorCode(unityAdsError), TEST_ERROR_MESSAGE, SDK_ERROR_DOMAIN)
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    unityRewardedAd.unityShowListener.onFailed(unityRewardedAdObject, unityAdsError)

    assertThat(rewardedAdCallback.isFailedToShow).isTrue()
    assertThat(rewardedAdCallback.adFailedToShowError).isEqualTo(expectedAdError)
  }

  @Test
  fun onFailed_withNullAdCallback_doesNotInvokeOnAdFailedToShow() {
    unityRewardedAd.unityShowListener.onFailed(
      unityRewardedAdObject,
      unityAdsError(UNITY_ERROR_CODE_SHOW_INTERNAL, TEST_ERROR_MESSAGE),
    )

    assertThat(rewardedAdCallback.isFailedToShow).isFalse()
  }

  @Test
  fun showAd_withNonActivityContext_showsWithNullActivity() {
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    unityRewardedAd.showAd(ApplicationProvider.getApplicationContext())

    verify(unityRewardedAdObject).show(isNull(), any(), eq(unityRewardedAd.unityShowListener))
  }

  @Test
  fun loadAd_thenShowAd_loadsWithPlacementAndShowsWithWatermark() {
    mockInitializationSuccess()
    unityRewardedAd.loadAd(rewardedAdConfiguration)
    val loadConfigurationCaptor = argumentCaptor<LoadConfiguration>()
    verify(unityAdsLoader)
      .loadRewardedAd(loadConfigurationCaptor.capture(), eq(unityRewardedAd.unityLoadListener))
    assertThat(loadConfigurationCaptor.firstValue.placementId).isEqualTo(TEST_PLACEMENT_ID)
    assertThat(loadConfigurationCaptor.firstValue.adMarkup).isEqualTo(TEST_BID_RESPONSE)
    assertThat(loadConfigurationCaptor.firstValue.mediationInfo?.name).isEqualTo("admob")
    unityRewardedAd.unityLoadListener.onAdLoaded(unityRewardedAdObject, null)

    unityRewardedAd.showAd(activity)

    val showConfigurationCaptor = argumentCaptor<ShowConfiguration>()
    verify(unityRewardedAdObject)
      .show(
        eq(activity),
        showConfigurationCaptor.capture(),
        eq(unityRewardedAd.unityShowListener),
      )
    assertThat(showConfigurationCaptor.firstValue.extras)
      .containsExactly(UnityMediationAdapter.KEY_WATERMARK, TEST_WATERMARK)
  }

  @Test
  fun showAd_afterLoadFailure_doesNotShow() {
    mockInitializationSuccess()
    unityRewardedAd.loadAd(rewardedAdConfiguration)
    unityRewardedAd.unityLoadListener.onAdLoaded(
      null,
      unityAdsError(UNITY_ERROR_CODE_NO_FILL, TEST_ERROR_MESSAGE),
    )

    unityRewardedAd.showAd(activity)

    verify(unityRewardedAdObject, never()).show(any(), any(), any())
    assertThat(rewardedAdCallback.isFailedToShow).isFalse()
  }

  private fun mockInitializationSuccess() {
    doAnswer { invocation ->
        val args = invocation.arguments
        (args[2] as InitializationListener).onInitializationComplete(null)
      }
      .whenever(unityInitializer)
      .initializeUnityAds(any(), any(), any())
    whenever(rewardedAdConfiguration.serverParameters) doReturn
      bundleOf(
        UnityMediationAdapter.KEY_PLACEMENT_ID to TEST_PLACEMENT_ID,
        UnityMediationAdapter.KEY_GAME_ID to TEST_GAME_ID,
      )
    whenever(rewardedAdConfiguration.context) doReturn activity
    whenever(rewardedAdConfiguration.bidResponse) doReturn TEST_BID_RESPONSE
  }

  companion object {
    private const val TEST_PLACEMENT_ID = "test_placement_id"
    private const val TEST_GAME_ID = "test_game_id"
    private const val TEST_ERROR_MESSAGE = "test_error_message"
    private const val TEST_WATERMARK = "test_watermark"
    private const val TEST_BID_RESPONSE = "test_bid_response"
    private const val UNITY_ERROR_CODE_NO_FILL = 52100
    private const val UNITY_ERROR_CODE_SHOW_INTERNAL = 52202
  }
}
