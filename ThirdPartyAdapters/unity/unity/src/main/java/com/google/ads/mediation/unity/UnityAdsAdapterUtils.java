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

import static com.google.ads.mediation.unity.UnityMediationAdapter.KEY_WATERMARK;
import static com.google.ads.mediation.unity.UnityMediationAdapter.SDK_ERROR_DOMAIN;
import static com.google.ads.mediation.unity.UnityMediationAdapter.TAG;
import static com.google.android.gms.ads.RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE;
import static com.google.android.gms.ads.RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE;
import static com.google.android.gms.ads.RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE;
import static com.google.android.gms.ads.RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.mediation.common.AgeRestrictedTreatmentUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AgeRestrictedTreatment;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.unity3d.ads.BannerSize;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;

/** Utility class for the Unity adapter. */
public class UnityAdsAdapterUtils {

  /** Enumeration of ad events that get forwarded to AdMob */
  public enum AdEvent {
    LOADED,
    OPENED,
    CLICKED,
    CLOSED,
    LEFT_APPLICATION,
    IMPRESSION,
    VIDEO_START,
    REWARD,
    VIDEO_COMPLETE
  }

  /** Represents the result of a consent check for advertising purposes. */
  public enum ConsentResult {
    /** The consent status could not be determined, or consent does not apply. */
    UNKNOWN,
    /** The user has given their consent. */
    TRUE,
    /** The user has explicitly declined consent. */
    FALSE
  }

  /** Private constructor */
  private UnityAdsAdapterUtils() {}

  // Unity Ads public error codes (UnityAdsError.getCode()) that the adapter maps.
  static final int UNITY_ERROR_CODE_TIMEOUT = 2;
  static final int UNITY_ERROR_CODE_INIT_MISSING_CONTEXT = 52007;
  static final int UNITY_ERROR_CODE_LOAD_NO_FILL = 52100;
  static final int UNITY_ERROR_CODE_LOAD_NOT_INITIALIZED = 52101;
  static final int UNITY_ERROR_CODE_SHOW_ALREADY_SHOWN = 52201;
  static final int UNITY_ERROR_CODE_SHOW_INTERNAL = 52202;

  /**
   * Creates an initialization {@link AdError} for the specified {@link UnityAdsError}.
   *
   * @param unityAdsError error object from Unity.
   * @param description the error message.
   * @return the {@link AdError} object.
   */
  @NonNull
  static AdError createInitializationError(
      @NonNull UnityAdsError unityAdsError, @NonNull String description) {
    return createAdError(getInitializationErrorCode(unityAdsError), description);
  }

  /**
   * Creates a full-screen ad load {@link AdError} for the specified {@link UnityAdsError}.
   *
   * @param unityAdsError error object from Unity.
   * @param description the error message.
   * @return the {@link AdError} object.
   */
  @NonNull
  static AdError createLoadError(
      @NonNull UnityAdsError unityAdsError, @NonNull String description) {
    return createAdError(getLoadErrorCode(unityAdsError), description);
  }

  /**
   * Creates a full-screen ad show {@link AdError} for the specified {@link UnityAdsError}.
   *
   * @param unityAdsError error object from Unity.
   * @param description the error message.
   * @return the {@link AdError} object.
   */
  @NonNull
  static AdError createShowError(
      @NonNull UnityAdsError unityAdsError, @NonNull String description) {
    return createAdError(getShowErrorCode(unityAdsError), description);
  }

  /**
   * Creates an {@link AdError} object based on the specified error code and description
   *
   * @param errorCode the mediation error code.
   * @param description the error message.
   * @return the error.
   */
  @NonNull
  static AdError createAdError(int errorCode, @NonNull String description) {
    return new AdError(errorCode, description, SDK_ERROR_DOMAIN);
  }

  /**
   * Gets the mediation specific banner load error code for the specified {@link UnityAdsError}.
   *
   * @param unityAdsError error object from Unity.
   * @return mediation specific banner error code.
   */
  static int getBannerErrorCode(@NonNull UnityAdsError unityAdsError) {
    if (unityAdsError.getCode() == UNITY_ERROR_CODE_LOAD_NO_FILL) {
      return 204;
    }
    return 202;
  }

  /**
   * Gets the mediation specific initialization error code for the specified {@link
   * UnityAdsError}.
   *
   * @param unityAdsError error object from Unity.
   * @return mediation specific initialization error code.
   */
  static int getInitializationErrorCode(@NonNull UnityAdsError unityAdsError) {
    if (unityAdsError.getCode() == UNITY_ERROR_CODE_INIT_MISSING_CONTEXT) {
      return 302;
    }
    return 301;
  }

  /**
   * Gets the mediation specific full-screen ad load error code for the specified {@link
   * UnityAdsError}.
   *
   * @param unityAdsError error object from Unity.
   * @return mediation specific load error code.
   */
  static int getLoadErrorCode(@NonNull UnityAdsError unityAdsError) {
    switch (unityAdsError.getCode()) {
      case UNITY_ERROR_CODE_LOAD_NOT_INITIALIZED:
        return 401;
      case UNITY_ERROR_CODE_LOAD_NO_FILL:
        return 404;
      case UNITY_ERROR_CODE_TIMEOUT:
        return 405;
      default:
        return 402;
    }
  }

  /**
   * Gets the mediation specific full-screen ad show error code for the specified {@link
   * UnityAdsError}.
   *
   * @param unityAdsError error object from Unity.
   * @return mediation specific show error code.
   */
  static int getShowErrorCode(@NonNull UnityAdsError unityAdsError) {
    switch (unityAdsError.getCode()) {
      case UNITY_ERROR_CODE_SHOW_ALREADY_SHOWN:
        return 506;
      case UNITY_ERROR_CODE_SHOW_INTERNAL:
        return 507;
      case UNITY_ERROR_CODE_TIMEOUT:
        return 508;
      default:
        return 500;
    }
  }

  /** Returns a {@link ShowConfiguration} that passes the AdMob watermark, if any. */
  @NonNull
  static ShowConfiguration createShowConfiguration(@Nullable String watermark) {
    ShowConfiguration.Builder builder = new ShowConfiguration.Builder();
    if (watermark != null) {
      builder.withExtras(Collections.singletonMap(KEY_WATERMARK, watermark));
    }
    return builder.build();
  }

  /** Returns the mediation info sent to Unity Ads: AdMob, the GMA SDK version and adapter version. */
  @NonNull
  static MediationInfo createMediationInfo() {
    VersionInfo gmaVersion = MobileAds.getVersion();
    String gmaVersionString =
        String.format(
            Locale.US,
            "%d.%d.%d",
            gmaVersion.getMajorVersion(),
            gmaVersion.getMinorVersion(),
            gmaVersion.getMicroVersion());
    return new MediationInfo(UnityInitializer.ADMOB, gmaVersionString, BuildConfig.ADAPTER_VERSION);
  }

  @Nullable
  public static BannerSize getUnityBannerSize(
      @NonNull Context context,
      @NonNull AdSize adSize,
      boolean isRtb,
      MediationUtilsWrapper mediationUtils) {
    ArrayList<AdSize> potentials = new ArrayList<>();
    potentials.add(AdSize.BANNER);
    potentials.add(AdSize.LEADERBOARD);

    AdSize closestSize = mediationUtils.findClosestSize(context, adSize, potentials);
    if (closestSize != null) {
      return new BannerSize(closestSize.getWidth(), closestSize.getHeight());
    }

    if (isRtb) {
      return new BannerSize(adSize.getWidth(), adSize.getHeight());
    } else {
      return null;
    }
  }

  /**
   * Set the privacy setting in Unity Ads SDK.
   *
   * @param requestConfiguration used to read the value that indicates whether the app should be
   *     treated as child-directed for purposes of the COPPA, under age consent, or age-restricted.
   */
  public static void setUnityAdsPrivacy(RequestConfiguration requestConfiguration) {
    int tagForChildDirectedTreatment = requestConfiguration.getTagForChildDirectedTreatment();
    int tagForUnderAgeOfConsent = requestConfiguration.getTagForUnderAgeOfConsent();

    boolean isChildDirected = tagForChildDirectedTreatment == TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE;
    boolean isUnderAge = tagForUnderAgeOfConsent == TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE;
    boolean isAgeRestrictedTreatmentChild =
        AgeRestrictedTreatmentUtils.runtimeGmaSdkSupportsChildAgeRestrictedTreatment()
            && requestConfiguration.getAgeRestrictedTreatment() == AgeRestrictedTreatment.CHILD;
    boolean isAgeRestrictedTreatmentTeen =
        AgeRestrictedTreatmentUtils.runtimeGmaSdkSupportsChildAgeRestrictedTreatment()
            && requestConfiguration.getAgeRestrictedTreatment() == AgeRestrictedTreatment.TEEN;
    boolean isNotChildDirected =
        tagForChildDirectedTreatment == TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE;
    boolean isNotUnderAge = tagForUnderAgeOfConsent == TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE;

    // If at least one signal indicates child, we set non-behavioral to true for this session
    if (isChildDirected || isUnderAge || isAgeRestrictedTreatmentChild) {
      UnityAds.setNonBehavioral(true);
    }
    // If none indicates child but we get explicit non-child signals, we set non-behavioral to false
    // for this session
    else if (isNotChildDirected || isNotUnderAge || isAgeRestrictedTreatmentTeen) {
      UnityAds.setNonBehavioral(false);
    }
  }

  /**
   * Checks whether or not the provided Unity Ads IDs are valid.
   *
   * @param gameId Unity Ads Game ID to be verified.
   * @param placementId Unity Ads Placement ID to be verified.
   * @return {@code true} if all the IDs provided are valid.
   */
  public static boolean areValidIds(String gameId, String placementId) {
    return !TextUtils.isEmpty(gameId) && !TextUtils.isEmpty(placementId);
  }

  /** Gets the ad format from RtbSignalData. */
  @Nullable
  static AdFormat getAdFormat(RtbSignalData rtbSignalData) {
    for (MediationConfiguration mediationConfiguration : rtbSignalData.getConfigurations()) {
      return mediationConfiguration.getFormat();
    }
    return null;
  }

  /**
   * Checks whether the user provided consent to a Google Ad Tech Provider (ATP) in Google’s
   * Additional Consent technical specification. For more details, see <a
   * href="https://support.google.com/admob/answer/9681920">Google’s Additional Consent technical
   * specification</a>.
   *
   * <p>Returns {@link ConsentResult#UNKNOWN} if GDPR does not apply or if positive or negative
   * consent was not explicitly detected.
   *
   * @param context {@link Context} object of your application
   * @param vendorId a Google Ad Tech Provider (ATP) ID from
   *     https://storage.googleapis.com/tcfac/additional-consent-providers.csv
   * @return A {@link ConsentResult} indicating consent for the given ATP.
   */
  static @NonNull ConsentResult hasACConsent(@NonNull Context context, int vendorId) {
    SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(context);

    int gdprApplies = -1;
    try {
      gdprApplies = sharedPref.getInt("IABTCF_gdprApplies", -1);
    } catch (ClassCastException exception) {
      Log.w(
          TAG,
          "Could not parse IABTCF_gdprApplies as an integer. Did your CMP write it correctly?",
          exception);
    }

    if (gdprApplies != 1) {
      return ConsentResult.UNKNOWN;
    }

    String additionalConsentString = "";
    try {
      additionalConsentString = sharedPref.getString("IABTCF_AddtlConsent", "");
    } catch (ClassCastException exception) {
      Log.w(
          TAG,
          "Could not parse IABTCF_AddtlConsent as a string. Did your CMP write it correctly?",
          exception);
    }

    if (TextUtils.isEmpty(additionalConsentString)) {
      return ConsentResult.UNKNOWN;
    }

    String vendorIdString = String.valueOf(vendorId);
    String[] additionalConsentParts = additionalConsentString.split("~");

    int version;
    try {
      version = Integer.parseInt(additionalConsentParts[0]);
    } catch (Exception exception) {
      Log.w(
          TAG,
          "Could not parse the IABTCF_AddtlConsent spec version. Did your CMP write it correctly?",
          exception);
      return ConsentResult.UNKNOWN;
    }

    if (version == 1) {
      // Spec version 1
      Log.w(
          TAG,
          "The IABTCF_AddtlConsent string uses version 1 of Google’s Additional Consent spec."
              + " Version 1 does not report vendors to whom the user denied consent. To detect"
              + " vendors that the user denied consent, upgrade to a CMP that supports version 2 of"
              + " Google's Additional Consent technical specification.");

      if (additionalConsentParts.length == 1) {
        // The AC string had no consented vendor.
        return ConsentResult.UNKNOWN;
      }

      if (additionalConsentParts.length == 2) {
        String[] consentedIds = additionalConsentParts[1].split("\\.");
        if (Arrays.asList(consentedIds).contains(vendorIdString)) {
          return ConsentResult.TRUE;
        }

        // The targeting vendor ID is not included in the consented vendor list
        return ConsentResult.UNKNOWN;
      }

      String errorMessage =
          String.format(
              "Could not parse the IABTCF_AddtlConsent string: \"%s\". String had more parts than"
                  + " expected. Did your CMP write IABTCF_AddtlConsent correctly?",
              additionalConsentString);
      Log.w(TAG, errorMessage);
      return ConsentResult.UNKNOWN;
    } else if (version >= 2) {
      // Spec version 2
      if (additionalConsentParts.length < 3) {
        String errorMessage =
            String.format(
                "Could not parse the IABTCF_AddtlConsent string: \"%s\". String had less parts than"
                    + " expected. Did your CMP write IABTCF_AddtlConsent correctly?",
                additionalConsentString);
        Log.w(TAG, errorMessage);
        return ConsentResult.UNKNOWN;
      }

      String[] disclosedIds = additionalConsentParts[2].split("\\.");
      if (!disclosedIds[0].equals("dv")) {
        String errorMessage =
            String.format(
                "Could not parse the IABTCF_AddtlConsent string: \"%s\". Expected disclosed vendors"
                    + " part to have the string \"dv.\". Did your CMP write IABTCF_AddtlConsent"
                    + " correctly?",
                additionalConsentString);
        Log.w(TAG, errorMessage);
        return ConsentResult.UNKNOWN;
      }

      String[] consentedIds = additionalConsentParts[1].split("\\.");
      if (Arrays.asList(consentedIds).contains(vendorIdString)) {
        return ConsentResult.TRUE;
      }

      if (Arrays.asList(disclosedIds).contains(vendorIdString)) {
        return ConsentResult.FALSE;
      }

      return ConsentResult.UNKNOWN;
    } else {
      // Unknown spec version
      String errorMessage =
          String.format(
              "Could not parse the IABTCF_AddtlConsent string: \"%s\". Spec version was unexpected."
                  + " Did your CMP write IABTCF_AddtlConsent correctly?",
              additionalConsentString);
      Log.w(TAG, errorMessage);
      return ConsentResult.UNKNOWN;
    }
  }
}
