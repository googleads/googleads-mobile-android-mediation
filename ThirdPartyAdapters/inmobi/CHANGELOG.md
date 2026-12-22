## InMobi Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 11.6.0.1
- Fixed a crash in `InMobiInitializer` when SDK initialization fails while another init request
  updates the listener list.
- Updated `collectSignals` to report an error when the InMobi SDK is not initialized.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- InMobi Kotlin SDK version 11.6.0.

#### Version 11.6.0.0
- Removed legacy consumer ProGuard rules from the adapter.
- Verified compatibility with InMobi Kotlin SDK version 11.6.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- InMobi Kotlin SDK version 11.6.0.

#### Version 11.5.1.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Verified compatibility with InMobi Kotlin SDK version 11.5.1.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- InMobi Kotlin SDK version 11.5.1.

#### Version 11.5.0.1
- Override `UnifiedNativeAdMapper.destroy()` to call `InMobiNative.destroy()`.
- Added support for application mute through `InMobiSdk.setApplicationMuted()`.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- InMobi Kotlin SDK version 11.5.0.

#### Version 11.5.0.0
- Verified compatibility with InMobi Kotlin SDK version 11.5.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- InMobi Kotlin SDK version 11.5.0.

#### Version 11.4.1.2
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- InMobi Kotlin SDK version 11.4.1.

#### Version 11.4.1.1
- Use `BitmapFactory.Options` with downsampling to prevent potential OOM errors when downloading images.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- InMobi Kotlin SDK version 11.4.1.

#### Version 11.4.1.0
- Verified compatibility with InMobi Kotlin SDK version 11.4.1.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- InMobi Kotlin SDK version 11.4.1.

#### Version 11.4.0.0
- Verified compatibility with InMobi Kotlin SDK version 11.4.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- InMobi Kotlin SDK version 11.4.0.

#### Version 11.3.0.1
- Maps `AgeRestrictedTreatment` to InMobi's COPPA API.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- InMobi Kotlin SDK version 11.3.0.

#### Version 11.3.0.0
- Verified compatibility with InMobi Kotlin SDK version 11.3.0.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.1.0.
- InMobi Kotlin SDK version 11.3.0.

#### Version 11.2.0.0
- Verified compatibility with InMobi Kotlin SDK version 11.2.0.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- InMobi Kotlin SDK version 11.2.0.

#### Version 11.1.1.1
- Added property to build the adapter with GMA Next-Gen SDK dependency.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- InMobi Kotlin SDK version 11.1.1.

#### Version 11.1.1.0
- Verified compatibility with InMobi Kotlin SDK version 11.1.1.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- InMobi Kotlin SDK version 11.1.1.

#### Version 11.1.0.1
- Added support for forwarding the `tagForUnderAgeOfConsent` Google Mobile Ads
SDK parameter to the InMobi SDK.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- InMobi Kotlin SDK version 11.1.0.

#### Version 11.1.0.0
- Verified compatibility with InMobi Kotlin SDK version 11.1.0.
- RewardedInterstitial support added.
- Adapter does not modify InMobi isAgeRestricted if the publisher has not set the `tag_for_under_age_of_consent` flag.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- InMobi Kotlin SDK version 11.1.0.

#### Version 10.8.8.1
- Removed class-level references to `Context` objects to help with memory leak issues.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- InMobi Kotlin SDK version 10.8.8.

#### Version 10.8.8.0
- Verified compatibility with InMobi Kotlin SDK version 10.8.8.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- InMobi Kotlin SDK version 10.8.8.

#### Version 10.8.7.1
- Native Ads now call destroy() when untrackView is called.
- Verified compatibility with InMobi Kotlin SDK version 10.8.7.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- InMobi Kotlin SDK version 10.8.7.

#### Version 10.8.7.0
- Verified compatibility with InMobi Kotlin SDK version 10.8.7.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- InMobi Kotlin SDK version 10.8.7.

#### Version 10.8.3.1
- Removed account ID and placement ID validation checks on bidding requests.
- For banner bidding requests, removes a validation check that enforces the banner size to map to a standard InMobi ad size. If InMobi bidder bids on a non-standard size, the adapter now allows that request to render.

Built and tested with:
- Google Mobile Ads SDK version 24.2.0.
- InMobi Kotlin SDK version 10.8.3.

#### Version 10.8.3.0
- Verified compatibility with InMobi Kotlin SDK version 10.8.3.

Built and tested with:
- Google Mobile Ads SDK version 24.2.0.
- InMobi Kotlin SDK version 10.8.3.

#### Version 10.8.2.0
- Verified compatibility with InMobi Kotlin SDK version 10.8.2.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- InMobi Kotlin SDK version 10.8.2.

#### Version 10.8.0.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- InMobi Kotlin SDK version 10.8.0.

#### Version 10.8.0.0
- Compile with Java 11 instead of Java 17.
- Verified compatibility with InMobi Kotlin SDK version 10.8.0.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- InMobi Kotlin SDK version 10.8.0.

#### Version 10.7.8.1
- Reverted the minimum required Android API level to 21.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- InMobi Kotlin SDK version 10.7.8.

#### Version 10.7.8.0
- Verified compatibility with InMobi Kotlin SDK version 10.7.8.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- InMobi Kotlin SDK version 10.7.8.

#### Version 10.7.7.0
- Verified compatibility with InMobi Kotlin SDK version 10.7.7.
- Updated the minimum required Android API level to 24.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- InMobi Kotlin SDK version 10.7.7.

#### Version 10.7.5.0
- Verified compatibility with InMobi Kotlin SDK version 10.7.5.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- InMobi Kotlin SDK version 10.7.5.

#### Version 10.7.4.0
- Verified compatibility with InMobi Kotlin SDK version 10.7.4.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- InMobi Kotlin SDK version 10.7.4.

#### Version 10.7.3.0
- Verified compatibility with InMobi Kotlin SDK version 10.7.3.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- InMobi Kotlin SDK version 10.7.3.

#### Version 10.6.7.1
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with InMobi Kotlin SDK version 10.6.7.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- InMobi Kotlin SDK version 10.6.7.

#### Version 10.6.7.0
- Verified compatibility with InMobi Kotlin SDK version 10.6.7.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- InMobi Kotlin SDK version 10.6.7.

#### Version 10.6.6.0
- Verified compatibility with InMobi Kotlin SDK version 10.6.6.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- InMobi Kotlin SDK version 10.6.6.

#### Version 10.6.3.0
- Added watermark support for bidding banner, interstitial and rewarded ads.
- Verified compatibility with InMobi Kotlin SDK version 10.6.3.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- InMobi Kotlin SDK version 10.6.3.

#### Version 10.6.2.0
- Updated the adapter to invoke Google Mobile Ads SDK's mediation callback
`onAdFailedToShow` when InMobi interstitial ads fail to display.
- Verified compatibility with InMobi Kotlin SDK version 10.6.2.

Built and tested with:
- Google Mobile Ads SDK version 22.5.0.
- InMobi Kotlin SDK version 10.6.2.

#### Version 10.6.0.0
- Verified compatibility with InMobi Kotlin SDK version 10.6.0.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- InMobi Kotlin SDK version 10.6.0.

#### Version 10.5.9.0
- Verified compatibility with InMobi Kotlin SDK version 10.5.9.
- Updated the adapter to load InMobi banner ads with the closest supported banner ad sizes instead of the requested ad sizes. This will help reduce InMobi no-fills.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- InMobi Kotlin SDK version 10.5.9.

#### Version 10.5.8.0
- Fixed an issue where the adapter fails to initialize.
- Updated dependencies to resolve class path conflicts.
- Updated the minimum required Google Mobile Ads SDK version to 22.3.0.
- Verified compatibility with InMobi Kotlin SDK version 10.5.8.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- InMobi Kotlin SDK version 10.5.8.

#### Version 10.5.7.1
- Added support to read IAB U.S. Privacy string from shared preferences.
- Added bidding support for banner (includes MREC), interstitial and rewarded
ad formats.
- Updated the minimum required Google Mobile Ads SDK version to 22.2.0.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- InMobi Kotlin SDK version 10.5.7.

#### Version 10.5.7.0
- Verified compatibility with InMobi Kotlin SDK version 10.5.7.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- InMobi Kotlin SDK version 10.5.7.

#### Version 10.5.5.0
- Verified compatibility with InMobi Kotlin SDK version 10.5.5.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- InMobi Kotlin SDK version 10.5.5.

#### Version 10.5.4.1
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- InMobi Kotlin SDK version 10.5.4.

#### Version 10.5.4.0
- Verified compatibility with InMobi Kotlin SDK version 10.5.4.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- InMobi Kotlin SDK version 10.5.4.

#### Version 10.1.2.1
- Added support for forwarding the COPPA value to InMobi SDK.
- Updated the adapter to use the new mediation APIs.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- InMobi SDK version 10.1.2.

#### Version 10.1.2.0
- Verified compatibility with InMobi SDK version 10.1.2.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- InMobi SDK version 10.1.2.

#### Version 10.1.1.0
- Verified compatibility with InMobi SDK version 10.1.1.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- InMobi SDK version 10.1.1.

#### Version 10.0.9.0
- Verified compatibility with InMobi SDK version 10.0.9.
- Updated the minimum required Google Mobile Ads SDK version to 21.3.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- InMobi SDK version 10.0.9.

#### Version 10.0.8.0
- Verified compatibility with InMobi SDK version 10.0.8.
- Updated the minimum required Google Mobile Ads SDK version to 21.2.0.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- InMobi SDK version 10.0.8.

#### Version 10.0.7.0
- Verified compatibility with InMobi SDK version 10.0.7.
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- InMobi SDK version 10.0.7.

#### Version 10.0.6.0
- Verified compatibility with InMobi SDK version 10.0.6.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- InMobi SDK version 10.0.6.

#### Version 10.0.5.0
- Verified compatibility with InMobi SDK version 10.0.5.
- Updated the minimum required Google Mobile Ads SDK version to 20.6.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- InMobi SDK version 10.0.5.

#### Version 10.0.3.0
- Verified compatibility with InMobi SDK version 10.0.3.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- InMobi SDK version 10.0.3.

#### Version 10.0.2.0
- Verified compatibility with InMobi SDK version 10.0.2.
- Updated the minimum required Google Mobile Ads SDK version to 20.5.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- InMobi SDK version 10.0.2.

#### Version 10.0.1.0
- Verified compatibility with InMobi SDK version 10.0.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.4.0.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- InMobi SDK version 10.0.1.

#### Version 9.2.1.0
- Verified compatibility with InMobi SDK version 9.2.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.3.0.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- InMobi SDK version 9.2.1.

#### Version 9.2.0.0
- Verified compatibility with InMobi SDK version 9.2.0.
- Updated the minimum required Google Mobile Ads SDK version to 20.2.0.
- Fixed incorrect error messages.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- InMobi SDK version 9.2.0.

#### Version 9.1.9.0
- Verified compatibility with InMobi SDK version 9.1.9.
- Updated the minimum required Google Mobile Ads SDK version to 20.1.0.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- InMobi SDK version 9.1.9.

#### Version 9.1.7.0
- Verified compatibility with InMobi SDK version 9.1.7.
- Updated the minimum required Google Mobile Ads SDK version to 19.8.0.

Built and tested with:
- Google Mobile Ads SDK version 19.8.0.
- InMobi SDK version 9.1.7.

#### Version 9.1.6.0
- Verified compatibility with InMobi SDK version 9.1.6.
- Updated the minimum required Google Mobile Ads SDK version to 19.7.0.
- Adapter now overrides impression tracking and uses InMobi's impression definition.
- Adapter no longer reads gender and birthday targeting parameters, which are deprecated in the Google Mobile Ads SDK version 19.7.0.
- Migrated to AndroidX

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- InMobi SDK version 9.1.6.

#### Version 9.1.1.0
- Verified compatibility with InMobi SDK version 9.1.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.
- Added descriptive error codes and reasons for adapter load/show failures.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- InMobi SDK version 9.1.1.

#### Version 9.1.0.0
- Verified compatibility with InMobi SDK version 9.1.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.4.0.

Built and tested with:
- Google Mobile Ads SDK version 19.4.0.
- InMobi SDK version 9.1.0.

#### Version 9.0.9.0
- Verified compatibility with InMobi SDK version 9.0.9.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- InMobi SDK version 9.0.9.

#### Version 9.0.8.0
- Removed support for the deprecated NativeAppInstallAd format. Apps should request unified native ads.
- Updated the minimum required Google Mobile Ads SDK version to 19.3.0.
- Verified compatibility with InMobi SDK version 9.0.8.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- InMobi SDK version 9.0.8.

#### Version 9.0.7.1
- Fixed an issue where the adapter did not keep InMobi SDK's initialization state properly.
- Updated the minimum required Google Mobile Ads SDK version to 19.2.0.

Built and tested with:
- Google Mobile Ads SDK version 19.2.0.
- InMobi SDK version 9.0.7.

#### Version 9.0.7.0
- Verified compatibility with InMobi SDK version 9.0.7.
- Updated the adapter to support inline adaptive banner requests.
- Adapter now includes proguard configuration as suggested by [InMobi's guidelines](https://support.inmobi.com/monetize/android-guidelines).

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- InMobi SDK version 9.0.7.

#### Version 9.0.6.0
- Verified compatibility with InMobi SDK version 9.0.6.
- Native ads: Fixed a bug that causes the `primaryView` of InMobi to disappear
while scrolling in native feed integration.
- Native ads: Fixed a bug that causes the `primaryView` of InMobi not being
positioned center inside the `mediaView`.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- InMobi SDK version 9.0.6.

#### Version 9.0.5.0
- Verified compatibility with InMobi SDK version 9.0.5.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- InMobi SDK version 9.0.5.

#### Version 9.0.4.0
- Updated the minimum required Google Mobile Ads SDK version to 19.1.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- InMobi SDK version 9.0.4.

#### Version 9.0.2.0
- Verified compatibility with InMobi SDK version 9.0.2.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.
- Removed bidding capability for banner, interstitial, and rewarded formats.
- Fixed a bug that causes a crash when trying to render a native ad.

Built and tested with
- Google Mobile Ads SDK version 18.3.0.
- InMobi SDK version 9.0.2.

#### Version 7.3.0.1
- Native ads now leverage the unified native ads mediation API.

Built and tested with
- Google Mobile Ads SDK version 18.2.0.
- InMobi SDK version 7.3.0.

#### Version 7.3.0.0
- Verified compatibility with InMobi SDK version 7.3.0.
- Updated the minimum required Google Mobile Ads SDK version to 18.2.0.

#### Version 7.2.9.0
- Added bidding capability to the adapter for banner, interstitial and rewarded ads.
- Verified compatibility with InMobi SDK version 7.2.9.
- Updated the minimum required Google Mobile Ads SDK version to 18.1.1.

#### Version 7.2.7.0
- Verified compatibility with InMobi SDK version 7.2.7.

#### Version 7.2.2.2
- Added support for flexible banner ad sizes.

#### Version 7.2.2.1
- Updated adapter to support new open-beta Rewarded API.
- Updated the minimum required Google Mobile Ads SDK version to 17.2.0.

#### Version 7.2.2.0
- Verified compatibility with InMobi SDK version 7.2.2.

#### Version 7.2.1.0
- Verified compatibility with InMobi SDK version 7.2.1.

#### Version 7.2.0.0
- Verified compatibility with InMobi SDK version 7.2.0.

#### Version 7.1.1.1
- Updated the adapter to invoke the `onRewardedVideoComplete` ad event.

#### Version 7.1.1.0
- Verified compatibility with InMobi SDK version 7.1.1.

#### Version 7.1.0.0
- Added InMobiConsent class which provides updateGDPRConsent() and getConsentObj() methods.
- Verified compatibility with InMobi SDK version 7.1.0.

#### Version 7.0.4.0
- Verified compatibility with InMobi SDK version 7.0.4.

#### Version 7.0.2.0
- Verified compatibility with InMobi SDK version 7.0.2.

#### Version 7.0.1.0
- Updated the adapter to make it compatible with InMobi SDK version 7.0.1.
- Added support for native video ads.
- For native ads, a media view is always returned by the adapter. The adapter
  no longer returns an image asset, instead the media view will display an image
  for static native ads.
- Updated the adapter project for Android Studio 3.0.

#### Version 6.2.4.0
- Verified compatibility with InMobi SDK version 6.2.4.

#### Version 6.2.3.0
- Changed the version naming system to
  [InMobi SDK version].[adapter patch version].

#### Earlier versions
- Adds support for banners, interstitials, rewarded video and native ad formats.
