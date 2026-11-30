// Copyright 2020 Google LLC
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

package com.google.ads.mediation.unity;

import static com.google.ads.mediation.unity.UnityAdsAdapterUtils.createInitializationError;
import static com.google.ads.mediation.unity.UnityAdsAdapterUtils.createLoadError;
import static com.google.ads.mediation.unity.UnityAdsAdapterUtils.createShowError;
import static com.google.ads.mediation.unity.UnityMediationAdapter.ADAPTER_ERROR_DOMAIN;
import static com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_AD_NOT_READY;
import static com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
import static com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_MSG_MISSING_PARAMETERS;
import static com.google.ads.mediation.unity.UnityMediationAdapter.TAG;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.RewardedAd;
import com.unity3d.ads.RewardedShowListener;
import com.unity3d.ads.ShowFinishState;
import com.unity3d.ads.UnityAdsError;

/**
 * The {@link UnityRewardedAd} is used to load Unity Rewarded ads and mediate the callbacks between
 * Google Mobile Ads SDK and Unity Ads SDK.
 *
 * <p><b>Note:</b> This class is not thread-safe.
 */
public class UnityRewardedAd implements MediationRewardedAd {

  /**
   * Mediation rewarded video ad listener used to forward ad load status to the Google Mobile Ads
   * SDK.
   */
  private final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback>
      mediationAdLoadCallback;

  private final UnityInitializer unityInitializer;

  private final UnityAdsLoader unityAdsLoader;

  /**
   * Mediation rewarded video ad listener used to forward rewarded ad events to the Google Mobile
   * Ads SDK.
   */
  @Nullable private MediationRewardedAdCallback mediationRewardedAdCallback;

  /** Placement ID used to determine what type of ad to load. */
  @Nullable private String placementId;

  /** The loaded Unity Ads rewarded ad. */
  @Nullable private RewardedAd rewardedAd;

  private final String watermark;

  /** Load listener for the Unity Ads rewarded ad. */
  @VisibleForTesting
  final LoadListener<RewardedAd> unityLoadListener =
      new LoadListener<RewardedAd>() {
        @Override
        public void onAdLoaded(@Nullable RewardedAd unityAd, @Nullable UnityAdsError error) {
          if (unityAd == null || error != null) {
            AdError adError =
                error != null
                    ? createLoadError(error, error.getMessage())
                    : new AdError(
                        ERROR_AD_NOT_READY,
                        "Unity Ads returned no rewarded ad.",
                        ADAPTER_ERROR_DOMAIN);
            Log.w(TAG, adError.toString());
            mediationAdLoadCallback.onFailure(adError);
            return;
          }

          String logMessage =
              String.format(
                  "Unity Ads rewarded ad successfully loaded placement ID: %s", placementId);
          Log.d(TAG, logMessage);
          rewardedAd = unityAd;
          mediationRewardedAdCallback = mediationAdLoadCallback.onSuccess(UnityRewardedAd.this);
        }
      };

  public UnityRewardedAd(
      @NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration,
      @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> callback,
      @NonNull UnityInitializer unityInitializer,
      @NonNull UnityAdsLoader unityAdsLoader) {
    watermark = mediationRewardedAdConfiguration.getWatermark();
    this.mediationAdLoadCallback = callback;
    this.unityInitializer = unityInitializer;
    this.unityAdsLoader = unityAdsLoader;
  }

  /** Loads a rewarded ad. */
  public void loadAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
    Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
    final String gameId = serverParameters.getString(UnityMediationAdapter.KEY_GAME_ID);
    final String placementId = serverParameters.getString(UnityMediationAdapter.KEY_PLACEMENT_ID);
    if (!UnityAdsAdapterUtils.areValidIds(gameId, placementId)) {
      AdError adError =
          new AdError(
              ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN);
      Log.w(TAG, adError.toString());
      mediationAdLoadCallback.onFailure(adError);
      return;
    }
    this.placementId = placementId;
    final String adMarkup = mediationRewardedAdConfiguration.getBidResponse();

    // The ad is loaded in the UnityAdsInitializationListener after initializing of the Unity Ads
    // SDK.
    unityInitializer.initializeUnityAds(
        mediationRewardedAdConfiguration.getContext(),
        gameId,
        new UnityAdsInitializationListener(gameId, placementId, adMarkup));
  }

  @Override
  public void showAd(@NonNull Context context) {
    if (rewardedAd == null) {
      AdError adError =
          new AdError(
              ERROR_AD_NOT_READY,
              "Unity Ads received call to show before successfully loading an ad.",
              ADAPTER_ERROR_DOMAIN);
      Log.w(TAG, adError.toString());
      if (mediationRewardedAdCallback != null) {
        mediationRewardedAdCallback.onAdFailedToShow(adError);
      }
      return;
    }

    Activity activity = context instanceof Activity ? (Activity) context : null;
    rewardedAd.show(
        activity, UnityAdsAdapterUtils.createShowConfiguration(watermark), unityShowListener);
  }

  /** Show listener for the Unity Ads rewarded ad. */
  @VisibleForTesting
  final RewardedShowListener unityShowListener =
      new RewardedShowListener() {
        @Override
        public void onStarted(@NonNull RewardedAd unityAd) {
          // Unity Ads video ad started playing. Send Video Started event if this is a rewarded
          // video.
          if (mediationRewardedAdCallback == null) {
            return;
          }
          mediationRewardedAdCallback.onAdOpened();
          mediationRewardedAdCallback.reportAdImpression();
          mediationRewardedAdCallback.onVideoStart();
        }

        @Override
        public void onClicked(@NonNull RewardedAd unityAd) {
          // Unity Ads ad clicked.
          if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdClicked();
          }
        }

        @Override
        public void onRewarded(@NonNull RewardedAd unityAd) {
          // The reward is granted in onCompleted() when the ad was watched completely.
          Log.d(TAG, "Unity Ads rewarded ad granted a reward for placement ID: " + placementId);
        }

        @Override
        public void onCompleted(@NonNull RewardedAd unityAd, @NonNull ShowFinishState state) {
          // Unity Ads ad closed.
          // Reward is provided only if the ad is watched completely.
          if (mediationRewardedAdCallback == null) {
            return;
          }
          if (state == ShowFinishState.COMPLETED) {
            mediationRewardedAdCallback.onVideoComplete();
            mediationRewardedAdCallback.onUserEarnedReward();
          }
          mediationRewardedAdCallback.onAdClosed();
        }

        @Override
        public void onFailed(@NonNull RewardedAd unityAd, @NonNull UnityAdsError error) {
          // Unity Ads ad failed to show.
          if (mediationRewardedAdCallback != null) {
            AdError adError = createShowError(error, error.getMessage());
            mediationRewardedAdCallback.onAdFailedToShow(adError);
          }
        }
      };

  private class UnityAdsInitializationListener implements InitializationListener {

    private final String gameId;
    private final String placementId;
    @Nullable private final String adMarkup;

    UnityAdsInitializationListener(String gameId, String placementId, @Nullable String adMarkup) {
      this.gameId = gameId;
      this.placementId = placementId;
      this.adMarkup = adMarkup;
    }

    @Override
    public void onInitializationComplete(@Nullable UnityAdsError unityAdsError) {
      if (unityAdsError != null) {
        String adErrorMessage =
            String.format(
                "Unity Ads initialization failed for game ID '%s' with error message: %s",
                gameId, unityAdsError.getMessage());
        AdError adError = createInitializationError(unityAdsError, adErrorMessage);
        Log.w(TAG, adError.toString());
        mediationAdLoadCallback.onFailure(adError);
        return;
      }

      String logMessage =
          String.format(
              "Unity Ads is initialized for game ID '%s' "
                  + "and can now load rewarded ad with placement ID: %s",
              gameId, placementId);
      Log.d(TAG, logMessage);

      LoadConfiguration.Builder loadConfigurationBuilder =
          new LoadConfiguration.Builder(placementId)
              .withMediationInfo(UnityAdsAdapterUtils.createMediationInfo());
      if (adMarkup != null) {
        loadConfigurationBuilder.withAdMarkup(adMarkup);
      }
      unityAdsLoader.loadRewardedAd(loadConfigurationBuilder.build(), unityLoadListener);
    }
  }
}
