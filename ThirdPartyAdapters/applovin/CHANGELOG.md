## AppLovin Android Mediation Adapter Changelog

#### Next Version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 13.7.1.0
- Verified compatibility with AppLovin SDK 13.7.1.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- AppLovin SDK version 13.7.1.

#### Version 13.7.0.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Verified compatibility with AppLovin SDK 13.7.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- AppLovin SDK version 13.7.0.

#### Version 13.6.4.2
- Added `setTestDeviceAdvertisingIds` API to `AppLovinMediationAdapter` to support AppLovin SDK test mode registration.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- AppLovin SDK version 13.6.4.

#### Version 13.6.4.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA Next-Gen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- AppLovin SDK version 13.6.4.

#### Version 13.6.4.0
- Removed the old API implementation for loading Waterfall Banner ads. Adapter
  will now use the new API implementation in `AppLovinMediationAdapter` for
  loading Waterfall Banner ads.
- Updated to report ad impression when AppLovin interstitial ad is displayed.
- Verified compatibility with AppLovin SDK 13.6.4.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- AppLovin SDK version 13.6.4.

#### Version 13.6.3.0
- Filter age-restricted requests for AppLovin SDK when new `AgeRestrictedTreatment` is set to `CHILD`.
- Verified compatibility with AppLovin SDK 13.6.3.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- AppLovin SDK version 13.6.3.

#### Version 13.6.2.0
- Verified compatibility with AppLovin SDK 13.6.2.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- AppLovin SDK version 13.6.2.

#### Version 13.6.1.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Verified compatibility with AppLovin SDK 13.6.1.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- AppLovin SDK version 13.6.1.

#### Version 13.6.0.0
- Verified compatibility with AppLovin SDK 13.6.0.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- AppLovin SDK version 13.6.0.

#### Version 13.5.1.0
- Verified compatibility with AppLovin SDK 13.5.1.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- AppLovin SDK version 13.5.1.

#### Version 13.5.0.1
- Added Waterfall support for App Open ad format.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- AppLovin SDK version 13.5.0.

#### Version 13.5.0.0
- Verified compatibility with AppLovin SDK 13.5.0.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- AppLovin SDK version 13.5.0.

#### Version 13.4.0.1
- Removed old interstitial API implementation. Note: New interstitial API
  implementation already exists in the adapter and GMA SDK will use that.
- Removed class-level references to Context. Can help reduce memory leak issues.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- AppLovin SDK version 13.4.0.

#### Version 13.4.0.0
- Verified compatibility with AppLovin SDK 13.4.0.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- AppLovin SDK version 13.4.0.

#### Version 13.3.1.1
- Removed 300x250 banner size support.
- Fixes banner's height issue.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- AppLovin SDK version 13.3.1.

#### Version 13.3.1.0
- Verified compatibility with AppLovin SDK 13.3.1.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- AppLovin SDK version 13.3.1.

#### Version 13.3.0.0
- Verified compatibility with AppLovin SDK 13.3.0.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- AppLovin SDK version 13.3.0.

#### Version 13.2.0.1
- Updated the adapter to set plugin version when initializing Applovin SDK. This fixes an initialization error some publishers were facing on 13.2.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.2.0.
- AppLovin SDK version 13.2.0.

#### Version 13.2.0.0
- Updated the adapter to support `onUserEarnedReward` on `videoPlaybackEnded` callback.
- Updated the adapter to use new AppLovin API for initialization.
- Verified compatibility with AppLovin SDK 13.2.0.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- AppLovin SDK version 13.2.0.

#### Version 13.1.0.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- AppLovin SDK version 13.1.0.

#### Version 13.1.0.0
- Verified compatibility with AppLovin SDK 13.1.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- AppLovin SDK version 13.1.0.

#### Version 13.0.1.1
- Added support to load a second ad with the same ad unit if the first ad has
been loaded but not yet shown.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- AppLovin SDK version 13.0.1.

#### Version 13.0.1.0
- Verified compatibility with AppLovin SDK 13.0.1.

Built and tested with:
- Google Mobile Ads SDK version 23.4.0.
- AppLovin SDK version 13.0.1.

#### Version 13.0.0.1
- Disabled AppLovin mediation automatically for apps that declare either of the following settings with the Google Mobile Ads SDK:
  * [Child-directed setting](https://developers.google.com/admob/android/targeting#child-directed_setting)
  * [Users under the age of consent](https://developers.google.com/admob/android/targeting#users_under_the_age_of_consent)

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- AppLovin SDK version 13.0.0.

#### Version 13.0.0.0
- Verified compatibility with AppLovin SDK 13.0.0.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- AppLovin SDK version 13.0.0.

#### Version 12.6.1.0
- Verified compatibility with AppLovin SDK 12.6.1.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- AppLovin SDK version 12.6.1.

#### Version 12.6.0.0
- Verified compatibility with AppLovin SDK 12.6.0.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- AppLovin SDK version 12.6.0.

#### Version 12.5.0.1
- Added functionality to load a second interstitial or rewarded ad after the
previous ad is loaded, if enabled through server parameters.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- AppLovin SDK version 12.5.0.

#### Version 12.5.0.0
- Updated the minimum required Google Mobile Ads SDK version to 23.1.0.
- Verified compatibility with AppLovin SDK 12.5.0.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- AppLovin SDK version 12.5.0.

#### Version 12.4.3.0
- Verified compatibility with AppLovin SDK 12.4.3.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- AppLovin SDK version 12.4.3.

#### Version 12.4.2.0
- Verified compatibility with AppLovin SDK 12.4.2.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- AppLovin SDK version 12.4.2.

#### Version 12.4.0.0
- Verified compatibility with AppLovin SDK 12.4.0.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- AppLovin SDK version 12.4.0.

#### Version 12.3.1.0
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with AppLovin SDK 12.3.1.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- AppLovin SDK version 12.3.1.

#### Version 12.3.0.0
- Verified compatibility with AppLovin SDK 12.3.0.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- AppLovin SDK version 12.3.0.

#### Version 12.2.0.0
- Verified compatibility with AppLovin SDK 12.2.0.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- AppLovin SDK version 12.2.0.

#### Version 12.1.0.1
- Added the possibility to load interstitial or rewarded ad right after
requesting to show them if the server parameters are enabled.

Built and tested with:
- Google Mobile Ads SDK version 22.5.0.
- AppLovin SDK version 12.1.0.

#### Version 12.1.0.0
- Verified compatibility with AppLovin SDK 12.1.0.
- Fixed an issue that could cause `AppLovinSdkSettings` to be ignored.
- Adapter no longer checks for the AppLovin SDK key from the `AndroidManifest.xml` file.
- Updated the minimum required Google Mobile Ads SDK version to 22.5.0.

Built and tested with:
- Google Mobile Ads SDK version 22.5.0.
- AppLovin SDK version 12.1.0.

#### Version 11.11.3.0
- Verified compatibility with AppLovin SDK 11.11.3.
- Updated the minimum required Google Mobile Ads SDK version to 22.3.0.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- AppLovin SDK version 11.11.3.

#### Version 11.11.2.0
- Verified compatibility with AppLovin SDK 11.11.2.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- AppLovin SDK version 11.11.2.

#### Version 11.11.1.0
- Verified compatibility with AppLovin SDK 11.11.1.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- AppLovin SDK version 11.11.1.

#### Version 11.10.1.0
- Verified compatibility with AppLovin SDK 11.10.1.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- AppLovin SDK version 11.10.1.

#### Version 11.9.0.0
- Verified compatibility with AppLovin SDK 11.9.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- AppLovin SDK version 11.9.0.

#### Version 11.8.2.1
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- AppLovin SDK version 11.8.2.

#### Version 11.8.2.0
- Verified compatibility with AppLovin SDK 11.8.2.
- Added watermark support for bidding ads.
- Added support for MREC size banner ads.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- AppLovin SDK version 11.8.2.

#### Version 11.7.1.0
- Verified compatibility with AppLovin SDK 11.7.1.
- Updated the minimum required Google Mobile Ads SDK version to 21.5.0.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- AppLovin SDK version 11.7.1.

#### Version 11.7.0.0
- Verified compatibility with AppLovin SDK 11.7.0.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- AppLovin SDK version 11.7.0.

#### Version 11.6.1.0
- Verified compatibility with AppLovin SDK 11.6.1.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- AppLovin SDK version 11.6.1.

#### Version 11.6.0.0
- Verified compatibility with AppLovin SDK 11.6.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- AppLovin SDK version 11.6.0.

#### Version 11.5.5.0
- Verified compatibility with AppLovin SDK 11.5.5.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- AppLovin SDK version 11.5.5.

#### Version 11.5.4.0
- Verified compatibility with AppLovin SDK 11.5.4.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- AppLovin SDK version 11.5.4.

#### Version 11.5.3.1
- Fixed an issue that can cause `NullPointerException` when loading rewarded ads.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- AppLovin SDK version 11.5.3.

#### Version 11.5.3.0
- Verified compatibility with AppLovin SDK 11.5.3.
- Updated the minimum required Google Mobile Ads SDK version to 21.3.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- AppLovin SDK version 11.5.3.

#### Version 11.5.2.0
- Fixed an issue where rewarded ad requests continuously fail if the initial rewarded ad request times out.
- Verified compatibility with AppLovin SDK 11.5.2.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- AppLovin SDK version 11.5.2.

#### Version 11.5.1.0
- Verified compatibility with AppLovin SDK 11.5.1.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- AppLovin SDK version 11.5.1.

#### Version 11.5.0.0
- Verified compatibility with AppLovin SDK 11.5.0.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- AppLovin SDK version 11.5.0.

#### Version 11.4.6.0
- Verified compatibility with AppLovin SDK 11.4.6.
- Updated the minimum required Google Mobile Ads SDK version to 21.2.0.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0.
- AppLovin SDK version 11.4.6.

#### Version 11.4.5.0
- Verified compatibility with AppLovin SDK 11.4.5.
- Updated the minimum required Google Mobile Ads SDK version to 21.1.0.

Built and tested with:
- Google Mobile Ads SDK version 21.1.0.
- AppLovin SDK version 11.4.5.

#### Version 11.4.4.0
- Verified compatibility with AppLovin SDK 11.4.4.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- AppLovin SDK version 11.4.4.

#### Version 11.4.3.0
- Verified compatibility with AppLovin SDK 11.4.3.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- AppLovin SDK version 11.4.3.

#### Version 11.4.2.0
- Verified compatibility with AppLovin SDK 11.4.2.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- AppLovin SDK version 11.4.2.

#### Version 11.4.0.0
- Verified compatibility with AppLovin SDK 11.4.0.
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- AppLovin SDK version 11.4.0.

#### Version 11.3.3.0
- Verified compatibility with AppLovin SDK 11.3.3.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- AppLovin SDK version 11.3.3.

#### Version 11.3.2.0
- Verified compatibility with AppLovin SDK 11.3.2.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- AppLovin SDK version 11.3.2.

#### Version 11.3.1.0
- Verified compatibility with AppLovin SDK 11.3.1.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- AppLovin SDK version 11.3.1.

#### Version 11.3.0.0
- Verified compatibility with AppLovin SDK 11.3.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- AppLovin SDK version 11.3.0.

#### Version 11.2.2.0
- Verified compatibility with AppLovin SDK 11.2.2.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- AppLovin SDK version 11.2.2.

#### Version 11.2.1.0
- Verified compatibility with AppLovin SDK 11.2.1.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- AppLovin SDK version 11.2.1.

#### Version 11.1.3.0
- Verified compatibility with AppLovin SDK 11.1.3.
- Updated the minimum required Google Mobile Ads SDK version to 20.6.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- AppLovin SDK version 11.1.3.

#### Version 11.1.2.0
- Verified compatibility with AppLovin SDK 11.1.2.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- AppLovin SDK version 11.1.2.

#### Version 11.1.0.0
- Verified compatibility with AppLovin SDK 11.1.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- AppLovin SDK version 11.1.0.

#### Version 11.0.0.0
- Verified compatibility with AppLovin SDK 11.0.0.
- Updated the `AppLovinMediationAdapter.getSdkSettings()` method to require a `Context` parameter.
- Updated the minimum required Google Mobile Ads SDK version to 20.5.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- AppLovin SDK version 11.0.0.

#### Version 10.3.5.0
- Verified compatibility with AppLovin SDK 10.3.5.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- AppLovin SDK version 10.3.5.

#### Version 10.3.4.0
- Verified compatibility with AppLovin SDK 10.3.4.
- Updated the minimum required Google Mobile Ads SDK version to 20.4.0.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- AppLovin SDK version 10.3.4.

#### Version 10.3.3.0
- Verified compatibility with AppLovin SDK 10.3.3.
- Updated the minimum required Google Mobile Ads SDK version to 20.3.0.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- AppLovin SDK version 10.3.3.

#### Version 10.3.2.0
- Verified compatibility with AppLovin SDK 10.3.2.
- Added standardized adapter error codes and messages.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- AppLovin SDK version 10.3.2.

#### Version 10.3.1.0
- Verified compatibility with AppLovin SDK 10.3.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.2.0.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- AppLovin SDK version 10.3.1.

#### Version 10.3.0.0
- Verified compatibility with AppLovin SDK 10.3.0.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- AppLovin SDK version 10.3.0.

#### Version 10.2.1.0
- Verified compatibility with AppLovin SDK 10.2.1.
- The adapter will now attempt to initialize the AppLovin SDK before requesting ads.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- AppLovin SDK version 10.2.1.

#### Version 10.2.0.0
- Verified compatibility with AppLovin SDK 10.2.0.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- AppLovin SDK version 10.2.0.

#### Version 10.1.2.0
- Verified compatibility with AppLovin SDK 10.1.2.
- Updated the minimum required Google Mobile Ads SDK version to 20.1.0.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- AppLovin SDK version 10.1.2.

#### Version 10.0.1.0
- Verified compatibility with AppLovin SDK 10.0.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.0.0.
- Updated AppLovin adapter for new gradle publication settings.

Built and tested with:
- Google Mobile Ads SDK version 20.0.0.
- AppLovin SDK version 10.0.1.

#### Version 9.15.2.0
- Verified compatibility with AppLovin SDK 9.15.2.
- Updated the minimum required Google Mobile Ads SDK version to 19.7.0.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- AppLovin SDK version 9.15.2.

#### Version 9.14.12.0
- Verified compatibility with AppLovin SDK 9.14.12.
- Updated the minimum required Google Mobile Ads SDK version to 19.6.0.

Built and tested with:
- Google Mobile Ads SDK version 19.6.0.
- AppLovin SDK version 9.14.12.

#### Version 9.14.7.0
- Verified compatibility with AppLovin SDK 9.14.7.
- Added the `AppLovinMediationAdapter.getSdkSettings()` method. Publishers may now configure AppLovin SDK settings through these options.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- AppLovin SDK version 9.14.7.

#### Version 9.14.6.0
- Verified compatibility with AppLovin SDK 9.14.6.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- AppLovin SDK version 9.14.6.

#### Version 9.14.5.0
- Verified compatibility with AppLovin SDK 9.14.5.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- AppLovin SDK version 9.14.5.

#### Version 9.14.4.0
- Removed support for Native ads and Medium Rectangle banner ads.
- Adapter can now load and request ads using an `Application` context.
- Verified compatibility with AppLovin SDK 9.14.4.

Built and tested with:
- Google Mobile Ads SDK version 19.4.0.
- AppLovin SDK version 9.14.4.

#### Version 9.13.4.0
- Verified compatibility with AppLovin SDK 9.13.4.
- Updated the minimum required Google Mobile Ads SDK version to 19.4.0.

Built and tested with:
- Google Mobile Ads SDK version 19.4.0.
- AppLovin SDK version 9.13.4.

#### Version 9.13.3.0
- Verified compatibility with AppLovin SDK 9.13.3.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- AppLovin SDK version 9.13.3.

#### Version 9.13.2.0
- Verified compatibility with AppLovin SDK 9.13.2.
- Updated the minimum required Google Mobile Ads SDK version to 19.3.0.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- AppLovin SDK version 9.13.2.

#### Version 9.13.1.0
- Verified compatibility with AppLovin SDK 9.13.1.
- Adapter now throws an error if multiple interstitial ads are requested using the same Zone ID.

Built and tested with:
- Google Mobile Ads SDK version 19.2.0.
- AppLovin SDK version 9.13.1.

#### Version 9.13.0.0
- Updated the adapter to support inline adaptive banner requests.
- Verified compatibility with AppLovin SDK 9.13.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.2.0.

Built and tested with:
- Google Mobile Ads SDK version 19.2.0.
- AppLovin SDK version 9.13.0.

#### Version 9.12.8.0
- Verified compatibility with AppLovin SDK 9.12.8.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.8.

#### Version 9.12.7.0
- Verified compatibility with AppLovin SDK 9.12.7.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.7.

#### Version 9.12.6.1
- Fixed bug introduced in [9.11.4.1](https://github.com/googleads/googleads-mobile-android-mediation/blob/main/ThirdPartyAdapters/applovin/CHANGELOG.md#version-91141) where bidding banner ads timeout.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.6.

#### Version 9.12.6.0
- Verified compatibility with AppLovin SDK 9.12.6.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.6.

#### Version 9.12.5.0
- Verified compatibility with AppLovin SDK 9.12.5.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.5.

#### Version 9.12.4.0
- Verified compatibility with AppLovin SDK 9.12.4.
- Adapter now requires an `Activity` context to initialize and load ads from AppLovin.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.4.

#### Version 9.12.3.0
- Verified compatibility with AppLovin SDK 9.12.3.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.3.

#### Version 9.12.2.0
- Verified compatibility with AppLovin SDK 9.12.2.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.2.

#### Version 9.12.1.0
- Verified compatibility with AppLovin SDK 9.12.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.1.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- AppLovin SDK version 9.12.1.

#### Version 9.12.0.0
- Verified compatibility with AppLovin SDK 9.12.0.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- AppLovin SDK version 9.12.0.

#### Version 9.11.4.1
- Fixed an issue that may cause bidding banner/interstitial ad requests to timeout.
- Added descriptive error codes and reasons for adapter load/show failures.
- Updated the minimum required Google Mobile Ads SDK version to 19.0.1.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- AppLovin SDK version 9.11.4.

#### Version 9.11.4.0
- Verified compatibility with AppLovin SDK 9.11.4.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- AppLovin SDK version 9.11.4.

#### Version 9.11.2.0
- Verified compatibility with AppLovin SDK 9.11.2.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- AppLovin SDK version 9.11.2.

#### Version 9.11.1.0
- Verified compatibility with AppLovin SDK 9.11.1.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- AppLovin SDK version 9.11.1.

#### Version 9.10.5.0
- Verified compatibility with AppLovin SDK 9.10.5.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- AppLovin SDK version 9.10.5.

#### Version 9.9.1.2
- Removed all references to AppLovin placement ID.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- AppLovin SDK version 9.9.1.

#### Version 9.9.1.1
- Native ads now leverage the unified native ads mediation API.

Built and tested with:
- Google Mobile Ads SDK version 18.2.0.
- AppLovin SDK version 9.9.1.

#### Version 9.9.1.0
- Verified compatibility with AppLovin SDK 9.9.1.
- Updated the minimum required Google Mobile Ads SDK version to 18.2.0.

#### Version 9.8.0.0
- Verified compatibility with AppLovin SDK 9.8.0.
- Updated the minimum required Google Mobile Ads SDK version to 18.1.1.

#### Version 9.7.2.0
- Verified compatibility with AppLovin SDK 9.7.2.
- Updated the minimum required Google Mobile Ads SDK version to 18.1.0.

#### Version 9.4.2.0
- Added bidding capability to the adapter for banner, interstitial and rewarded ads.
- Added support for flexible banner ad sizes.
- Verified compatibility with AppLovin SDK 9.4.2.

#### Version 9.2.1.1
- Updated adapter to support new open-beta Rewarded API.
- Updated the minimum required Google Mobile Ads SDK version to 17.2.0.

#### Version 9.2.1.0
- Verified compatibility with AppLovin SDK 9.2.1

#### Version 9.1.3.0
- Removed support for placements as they were deprecated by AppLovin SDK.
- Verified compatibility with AppLovin SDK 9.1.3

#### Version 9.1.0.0
- Verified compatibility with AppLovin SDK 9.1.0

#### Version 8.1.4.0
- Verified compatibility with AppLovin SDK 8.1.4

#### Version 8.1.3.0
- Verified compatibility with AppLovin SDK 8.1.3

#### Version 8.1.0.0
- Verified compatibility with AppLovin SDK 8.1.0

#### Version 8.0.2.1
- Updated the adapter to invoke the `onRewardedVideoComplete()` ad event.

#### Version 8.0.2.0
- Verified compatibility with AppLovin SDK 8.0.2

#### Version 8.0.1.1
- Added support for native ads.
- Set AdMob as mediation provider on the AppLovin SDK.

#### Version 8.0.1.0
- Verified compatibility with AppLovin SDK 8.0.1

#### Version 8.0.0.0
- Verified compatibility with AppLovin SDK 8.0.0

#### Version 7.8.6.0
- Verified compatibility with AppLovin SDK 7.8.6

#### Version 7.8.5.0
- Added support for zones and smart banners.
- Verified compatibility with AppLovin SDK 7.8.5.

#### Version 7.7.0.0
- Verified compatibility with AppLovin SDK 7.7.0.

#### Version 7.6.2.0
- Verified compatibility with AppLovin SDK 7.6.2.

#### Version 7.6.1.0
- Verified compatibility with AppLovin SDK 7.6.1.

#### Version 7.6.0.0
- Verified compatibility with AppLovin SDK 7.6.0.

#### Version 7.5.0.0
- Verified compatibility with AppLovin SDK 7.5.0.

#### Version 7.4.1.1
- Added support for banner ads.

#### Version 7.4.1.0
- Verified compatibility with AppLovin SDK 7.4.1.

#### Version 7.3.2.0
- Added support for interstitial ads.

#### Earlier versions
- Added support for rewarded video ads.
