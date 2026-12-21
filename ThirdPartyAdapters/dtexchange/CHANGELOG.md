## DT Exchange Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 8.5.2.0 (In progress)
- Updated `DTExchangeNativeAdMapper` to wrap publisher native ad views in DT
  Exchange's `NativeAdView` (sized from the moved publisher children) for
  `NativeAdContent.registerViewsForInteraction` and restore them in
  `untrackView()` and `destroy()`.
- Passed the native ad's icon `ImageView` (`ASSET_ICON`) to
  `NativeAdContent.registerViewsForInteraction` so icon ads place the DT
  Exchange privacy icon on the app icon's corner.
- Mapped `NativeAdOptions.adChoicesPlacement` to DT Exchange's
  `NativeAdUnitController.setPrivacyIconPosition()` (defaulting to
  `BOTTOM_LEFT` when no native ad options are present).
- Switched release builds to `proguard-android-optimize.txt` and updated
  `compileSdk` to 36 as required by DT Exchange SDK 8.5.2.

#### Version 8.5.1.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Added missing `InneractiveAdSpot.destroy()` calls on ad dismissal, errors, and
  subsequent ad loads, and removed redundant `NativeAdContent.destroy()` call
  during native ad cleanup.
- Forwarded `onAdFailedToShow()` callback when `onAdEnteredErrorState()` is
  invoked for bidding interstitial and rewarded ads.
- Verified compatibility with DT Exchange SDK 8.5.1.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- DT Exchange SDK version 8.5.1.

#### Version 8.5.0.0
- Fixed an issue where native ads invoked the `onAdOpened()` callback on impression.
- Verified compatibility with DT Exchange SDK 8.5.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- DT Exchange SDK version 8.5.0.

#### Version 8.4.7.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- DT Exchange SDK version 8.4.7.

#### Version 8.4.7.0
- Verified compatibility with DT Exchange SDK 8.4.7.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- DT Exchange SDK version 8.4.7.

#### Version 8.4.6.0
- Verified compatibility with DT Exchange SDK 8.4.6.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- DT Exchange SDK version 8.4.6.

#### Version 8.4.5.1
- Maps `AgeRestrictedTreatment` to DT Exchange's COPPA API.
- Removed the old API implementations for the following waterfall ad formats:
  Banner, Interstitial.
- Updated the adapter to use `loadBannerAd` for Waterfall Banner ads and
  `loadInterstitialAd` for Waterfall Interstitial ads.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- DT Exchange SDK version 8.4.5.

#### Version 8.4.5.0
- Added watermark on bidding ads.
- Verified compatibility with DT Exchange SDK 8.4.5.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- DT Exchange SDK version 8.4.5.

#### Version 8.4.4.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Verified compatibility with DT Exchange SDK 8.4.4.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- DT Exchange SDK version 8.4.4.

#### Version 8.4.3.0
- Added updated API calls for banner ad implementation.
- Verified compatibility with DT Exchange SDK 8.4.3.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- DT Exchange SDK version 8.4.3.

#### Version 8.4.2.2
- Added support to display banner ads within a wrapper view, bounded by a
specified width and height. This change prevents banner ads from covering app
content.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- DT Exchange SDK version 8.4.2.

#### Version 8.4.2.1
- Added support for forwarding the `tagForChildDirectedTreatment` and
`tagForUnderAgeOfConsent` Google Mobile Ads SDK parameters to the DT Exchange
SDK.
- Verified compatibility with DT Exchange SDK 8.4.2.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- DT Exchange SDK version 8.4.2.

#### Version 8.4.2.0
- Added null protection to Native Ad's fields
- Verified compatibility with DT Exchange SDK 8.4.2.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- DT Exchange SDK version 8.4.2.

#### Version 8.4.1.0
- Verified compatibility with DT Exchange SDK 8.4.1.

Built and tested with:
- Google Mobile Ads SDK version 24.8.0.
- DT Exchange SDK version 8.4.1.

#### Version 8.4.0.1
- Added support for Native Ads
- Verified compatibility with DT Exchange SDK 8.4.0.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- DT Exchange SDK version 8.4.0.

#### Version 8.4.0.0
- Removed class-level references to Context. Can help reduce memory leak issues.
- Verified compatibility with DT Exchange SDK 8.4.0.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- DT Exchange SDK version 8.4.0.

#### Version 8.3.8.0
- Refactored the error codes into a new DTExchangeErrorCodes.kt file.
- Verified compatibility with DT Exchange SDK 8.3.8.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- DT Exchange SDK version 8.3.8.

#### Version 8.3.7.0
- Updated adapter to support bidding for banner, interstitial and rewarded ad formats.
- Verified compatibility with DT Exchange SDK 8.3.7.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- DT Exchange SDK version 8.3.7.

#### Version 8.3.6.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- DT Exchange SDK version 8.3.6.

#### Version 8.3.6.0
- Verified compatibility with DT Exchange SDK 8.3.6.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- DT Exchange SDK version 8.3.6.

#### Version 8.3.5.0
- Verified compatibility with DT Exchange SDK 8.3.5.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- DT Exchange SDK version 8.3.5.

#### Version 8.3.4.0
- Verified compatibility with DT Exchange SDK 8.3.4.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- DT Exchange SDK version 8.3.4.

#### Version 8.3.3.0
- Verified compatibility with DT Exchange SDK 8.3.3.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- DT Exchange SDK version 8.3.3.

#### Version 8.3.2.0
- Verified compatibility with DT Exchange SDK 8.3.2.

Built and tested with:
- Google Mobile Ads SDK version 23.4.0.
- DT Exchange SDK version 8.3.2.

#### Version 8.3.1.0
- Verified compatibility with DT Exchange SDK 8.3.1.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- DT Exchange SDK version 8.3.1.

#### Version 8.3.0.0
- Added support for passing the Google Mobile Ads SDK version to DT Exchange SDK.
- Verified compatibility with DT Exchange SDK 8.3.0.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- DT Exchange SDK version 8.3.0.

#### Version 8.2.7.0
- Verified compatibility with DT Exchange SDK 8.2.7.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- DT Exchange SDK version 8.2.7.

#### Version 8.2.6.1
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with DT Exchange SDK 8.2.6.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- DT Exchange SDK version 8.2.6.

#### Version 8.2.6.0
- Verified compatibility with DT Exchange SDK 8.2.6.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- DT Exchange SDK version 8.2.6.

#### Version 8.2.5.0
- Verified compatibility with DT Exchange SDK 8.2.5.

Built and tested with:
- Google Mobile Ads SDK version 22.5.0.
- DT Exchange SDK version 8.2.5.

#### Version 8.2.4.0
- Verified compatibility with DT Exchange SDK 8.2.4.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- DT Exchange SDK version 8.2.4.

#### Version 8.2.3.0
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- DT Exchange SDK version 8.2.3.

#### Version 8.2.2.1
- Added support for passing `muteVideo` key in mediation extra to mute interstitial ads.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- DT Exchange SDK version 8.2.2.

#### Version 8.2.2.0
- Verified compatibility with DT Exchange SDK 8.2.2.
- Updated the minimum required Google Mobile Ads SDK version to 21.5.0.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- DT Exchange SDK version 8.2.2.

#### Version 8.2.1.0
- Rebranded adapter name to "DT Exchange".
- Verified compatibility with DT Exchange SDK 8.2.1.
- Updated the minimum required Google Mobile Ads SDK version to 21.3.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- DT Exchange SDK version 8.2.1.

#### Version 8.2.0.0
- Verified compatibility with Fyber SDK 8.2.0.
- Updated the minimum required Google Mobile Ads SDK version to 21.1.0.

Built and tested with:
- Google Mobile Ads SDK version 21.1.0.
- Fyber SDK version 8.2.0.

#### Version 8.1.5.0
- Verified compatibility with Fyber SDK 8.1.5.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Fyber SDK version 8.1.5.

#### Version 8.1.4.0
- Verified compatibility with Fyber SDK 8.1.4.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Fyber SDK version 8.1.4.

#### Version 8.1.3.1
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Fyber SDK version 8.1.3.

#### Version 8.1.3.0
- Verified compatibility with Fyber SDK 8.1.3.
- Updated the minimum required Google Mobile Ads SDK version to 20.6.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Fyber SDK version 8.1.3.

#### Version 8.1.2.0
- Verified compatibility with Fyber SDK 8.1.2.
- Updated the minimum required Google Mobile Ads SDK version to 20.5.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- Fyber SDK version 8.1.2.

#### Version 8.1.0.0
- Verified compatibility with Fyber SDK 8.1.0.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- Fyber SDK version 8.1.0.

#### Version 7.8.4.1
- Fixed an issue where the adapter would not initialize if there is a duplicate or more than one unique app ID from the mediation configurations.
- Updated the minimum required Google Mobile Ads SDK version to 20.4.0.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- Fyber SDK version 7.8.4.

#### Version 7.8.4.0
- Verified compatibility with Fyber SDK 7.8.4.
- Updated the minimum required Google Mobile Ads SDK version to 20.3.0.
- Fixed an issue with rewarded display ads, where `onVideoComplete()` was not called.
- Fyber now requires an Activity context to show ads.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- Fyber SDK version 7.8.4.

#### Version 7.8.3.0
- Verified compatibility with Fyber SDK 7.8.3.
- Added standardized adapter error codes and messages.
- Updated the minimum required Google Mobile Ads SDK version to 20.1.0.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- Fyber SDK version 7.8.3.

#### Version 7.8.2.0
- Verified compatibility with Fyber SDK 7.8.2.
- Updated the minimum required Google Mobile Ads SDK version to 20.0.0.

Built and tested with:
- Google Mobile Ads SDK version 20.0.0.
- Fyber SDK version 7.8.2.

#### Version 7.8.1.0
- Verified compatibility with Fyber SDK 7.8.1.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- Fyber SDK version 7.8.1.

#### Version 7.8.0.0
- Verified compatibility with Fyber SDK 7.8.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.7.0.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- Fyber SDK version 7.8.0.

#### Version 7.7.4.0
- Verified compatibility with Fyber SDK 7.7.4.
- Fixed an issue where `onUserEarnedReward()` is forwarded twice for rewarded ads.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- Fyber SDK version 7.7.4.

#### Version 7.7.3.0
- Verified compatibility with Fyber SDK 7.7.3.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- Fyber SDK version 7.7.3.

#### Version 7.7.2.0
- Verified compatibility with Fyber SDK 7.7.2.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- Fyber SDK version 7.7.2.

#### Version 7.7.1.0
- Verified compatibility with Fyber SDK 7.7.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.4.0.

Built and tested with:
- Google Mobile Ads SDK version 19.4.0.
- Fyber SDK version 7.7.1.

#### Version 7.7.0.0
- Verified compatibility with Fyber SDK 7.7.0.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- Fyber SDK version 7.7.0.

#### Version 7.6.1.0
- Verified compatibility with Fyber SDK 7.6.1.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- Fyber SDK version 7.6.1.

#### Version 7.6.0.0
- Verified compatibility with Fyber SDK 7.6.0.
- Updated the adapter to support inline adaptive banner requests.
- Updated the minimum required Google Mobile Ads SDK version to 19.3.0.
- Fixed a bug where onAdOpened()/onAdClosed() methods were not being called for banner ads.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- Fyber SDK version 7.6.0.

#### Version 7.5.4.0
- Verified compatibility with Fyber SDK 7.5.4.
- Updated the minimum required Google Mobile Ads SDK version to 19.1.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- Fyber SDK version 7.5.4.

#### Version 7.5.3.0
- Verified compatibility with Fyber SDK 7.5.3.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- Fyber SDK version 7.5.3.

#### Version 7.5.2.0
- Verified compatibility with Fyber SDK 7.5.2.
- Updated the minimum required Google Mobile Ads SDK version to 19.0.1.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- Fyber SDK version 7.5.2.

#### Version 7.5.0.0
- Verified compatibility with Fyber SDK 7.5.0.
- Fixed NullPointerException crash during Fyber ad loading.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- Fyber SDK version 7.5.0.

#### Version 7.4.1.0
- Verified compatibility with Fyber SDK 7.4.1.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- Fyber SDK version 7.4.1.

#### Version 7.3.4.0
- Initial release!
- Supports Banner, Interstitial and Rewarded ads.

Built and tested with:
- Google Mobile Ads SDK version 18.2.0.
- Fyber SDK version 7.3.4.
