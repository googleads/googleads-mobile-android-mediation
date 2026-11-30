package com.google.ads.mediation.unity;

import static com.google.ads.mediation.unity.UnityAdsAdapterUtils.createInitializationError;
import static com.google.ads.mediation.unity.UnityAdsAdapterUtils.createLoadError;
import static com.google.ads.mediation.unity.UnityAdsAdapterUtils.createShowError;
import static com.google.ads.mediation.unity.UnityMediationAdapter.ADAPTER_ERROR_DOMAIN;
import static com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_AD_NOT_READY;
import static com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
import static com.google.ads.mediation.unity.UnityMediationAdapter.ERROR_MSG_MISSING_PARAMETERS;
import static com.google.ads.mediation.unity.UnityMediationAdapter.KEY_GAME_ID;
import static com.google.ads.mediation.unity.UnityMediationAdapter.KEY_PLACEMENT_ID;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.unity3d.ads.InterstitialAd;
import com.unity3d.ads.InterstitialShowListener;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.ShowFinishState;
import com.unity3d.ads.UnityAdsError;

/**
 * The {@link UnityInterstitialAd} is used to load Unity Interstitial ads and mediate the callbacks
 * between Google Mobile Ads SDK and Unity Ads SDK.
 */
public class UnityInterstitialAd
    implements MediationInterstitialAd,
        LoadListener<InterstitialAd>,
        InterstitialShowListener {

  static final String ERROR_MSG_INTERSTITIAL_INITIALIZATION_FAILED =
      "Unity Ads initialization failed for game ID '%s' with error message: %s";

  /** Callback object for Interstitial Ad Load. */
  private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback>
      adLoadCallback;

  private final UnityInitializer unityInitializer;

  private final UnityAdsLoader unityAdsLoader;

  /** Callback object for Google's Interstitial Lifecycle. */
  @Nullable private MediationInterstitialAdCallback interstitialAdCallback;

  /** Placement ID used to determine what type of ad to load. */
  private String placementId;

  /** The loaded Unity Ads interstitial ad. */
  @Nullable private InterstitialAd interstitialAd;

  private final String watermark;

  public UnityInterstitialAd(
      @NonNull MediationInterstitialAdConfiguration adConfiguration,
      @NonNull
          MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback>
              adLoadCallback,
      @NonNull UnityInitializer unityInitializer,
      @NonNull UnityAdsLoader unityAdsLoader) {
    watermark = adConfiguration.getWatermark();
    this.adLoadCallback = adLoadCallback;
    this.unityInitializer = unityInitializer;
    this.unityAdsLoader = unityAdsLoader;
  }

  @Override
  public void onAdLoaded(@Nullable InterstitialAd unityAd, @Nullable UnityAdsError error) {
    if (unityAd == null || error != null) {
      AdError loadError =
          error != null
              ? createLoadError(error, error.getMessage())
              : new AdError(
                  ERROR_AD_NOT_READY,
                  "Unity Ads returned no interstitial ad.",
                  ADAPTER_ERROR_DOMAIN);
      Log.w(UnityMediationAdapter.TAG, loadError.toString());
      adLoadCallback.onFailure(loadError);
      return;
    }

    String logMessage =
        String.format(
            "Unity Ads interstitial ad successfully loaded for placement ID: %s", placementId);
    Log.d(UnityMediationAdapter.TAG, logMessage);
    interstitialAd = unityAd;
    interstitialAdCallback = adLoadCallback.onSuccess(this);
  }

  @Override
  public void onStarted(@NonNull InterstitialAd unityAd) {
    String logMessage =
        String.format("Unity Ads interstitial ad started for placement ID: %s", placementId);
    Log.d(UnityMediationAdapter.TAG, logMessage);

    // Unity Ads does not have an "ad opened" callback.
    // Sending Ad Opened event when the video ad starts playing.
    if (interstitialAdCallback != null) {
      interstitialAdCallback.onAdOpened();
      interstitialAdCallback.reportAdImpression();
    }
  }

  @Override
  public void onClicked(@NonNull InterstitialAd unityAd) {
    String logMessage =
        String.format("Unity Ads interstitial ad was clicked for placement ID: %s", placementId);
    Log.d(UnityMediationAdapter.TAG, logMessage);

    if (interstitialAdCallback == null) {
      return;
    }

    // Unity Ads ad clicked.
    interstitialAdCallback.reportAdClicked();

    // Unity Ads doesn't provide a "leaving application" event, so assuming that the
    // user is leaving the application when a click is received, forwarding an on ad
    // left application event.
    interstitialAdCallback.onAdLeftApplication();
  }

  @Override
  public void onCompleted(@NonNull InterstitialAd unityAd, @NonNull ShowFinishState state) {
    String logMessage =
        String.format(
            "Unity Ads interstitial ad finished playing for placement ID: %s", placementId);
    Log.d(UnityMediationAdapter.TAG, logMessage);

    if (interstitialAdCallback != null) {
      // Unity Ads ad closed.
      interstitialAdCallback.onAdClosed();
    }
  }

  @Override
  public void onFailed(@NonNull InterstitialAd unityAd, @NonNull UnityAdsError error) {
    // Unity Ads ad failed to show.
    AdError adError = createShowError(error, error.getMessage());
    Log.w(UnityMediationAdapter.TAG, adError.toString());

    if (interstitialAdCallback != null) {
      interstitialAdCallback.onAdFailedToShow(adError);
    }
  }

  public void loadAd(MediationInterstitialAdConfiguration adConfiguration) {
    Context context = adConfiguration.getContext();
    Bundle serverParameters = adConfiguration.getServerParameters();

    final String gameId = serverParameters.getString(KEY_GAME_ID);
    placementId = serverParameters.getString(KEY_PLACEMENT_ID);
    if (!UnityAdsAdapterUtils.areValidIds(gameId, placementId)) {
      AdError adError =
          new AdError(
              ERROR_INVALID_SERVER_PARAMETERS, ERROR_MSG_MISSING_PARAMETERS, ADAPTER_ERROR_DOMAIN);
      adLoadCallback.onFailure(adError);
      return;
    }

    final String adMarkup = adConfiguration.getBidResponse();

    unityInitializer.initializeUnityAds(
        context,
        gameId,
        unityAdsError -> {
          if (unityAdsError != null) {
            String adErrorMessage =
                String.format(
                    ERROR_MSG_INTERSTITIAL_INITIALIZATION_FAILED,
                    gameId,
                    unityAdsError.getMessage());
            AdError adError = createInitializationError(unityAdsError, adErrorMessage);
            Log.w(UnityMediationAdapter.TAG, adError.toString());

            adLoadCallback.onFailure(adError);
            return;
          }

          String logMessage =
              String.format(
                  "Unity Ads is initialized for game ID '%s' "
                      + "and can now load interstitial ad with placement ID: %s",
                  gameId, placementId);
          Log.d(UnityMediationAdapter.TAG, logMessage);

          LoadConfiguration.Builder loadConfigurationBuilder =
              new LoadConfiguration.Builder(placementId)
                  .withMediationInfo(UnityAdsAdapterUtils.createMediationInfo());
          if (adMarkup != null) {
            loadConfigurationBuilder.withAdMarkup(adMarkup);
          }
          unityAdsLoader.loadInterstitialAd(
              loadConfigurationBuilder.build(), UnityInterstitialAd.this);
        });
  }

  @Override
  public void showAd(@NonNull Context context) {
    if (interstitialAd == null) {
      AdError adError =
          new AdError(
              ERROR_AD_NOT_READY,
              "Unity Ads received call to show before successfully loading an ad.",
              ADAPTER_ERROR_DOMAIN);
      Log.w(UnityMediationAdapter.TAG, adError.toString());
      if (interstitialAdCallback != null) {
        interstitialAdCallback.onAdFailedToShow(adError);
      }
      return;
    }

    Activity activity = context instanceof Activity ? (Activity) context : null;
    ShowConfiguration showConfiguration =
        UnityAdsAdapterUtils.createShowConfiguration(watermark);
    interstitialAd.show(activity, showConfiguration, this);
  }
}
