package com.google.ads.mediation.unity;

import com.unity3d.ads.BannerAd;
import com.unity3d.ads.BannerConfiguration;
import com.unity3d.ads.InterstitialAd;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.RewardedAd;

/**
 * Wrapper class for {@link InterstitialAd#load}, {@link RewardedAd#load} and {@link BannerAd#load}
 */
class UnityAdsLoader {
  public void loadInterstitialAd(
      LoadConfiguration loadConfiguration, LoadListener<InterstitialAd> loadListener) {
    InterstitialAd.load(loadConfiguration, loadListener);
  }

  public void loadRewardedAd(
      LoadConfiguration loadConfiguration, LoadListener<RewardedAd> loadListener) {
    RewardedAd.load(loadConfiguration, loadListener);
  }

  public void loadBannerAd(
      BannerConfiguration bannerConfiguration, LoadListener<BannerAd> loadListener) {
    BannerAd.load(bannerConfiguration, loadListener);
  }
}
