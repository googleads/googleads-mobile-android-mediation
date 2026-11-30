package com.google.ads.mediation.unity;

import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.InitializationConfiguration;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAds;

/** Wrapper class for {@link UnityAds} */
class UnityAdsWrapper {
  public void initialize(
      InitializationConfiguration configuration, InitializationListener listener) {
    UnityAds.initialize(configuration, listener);
  }

  public boolean isInitialized() {
    return UnityAds.isInitialized();
  }

  public void setUserConsent(boolean userConsent) {
    UnityAds.setUserConsent(userConsent);
  }

  public void getToken(
      TokenConfiguration tokenConfiguration, IUnityAdsTokenListener tokenListener) {
    UnityAds.getToken(tokenConfiguration, tokenListener);
  }
}
