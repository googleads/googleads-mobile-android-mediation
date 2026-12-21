## Bigo Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 6.3.0.0
- Fixed banner ad interaction callbacks (such as clicks) by setting the
  interaction listener after the ad loads.
- Verified compatibility with Bigo Ads SDK 6.3.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Bigo Ads SDK version 6.3.0.

#### Version 6.2.0.2
- Added waterfall support for banner, interstitial, rewarded, rewarded
  interstitial, native, and app open ads.
- Fixed 320x100 banner requests to load Bigo's 320x100 banner size instead of 320x90.
- Added error code `103` for waterfall banner requests with an unsupported size.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Bigo Ads SDK version 6.2.0.

#### Version 6.2.0.1
- Destroy Bigo banner ad objects when the ad is closed.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Bigo Ads SDK version 6.2.0.

#### Version 6.2.0.0
- Destroy Bigo ad objects when the ad is closed or untracked.
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Verified compatibility with Bigo Ads SDK 6.2.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- Bigo Ads SDK version 6.2.0.

#### Version 6.1.0.0
- Verified compatibility with Bigo Ads SDK 6.1.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Bigo Ads SDK version 6.1.0.

#### Version 6.0.1.0
- Verified compatibility with Bigo Ads SDK 6.0.1.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Bigo Ads SDK version 6.0.1.

#### Version 6.0.0.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Bigo Ads SDK version 6.0.0.

#### Version 6.0.0.0
- Verified compatibility with Bigo Ads SDK 6.0.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- Bigo Ads SDK version 6.0.0.

#### Version 5.10.1.0
- Verified compatibility with Bigo Ads SDK 5.10.1.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Bigo Ads SDK version 5.10.1.

#### Version 5.9.0.1
- Maps `AgeRestrictedTreatment` to Bigo's COPPA API.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Bigo Ads SDK version 5.9.0.

#### Version 5.9.0.0
- Verified compatibility with Bigo Ads SDK 5.9.0.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.0.1.
- Bigo Ads SDK version 5.9.0.

#### Version 5.8.0.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Verified compatibility with Bigo Ads SDK 5.8.0.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Bigo Ads SDK version 5.8.0.

#### Version 5.7.1.0
- Verified compatibility with Bigo Ads SDK 5.7.1.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- Bigo Ads SDK version 5.7.1.

#### Version 5.7.0.0
- Added support for forwarding the `tagForUnderAgeOfConsent` Google Mobile Ads
SDK parameter to the Bigo Ads SDK.
- Verified compatibility with Bigo Ads SDK 5.7.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Bigo Ads SDK version 5.7.0.

#### Version 5.5.2.0
- Added support for banner, interstitial, rewarded and native ad formats.
- Verified compatibility with Bigo Ads SDK 5.5.2.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Bigo Ads SDK version 5.5.2.