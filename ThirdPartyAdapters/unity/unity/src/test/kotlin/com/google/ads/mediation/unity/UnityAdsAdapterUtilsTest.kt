package com.google.ads.mediation.unity

import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import androidx.test.core.app.ApplicationProvider
import com.google.ads.mediation.unity.UnityMediationAdapter.AD_TECHNOLOGY_PROVIDER_ID
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AgeRestrictedTreatment
import com.google.android.gms.ads.RequestConfiguration
import com.google.common.truth.Truth.assertThat
import com.google.testing.junit.testparameterinjector.TestParameter
import com.google.android.gms.ads.MobileAds
import com.unity3d.ads.UnityAds
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.eq
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.robolectric.RobolectricTestParameterInjector

/** Unit tests for [UnityAdsAdapterUtils]. */
@RunWith(RobolectricTestParameterInjector::class)
class UnityAdsAdapterUtilsTest {

  private val context = ApplicationProvider.getApplicationContext<Context>()
  private val sharedPreferences: SharedPreferences =
    PreferenceManager.getDefaultSharedPreferences(context)
  private val mediationUtils: MediationUtilsWrapper = mock()

  @Before
  fun setUp() {
    sharedPreferences.edit().clear().commit()
    UnityAds.nonBehavioral = null
  }

  enum class BannerErrorTestCase(val unityErrorCode: Int, val expectedErrorCode: Int) {
    NO_FILL(52100, 204),
    NOT_INITIALIZED(52101, 202),
    TIMEOUT(2, 202),
    SHOW_INTERNAL(52202, 202),
    UNSPECIFIED(0, 202),
  }

  enum class InitializationErrorTestCase(val unityErrorCode: Int, val expectedErrorCode: Int) {
    MISSING_CONTEXT(52007, 302),
    TIMEOUT(2, 301),
    UNKNOWN(52000, 301),
    NOT_FOUND(52001, 301),
    MISMATCHED_PLATFORM(52002, 301),
    NETWORK(52005, 301),
    UNSPECIFIED(0, 301),
  }

  enum class LoadErrorTestCase(val unityErrorCode: Int, val expectedErrorCode: Int) {
    NOT_INITIALIZED(52101, 401),
    NO_FILL(52100, 404),
    TIMEOUT(2, 405),
    PLACEMENT_NOT_FOUND(52102, 402),
    NETWORK(52105, 402),
    ADVIEWER(52107, 402),
    UNKNOWN(52000, 402),
    UNSPECIFIED(0, 402),
  }

  enum class ShowErrorTestCase(val unityErrorCode: Int, val expectedErrorCode: Int) {
    ALREADY_SHOWN(52201, 506),
    SHOW_INTERNAL(52202, 507),
    TIMEOUT(2, 508),
    EXPIRED(52200, 500),
    UNSPECIFIED(0, 500),
  }

  @Test
  fun getBannerErrorCode_returnsCorrectValue(@TestParameter testCase: BannerErrorTestCase) {
    val errorCode =
      UnityAdsAdapterUtils.getBannerErrorCode(unityAdsError(testCase.unityErrorCode, ERROR_MESSAGE))

    assertThat(errorCode).isEqualTo(testCase.expectedErrorCode)
  }

  @Test
  fun getInitializationErrorCode_returnsCorrectValue(
    @TestParameter testCase: InitializationErrorTestCase
  ) {
    val errorCode =
      UnityAdsAdapterUtils.getInitializationErrorCode(
        unityAdsError(testCase.unityErrorCode, ERROR_MESSAGE)
      )

    assertThat(errorCode).isEqualTo(testCase.expectedErrorCode)
  }

  @Test
  fun getLoadErrorCode_returnsCorrectValue(@TestParameter testCase: LoadErrorTestCase) {
    val errorCode =
      UnityAdsAdapterUtils.getLoadErrorCode(unityAdsError(testCase.unityErrorCode, ERROR_MESSAGE))

    assertThat(errorCode).isEqualTo(testCase.expectedErrorCode)
  }

  @Test
  fun getShowErrorCode_returnsCorrectValue(@TestParameter testCase: ShowErrorTestCase) {
    val errorCode =
      UnityAdsAdapterUtils.getShowErrorCode(unityAdsError(testCase.unityErrorCode, ERROR_MESSAGE))

    assertThat(errorCode).isEqualTo(testCase.expectedErrorCode)
  }

  @Test
  fun createLoadError_returnsAdErrorWithSdkDomain() {
    val adError =
      UnityAdsAdapterUtils.createLoadError(unityAdsError(52100, ERROR_MESSAGE), ERROR_MESSAGE)

    assertThat(adError.code).isEqualTo(404)
    assertThat(adError.message).isEqualTo(ERROR_MESSAGE)
    assertThat(adError.domain).isEqualTo(UnityMediationAdapter.SDK_ERROR_DOMAIN)
  }

  @Test
  fun createMediationInfo_returnsAdMobGmaVersionAndAdapterVersion() {
    val gmaVersion = MobileAds.getVersion()

    val mediationInfo = UnityAdsAdapterUtils.createMediationInfo()

    // MediationInfo lowercases the name.
    assertThat(mediationInfo.name).isEqualTo("admob")
    assertThat(mediationInfo.version)
      .isEqualTo(
        "${gmaVersion.majorVersion}.${gmaVersion.minorVersion}.${gmaVersion.microVersion}"
      )
    assertThat(mediationInfo.adapterVersion).isEqualTo(BuildConfig.ADAPTER_VERSION)
  }

  @Test
  fun createShowConfiguration_withWatermark_passesWatermarkExtra() {
    val showConfiguration = UnityAdsAdapterUtils.createShowConfiguration(TEST_WATERMARK)

    assertThat(showConfiguration.extras)
      .containsExactly(UnityMediationAdapter.KEY_WATERMARK, TEST_WATERMARK)
  }

  @Test
  fun createShowConfiguration_withNullWatermark_hasNoExtras() {
    val showConfiguration = UnityAdsAdapterUtils.createShowConfiguration(null)

    assertThat(showConfiguration.extras).isEmpty()
  }

  @Test
  fun getUnityBannerSize_isRtbTrue_whenClosestSizeIsNull_returnsRequestedAdSize() {
    val adSize = AdSize(999, 999)
    whenever(mediationUtils.findClosestSize(eq(context), eq(adSize), any())) doReturn null

    val unityBannerAdSize =
      UnityAdsAdapterUtils.getUnityBannerSize(context, adSize, /* isRtb= */ true, mediationUtils)

    assertThat(unityBannerAdSize).isNotNull()
    assertThat(unityBannerAdSize?.width).isEqualTo(adSize.width)
    assertThat(unityBannerAdSize?.height).isEqualTo(adSize.height)
  }

  @Test
  fun getUnityBannerSize_isRtbFalse_whenClosestSizeIsNull_returnsNull() {
    val adSize = AdSize(999, 999)
    whenever(mediationUtils.findClosestSize(eq(context), eq(adSize), any())) doReturn null

    val unityBannerAdSize =
      UnityAdsAdapterUtils.getUnityBannerSize(context, adSize, /* isRtb= */ false, mediationUtils)

    assertThat(unityBannerAdSize).isNull()
  }

  @Test
  fun getUnityBannerSize_returnsCorrectBannerSize() {
    val adSize = AdSize.BANNER
    whenever(mediationUtils.findClosestSize(eq(context), eq(adSize), any())) doReturn AdSize.BANNER

    val unityBannerAdSize =
      UnityAdsAdapterUtils.getUnityBannerSize(context, adSize, /* isRtb= */ false, mediationUtils)

    assertThat(unityBannerAdSize).isNotNull()
    assertThat(unityBannerAdSize?.width).isEqualTo(320)
    assertThat(unityBannerAdSize?.height).isEqualTo(50)
  }

  @Test
  fun getUnityBannerSize_returnsCorrectLeaderboardSize() {
    val adSize = AdSize.LEADERBOARD
    whenever(mediationUtils.findClosestSize(eq(context), eq(adSize), any())) doReturn
      AdSize.LEADERBOARD

    val unityBannerAdSize =
      UnityAdsAdapterUtils.getUnityBannerSize(context, adSize, /* isRtb= */ false, mediationUtils)

    assertThat(unityBannerAdSize).isNotNull()
    assertThat(unityBannerAdSize?.width).isEqualTo(728)
    assertThat(unityBannerAdSize?.height).isEqualTo(90)
  }

  @Test
  fun createAdError_returnsAdErrorWithCorrectValues() {
    val adError = UnityAdsAdapterUtils.createAdError(200, "Description")

    assertThat(adError.getCode()).isEqualTo(200)
    assertThat(adError.getMessage()).isEqualTo("Description")
    assertThat(adError.getDomain()).isEqualTo(UnityMediationAdapter.SDK_ERROR_DOMAIN)
  }

  // region setUnityAdsPrivacy() Tests
  private fun assertPrivacyPreferences(
    requestConfiguration: RequestConfiguration,
    expectedNonBehavioral: Boolean,
  ) {
    UnityAdsAdapterUtils.setUnityAdsPrivacy(requestConfiguration)

    assertThat(UnityAds.nonBehavioral).isEqualTo(expectedNonBehavioral)
  }

  @Test
  fun setUnityAdsPrivacy_withTFCDTrueAndTFUATrue_setsNonBehavioralToTrue() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = true)
  }

  @Test
  fun setUnityAdsPrivacy_withTFCDTrueAndTFUAFalse_setsNonBehavioralToTrue() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = true)
  }

  @Test
  fun setUnityAdsPrivacy_withTFCDTrue_setsNonBehavioralToTrue() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = true)
  }

  @Test
  fun setUnityAdsPrivacy_withTFCDFalseAndTFUATrue_setsNonBehavioralToTrue() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = true)
  }

  @Test
  fun setUnityAdsPrivacy_withTFUATrue_setsNonBehavioralToTrue() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = true)
  }

  @Test
  fun setUnityAdsPrivacy_withTFCDFalseAndTFUAFalse_setsNonBehavioralToFalse() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = false)
  }

  @Test
  fun setUnityAdsPrivacy_withTFCDFalseAndTFUAUnspecified_setsNonBehavioralToFalse() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = false)
  }

  @Test
  fun setUnityAdsPrivacy_withTFCDUnspecifiedAndTFUAFalse_setsNonBehavioralToFalse() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = false)
  }

  @Test
  fun setUnityAdsPrivacy_withAgeRestrictedTreatmentChild_setsNonBehavioralToTrue() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .setAgeRestrictedTreatment(AgeRestrictedTreatment.CHILD)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = true)
  }

  @Test
  fun setUnityAdsPrivacy_withAgeRestrictedTreatmentTeen_setsNonBehavioralToFalse() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .setAgeRestrictedTreatment(AgeRestrictedTreatment.TEEN)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = false)
  }

  @Test
  fun setUnityAdsPrivacy_withAllUnspecified_doesNotSetNonBehavioral() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .setAgeRestrictedTreatment(AgeRestrictedTreatment.UNSPECIFIED)
        .build()

    UnityAdsAdapterUtils.setUnityAdsPrivacy(requestConfiguration)

    assertThat(UnityAds.nonBehavioral).isNull()
  }

  @Test
  fun setUnityAdsPrivacy_withAgeRestrictedTreatmentChildOverridesLegacyAdult_setsNonBehavioralToTrue() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE)
        .setAgeRestrictedTreatment(AgeRestrictedTreatment.CHILD)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = true)
  }

  @Test
  fun setUnityAdsPrivacy_withAgeRestrictedTreatmentTeenWithLegacyAdult_setsNonBehavioralToFalse() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(
          RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE
        )
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE)
        .setAgeRestrictedTreatment(AgeRestrictedTreatment.TEEN)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = false)
  }

  @Test
  fun setUnityAdsPrivacy_withLegacyChildOverridesAgeRestrictedTreatmentTeen_setsNonBehavioralToTrue() {
    val requestConfiguration =
      RequestConfiguration.Builder()
        .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
        .setTagForUnderAgeOfConsent(RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED)
        .setAgeRestrictedTreatment(AgeRestrictedTreatment.TEEN)
        .build()

    assertPrivacyPreferences(requestConfiguration, expectedNonBehavioral = true)
  }

  // endregion

  // region hasACConsent() Tests
  @Test
  fun hasACConsent_withNegativeGDPRApplies_returnsUnknown() {
    sharedPreferences.edit().putInt("IABTCF_gdprApplies", -1).commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withZeroGDPRApplies_returnsUnknown() {
    sharedPreferences.edit().putInt("IABTCF_gdprApplies", 0).commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withInvalidGDPRApplies_returnsUnknown() {
    sharedPreferences.edit().putString("IABTCF_gdprApplies", "not_an_int").commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withInvalidAdditionalConsent_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putInt("IABTCF_AddtlConsent", 123)
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withEmptyConsent_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withUnknownSpecVersion_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "0~3234.1~dv.2.3")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withInvalidSpecVersion_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "a~3234.1~dv.2.3")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withVersionOneSpec_withNoConsentedVendor_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "1~")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withVersionOneSpec_withUnityIncludedInAdditionalConsent_returnsTrue() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "1~1.3234")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.TRUE)
  }

  @Test
  fun hasACConsent_withVersionOneSpec_withUnityNotIncludedInAdditionalConsent_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "1~1.2")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withVersionOneSpec_withUnexpectedParts_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "1~3234.1~dv.2.3")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withVersionTwoSpec_withInvalidDisclosedFormat_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "2~3234.1~ax.2.3")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withVersionTwoSpec_withUnexpectedParts_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "2~3234.1")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withVersionTwoSpec_withUnityIncludedInAdditionalConsent_returnsTrue() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "2~1.3234~dv.2.3")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.TRUE)
  }

  @Test
  fun hasACConsent_withVersionTwoSpec_withUnityIncludedInAdditionalConsent_withNoneDisclosed_returnsTrue() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "2~1.3234~dv")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.TRUE)
  }

  @Test
  fun hasACConsent_withVersionTwoSpec_withUnityDisclosedInAdditionalConsent_returnsFalse() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "2~1.2~dv.3234.3")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.FALSE)
  }

  @Test
  fun hasACConsent_withVersionTwoSpec_withUnityMissingInAdditionalConsent_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "2~1.2~dv.3.4")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withVersionTwoSpec_withEmptyConsentedPartners_returnsUnknown() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "2~~dv.3.4")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.UNKNOWN)
  }

  @Test
  fun hasACConsent_withVersionTwoSpec_withEmptyConsentedPartners_withUnityDisclosed_returnsFalse() {
    sharedPreferences
      .edit()
      .putInt("IABTCF_gdprApplies", 1)
      .putString("IABTCF_AddtlConsent", "2~~dv.3234.3")
      .commit()

    val consentResult = UnityAdsAdapterUtils.hasACConsent(context, AD_TECHNOLOGY_PROVIDER_ID)

    assertThat(consentResult).isEqualTo(UnityAdsAdapterUtils.ConsentResult.FALSE)
  }

  // endregion

  private companion object {
    const val ERROR_MESSAGE = "test_error_message"
    const val TEST_WATERMARK = "test_watermark"
  }
}
