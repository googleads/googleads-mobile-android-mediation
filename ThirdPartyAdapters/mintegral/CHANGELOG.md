## Mintegral Android Mediation Adapter Changelog

#### Next Version
- The published artifacts now include Gradle Module Metadata (`.module` file).
- Updated the SDK initialization failure error to use the adapter error domain.

#### Version 17.2.31.0
- Verified compatibility with Mintegral SDK 17.2.31.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Mintegral SDK version 17.2.31.

#### Version 17.2.21.0
- Verified compatibility with Mintegral SDK 17.2.21.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- Mintegral SDK version 17.2.21.

#### Version 17.1.91.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Updated the minimum required Android API level to 24.
- Verified compatibility with Mintegral SDK 17.1.91.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- Mintegral SDK version 17.1.91.

#### Version 17.1.81.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Mintegral SDK version 17.1.81.

#### Version 17.1.81.0
- Updated to report ad impression when native ad is displayed.
- Verified compatibility with Mintegral SDK 17.1.81.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Mintegral SDK version 17.1.81.

#### Version 17.1.71.0
- Verified compatibility with Mintegral SDK 17.1.71.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.0.
- Mintegral SDK version 17.1.71.

#### Version 17.1.61.1
- Added support for automatically triggering Mintegral SDK to read GDPR consent during adapter initialization.
- Maps `AgeRestrictedTreatment` to Mintegral's COPPA API.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Mintegral SDK version 17.1.61.

#### Version 17.1.61.0
- Verified compatibility with Mintegral SDK 17.1.61.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.1.0.
- Mintegral SDK version 17.1.61.

#### Version 17.1.51.0
- Verified compatibility with Mintegral SDK 17.1.51.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Mintegral SDK version 17.1.51.

#### Version 17.1.41.0
- Verified compatibility with Mintegral SDK 17.1.41.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Mintegral SDK version 17.1.41.

#### Version 17.1.31.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Verified compatibility with Mintegral SDK 17.1.31.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Mintegral SDK version 17.1.31.

#### Version 17.0.91.0
- Verified compatibility with Mintegral SDK 17.0.91.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Mintegral SDK version 17.0.91.

#### Version 17.0.81.0
- Verified compatibility with Mintegral SDK 17.0.81.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Mintegral SDK version 17.0.81.

#### Version 17.0.61.1
- Added support for forwarding the `tagForUnderAgeOfConsent` Google Mobile Ads
SDK parameter to the Mintegral SDK.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Mintegral SDK version 17.0.61.

#### Version 17.0.61.0
- Verified compatibility with Mintegral SDK 17.0.61.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Mintegral SDK version 17.0.61.

#### Version 17.0.51.0
- Verified compatibility with Mintegral SDK 17.0.51.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Mintegral SDK version 17.0.51.

#### Version 17.0.41.0
- Verified compatibility with Mintegral SDK 17.0.41.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Mintegral SDK version 17.0.41.

#### Version 17.0.31.0
- Verified compatibility with Mintegral SDK 17.0.31.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Mintegral SDK version 17.0.31.

#### Version 17.0.21.0
- Verified compatibility with Mintegral SDK 17.0.21.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Mintegral SDK version 17.0.21.

#### Version 16.10.11.0
- Verified compatibility with Mintegral SDK 16.10.11.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Mintegral SDK version 16.10.11.

#### Version 16.9.91.2
- Removed class-level references to `Context` objects to help with memory leak
  issues.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Mintegral SDK version 16.9.91.

#### Version 16.9.91.1
- Removed size check from the adapter for banner RTB ads.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Mintegral SDK version 16.9.91.

#### Version 16.9.91.0
- Verified compatibility with Mintegral SDK 16.9.91.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Mintegral SDK version 16.9.91.

#### Version 16.9.81.0
- Verified compatibility with Mintegral SDK 16.9.81.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Mintegral SDK version 16.9.81.

#### Version 16.9.71.0
- Verified compatibility with Mintegral SDK 16.9.71.

Built and tested with:
- Google Mobile Ads SDK version 24.2.0.
- Mintegral SDK version 16.9.71.

#### Version 16.9.61.0
- Added support for forwarding COPPA information to the Mintegral SDK.
- Verified compatibility with Mintegral SDK 16.9.61.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- Mintegral SDK version 16.9.61.

#### Version 16.9.51.0
- Verified compatibility with Mintegral SDK 16.9.51.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Mintegral SDK version 16.9.51.

#### Version 16.9.41.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Mintegral SDK version 16.9.41.

#### Version 16.9.41.0
- Updated the adapter to initialize the Mintegral SDK on a background thread.
- Updated the adapter to use the activity context passed at show time for showing app open ads.
- Verified compatibility with Mintegral SDK 16.9.41.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Mintegral SDK version 16.9.41.

#### Version 16.8.61.0
- Verified compatibility with Mintegral SDK 16.8.61.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Mintegral SDK version 16.8.61.

#### Version 16.8.51.0
- Verified compatibility with Mintegral SDK 16.8.51.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Mintegral SDK version 16.8.51.

#### Version 16.8.41.0
- Verified compatibility with Mintegral SDK 16.8.41.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Mintegral SDK version 16.8.41.

#### Version 16.8.31.0
- Verified compatibility with Mintegral SDK 16.8.31.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Mintegral SDK version 16.8.31.

#### Version 16.8.11.0
- Verified compatibility with Mintegral SDK 16.8.11.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Mintegral SDK version 16.8.11.

#### Version 16.7.91.0
- Verified compatibility with Mintegral SDK 16.7.91.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Mintegral SDK version 16.7.91.

#### Version 16.7.81.0
- Verified compatibility with Mintegral SDK 16.7.81.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Mintegral SDK version 16.7.81.

#### Version 16.7.71.0
- Verified compatibility with Mintegral SDK 16.7.71.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Mintegral SDK version 16.7.71.

#### Version 16.7.61.0
- Verified compatibility with Mintegral SDK 16.7.61.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Mintegral SDK version 16.7.61.

#### Version 16.7.51.0
- Verified compatibility with Mintegral SDK 16.7.51.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Mintegral SDK version 16.7.51.

#### Version 16.7.41.0
- Verified compatibility with Mintegral SDK 16.7.41.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Mintegral SDK version 16.7.41.

#### Version 16.7.31.0
- Verified compatibility with Mintegral SDK 16.7.31.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Mintegral SDK version 16.7.31.

#### Version 16.7.21.0
- Verified compatibility with Mintegral SDK 16.7.21.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Mintegral SDK version 16.7.21.

#### Version 16.7.11.0
- Verified compatibility with Mintegral SDK 16.7.11.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Mintegral SDK version 16.7.11.

#### Version 16.6.71.0
- Verified compatibility with Mintegral SDK 16.6.71.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Mintegral SDK version 16.6.71.

#### Version 16.6.61.0
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with Mintegral SDK 16.6.61.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Mintegral SDK version 16.6.61.

#### Version 16.6.51.0
- Verified compatibility with Mintegral SDK 16.6.51.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Mintegral SDK version 16.6.51.

#### Version 16.6.41.0
- Verified compatibility with Mintegral SDK 16.6.41.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Mintegral SDK version 16.6.41.

#### Version 16.6.34.0
- Verified compatibility with Mintegral SDK 16.6.34.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Mintegral SDK version 16.6.34.

#### Version 16.6.21.0
- Verified compatibility with Mintegral SDK 16.6.21.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Mintegral SDK version 16.6.21.

#### Version 16.5.91.1
- Added bidding support for app open ad format.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Mintegral SDK version 16.5.91.

#### Version 16.5.91.0
- Verified compatibility with Mintegral SDK 16.5.91.
- Updated the minimum required Google Mobile Ads SDK version to 22.6.0.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Mintegral SDK version 16.5.91.

#### Version 16.5.51.0
- Verified compatibility with Mintegral SDK 16.5.51.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Mintegral SDK version 16.5.51.

#### Version 16.5.41.0
- Verified compatibility with Mintegral SDK 16.5.41.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Mintegral SDK version 16.5.41.

#### Version 16.5.31.0
- Verified compatibility with Mintegral SDK 16.5.31.
- Reverted the adapter to depend on Google Mobile Ads SDK version 22.3.0.
- Added waterfall support for app open ad format.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Mintegral SDK version 16.5.31.

#### Version 16.5.21.0
- Verified compatibility with Mintegral SDK 16.5.21.
- Updated the minimum required Google Mobile Ads SDK version to 22.4.0.

Built and tested with:
- Google Mobile Ads SDK version 22.4.0.
- Mintegral SDK version 16.5.21.

#### Version 16.5.11.0
- Added watermark support for bidding ads.
- Verified compatibility with Mintegral SDK 16.5.11.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Mintegral SDK version 16.5.11.

#### Version 16.4.91.0
- Verified compatibility with Mintegral SDK 16.4.91.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Mintegral SDK version 16.4.91.

#### Version 16.4.81.0
- Verified compatibility with Mintegral SDK 16.4.81.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Mintegral SDK version 16.4.81.

#### Version 16.4.71.0
- Verified compatibility with Mintegral SDK 16.4.71.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Mintegral SDK version 16.4.71.

#### Version 16.4.61.0
- Verified compatibility with Mintegral SDK 16.4.61.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- Mintegral SDK version 16.4.61.

#### Version 16.4.51.0
- Verified compatibility with Mintegral SDK 16.4.51.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- Mintegral SDK version 16.4.51.

#### Version 16.4.41.0
- Fixed an issue where banner ads were rendered with incorrect sizes.
- Verified compatibility with Mintegral SDK 16.4.41.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Mintegral SDK version 16.4.41.

#### Version 16.4.31.0
- Verified compatibility with Mintegral SDK 16.4.31.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Mintegral SDK version 16.4.31.

#### Version 16.4.21.0
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.
- Verified compatibility with Mintegral SDK 16.4.21.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Mintegral SDK version 16.4.21.

#### Version 16.3.91.0
- Verified compatibility with Mintegral SDK 16.3.91.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Mintegral SDK version 16.3.91.

#### Version 16.3.81.0
- Verified compatibility with Mintegral SDK 16.3.81.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Mintegral SDK version 16.3.81.

#### Version 16.3.71.0
- Verified compatibility with Mintegral SDK 16.3.71.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Mintegral SDK version 16.3.71.

#### Version 16.3.61.0
- Verified compatibility with Mintegral SDK 16.3.61.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Mintegral SDK version 16.3.61.

#### Version 16.3.51.1
- Added waterfall support for banner (includes MREC), interstitial, rewarded and native ad formats.
- Updated the minimum required Google Mobile Ads SDK version to 21.5.0.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- Mintegral SDK version 16.3.51.

#### Version 16.3.51.0
- Verified compatibility with Mintegral SDK 16.3.51.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- Mintegral SDK version 16.3.51.

#### Version 16.3.41.0
- Verified compatibility with Mintegral SDK 16.3.41.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- Mintegral SDK version 16.3.41.

#### Version 16.3.11.0
- Verified compatibility with Mintegral SDK 16.3.11.
- Updated the adapter to forward `onUserEarnedReward()` before `onAdClosed()` when showing rewarded ads.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- Mintegral SDK version 16.3.11.

#### Version 16.2.61.0
- Initial release!
- Added bidding support for banner (includes MREC), interstitial, rewarded and native ad formats.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- Mintegral SDK version 16.2.61.
