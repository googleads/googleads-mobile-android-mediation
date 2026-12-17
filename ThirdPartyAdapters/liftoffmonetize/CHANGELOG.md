## Liftoff Monetize Android Mediation Adapter Changelog

#### Next Version
- The published artifacts now include Gradle Module Metadata (`.module` file).
- Fixed a crash (`Canvas: trying to use a recycled bitmap`) when reusing a `NativeAdView` across native ads by decoding Liftoff's local app icon drawable in the adapter instead of passing the publisher's icon `ImageView` to `NativeAd.registerViewForInteraction()`.

#### Version 7.8.1.0
- Verified compatibility with Vungle SDK 7.8.1.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Vungle SDK version 7.8.1.

#### Version 7.8.0.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Support mediation partner name on Vungle ad requests before load.
- Verified compatibility with Vungle SDK 7.8.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- Vungle SDK version 7.8.0.

#### Version 7.7.9.0
- Verified compatibility with Vungle SDK 7.7.9.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- Vungle SDK version 7.7.9.

#### Version 7.7.8.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Vungle SDK version 7.7.8.

#### Version 7.7.8.0
- Verified compatibility with Vungle SDK 7.7.8.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Vungle SDK version 7.7.8.

#### Version 7.7.7.0
- Removed the `canPlayAd()` check before showing app open ads so the Liftoff SDK handles the not-ready case and fires its own failure callback.
- Made the app open and interstitial ad objects nullable and added null checks before `play()`.
- Added logging using `VungleMediationLogger` when the app open, interstitial, or rewarded (waterfall and bidding) ad instance is null at show time.
- Verified compatibility with Vungle SDK 7.7.7.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.0.
- Vungle SDK version 7.7.7.

#### Version 7.7.6.0
- Verified compatibility with Vungle SDK 7.7.6.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.0.
- Vungle SDK version 7.7.6.

#### Version 7.7.4.2
- Maps `AgeRestrictedTreatment` to Liftoff Monetize's COPPA API.
- Removed the old API implementations for the following waterfall ad formats:
  Banner, Interstitial.
- Updated the adapter to use `loadBannerAd` for Waterfall Banner ads and
  `loadInterstitialAd` for Waterfall Interstitial ads.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Vungle SDK version 7.7.4.

#### Version 7.7.4.1
- Added logging using `VungleMediationLogger` to highlight the case when multiple app ids are detected.

Built and tested with:
- Google Mobile Ads SDK version 25.3.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.

#### Version 7.7.4.0
- Added `MediationInterstitialAd` implementation to the interstitial ad format.
- Verified compatibility with Vungle SDK 7.7.4.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Vungle SDK version 7.7.4.

#### Version 7.7.2.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Added logging using `VungleMediationLogger` for adaptive banner size mismatch.
- Set the `adapterAdFormat` property in BaseAd.
- Verified compatibility with Vungle SDK 7.7.2.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- Vungle SDK version 7.7.2.

#### Version 7.7.1.0
- Verified compatibility with Vungle SDK 7.7.1.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- Vungle SDK version 7.7.1.

#### Version 7.7.0.1
- Added support for publishers to configure
`com.vungle.ads.AdConfig.setBackButtonImmediatelyEnabled` for app open ads using
mediation extras.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Vungle SDK version 7.7.0.

#### Version 7.7.0.0
- Verified compatibility with Vungle SDK 7.7.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Vungle SDK version 7.7.0.

#### Version 7.6.3.1
- Added support for forwarding the tagForUnderAgeOfConsent Google Mobile Ads SDK
parameter to the Liftoff Monetize SDK.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Vungle SDK version 7.6.3.

#### Version 7.6.3.0
- Verified compatibility with Vungle SDK 7.6.3.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Vungle SDK version 7.6.3.

#### Version 7.6.2.0
- Verified compatibility with Vungle SDK 7.6.2.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Vungle SDK version 7.6.2.

#### Version 7.6.1.0
- Verified compatibility with Vungle SDK 7.6.1.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Vungle SDK version 7.6.1.

#### Version 7.6.0.0
- Verified compatibility with Vungle SDK 7.6.0.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Vungle SDK version 7.6.0.

#### Version 7.5.1.1
- Removed class-level references to Context. Can help reduce memory leak issues.
- Added new API implementation for Waterfall Banner ad.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Vungle SDK version 7.5.1.

#### Version 7.5.1.0
- Verified compatibility with Vungle SDK 7.5.1.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Vungle SDK version 7.5.1.

#### Version 7.5.0.1
- Sets `overrideImpressionRecording` to true for both waterfall and RTB native ads.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Vungle SDK version 7.5.0.

#### Version 7.5.0.0
- Verified compatibility with Vungle SDK 7.5.0.

Built and tested with:
- Google Mobile Ads SDK version 24.2.0.
- Vungle SDK version 7.5.0.

#### Version 7.4.3.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Vungle SDK version 7.4.3.

#### Version 7.4.3.0
- Verified compatibility with Vungle SDK 7.4.3.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Vungle SDK version 7.4.3.

#### Version 7.4.2.0
- Verified compatibility with Vungle SDK 7.4.2.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- Vungle SDK version 7.4.2.

#### Version 7.4.1.0
- Verified compatibility with Vungle SDK 7.4.1.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Vungle SDK version 7.4.1.

#### Version 7.4.0.1
- Added custom ad size support for bidding and waterfall banner ads.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Vungle SDK version 7.4.0.

#### Version 7.4.0.0
- Extended the `VungleInterstitialAdapter` class from `VungleMediationAdapter`
  to add waterfall support for the app open ad format on Google Ad Manager.
- Verified compatibility with Vungle SDK 7.4.0.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Vungle SDK version 7.4.0.

#### Version 7.3.2.0
- Verified compatibility with Vungle SDK 7.3.2.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Vungle SDK version 7.3.2.

#### Version 7.3.1.0
- Verified compatibility with Vungle SDK 7.3.1.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Vungle SDK version 7.3.1.

#### Version 7.3.0.0
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with Vungle SDK 7.3.0.
- Added waterfall and bidding support for app open ad format.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Vungle SDK version 7.3.0.

#### Version 7.1.0.0
- Verified compatibility with Vungle SDK 7.1.0.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Vungle SDK version 7.1.0.

#### Version 7.0.0.1
- Fixed an issue where Google Mobile Ads SDK was not recording impressions for bidding native ads.
- Reverted the adapter to depend on Google Mobile Ads SDK version 22.3.0.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Vungle SDK version 7.0.0.

#### Version 7.0.0.0
- Added support to load multiple ads with the same placement ID for all waterfall ad formats.
- Rebranded adapter name from Vungle to Liftoff Monetize.
- Verified compatibility with Vungle SDK 7.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.4.0.
- Vungle SDK version 7.0.0.

#### Version 6.12.1.1
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Vungle SDK version 6.12.1.

#### Version 6.12.1.0
- Verified compatibility with Vungle SDK 6.12.1.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- Vungle SDK version 6.12.1.

#### Version 6.12.0.1
- Added bidding support for banner ad format.
- Verified compatibility with Vungle SDK 6.12.0.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- Vungle SDK version 6.12.0.

#### Version 6.12.0.0
- Added waterfall mediation and bidding support for rewarded interstitial ad format.
- Added bidding support for native ad format.

Built and tested with:
- Google Mobile Ads SDK version 21.1.0.
- Vungle SDK version 6.12.0.

#### Version 6.11.0.3
- Added waterfall mediation support for native ad format.
- Updated the minimum required Google Mobile Ads SDK version to 21.1.0.

Built and tested with:
- Google Mobile Ads SDK version 21.1.0.
- Vungle SDK version 6.11.0.

#### Version 6.11.0.2
- Added support for loading multiple ads for the same placement ID in rewarded bidding ads.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Vungle SDK version 6.11.0.

#### Version 6.11.0.1
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Vungle SDK version 6.11.0.

#### Version 6.11.0.0
- Verified compatibility with Vungle SDK 6.11.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Vungle SDK version 6.11.0.

#### Version 6.10.5.0
- Verified compatibility with Vungle SDK 6.10.5.
- Updated the minimum required Google Mobile Ads SDK version to 20.6.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Vungle SDK version 6.10.5.

#### Version 6.10.4.0
- Verified compatibility with Vungle SDK 6.10.4.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- Vungle SDK version 6.10.4.

#### Version 6.10.3.0
- Verified compatibility with Vungle SDK 6.10.3.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- Vungle SDK version 6.10.3.

#### Version 6.10.2.1
- Verified compatibility with Vungle SDK 6.10.2.
- Added bidding support for interstitial and rewarded ad formats.
- Updated the minimum required Google Mobile Ads SDK version to 20.5.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- Vungle SDK version 6.10.2.

#### Version 6.10.2.0
- Verified compatibility with Vungle SDK 6.10.2.
- Fixed an adapter issue by replacing parameter `serverParameters`, with `mediationExtras` to obtain Vungle network-specific parameters, when requesting Banner and Interstitial ads.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- Vungle SDK version 6.10.2.

#### Version 6.10.1.0
- Verified compatibility with Vungle SDK 6.10.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.3.0.
- MREC Ads are now supported with Vungle's banner API.
- Updated standardized error codes and messages.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- Vungle SDK version 6.10.1.

#### Version 6.9.1.1
- Updated the minimum required Google Mobile Ads SDK version to 20.0.0.

Built and tested with:
- Google Mobile Ads SDK version 20.0.0.
- Vungle SDK version 6.9.1.

#### Version 6.9.1.0
- Verified compatibility with Vungle SDK 6.9.1.
- Added support for OMSDK.
- Various bug fixes.
- Rewarded Ad Support for Vungle onAdViewed callback.
- Updated the minimum required Google Mobile Ads SDK version to 19.7.0.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- Vungle SDK version 6.9.1.

#### Version 6.8.1.1
- Updated the minimum required Google Mobile Ads SDK version to 19.6.0.

Built and tested with:
- Google Mobile Ads SDK version 19.6.0.
- Vungle SDK version 6.8.1.

#### Version 6.8.1.0
- Verified compatibility with Vungle SDK 6.8.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- Vungle SDK version 6.8.1.

#### Version 6.8.0.0
- Verified compatibility with Vungle SDK 6.8.0.
- Updated the adapter to not forward `onAdClosed()` when banner ads are refreshed or destroyed.
- Remove `FlexFeed` and `FlexView` (deprecated in Vungle 6.8.0).
- Updated the minimum required Google Mobile Ads SDK version to 19.4.0.

Built and tested with:
- Google Mobile Ads SDK version 19.4.0.
- Vungle SDK version 6.8.0.

#### Version 6.7.1.0
- Verified compatibility with Vungle SDK 6.7.1.
- Fixed a bug where ads wouldn't load if an ad was loaded using an application context.
- Updated `targetSdkVersion` to API 29.
- Updated the minimum required Google Mobile Ads SDK version to 19.3.0.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- Vungle SDK version 6.7.1.

#### Version 6.7.0.0
- Verified compatibility with Vungle SDK 6.7.0.
- Updated the adapter to support inline adaptive banner requests.
- Interstitial and rewarded ads are now unmuted by default.
- Interstitial ads now forward the `onAdLeftApplication()` callback when clicked.
- Updated the minimum required Google Mobile Ads SDK version to 19.2.0.

Built and tested with:
- Google Mobile Ads SDK version 19.2.0.
- Vungle SDK version 6.7.0.

#### Version 6.5.3.0
- Verified compatibility with Vungle SDK 6.5.3.
- Add support for the newly-introduced Vungle's Banner format.
- Updated the minimum required Google Mobile Ads SDK version to 19.0.1.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- Vungle SDK version 6.5.3.

#### Version 6.4.11.1
- Fixed an issue where banner ads failed to refresh.

#### Version 6.4.11.0
- Verified compatibility with Vungle SDK 6.4.11.
- Added support for banner ads.
- Migrated the adapter to AndroidX.
- Updated the minimum required Google Mobile Ads SDK version to 18.2.0.

#### Version 6.3.24.1
- Updated adapter to support new open-beta Rewarded API.
- Updated the minimum required Google Mobile Ads SDK version to 17.2.0.

#### Version 6.3.24.0
- Verified compatibility with Vungle SDK 6.3.24.

#### Version 6.3.17.0
- Verified compatibility with Vungle SDK 6.3.17.

#### Version 6.3.12.0
- Verified compatibility with Vungle SDK 6.3.12.

#### Version 6.2.5.1
- Updated the adapter to invoke the `onRewardedVideoComplete()` ad event.

#### Version 6.2.5.0
- Verified compatibility with Vungle SDK 6.2.5.

#### Version 5.3.2.1
- Updated adapter to correctly report clicks to the Google Mobile Ads SDK.

#### Version 5.3.2.0
- Verified compatibility with Vungle SDK 5.3.2.
- Updated the Adpater project for Android Studio 3.0.
- Added the following methods to Bundle builder class.
    - `setOrdinalViewCount` : This field is used to pass the mediation ordinal,
      whenever Publisher receives the ordinal data reports from Vungle.
    - `setFlexViewCloseTimeInSec` : This option is used to make flex view ads
      dismiss on their own after the specified number of seconds.

#### Version 5.3.0.0
- Verified compatibility with Vungle SDK 5.3.0.

#### Version 5.1.0.0
- Updated the adapter to make it compatible with Vungle SDK 5.1.0.
- Changed the version naming system to
  [Vungle SDK version].[adapter patch version].

#### Earlier versions
- Added support for interstitial and rewarded video ad formats.
