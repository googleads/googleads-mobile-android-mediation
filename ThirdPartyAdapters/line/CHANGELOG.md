## LINE Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 3.2.0.2
- Fixed an issue where banner ads (such as anchored adaptive banners in landscape) could render taller than the publisher-requested ad size.

Built and tested with:
- Google Mobile Ads SDK version 25.6.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- FiveAd SDK version 3.2.0.2.

#### Version 3.2.0.1
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Sets mediation info on `AdSlotConfig` for waterfall ad requests.
- Verified compatibility with FiveAd SDK version 3.2.0.1.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- FiveAd SDK version 3.2.0.1.

#### Version 3.2.0.0
- Verified compatibility with FiveAd SDK version 3.2.0.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- FiveAd SDK version 3.2.0.0.

#### Version 3.1.1.2
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- FiveAd SDK version 3.1.1.1.

#### Version 3.1.1.1
- Maps `AgeRestrictedTreatment` to Line's ChildDirectedTreatment API.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- FiveAd SDK version 3.1.1.1.

#### Version 3.1.1.0
- Verified compatibility with FiveAd SDK version 3.1.1.0.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- FiveAd SDK version 3.1.1.0.

#### Version 3.1.0.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Verified compatibility with FiveAd SDK version 3.1.0.0.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- FiveAd SDK version 3.1.0.0.

#### Version 3.0.1.2

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- FiveAd SDK version 3.0.1.2.

#### Version 3.0.1.1
- Native ad impressions are now overwritten by FiveAd SDK when using Google
Mobile Ads SDK v24.4.0 or above.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- FiveAd SDK version 3.0.1.1.

#### Version 3.0.1.0
- Added support for forwarding the tagForUnderAgeOfConsent Google Mobile Ads SDK
parameter to the FiveAd SDK.
- Verified compatibility with FiveAd SDK version 3.0.1.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- FiveAd SDK version 3.0.1.0.

#### Version 3.0.0.0
- Verified compatibility with FiveAd SDK version 3.0.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- FiveAd SDK version 3.0.0.0.

#### Version 2.9.20251028.0
- Verified compatibility with FiveAd SDK version 2.9.20251028.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- FiveAd SDK version 2.9.20251028.0

#### Version 2.9.20250924.1
- Removed class-level references to Context. Can help reduce memory leak issues.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- FiveAd SDK version 2.9.20250924.1.

#### Version 2.9.20250924.0
- Verified compatibility with FiveAd SDK version 2.9.20250924.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- FiveAd SDK version 2.9.20250924.0

#### Version 2.9.20250718.0
- Verified compatibility with FiveAd SDK version 2.9.20250718.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- FiveAd SDK version 2.9.20250718.0.

#### Version 2.9.20250519.0
- Verified compatibility with FiveAd SDK version 2.9.20250519.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- FiveAd SDK version 2.9.20250519.0.

#### Version 2.9.20250317.1
- Fixes banner loading dimensions for bidding ads with new FiveAd API

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- FiveAd SDK version 2.9.20250317.0

#### Version 2.9.20250317.0
- Verified compatibility with FiveAd SDK version 2.9.20250317.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- FiveAd SDK version 2.9.20250317.0

#### Version 2.9.20250110.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- FiveAd SDK version 2.9.20250110.0

#### Version 2.9.20250110.0
- Removed deprecated `UnifiedNativeAdMapper` class in favor of `NativeAdMapper`
- Fixed signals collection process.
- Fixed initialization process for waterfall interstitial and rewarded ad formats.
- Verified compatibility with FiveAd SDK version 2.9.20250110.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- FiveAd SDK version 2.9.20250110.0

#### Version 2.9.20241129.0
- Added bidding support for banner, interstitial, rewarded and native ad formats.
- Verified compatibility with FiveAd SDK version 2.9.20241129.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- FiveAd SDK version 2.9.20241129.0

#### Version 2.8.20240827.0
- Verified compatibility with FiveAd SDK version 2.8.20240827.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- FiveAd SDK version 2.8.20240827.0

#### Version 2.8.20240808.0
- Verified compatibility with FiveAd SDK version 2.8.20240808.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- FiveAd SDK version 2.8.20240808.0

#### Version 2.8.20240722.0
- Verified compatibility with FiveAd SDK version 2.8.20240722.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- FiveAd SDK version 2.8.20240722.0

#### Version 2.7.20240515.0
- Verified compatibility with FiveAd SDK version 2.7.20240515.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- FiveAd SDK version 2.7.20240515.0

#### Version 2.7.20240214.1
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with FiveAd SDK version 2.7.20240214.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- FiveAd SDK version 2.7.20240214.0.

#### Version 2.7.20240214.0
- Verified compatibility with FiveAd SDK version 2.7.20240214.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- FiveAd SDK version 2.7.20240214.0.

#### Version 2.7.20240126.0
- Verified compatibility with FiveAd SDK version 2.7.20240126.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- FiveAd SDK version 2.7.20240126.0.

#### Version 2.7.20240112.0
- Removed deprecated `FiveAdViewEventListener` in favor of
`FiveAdCustomLayoutEventListener`, `FiveAdVideoRewardEventListener`,
`FiveAdInterstitialEventListener` and `FiveAdNativeEventListener`.
- Verified compatibility with FiveAd SDK version 2.7.20240112.
- Updated the minimum required Google Mobile Ads SDK version to 22.6.0.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- FiveAd SDK version 2.7.20240112.

#### Version 2.6.20230607.1
- Added `LineExtras` class for publishers to define default sound settings for
banner, interstitial and rewarded ad formats.
- Updated the minimum required Google Mobile Ads SDK version to 22.4.0.

Built and tested with:
- Google Mobile Ads SDK version 22.4.0.
- FiveAd SDK version 2.6.20230607.

#### Version 2.6.20230607.0
- Initial release.
- Adds support for banner, interstitial, rewarded and native ad formats.
- Verified compatibility with FiveAd SDK version 2.6.20230607.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- FiveAd SDK version 2.6.20230607.