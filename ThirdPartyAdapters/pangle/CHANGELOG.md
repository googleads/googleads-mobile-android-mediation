## Pangle Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 8.5.0.2.0
- Verified compatibility with Pangle SDK version 8.5.0.2.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Pangle SDK version 8.5.0.2.

#### Version 8.4.0.6.0
- Verified compatibility with Pangle SDK version 8.4.0.6.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Pangle SDK version 8.4.0.6.

#### Version 8.4.0.5.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Verified compatibility with Pangle SDK version 8.4.0.5.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- Pangle SDK version 8.4.0.5.

#### Version 8.3.0.4.0
- Verified compatibility with Pangle SDK version 8.3.0.4.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Pangle SDK version 8.3.0.4.

#### Version 8.3.0.3.0
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).
- Verified compatibility with Pangle SDK version 8.3.0.3.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Pangle SDK version 8.3.0.3.

#### Version 8.2.0.4.0
- Verified compatibility with Pangle SDK version 8.2.0.4.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.0.
- Pangle SDK version 8.2.0.4.

#### Version 8.1.0.5.0
- Verified compatibility with Pangle SDK version 8.1.0.5.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Pangle SDK version 8.1.0.5.

#### Version 8.1.0.4.0
- Verified compatibility with Pangle SDK version 8.1.0.4.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Pangle SDK version 8.1.0.4.

#### Version 8.1.0.3.1
- Filter age-restricted requests for Pangle SDK when new `AgeRestrictedTreatment` is set to `CHILD`.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Pangle SDK version 8.1.0.3.

#### Version 8.1.0.3.0
- Verified compatibility with Pangle SDK version 8.1.0.3.

Built and tested with:
- Google Mobile Ads SDK version 25.3.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Pangle SDK version 8.1.0.3.

#### Version 8.0.0.5.0
- Verified compatibility with Pangle SDK version 8.0.0.5.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 1.0.1.
- Pangle SDK version 8.0.0.5.

#### Version 8.0.0.4.0
- Verified compatibility with Pangle SDK version 8.0.0.4.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Pangle SDK version 8.0.0.4.

#### Version 7.9.1.3.0
- Verified compatibility with Pangle SDK version 7.9.1.3.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Pangle SDK version 7.9.1.3.

#### Version 7.9.1.2.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Verified compatibility with Pangle SDK version 7.9.1.2.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- Pangle SDK version 7.9.1.2.

#### Version 7.9.1.1.0
- Verified compatibility with Pangle SDK version 7.9.1.1.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- Pangle SDK version 7.9.1.1.

#### Version 7.9.1.0.0
- Verified compatibility with Pangle SDK version 7.9.1.0.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- Pangle SDK version 7.9.1.0.

#### Version 7.9.0.9.0
- Removed calls to `PAGConfig.setGDPRConsent`,`PAGConfig.getGDPRConsent`,
  `PAGConfig.Builder.setGDPRConsent` since those APIs have been removed from
  Pangle SDK.
- Updated collectSignals() to use
  `PAGSdk.getBiddingToken(Context context, PAGBiddingRequest biddingRequest, PAGBidCallback bidCallback)`
- Verified compatibility with Pangle SDK version 7.9.0.9.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Pangle SDK version 7.9.0.9.

#### Version 7.8.5.9.0
- Verified compatibility with Pangle SDK version 7.8.5.9.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Pangle SDK version 7.8.5.9.

#### Version 7.8.5.8.0
- Verified compatibility with Pangle SDK version 7.8.5.8.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Pangle SDK version 7.8.5.8.

#### Version 7.8.5.2.0
- Verified compatibility with Pangle SDK version 7.8.5.2.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Pangle SDK version 7.8.5.2.

#### Version 7.8.0.8.0
- Verified compatibility with Pangle SDK version 7.8.0.8.

Built and tested with:
- Google Mobile Ads SDK version 24.8.0.
- Pangle SDK version 7.8.0.8.

#### Version 7.8.0.7.0
- Verified compatibility with Pangle SDK version 7.8.0.7.

Built and tested with:
- Google Mobile Ads SDK version 24.8.0.
- Pangle SDK version 7.8.0.7.

#### Version 7.7.0.2.0
- Verified compatibility with Pangle SDK version 7.7.0.2.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Pangle SDK version 7.7.0.2.

#### Version 7.6.0.5.0
- Verified compatibility with Pangle SDK version 7.6.0.5.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Pangle SDK version 7.6.0.5.

#### Version 7.6.0.4.1
- Removed class-level references to Context. Can help reduce memory leak issues.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Pangle SDK version 7.6.0.4.

#### Version 7.6.0.4.0
- Verified compatibility with Pangle SDK version 7.6.0.4.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Pangle SDK version 7.6.0.4.

#### Version 7.6.0.3.0
- Verified compatibility with Pangle SDK version 7.6.0.3.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Pangle SDK version 7.6.0.3.

#### Version 7.6.0.2.0
- Verified compatibility with Pangle SDK version 7.6.0.2.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Pangle SDK version 7.6.0.2.

#### Version 7.5.0.4.0
- Verified compatibility with Pangle SDK version 7.5.0.4.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Pangle SDK version 7.5.0.4.

#### Version 7.5.0.3.0
- Verified compatibility with Pangle SDK version 7.5.0.3.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Pangle SDK version 7.5.0.3.

#### Version 7.5.0.2.0
- Verified compatibility with Pangle SDK version 7.5.0.2.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Pangle SDK version 7.5.0.2.

#### Version 7.3.0.5.0
- Verified compatibility with Pangle SDK version 7.3.0.5.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Pangle SDK version 7.3.0.5.

#### Version 7.3.0.4.0
- Verified compatibility with Pangle SDK version 7.3.0.4.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Pangle SDK version 7.3.0.4.

#### Version 7.3.0.3.0
- Verified compatibility with Pangle SDK version 7.3.0.3.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Pangle SDK version 7.3.0.3.

#### Version 7.2.0.6.0
- Verified compatibility with Pangle SDK version 7.2.0.6.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Pangle SDK version 7.2.0.6.

#### Version 7.2.0.4.0
- Verified compatibility with Pangle SDK version 7.2.0.4.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- Pangle SDK version 7.2.0.4.

#### Version 7.2.0.3.0
- Verified compatibility with Pangle SDK version 7.2.0.3.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- Pangle SDK version 7.2.0.3.

#### Version 7.1.0.8.0
- Updated the privacy APIs from the `PangleMediationAdapter` class.
- Removed `PangleMediationAdapter.setDoNotSell()`. Use `PangleMediationAdapter.setPAConsent()`
- Added support for adaptive banner ad sizes.
- Verified compatibility with Pangle SDK version 7.1.0.8.

Built and tested with:
- Google Mobile Ads SDK version 24.2.0.
- Pangle SDK version 7.1.0.8.

#### Version 6.5.0.8.0
- Verified compatibility with Pangle SDK version 6.5.0.8.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- Pangle SDK version 6.5.0.8.

#### Version 6.5.0.6.0
- Verified compatibility with Pangle SDK version 6.5.0.6.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- Pangle SDK version 6.5.0.6.

#### Version 6.5.0.5.0
- Verified compatibility with Pangle SDK version 6.5.0.5.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Pangle SDK version 6.5.0.5.

#### Version 6.5.0.4.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Pangle SDK version 6.5.0.4.

#### Version 6.5.0.4.0
- Verified compatibility with Pangle SDK version 6.5.0.4.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Pangle SDK version 6.5.0.4.

#### Version 6.5.0.3.0
- Verified compatibility with Pangle SDK version 6.5.0.3.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Pangle SDK version 6.5.0.3.

#### Version 6.4.0.6.0
- Verified compatibility with Pangle SDK version 6.4.0.6.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Pangle SDK version 6.4.0.6.

#### Version 6.4.0.5.0
- Verified compatibility with Pangle SDK version 6.4.0.5.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Pangle SDK version 6.4.0.5.

#### Version 6.4.0.4.0
- Verified compatibility with Pangle SDK version 6.4.0.4.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Pangle SDK version 6.4.0.4.

#### Version 6.4.0.3.0
- Verified compatibility with Pangle SDK version 6.4.0.3.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Pangle SDK version 6.4.0.3.

#### Version 6.4.0.2.0
- Verified compatibility with Pangle SDK version 6.4.0.2.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Pangle SDK version 6.4.0.2.

#### Version 6.3.0.4.0
- Verified compatibility with Pangle SDK version 6.3.0.4.

Built and tested with:
- Google Mobile Ads SDK version 23.4.0.
- Pangle SDK version 6.3.0.4.

#### Version 6.3.0.2.0
- Verified compatibility with Pangle SDK version 6.3.0.2.

Built and tested with:
- Google Mobile Ads SDK version 23.4.0.
- Pangle SDK version 6.3.0.2.

#### Version 6.2.0.7.0
- Verified compatibility with Pangle SDK version 6.2.0.7.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Pangle SDK version 6.2.0.7.

#### Version 6.2.0.6.0
- Verified compatibility with Pangle SDK version 6.2.0.6.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Pangle SDK version 6.2.0.6.

#### Version 6.2.0.5.0
- Verified compatibility with Pangle SDK version 6.2.0.5.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Pangle SDK version 6.2.0.5.

#### Version 6.2.0.4.0
- Verified compatibility with Pangle SDK version 6.2.0.4.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Pangle SDK version 6.2.0.4.

#### Version 6.1.0.9.0
- Verified compatibility with Pangle SDK version 6.1.0.9.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Pangle SDK version 6.1.0.9.

#### Version 6.1.0.7.0
- Verified compatibility with Pangle SDK version 6.1.0.7.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Pangle SDK version 6.1.0.7.

#### Version 6.1.0.6.0
- Verified compatibility with Pangle SDK version 6.1.0.6.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Pangle SDK version 6.1.0.6.

#### Version 6.0.0.8.0
- Verified compatibility with Pangle SDK version 6.0.0.8.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Pangle SDK version 6.0.0.8.

#### Version 6.0.0.7.0
- Verified compatibility with Pangle SDK version 6.0.0.7.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Pangle SDK version 6.0.0.7.

#### Version 6.0.0.5.0
- Verified compatibility with Pangle SDK version 6.0.0.5.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Pangle SDK version 6.0.0.5.

#### Version 6.0.0.4.0
- Verified compatibility with Pangle SDK version 6.0.0.4.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Pangle SDK version 6.0.0.4.

#### Version 6.0.0.3.0
- Verified compatibility with Pangle SDK version 6.0.0.3.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Pangle SDK version 6.0.0.3.

#### Version 5.9.0.6.0
- Verified compatibility with Pangle SDK version 5.9.0.6.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Pangle SDK version 5.9.0.6.

#### Version 5.9.0.5.0
- Verified compatibility with Pangle SDK version 5.9.0.5.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Pangle SDK version 5.9.0.5.

#### Version 5.9.0.4.0
- Verified compatibility with Pangle SDK version 5.9.0.4.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Pangle SDK version 5.9.0.4.

#### Version 5.9.0.2.0
- Verified compatibility with Pangle SDK version 5.9.0.2.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Pangle SDK version 5.9.0.2.

#### Version 5.8.1.0.0
- Verified compatibility with Pangle SDK version 5.8.1.0.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Pangle SDK version 5.8.1.0.

#### Version 5.8.0.9.0
- Verified compatibility with Pangle SDK version 5.8.0.9.
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Pangle SDK version 5.8.0.9.

#### Version 5.8.0.7.0
- Verified compatibility with Pangle SDK version 5.8.0.7.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Pangle SDK version 5.8.0.7.

#### Version 5.8.0.6.0
- Verified compatibility with Pangle SDK version 5.8.0.6.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Pangle SDK version 5.8.0.6.

#### Version 5.7.0.3.0
- Verified compatibility with Pangle SDK version 5.7.0.3.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Pangle SDK version 5.7.0.3.

#### Version 5.7.0.2.0
- Verified compatibility with Pangle SDK version 5.7.0.2.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Pangle SDK version 5.7.0.2.

#### Version 5.7.0.1.0
- Verified compatibility with Pangle SDK version 5.7.0.1.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Pangle SDK version 5.7.0.1.

#### Version 5.6.0.3.0
- Verified compatibility with Pangle SDK version 5.6.0.3.
- Updated the minimum required Google Mobile Ads SDK version to 22.6.0.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Pangle SDK version 5.6.0.3.

#### Version 5.5.0.9.0
- Updated the minimum required Google Mobile Ads SDK version to 22.5.0.
- Verified compatibility with Pangle SDK version 5.5.0.9.

Built and tested with:
- Google Mobile Ads SDK version 22.5.0.
- Pangle SDK version 5.5.0.9.

#### Version 5.5.0.8.0
- Verified compatibility with Pangle SDK version 5.5.0.8.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Pangle SDK version 5.5.0.8.

#### Version 5.5.0.7.0
- Verified compatibility with Pangle SDK version 5.5.0.7.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Pangle SDK version 5.5.0.7.

#### Version 5.5.0.6.0
- Bidding app open ad format isn't supported in this version as this adapter version was reverted to depend on Google Mobile Ads SDK version 22.3.0.
- Verified compatibility with Pangle SDK version 5.5.0.6.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Pangle SDK version 5.5.0.6.

#### Version 5.5.0.4.0
- Added bidding support for app open ad format.
- Added watermark support for bidding ads.
- Updated the minimum required Google Mobile Ads SDK version to 22.4.0.
- Verified compatibility with Pangle SDK version 5.5.0.4.

Built and tested with:
- Google Mobile Ads SDK version 22.4.0.
- Pangle SDK version 5.5.0.4.

#### Version 5.4.1.1.0
- Fixed an issue where the adapter fails to initialize.
- Verified compatibility with Pangle SDK version 5.4.1.1.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Pangle SDK version 5.4.1.1.

#### Version 5.4.0.9.0
- Verified compatibility with Pangle SDK version 5.4.0.9.
- Updated the minimum required Google Mobile Ads SDK version to 22.3.0.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Pangle SDK version 5.4.0.9.

#### Version 5.4.0.8.0
- Verified compatibility with Pangle SDK version 5.4.0.8.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Pangle SDK version 5.4.0.8.

#### Version 5.3.0.6.0
- Verified compatibility with Pangle SDK version 5.3.0.6.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Pangle SDK version 5.3.0.6.

#### Version 5.3.0.5.0
- Verified compatibility with Pangle SDK version 5.3.0.5.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Pangle SDK version 5.3.0.5.

#### Version 5.3.0.4.0
- Verified compatibility with Pangle SDK version 5.3.0.4.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Pangle SDK version 5.3.0.4.

#### Version 5.2.0.7.0
- Verified compatibility with Pangle SDK version 5.2.0.7.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- Pangle SDK version 5.2.0.7.

#### Version 5.2.0.6.0
- Verified compatibility with Pangle SDK version 5.2.0.6.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- Pangle SDK version 5.2.0.6.

#### Version 5.2.0.5.0
- Verified compatibility with Pangle SDK version 5.2.0.5.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- Pangle SDK version 5.2.0.5.

#### Version 5.2.0.3.0
- Added waterfall support for app open, banner (includes MREC), interstitial,
  rewarded and native ad formats.
- Verified compatibility with Pangle SDK version 5.2.0.3.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Pangle SDK version 5.2.0.3.

#### Version 5.1.0.9.0
- Verified compatibility with Pangle SDK version 5.1.0.9.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Pangle SDK version 5.1.0.9.

#### Version 5.1.0.8.0
- Verified compatibility with Pangle SDK version 5.1.0.8.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Pangle SDK version 5.1.0.8.

#### Version 5.1.0.6.0
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Pangle SDK version 5.1.0.6.

#### Version 5.0.1.1.0
- Verified compatibility with Pangle SDK version 5.0.1.1.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Pangle SDK version 5.0.1.1.

#### Version 5.0.1.0.0
- Verified compatibility with Pangle SDK version 5.0.1.0.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Pangle SDK version 5.0.1.0.

#### Version 5.0.0.9.0
- Verified compatibility with Pangle SDK version 5.0.0.9.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Pangle SDK version 5.0.0.9.

#### Version 5.0.0.8.0
- Verified compatibility with Pangle SDK version 5.0.0.8.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Pangle SDK version 5.0.0.8.

#### Version 5.0.0.7.0
- Verified compatibility with Pangle SDK version 5.0.0.7.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Pangle SDK version 5.0.0.7.

#### Version 5.0.0.6.0
- Verified compatibility with Pangle SDK version 5.0.0.6.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Pangle SDK version 5.0.0.6.

#### Version 4.9.0.9.0
- Verified compatibility with Pangle SDK version 4.9.0.9.
- Updated the minimum required Google Mobile Ads SDK version to 21.5.0.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Pangle SDK version 4.9.0.9.

#### Version 4.9.0.8.0
- Verified compatibility with Pangle SDK version 4.9.0.8.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- Pangle SDK version 4.9.0.8.

#### Version 4.9.0.7.0
- Verified compatibility with Pangle SDK version 4.9.0.7.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- Pangle SDK version 4.9.0.7.

#### Version 4.9.0.6.0
- Verified compatibility with Pangle SDK version 4.9.0.6.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- Pangle SDK version 4.9.0.6.

#### Version 4.8.1.0.0
- Verified compatibility with Pangle SDK version 4.8.1.0.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- Pangle SDK version 4.8.1.0.

#### Version 4.8.0.9.0
- Verified compatibility with Pangle SDK version 4.8.0.9.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- Pangle SDK version 4.8.0.9.

#### Version 4.8.0.8.0
- Verified compatibility with Pangle SDK version 4.8.0.8.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- Pangle SDK version 4.8.0.8.

#### Version 4.8.0.7.0
- Verified compatibility with Pangle SDK version 4.8.0.7.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- Pangle SDK version 4.8.0.7.

#### Version 4.8.0.6.0
- Verified compatibility with Pangle SDK version 4.8.0.6.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- Pangle SDK version 4.8.0.6.

#### Version 4.7.0.7.0
- Verified compatibility with Pangle SDK version 4.7.0.7.
- Updated the minimum required Google Mobile Ads SDK version to 21.3.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- Pangle SDK version 4.7.0.7.

#### Version 4.7.0.6.0
- Verified compatibility with Pangle SDK version 4.7.0.6.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- Pangle SDK version 4.7.0.6.

#### Version 4.7.0.5.0
- Verified compatibility with Pangle SDK version 4.7.0.5.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- Pangle SDK version 4.7.0.5.

#### Version 4.7.0.3.0
- Verified compatibility with Pangle SDK version 4.7.0.3.
- The adapter now attempts to initialize the Pangle SDK before loading ads.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- Pangle SDK version 4.7.0.3.

#### Version 4.6.0.9.0
- Verified compatibility with Pangle SDK version 4.6.0.9.
- Updated the minimum required Google Mobile Ads SDK version to 21.2.0.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- Pangle SDK version 4.6.0.9.

#### Version 4.5.0.6.1
- Added bidding support for native ad format.
- Updated the minimum required Google Mobile Ads SDK version to 21.1.0.

Built and tested with:
- Google Mobile Ads SDK version 21.1.0.
- Pangle SDK version 4.5.0.6.

#### Version 4.5.0.6.0
- Verified compatibility with Pangle SDK version 4.5.0.6.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Pangle SDK version 4.5.0.6.

#### Version 4.5.0.5.0
- Verified compatibility with Pangle SDK version 4.5.0.5.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Pangle SDK version 4.5.0.5.

#### Version 4.5.0.4.0
- Verified compatibility with Pangle SDK version 4.5.0.4.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Pangle SDK version 4.5.0.4.

#### Version 4.5.0.3.0
- Verified compatibility with Pangle SDK version 4.5.0.3.
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Pangle SDK version 4.5.0.3.

#### Version 4.3.0.9.0
- Verified compatibility with Pangle SDK version 4.3.0.9.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Pangle SDK version 4.3.0.9.

#### Version 4.3.0.8.0
- Verified compatibility with Pangle SDK version 4.3.0.8.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Pangle SDK version 4.3.0.8.

#### Version 4.3.0.7.0
- Verified compatibility with Pangle SDK version 4.3.0.7.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Pangle SDK version 4.3.0.7.

#### Version 4.3.0.6.0
- Verified compatibility with Pangle SDK version 4.3.0.6.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Pangle SDK version 4.3.0.6.

#### Version 4.3.0.4.0
- Verified compatibility with Pangle SDK version 4.3.0.4.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Pangle SDK version 4.3.0.4.

#### Version 4.2.5.3.0
- Initial release!
- Added bidding support for banner (includes MREC), interstitial and rewarded ad formats.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Pangle SDK version 4.2.5.3.
