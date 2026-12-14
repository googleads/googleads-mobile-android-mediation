// Copyright 2019 Google LLC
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

package com.google.ads.mediation.vungle;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.ads.mediation.common.AgeRestrictedTreatmentUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AgeRestrictedTreatment;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VunglePrivacySettings;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class VungleInitializer implements InitializationListener {

  private static final VungleInitializer instance = new VungleInitializer();
  private final AtomicBoolean isInitializing = new AtomicBoolean(false);
  private final ArrayList<VungleInitializationListener> initListeners;

  @NonNull
  public static VungleInitializer getInstance() {
    return instance;
  }

  private VungleInitializer() {
    initListeners = new ArrayList<>();
    VungleAds.setIntegrationName(
        "admob", com.vungle.mediation.BuildConfig.ADAPTER_VERSION.replace('.', '_'));
  }

  public void initialize(
      final @NonNull String appId,
      final @NonNull Context context,
      @NonNull VungleInitializationListener listener) {

    if (VungleSdkWrapper.delegate.isInitialized()) {
      listener.onInitializeSuccess();
      return;
    }

    if (isInitializing.getAndSet(true)) {
      initListeners.add(listener);
      return;
    }

    updateCoppaAndUnderageConsentStatus(MobileAds.getRequestConfiguration());

    // Register the listener before init(): the SDK can report a failure synchronously, and a
    // listener added afterwards would miss it.
    initListeners.add(listener);
    VungleSdkWrapper.delegate.init(context, appId, VungleInitializer.this);
  }

  @Override
  public void onSuccess() {
    for (VungleInitializationListener listener : initListeners) {
      listener.onInitializeSuccess();
    }
    initListeners.clear();
    isInitializing.set(false);
  }

  @Override
  public void onError(@NonNull final VungleError vungleError) {
    final AdError error = VungleMediationAdapter.getAdError(vungleError);
    for (VungleInitializationListener listener : initListeners) {
      listener.onInitializeError(error);
    }
    initListeners.clear();
    isInitializing.set(false);
  }

  public void updateCoppaAndUnderageConsentStatus(RequestConfiguration configuration) {
    // Vungle SDK only supports updating a user's COPPA status with true and false
    // values. If you haven't specified how you would like your content treated with
    // respect to COPPA in ad requests, you must indicate in the Liftoff Monetize Publisher
    // Dashboard whether your app is directed toward children under age 13.
    boolean isAgeRestrictedTreatmentChild =
        AgeRestrictedTreatmentUtils.runtimeGmaSdkSupportsChildAgeRestrictedTreatment()
            && configuration.getAgeRestrictedTreatment() == AgeRestrictedTreatment.CHILD;
    if (configuration.getTagForChildDirectedTreatment()
            == RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE
        || configuration.getTagForUnderAgeOfConsent()
            == RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE
        || isAgeRestrictedTreatmentChild) {
      VunglePrivacySettings.setCOPPAStatus(true);
    } else if (configuration.getTagForChildDirectedTreatment()
            == RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE
        || configuration.getTagForUnderAgeOfConsent()
            == RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE) {
      VunglePrivacySettings.setCOPPAStatus(false);
    }
  }

  public interface VungleInitializationListener {

    void onInitializeSuccess();

    void onInitializeError(AdError error);
  }
}
