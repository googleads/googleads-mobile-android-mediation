## IronSource Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 9.8.0.0
- Verified compatibility with ironSource SDK version 9.8.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- IronSource SDK version 9.8.0.

#### Version 9.7.0.0
- Updated `collectSignals()` to invoke `onFailure()` with error code 108 when
  the ironSource SDK returns null or empty bidding signals.
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Verified compatibility with ironSource SDK version 9.7.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- IronSource SDK version 9.7.0.

#### Version 9.6.1.0
- Verified compatibility with ironSource SDK version 9.6.1.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- IronSource SDK version 9.6.1.

#### Version 9.6.0.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- IronSource SDK version 9.6.0.

#### Version 9.6.0.0
- Verified compatibility with ironSource SDK version 9.6.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- IronSource SDK version 9.6.0.

#### Version 9.5.0.0
- Verified compatibility with ironSource SDK version 9.5.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- IronSource SDK version 9.5.0.

#### Version 9.4.4.0
- Verified compatibility with ironSource SDK version 9.4.4.

Built and tested with:
- Google Mobile Ads SDK version 25.3.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- IronSource SDK version 9.4.4.

#### Version 9.4.3.0
- Maps `AgeRestrictedTreatment` to IronSource's `is_child_directed` metadata.
- Verified compatibility with ironSource SDK version 9.4.3.

Built and tested with:
- Google Mobile Ads SDK version 25.3.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- IronSource SDK version 9.4.3.

#### Version 9.4.2.0
- Verified compatibility with ironSource SDK version 9.4.2.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.0.1.
- IronSource SDK version 9.4.2.

#### Version 9.4.1.0
- Verified compatibility with ironSource SDK version 9.4.1.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- IronSource SDK version 9.4.1.

#### Version 9.4.0.0
- Verified compatibility with ironSource SDK version 9.4.0.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- IronSource SDK version 9.4.0.

#### Version 9.3.0.2
- Added property to build the adapter with GMA Next-Gen SDK dependency.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- IronSource SDK version 9.3.0.

#### Version 9.3.0.1
- Added support for forwarding the `tagForUnderAgeOfConsent` Google Mobile Ads
SDK parameter to the ironSource SDK.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- IronSource SDK version 9.3.0.

#### Version 9.3.0.0
- Verified compatibility with ironSource SDK version 9.3.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- IronSource SDK version 9.3.0.

#### Version 9.2.0.0
- Verified compatibility with ironSource SDK version 9.2.0.

Built and tested with:
- Google Mobile Ads SDK version 24.8.0.
- IronSource SDK version 9.2.0.

#### Version 9.1.0.0
- Verified compatibility with ironSource SDK version 9.1.0.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- IronSource SDK version 9.1.0.

#### Version 9.0.0.1
- Removed class-level references to `Context` objects to help with memory leak issues.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- IronSource SDK version 9.0.0.

#### Version 9.0.0.0
- Verified compatibility with ironSource SDK version 9.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- IronSource SDK version 9.0.0.

#### Version 8.11.1.0
- Verified compatibility with ironSource SDK version 8.11.1.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- IronSource SDK version 8.11.1.

#### Version 8.11.0.0
- Verified compatibility with ironSource SDK version 8.11.0.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- IronSource SDK version 8.11.0.

#### Version 8.10.0.0
- Verified compatibility with ironSource SDK version 8.10.0.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- IronSource SDK version 8.10.0.

#### Version 8.9.1.0
- Verified compatibility with ironSource SDK version 8.9.1.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- IronSource SDK version 8.9.1.

#### Version 8.9.0.0
- Verified compatibility with ironSource SDK version 8.9.0.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- IronSource SDK version 8.9.0.

#### Version 8.8.0.1
- Updated to not check for IronSource SDK init state when loading RTB ads. Will
  let IronSource SDK handle the init check. This may fix load failure issues on
  some apps.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- IronSource SDK version 8.8.0.

#### Version 8.8.0.0
- Verified compatibility with ironSource SDK version 8.8.0.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- IronSource SDK version 8.8.0.

#### Version 8.7.0.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- IronSource SDK version 8.7.0.

#### Version 8.7.0.0
- Verified compatibility with ironSource SDK version 8.7.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- IronSource SDK version 8.7.0.

#### Version 8.6.1.0
- Verified compatibility with ironSource SDK version 8.6.1.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- IronSource SDK version 8.6.1.

#### Version 8.6.0.0
- Verified compatibility with ironSource SDK version 8.6.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- IronSource SDK version 8.6.0.

#### Version 8.5.0.1
- Added bidding support for banner ad format.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- IronSource SDK version 8.5.0

#### Version 8.5.0.0
- Verified compatibility with ironSource SDK version 8.5.0.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- IronSource SDK version 8.5.0.

#### Version 8.4.0.0
- Updated the adapter to use the new IronSource SDK APIs for all bidding ad formats.
- Verified compatibility with ironSource SDK version 8.4.0.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- IronSource SDK version 8.4.0.

#### Version 8.3.0.0
- Verified compatibility with ironSource SDK version 8.3.0.

Built and tested with:
- Google Mobile Ads SDK version 23.3.0.
- IronSource SDK version 8.3.0.

#### Version 8.2.1.0
- Verified compatibility with ironSource SDK version 8.2.1.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- IronSource SDK version 8.2.1.

#### Version 8.2.0.0
- Verified compatibility with ironSource SDK version 8.2.0.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- IronSource SDK version 8.2.0.

#### Version 8.1.0.0
- Updated the minimum required Google Mobile Ads SDK version to 23.1.0.
- Verified compatibility with ironSource SDK version 8.1.0.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- IronSource SDK version 8.1.0.

#### Version 8.0.0.1
- Added watermark support for bidding ads.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- IronSource SDK version 8.0.0.

#### Version 8.0.0.0
- Added bidding support for interstitial and rewarded ad formats.
- Verified compatibility with ironSource SDK version 8.0.0.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- IronSource SDK version 8.0.0.

#### Version 7.9.0.0
- Verified compatibility with ironSource SDK version 7.9.0.
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- IronSource SDK version 7.9.0.

#### Version 7.8.1.1
- Verified compatibility with ironSource SDK version 7.8.1.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- IronSource SDK version 7.8.1.

#### Version 7.7.0.1
- Updated the ad objects to hold weak references to themselves. This avoids load
  error in the case where publisher deletes reference to an ad and later loads
  an ad for the same ad unit again.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- IronSource SDK version 7.7.0.

#### Version 7.7.0.0
- Verified compatibility with ironSource SDK version 7.7.0.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- IronSource SDK version 7.7.0.

#### Version 7.6.1.0
- Verified compatibility with ironSource SDK version 7.6.1.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- IronSource SDK version 7.6.1.

#### Version 7.6.0.0
- Verified compatibility with ironSource SDK version 7.6.0.
- Updated the minimum required Google Mobile Ads SDK version to 22.6.0.

Built and tested with:
- Google Mobile Ads SDK version 22.6.0.
- IronSource SDK version 7.6.0.

#### Version 7.5.2.0
- Verified compatibility with ironSource SDK version 7.5.2.
- Reverted the adapter to depend on Google Mobile Ads SDK version 22.3.0.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- IronSource SDK version 7.5.2.

#### Version 7.5.1.0
- Updated the minimum required Google Mobile Ads SDK version to 22.4.0.

Built and tested with:
- Google Mobile Ads SDK version 22.4.0.
- IronSource SDK version 7.5.1.

#### Version 7.5.0.0
- Verified compatibility with ironSource SDK version 7.5.1.
- Added waterfall support for banner (includes MREC) ad format.
- Updated the adapter to use the new mediation APIs.
- Updated the minimum required Google Mobile Ads SDK version to 22.3.0.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- IronSource SDK version 7.5.1.

#### Version 7.4.0.0
- Verified compatibility with ironSource SDK version 7.4.0.
- Updated the minimum required Google Mobile Ads SDK version to 22.2.0.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- IronSource SDK version 7.4.0.

#### Version 7.3.1.1.0
- Verified compatibility with ironSource SDK version 7.3.1.1.

Built and tested with:
- Google Mobile Ads SDK version 22.1.0.
- IronSource SDK version 7.3.1.1.

#### Version 7.3.1.0
- Verified compatibility with ironSource SDK version 7.3.1.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- IronSource SDK version 7.3.1.

#### Version 7.3.0.1.0
- Verified compatibility with ironSource SDK version 7.3.0.1.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- IronSource SDK version 7.3.0.1.

#### Version 7.3.0.0
- Verified compatibility with ironSource SDK version 7.3.0.
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- IronSource SDK version 7.3.0.

#### Version 7.2.7.0
- Verified compatibility with ironSource SDK version 7.2.7.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- IronSource SDK version 7.2.7.

#### Version 7.2.6.0
- Verified compatibility with ironSource SDK version 7.2.6.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- IronSource SDK version 7.2.6.

#### Version 7.2.5.0
- Verified compatibility with ironSource SDK version 7.2.5.
- Updated the minimum required Google Mobile Ads SDK version to 21.3.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- IronSource SDK version 7.2.5.

#### Version 7.2.3.1.0
- Verified compatibility with ironSource SDK version 7.2.3.1.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- IronSource SDK version 7.2.3.1.

#### Version 7.2.3.0
- Verified compatibility with ironSource SDK version 7.2.3.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- IronSource SDK version 7.2.3.

#### Version 7.2.2.1.0
- Verified compatibility with ironSource SDK version 7.2.2.1.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- IronSource SDK version 7.2.2.1.

#### Version 7.2.2.0
- Verified compatibility with ironSource SDK version 7.2.2.
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- IronSource SDK version 7.2.2.

#### Version 7.2.1.1.0
- Verified compatibility with ironSource SDK version 7.2.1.1.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- IronSource SDK version 7.2.1.1.

#### Version 7.2.1.0
- Verified compatibility with ironSource SDK version 7.2.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.6.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- IronSource SDK version 7.2.1.

#### Version 7.2.0.0
- Verified compatibility with ironSource SDK version 7.2.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- IronSource SDK version 7.2.0.

#### Version 7.1.14.0
- Verified compatibility with ironSource SDK version 7.1.14.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- IronSource SDK version 7.1.14.

#### Version 7.1.13.0
- Verified compatibility with ironSource SDK version 7.1.13.
- Updated the adapter to use new `AdError` API.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- IronSource SDK version 7.1.13.

#### Version 7.1.12.2.0
- Verified compatibility with ironSource SDK version 7.1.12.2.
- Updated the minimum required Google Mobile Ads SDK version to 20.5.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- IronSource SDK version 7.1.12.2.

#### Version 7.1.12.1.0
- Verified compatibility with ironSource SDK version 7.1.12.1.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- IronSource SDK version 7.1.12.1.

#### Version 7.1.12.0
- Verified compatibility with ironSource SDK version 7.1.12.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- IronSource SDK version 7.1.12.

#### Version 7.1.11.1.0
- Verified compatibility with ironSource SDK version 7.1.11.1.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- IronSource SDK version 7.1.11.1.

#### Version 7.1.11.0
- Verified compatibility with ironSource SDK version 7.1.11.
- Updated the minimum required Google Mobile Ads SDK version to 20.4.0.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- IronSource SDK version 7.1.11.

#### Version 7.1.10.0
- Verified compatibility with ironSource SDK version 7.1.10.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- IronSource SDK version 7.1.10.

#### Version 7.1.9.0
- Verified compatibility with ironSource SDK version 7.1.9.
- Updated the minimum required Google Mobile Ads SDK version to 20.3.0.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- IronSource SDK version 7.1.9.

#### Version 7.1.8.0
- Verified compatibility with ironSource SDK version 7.1.8.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- IronSource SDK version 7.1.8.

#### Version 7.1.7.0
- Verified compatibility with ironSource SDK version 7.1.7.
- Updated the minimum required Google Mobile Ads SDK version to 20.2.0.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- IronSource SDK version 7.1.7.

#### Version 7.1.6.1.0
- Verified compatibility with ironSource SDK version 7.1.6.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.2.0.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- IronSource SDK version 7.1.6.1.

#### Version 7.1.6.0
- Verified compatibility with ironSource SDK version 7.1.6.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- IronSource SDK version 7.1.6.

#### Version 7.1.5.1.0
- Verified compatibility with ironSource SDK version 7.1.5.1.

Built and tested with:
- Google Mobile Ads SDK version 20.0.0.
- IronSource SDK version 7.1.5.1.

#### Version 7.1.5.0
- Verified compatibility with ironSource SDK version 7.1.5.
- Updated the minimum required Google Mobile Ads SDK version to 20.0.0.

Built and tested with:
- Google Mobile Ads SDK version 20.0.0.
- IronSource SDK version 7.1.5.

#### Version 7.1.4.0
- Verified compatibility with ironSource SDK version 7.1.4.

Built and tested with:
- Google Mobile Ads SDK version 19.8.0.
- IronSource SDK version 7.1.4.

#### Version 7.1.3.0
- Verified compatibility with ironSource SDK version 7.1.3.
- Updated the minimum required Google Mobile Ads SDK version to 19.8.0.

Built and tested with:
- Google Mobile Ads SDK version 19.8.0.
- IronSource SDK version 7.1.3.

#### Version 7.1.2.0
- Added support for rewarded interstitial ads.
- Verified compatibility with ironSource SDK version 7.1.2.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- IronSource SDK version 7.1.2.

#### Version 7.1.0.2.0
- Verified compatibility with ironSource SDK version 7.1.0.2.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- IronSource SDK version 7.1.0.2.

#### Version 7.1.0.1.0
- Verified compatibility with ironSource SDK version 7.1.0.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.7.0.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- IronSource SDK version 7.1.0.1.

#### Version 7.0.4.1.0
- Verified compatibility with ironSource SDK version 7.0.4.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.6.0.

Built and tested with:
- Google Mobile Ads SDK version 19.6.0.
- IronSource SDK version 7.0.4.1.

#### Version 7.0.4.0
- Verified compatibility with ironSource SDK version 7.0.4.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- IronSource SDK version 7.0.4.

#### Version 7.0.3.1.0
- Verified compatibility with ironSource SDK version 7.0.3.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- IronSource SDK version 7.0.3.1.

#### Version 7.0.2.0
- Verified compatibility with ironSource SDK version 7.0.2.
- Updated the minimum required Google Mobile Ads SDK version to 19.4.0.

Built and tested with:
- Google Mobile Ads SDK version 19.4.0.
- IronSource SDK version 7.0.2.

#### Version 7.0.1.1.0
- Verified compatibility with ironSource SDK version 7.0.1.1.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- IronSource SDK version 7.0.1.1.

#### Version 7.0.0.0
- Verified compatibility with ironSource SDK version 7.0.0.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- IronSource SDK version 7.0.0.

#### Version 6.18.0.0
- Verified compatibility with ironSource SDK version 6.18.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.3.0.

Built and tested with:
- Google Mobile Ads SDK version 19.3.0.
- IronSource SDK version 6.18.0.

#### Version 6.17.0.1
- Added descriptive error codes and reasons for adapter load/show failures.
- Updated the minimum required Google Mobile Ads SDK version to 19.2.0.

Built and tested with:
- Google Mobile Ads SDK version 19.2.0.
- IronSource SDK version 6.17.0.

#### Version 6.17.0.0
- Verified compatibility with ironSource SDK version 6.17.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- IronSource SDK version 6.17.0.

#### Version 6.16.2.0
- Verified compatibility with ironSource SDK version 6.16.2.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- IronSource SDK version 6.16.2.

#### Version 6.16.1.0
- Verified compatibility with ironSource SDK version 6.16.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.1.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- IronSource SDK version 6.16.1.

#### Version 6.16.0.0
- Verified compatibility with ironSource SDK version 6.16.0.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- IronSource SDK version 6.16.0.

#### Version 6.15.0.1.0
- Verified compatibility with ironSource SDK version 6.15.0.1.
- Updated the minimum required Google Mobile Ads SDK version to 19.0.1.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- IronSource SDK version 6.15.0.1.

#### Version 6.15.0.0
- Verified compatibility with ironSource SDK version 6.15.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.0.0.

Built and tested with:
- Google Mobile Ads SDK version 19.0.0.
- IronSource SDK version 6.15.0.

#### Version 6.14.0.1.0
- Verified compatibility with ironSource SDK version 6.14.0.1.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- IronSource SDK version 6.14.0.1.

#### Version 6.14.0.0
- Verified compatibility with ironSource SDK version 6.14.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- IronSource SDK version 6.14.0.

#### Version 6.13.0.1.0
- Verified compatibility with ironSource SDK version 6.13.0.1.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- IronSource SDK version 6.13.0.1.

#### Version 6.12.0.0
- Verified compatibility with ironSource SDK version 6.12.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- IronSource SDK version 6.12.0.

#### Version 6.11.0.0
- Verified compatibility with ironSource SDK version 6.11.0.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- IronSource SDK version 6.11.0.

#### Version 6.10.0.0
- Verified compatibility with ironSource SDK version 6.10.0.
- Updated the minimum required Google Mobile Ads SDK version to 18.2.0.

#### Version 6.9.1.0
- Verified compatibility with ironSource SDK version 6.9.1.

#### Version 6.9.0.1
- Fixed ironSource adapter to remove it's lock on an instance ID.
- Updated the minimum required Google Mobile Ads SDK version to 18.1.1.

#### Version 6.9.0.0
- Verified compatibility with ironSource SDK version 6.9.0.
- Updated the minimum required Google Mobile Ads SDK version to 18.1.0.

#### Version 6.8.4.1
- Added support to request multiple interstitial ads.

#### Version 6.8.4.0
- Verified compatibility with ironSource SDK version 6.8.4.

#### Version 6.8.1.2
- Fixed an issue where loading rewarded ads always failed to load if an
  interstitial ad was loaded first.

#### Version 6.8.1.1
- Updated adapter to support new open-beta Rewarded API.
- Updated the minimum required Google Mobile Ads SDK version to 17.2.0.

#### Version 6.8.1.0
- Verified compatibility with ironSource SDK version 6.8.1.

#### Version 6.7.12.0
- Verified compatibility with ironSource SDK version 6.7.12.

#### Version 6.7.11.0
- Verified compatibility with ironSource SDK version 6.7.11.

#### Version 6.7.10.0
- Verified compatibility with ironSource SDK version 6.7.10.

#### Version 6.7.9.1.1
- Updated the adapter to invoke the `onRewardedVideoComplete()` ad event.

#### Version 6.7.9.1.0
- Verified compatibility with ironSource SDK version 6.7.9.1.

#### Version 6.7.9.0
- Verified compatibility with ironSource SDK version 6.7.9.

#### Version 6.7.8.0
- Verified compatibility with ironSource SDK version 6.7.8.

#### Version 6.7.7.0
- Initialize IronSource SDK once per ad unit.
- Added option to pass activity to IronSource SDK in `onPause` and `onResume`
  methods.
- Verified compatibility with ironSource SDK version 6.7.0.

#### Version 6.7.5.0
- Initial release.
