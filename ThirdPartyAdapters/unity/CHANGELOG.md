## Unity Ads Android Mediation Adapter Changelog

#### Next Version
- Maps `AgeRestrictedTreatment` to Unity Ads SDK privacy settings.
- Updated the adapter to use only the current Unity Ads public APIs (`InitializationConfiguration`,
  `InterstitialAd`, `RewardedAd`, `BannerAd`, `TokenConfiguration`, `UnityAdsError`). The adapter no
  longer uses the deprecated `IUnityAds*Listener`, `UnityAds.load()`/`show()`, `MetaData`,
  `MediationMetaData` or `BannerView` APIs.
- Unity Ads error codes are now derived from `UnityAdsError.getCode()`.
- Mediation info (AdMob, Google Mobile Ads SDK version and adapter version) is now passed via
  `MediationInfo`, and privacy signals via `UnityAds.setUserConsent()` and
  `UnityAds.setNonBehavioral()`.

#### Version 4.22.0.0
- Added `UnityMediationAdapter.setTestMode()` and `UnityMediationAdapter.isTestMode()` to allow enabling test mode on the Unity Ads SDK.
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Updated the adapter to write mediation metadata before collecting bidding signals and report the Google Mobile Ads SDK version in `MediationMetaData`.
- Verified compatibility with Unity Ads SDK 4.22.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Unity Ads SDK version 4.22.0.

#### Version 4.21.0.0
- Verified compatibility with Unity Ads SDK 4.21.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- Unity Ads SDK version 4.21.0.

#### Version 4.20.1.0
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).
- Verified compatibility with Unity Ads SDK 4.20.1.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Unity Ads SDK version 4.20.1.

#### Version 4.20.0.1
- Removed adapter requirement of an Activity context for loading banner ads.
- Updated bidding signal collection to fail and report an error if an empty
  signal is received.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Unity Ads SDK version 4.20.0.

#### Version 4.20.0.0
- Verified compatibility with Unity Ads SDK 4.20.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- Unity Ads SDK version 4.20.0.

#### Version 4.19.0.1
- Adapter now automatically forwards GDPR consent found inside `IABTCF_AddtlConsent` to the Unity Ads SDK if GDPR applies.
- Updated to report ad impression when Unity's interstitial ad is displayed.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- Unity Ads SDK version 4.19.0.

#### Version 4.19.0.0
- Verified compatibility with Unity Ads SDK 4.19.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Unity Ads SDK version 4.19.0.

#### Version 4.18.1.0
- Removed old API implementation for interstitial ads. Adapter will start using
  the new API implementation.
- Verified compatibility with Unity Ads SDK 4.18.1.

Built and tested with:
- Google Mobile Ads SDK version 25.3.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Unity Ads SDK version 4.18.1.

#### Version 4.18.0.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Verified compatibility with Unity Ads SDK 4.18.0.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.0.1.
- Unity Ads SDK version 4.18.0.

#### Version 4.17.0.0
- Verified compatibility with Unity Ads SDK 4.17.0.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- Unity Ads SDK version 4.17.0.

#### Version 4.16.6.0
- Added support for forwarding the `tagForUnderAgeOfConsent` Google Mobile Ads SDK parameter to the Unity Ads SDK.
- Verified compatibility with Unity Ads SDK 4.16.6.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Unity Ads SDK version 4.16.6.

#### Version 4.16.5.0
- Verified compatibility with Unity Ads SDK 4.16.5.

Built and tested with:
- Google Mobile Ads SDK version 24.8.0.
- Unity Ads SDK version 4.16.5.

#### Version 4.16.4.0
- Verified compatibility with Unity Ads SDK 4.16.4.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Unity Ads SDK version 4.16.4.

#### Version 4.16.3.0
- Verified compatibility with Unity Ads SDK 4.16.3.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Unity Ads SDK version 4.16.3.

#### Version 4.16.2.0
- Added format parameter when getting signal token from Unity Ads SDK.
- Removed old banner API implementation. Note: New banner API implementation
  already exists in the adapter and GMA SDK will use that.
- Added an error code to identify show failure due to timeout.
- Removed class-level references to `Context` objects to help with memory leak
  issues.
- Verified compatibility with Unity Ads SDK 4.16.2.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Unity Ads SDK version 4.16.2.

#### Version 4.16.1.0
- Verified compatibility with Unity Ads SDK 4.16.1.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Unity Ads SDK version 4.16.1.

#### Version 4.16.0.1
- Removed size check from the adapter for banner RTB ads.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Unity Ads SDK version 4.16.0.

#### Version 4.16.0.0
- Verified compatibility with Unity Ads SDK 4.16.0.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Unity Ads SDK version 4.16.0.

#### Version 4.15.1.0
- Verified compatibility with Unity Ads SDK 4.15.1.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Unity Ads SDK version 4.15.1.

#### Version 4.15.0.0
- Updated to fail signal collection for RTB banner ads if the context is not an
  activity (since Unity Ads SDK requires activity context to load RTB banner
  ads). This fix will increase ad load success rate for publishers.
- Verified compatibility with Unity Ads SDK 4.15.0.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- Unity Ads SDK version 4.15.0.

#### Version 4.14.2.0
- Verified compatibility with Unity Ads SDK 4.14.2.

Built and tested with:
- Google Mobile Ads SDK version 24.2.0.
- Unity Ads SDK version 4.14.2.

#### Version 4.14.1.0
- Verified compatibility with Unity Ads SDK 4.14.1.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- Unity Ads SDK version 4.14.1.

#### Version 4.14.0.0
- Verified compatibility with Unity Ads SDK 4.14.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Unity Ads SDK version 4.14.0.

#### Version 4.13.2.0
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Unity Ads SDK version 4.13.2.

#### Version 4.13.1.0
- Verified compatibility with Unity Ads SDK 4.13.1.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Unity Ads SDK version 4.13.1.

#### Version 4.13.0.0
- Removed unnecessary `Activity` context checks from the adapter.
- Verified compatibility with Unity Ads SDK 4.13.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Unity Ads SDK version 4.13.0.

#### Version 4.12.5.1
- Fixed bidding banner ad load failures by setting the object ID when loading ads.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Unity Ads SDK version 4.12.5.

#### Version 4.12.5.0
- Verified compatibility with Unity Ads SDK 4.12.5.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- Unity Ads SDK version 4.12.5.

#### Version 4.12.4.0
- Verified compatibility with Unity Ads SDK 4.12.4.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Unity Ads SDK version 4.12.4.

#### Version 4.12.3.0
- Verified compatibility with Unity Ads SDK 4.12.3.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- Unity Ads SDK version 4.12.3.

#### Version 4.12.2.0
- Verified compatibility with Unity Ads SDK 4.12.2.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Unity Ads SDK version 4.12.2.

#### Version 4.12.1.0
- Verified compatibility with Unity Ads SDK 4.12.1.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- Unity Ads SDK version 4.12.1.

#### Version 4.12.0.0
- Verified compatibility with Unity Ads SDK 4.12.0.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Unity Ads SDK version 4.12.0.

#### Version 4.11.3.0
- Added bidding support for banner, interstitial and rewarded ad formats.
- Verified compatibility with Unity Ads SDK 4.11.3.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- Unity Ads SDK version 4.11.3.

#### Version 4.11.2.0
- Verified compatibility with Unity Ads SDK 4.11.2.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Unity Ads SDK version 4.11.2.

#### Version 4.10.0.0
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with Unity Ads SDK 4.10.0.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Unity Ads SDK version 4.10.0.

#### Version 4.9.3.0
- Verified compatibility with Unity Ads SDK 4.9.3.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- Unity Ads SDK version 4.9.3.

#### Version 4.9.2.0
- Verified compatibility with Unity Ads SDK 4.9.2.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Unity Ads SDK version 4.9.2.

#### Version 4.9.1.0
- Updated the minimum required Google Mobile Ads SDK version to 22.3.0.
- Verified compatibility with Unity Ads SDK 4.9.1.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- Unity Ads SDK version 4.9.1.

#### Version 4.8.0.0
- Reports ad impression when Unity Ads SDK invokes its new onBannerShown()
  callback method.
- Verified compatibility with Unity Ads SDK 4.8.0.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- Unity Ads SDK version 4.8.0.

#### Version 4.7.1.0
- Verified compatibility with Unity Ads SDK 4.7.1.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- Unity Ads SDK version 4.7.1.

#### Version 4.7.0.0
- Verified compatibility with Unity Ads SDK 4.7.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Unity Ads SDK version 4.7.0.

#### Version 4.6.1.1
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Unity Ads SDK version 4.6.1.

#### Version 4.6.1.0
- Verified compatibility with Unity Ads SDK 4.6.1.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0
- Unity Ads SDK version 4.6.1.

#### Version 4.6.0.0
- Added support for forwarding COPPA information to the Unity Ads SDK.
- Verified compatibility with Unity Ads SDK 4.6.0.
- Updated the minimum required Google Mobile Ads SDK version to 21.5.0.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0
- Unity Ads SDK version 4.6.0.

#### Version 4.5.0.0
- Verified compatibility with Unity Ads SDK 4.5.0.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0
- Unity Ads SDK version 4.5.0.

#### Version 4.4.1.0
- Verified compatibility with Unity Ads SDK 4.4.1.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0
- Unity Ads SDK version 4.4.1.

#### Version 4.4.0.0
- Verified compatibility with Unity Ads SDK 4.4.0.
- Updated the minimum required Google Mobile Ads SDK version to 21.2.0.

Built and tested with:
- Google Mobile Ads SDK version 21.2.0
- Unity Ads SDK version 4.4.0.

#### Version 4.3.0.0
- Verified compatibility with Unity Ads SDK 4.3.0.
- The `onAdOpened()` callback is now forwarded when interstitial and rewarded ads start playing.

Built and tested with:
- Google Mobile Ads SDK version 21.1.0
- Unity Ads SDK version 4.3.0.

#### Version 4.2.1.1
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Unity Ads SDK version 4.2.1.

#### Version 4.2.1.0
- Verified compatibility with Unity Ads SDK 4.2.1.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Unity Ads SDK version 4.2.1.

#### Version 4.1.0.0
- Verified compatibility with Unity Ads SDK 4.1.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Unity Ads SDK version 4.1.0.

#### Version 4.0.1.0
- Verified compatibility with Unity Ads SDK 4.0.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.6.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- Unity Ads SDK version 4.0.1.

#### Version 4.0.0.0
- Verified compatibility with Unity Ads SDK 4.0.0.
- Updated the minimum required Google Mobile Ads SDK version to 20.5.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- Unity Ads SDK version 4.0.0.

#### Version 3.7.5.0
- Verified compatibility with Unity Ads SDK 3.7.5.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- Unity Ads SDK version 3.7.5.

#### Version 3.7.4.0
- Verified compatibility with Unity Ads SDK 3.7.4.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- Unity Ads SDK version 3.7.4.

#### Version 3.7.2.0
- Verified compatibility with Unity Ads SDK 3.7.2.
- Updated the minimum required Google Mobile Ads SDK version to 20.2.0.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- Unity Ads SDK version 3.7.2.

#### Version 3.7.1.0
- Verified compatibility with Unity Ads SDK 3.7.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.1.0.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- Unity Ads SDK version 3.7.1.

#### Version 3.6.2.0
- Verified compatibility with Unity Ads SDK 3.6.2.
- Fixed an issue where rewarded ads were not forwarding click callbacks.
- The UnityAds SDK has been removed from the bundled adapter build.
Publishers are now required to manually include the UnityAds SDK as an additional dependency.
- Updated the minimum required Google Mobile Ads SDK version to 19.8.0.

Built and tested with:
- Google Mobile Ads SDK version 19.8.0.
- Unity Ads SDK version 3.6.2.

#### Version 3.6.0.0
- Verified compatibility with Unity Ads SDK 3.6.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.6.0.

Built and tested with:
- Google Mobile Ads SDK version 19.6.0.
- Unity Ads SDK version 3.6.0.

#### Version 3.5.1.1
- Fixed an issue where when trying to request for multiple interstitial and rewarded ads.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- Unity Ads SDK version 3.5.1.

#### Version 3.5.1.0
- Verified compatibility with Unity Ads SDK 3.5.1.
- Fixed an issue that causes smart banner ad requests to fail.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- Unity Ads SDK version 3.5.1.

#### Version 3.5.0.0
- Verified compatibility with Unity Ads SDK 3.5.0.
- Added adaptive banner support.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- Unity Ads SDK version 3.5.0.

#### Version 3.4.8.0
- Fixed a `NullPointerException` error that occurs when a banner ad is destroyed.
- Updated the minimum required Google Mobile Ads SDK version to 19.3.0.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- Unity Ads SDK version 3.4.8.

#### Version 3.4.6.1
- Created an adapter build that does not include the Unity Ads SDK bundled in.
This gives publishers an option to use the Unity Ads Services when mediating on
Unity to avoid conflicting dependency issues.
  * Publishers may opt to use this by including the
  `com.google.ads.mediation:unity-adapter-only:x.y.z.p` dependency on their
  app-level `build.gradle` file.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- Unity Ads SDK version 3.4.6.

#### Version 3.4.6.0
- Verified compatibility with Unity Ads SDK 3.4.6.
- Adapter now forwards the `onAdOpened()` callback when a banner ad is clicked.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- Unity Ads SDK version 3.4.6.

#### Version 3.4.2.3
- Added descriptive error codes and reasons for adapter load/show failures.
- Updated the minimum required Google Mobile Ads SDK version to 19.1.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- Unity Ads SDK version 3.4.2.

#### Version 3.4.2.2
- Fixed a `ConcurrentModificationException` crash that occurred when Unity Ads returns an error.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- Unity Ads SDK version 3.4.2.

#### Version 3.4.2.1
- Improved forwarding of Unity's errors to recognize initialization and ad load failures earlier and reduce timeouts.
- Updated the minimum required Google Mobile Ads SDK version to 19.0.1.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- Unity Ads SDK version 3.4.2.

#### Version 3.4.2.0
- Verified compatibility with Unity Ads SDK 3.4.2.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- Unity Ads SDK version 3.4.2.

#### Version 3.4.0.0
- Verified compatibility with Unity Ads SDK 3.4.0.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- Unity Ads SDK version 3.4.0.

#### Version 3.3.0.0
- Verified compatibility with Unity Ads SDK 3.3.0.

Built and tested with:
- Google Mobile Ads SDK version 18.2.0.
- Unity Ads SDK version 3.3.0.

#### Version 3.2.0.1
- Fixed a null pointer exception crash that occurred when calling `loadAd()`
  before calling `UnityAds.initialize()`.
- Updated the minimum required Google Mobile Ads SDK version to 18.2.0.

#### Version 3.2.0.0
- Fixed an issue that caused Banner Ad requests to fail.
- Verified compatibility with Unity Ads SDK 3.2.0.
- Migrated the adapter to AndroidX.
- Updated the minimum required Google Mobile Ads SDK version to 18.1.1.

#### Version 3.1.0.0
- Added support for flexible banner ad sizes.
- Adapter fails the ad request if the requested size isn't compatible
  with any Unity Ads banner sizes
- Verified compatibility with Unity Ads SDK 3.1.0.

#### Version 3.0.1.0
- Verified compatibility with Unity Ads SDK 3.0.1.
- Fixed a bug that caused 'NPE' while showing an interstitial ad.

#### Version 3.0.0.2
- Updated adapter to support new open-beta Rewarded API.
- Updated the minimum required Google Mobile Ads SDK version to 17.2.0.

#### Version 3.0.0.1
- Added support for Unity Ads Banner.

#### Version 3.0.0.0
- Verified compatibility with Unity Ads SDK 3.0.0.

#### Version 2.3.0.0
- Verified compatibility with Unity Ads SDK 2.3.0.

#### Version 2.2.1.1
- Updated the adapter to invoke the `onRewardedVideoComplete()` ad event.

#### Version 2.2.1.0
- Verified compatibility with Unity Ads SDK 2.2.1.

#### Version 2.2.0.0
- Verified compatibility with Unity Ads SDK 2.2.0.

#### Version 2.1.2.0
- Verified compatibility with Unity Ads SDK 2.1.2.

#### Version 2.1.1.0
- Verified compatibility with Unity Ads SDK 2.1.1.

#### Version 2.1.0.0
- Updated the adapter to make it compatible with Unity Ads SDK 2.1.0.

#### Version 2.0.8.0
- Verified compatibility with Unity Ads SDK 2.0.8.

#### Version 2.0.7.0
- Using Unity Ads's click reporting (AdMob and Unity Ads click statistics will
  match up).
- Added onAdLeftApplication callback support.

#### Version 2.0.6.0
- Verified compatibility with Unity Ads SDK 2.0.6.

#### Version 2.0.5.0
- The adapters can now be added as a compile dependency by adding the following
  to the build.gradle file's dependencies tag:
  `compile 'com.google.ads.mediation:unity:2.0.5.0'`
- Moved to distributing the adapter as an aar instead of a jar file
  (see README for additional instructions).

#### Version 2.0.4.0
- Fixed a bug that caused rewarded video ads to fail to load when an
  interstitial ad was loaded first.

#### Version 2.0.2.0
- Changed the version naming system to
  [Unity Ads SDK version].[adapter patch version].
- Updated the minimum required Unity Ads SDK to v2.0.2.
- Updated the minimum required Google Mobile Ads SDK to v9.0.0.
- Apps are no longer required to call UnityAds.changeActivity(this).

#### Version 1.0.0
- Initial release. Supports reward-based video ads and interstitial ads.
