## myTarget Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 5.52.5.0
- Verified compatibility with myTarget SDK version 5.52.5.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- MyTarget SDK version 5.52.5.

#### Version 5.51.2.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- MyTarget SDK version 5.51.2.

#### Version 5.51.2.0
- Adapter now automatically forwards GDPR consent found inside `IABTCF_AddtlConsent` to the myTarget SDK if GDPR applies.
- Verified compatibility with myTarget SDK version 5.51.2.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- MyTarget SDK version 5.51.2.

#### Version 5.47.1.1
- Maps `AgeRestrictedTreatment` to myTarget's age restriction settings.
- Updated interstitial and native ad implementation to use updated mediation adapter APIs.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- MyTarget SDK version 5.47.1.

#### Version 5.47.1.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Updated banner ad implementation to use updated mediation adapter APIs.
- Verified compatibility with myTarget SDK version 5.47.1.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.1.1.
- MyTarget SDK version 5.47.1.

#### Version 5.45.3.0
- Verified compatibility with myTarget SDK version 5.45.3.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- MyTarget SDK version 5.45.3.

#### Version 5.27.4.1
- Added support for forwarding the `tagForChildDirectedTreatment` and `tagForUnderAgeOfConsent` Google Mobile Ads SDK parameters to the myTarget SDK.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- MyTarget SDK version 5.27.4.

#### Version 5.27.4.0
- Verified compatibility with myTarget SDK version 5.27.4.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- MyTarget SDK version 5.27.4.

#### Version 5.27.3.0
- Verified compatibility with myTarget SDK version 5.27.3.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- MyTarget SDK version 5.27.3.

#### Version 5.27.2.0
- Verified compatibility with myTarget SDK version 5.27.2.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- MyTarget SDK version 5.27.2.

#### Version 5.27.1.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- MyTarget SDK version 5.27.1.

#### Version 5.27.1.0
- Verified compatibility with myTarget SDK version 5.27.1.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- MyTarget SDK version 5.27.1.

#### Version 5.27.0.0
- Verified compatibility with myTarget SDK version 5.27.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- MyTarget SDK version 5.27.0.

#### Version 5.26.0.0
- Verified compatibility with myTarget SDK version 5.26.0.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- MyTarget SDK version 5.26.0.

#### Version 5.25.0.0
- Verified compatibility with myTarget SDK version 5.25.0.

Built and tested with:
- Google Mobile Ads SDK version 23.5.0.
- MyTarget SDK version 5.25.0.

#### Version 5.23.0.0
- Updated adapter to implement `onFailedToShow` method for fullscreen ads.
- Verified compatibility with myTarget SDK version 5.23.0.

Built and tested with:
- Google Mobile Ads SDK version 23.4.0.
- MyTarget SDK version 5.23.0.

#### Version 5.22.1.0
- Increased the maximum heap size for the Gradle JVM from 512MB to 1GB.
- Verified compatibility with myTarget SDK version 5.22.1.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- MyTarget SDK version 5.22.1.

#### Version 5.21.1.0
- Verified compatibility with myTarget SDK version 5.21.1.

Built and tested with:
- Google Mobile Ads SDK version 23.2.0.
- MyTarget SDK version 5.21.1.

#### Version 5.21.0.0
- Verified compatibility with myTarget SDK version 5.21.0.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- MyTarget SDK version 5.21.0.

#### Version 5.20.1.0
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with myTarget SDK version 5.20.1.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- MyTarget SDK version 5.20.1.

#### Version 5.20.0.0
- Verified compatibility with myTarget SDK version 5.20.0.

Built and tested with:
- Google Mobile Ads SDK version 22.5.0.
- MyTarget SDK version 5.20.0.

#### Version 5.19.0.0
- Verified compatibility with myTarget SDK version 5.19.0.

Built and tested with:
- Google Mobile Ads SDK version 22.3.0.
- MyTarget SDK version 5.19.0.

#### Version 5.18.0.0
- Verified compatibility with myTarget SDK version 5.18.0.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- MyTarget SDK version 5.18.0.

#### Version 5.17.0.0
- Verified compatibility with myTarget SDK version 5.17.0.

Built and tested with:
- Google Mobile Ads SDK version 22.2.0.
- MyTarget SDK version 5.17.0.

#### Version 5.16.5.0
- Verified compatibility with myTarget SDK version 5.16.5.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- MyTarget SDK version 5.16.5.

#### Version 5.16.4.1
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- MyTarget SDK version 5.16.4.

#### Version 5.16.4.0
- Verified compatibility with myTarget SDK version 5.16.4.
- Updated the minimum required Google Mobile Ads SDK version to 21.5.0.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- MyTarget SDK version 5.16.4.

#### Version 5.16.3.0
- Verified compatibility with myTarget SDK version 5.16.3.
- Updated the minimum required Google Mobile Ads SDK version to 21.4.0.

Built and tested with:
- Google Mobile Ads SDK version 21.4.0.
- MyTarget SDK version 5.16.3.

#### Version 5.16.2.0
- Verified compatibility with myTarget SDK version 5.16.2.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- MyTarget SDK version 5.16.2.

#### Version 5.16.1.0
- Verified compatibility with myTarget SDK version 5.16.1.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- MyTarget SDK version 5.16.1.

#### Version 5.16.0.0
- Verified compatibility with myTarget SDK version 5.16.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- MyTarget SDK version 5.16.0.

#### Version 5.15.5.0
- Verified compatibility with myTarget SDK version 5.15.5.
- Updated the minimum required Google Mobile Ads SDK version to 21.3.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- MyTarget SDK version 5.15.5.

#### Version 5.15.4.0
- Verified compatibility with myTarget SDK version 5.15.4.
- Updated the minimum required Google Mobile Ads SDK version to 21.1.0.

Built and tested with:
- Google Mobile Ads SDK version 21.1.0.
- MyTarget SDK version 5.15.4.

#### Version 5.15.3.0
- Verified compatibility with myTarget SDK version 5.15.3.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- MyTarget SDK version 5.15.3.

#### Version 5.15.2.1
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- MyTarget SDK version 5.15.2.

#### Version 5.15.2.0
- Verified compatibility with myTarget SDK version 5.15.2.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- MyTarget SDK version 5.15.2.

#### Version 5.15.1.0
- Verified compatibility with myTarget SDK version 5.15.1.
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 20.6.0.

Built and tested with:
- Google Mobile Ads SDK version 20.6.0.
- MyTarget SDK version 5.15.1.

#### Version 5.15.0.0
- Verified compatibility with myTarget SDK version 5.15.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- MyTarget SDK version 5.15.0.

#### Version 5.14.4.0
- Verified compatibility with myTarget SDK version 5.14.4.
- Added mediation extras handling for `CustomParams`.
- Fixed an issue where the native ad `MediaView` was not properly registered as a clickable asset.
- Updated the minimum required Google Mobile Ads SDK version to 20.5.0.

Built and tested with:
- Google Mobile Ads SDK version 20.5.0.
- MyTarget SDK version 5.14.4.

#### Version 5.14.3.0
- Verified compatibility with myTarget SDK version 5.14.3.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- MyTarget SDK version 5.14.3.

#### Version 5.14.2.0
- Verified compatibility with myTarget SDK version 5.14.2.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- MyTarget SDK version 5.14.2.

#### Version 5.14.1.0
- Verified compatibility with myTarget SDK version 5.14.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.4.0.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- MyTarget SDK version 5.14.1.

#### Version 5.13.4.0
- Verified compatibility with myTarget SDK version 5.13.4.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- MyTarget SDK version 5.13.4.

#### Version 5.13.3.0
- Verified compatibility with myTarget SDK version 5.13.3.
- Updated the minimum required Google Mobile Ads SDK version to 20.3.0.

Built and tested with:
- Google Mobile Ads SDK version 20.3.0.
- MyTarget SDK version 5.13.3.

#### Version 5.13.2.0
- Verified compatibility with myTarget SDK version 5.13.2.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- MyTarget SDK version 5.13.2.

#### Version 5.13.1.0
- Verified compatibility with myTarget SDK version 5.13.1.
- Updated the minimum required Google Mobile Ads SDK version to 20.2.0.

Built and tested with:
- Google Mobile Ads SDK version 20.2.0.
- MyTarget SDK version 5.13.1.

#### Version 5.13.0.0
- Verified compatibility with myTarget SDK version 5.13.0.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- MyTarget SDK version 5.13.0.

#### Version 5.12.3.0
- Verified compatibility with myTarget SDK version 5.12.3.
- Updated the minimum required Google Mobile Ads SDK version to 20.1.0.

Built and tested with:
- Google Mobile Ads SDK version 20.1.0.
- MyTarget SDK version 5.12.3.

#### Version 5.12.2.0
- Verified compatibility with myTarget SDK version 5.12.2.
- Updated the minimum required Google Mobile Ads SDK version to 20.0.0.

Built and tested with:
- Google Mobile Ads SDK version 20.0.0.
- MyTarget SDK version 5.12.2.

#### Version 5.11.12.0
- Verified compatibility with myTarget SDK version 5.11.12.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- MyTarget SDK version 5.11.12.

#### Version 5.11.10.0
- Verified compatibility with myTarget SDK version 5.11.10.
- Added descriptive error codes and reasons for adapter load/show failures.
- Updated the minimum required Google Mobile Ads SDK version to 19.7.0.

Built and tested with:
- Google Mobile Ads SDK version 19.7.0.
- MyTarget SDK version 5.11.10.

#### Version 5.11.7.0
- Verified compatibility with myTarget SDK version 5.11.7.

Built and tested with:
- Google Mobile Ads SDK version 19.6.0.
- MyTarget SDK version 5.11.7.

#### Version 5.11.6.0
- Verified compatibility with myTarget SDK version 5.11.6.
- Removed support for the deprecated `NativeContentAd` and `NativeAppInstallAd` formats. Apps should request for unified native ads.
- Fixed an issue where banner ads sometimes load with a larger size than requested.
- Updated the minimum required Google Mobile Ads SDK version to 19.6.0.

Built and tested with:
- Google Mobile Ads SDK version 19.6.0.
- MyTarget SDK version 5.11.6.

#### Version 5.11.5.0
- Verified compatibility with myTarget SDK version 5.11.5.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- MyTarget SDK version 5.11.5.

#### Version 5.11.4.0
- Verified compatibility with myTarget SDK version 5.11.4.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- MyTarget SDK version 5.11.4.

#### Version 5.11.3.0
- Added support for myTarget's adaptive banner ad size.
- Verified compatibility with myTarget SDK version 5.11.3.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- MyTarget SDK version 5.11.3.

#### Version 5.10.0.0
- Verified compatibility with myTarget SDK version 5.10.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.4.0.

Built and tested with:
- Google Mobile Ads SDK version 19.4.0.
- MyTarget SDK version 5.10.0.

#### Version 5.9.1.0
- Verified compatibility with myTarget SDK version 5.9.1.

Built and tested with:
- Google Mobile Ads SDK version 19.2.0.
- MyTarget SDK version 5.9.1.

#### Version 5.8.4.0
- Verified compatibility with myTarget SDK version 5.8.4.

Built and tested with:
- Google Mobile Ads SDK version 19.2.0.
- MyTarget SDK version 5.8.4.

#### Version 5.8.3.0
- Verified compatibility with myTarget SDK version 5.8.3.
- Updated the minimum required Google Mobile Ads SDK version to 19.2.0.

Built and tested with:
- Google Mobile Ads SDK version 19.2.0.
- MyTarget SDK version 5.8.3.

#### Version 5.8.2.0
- Verified compatibility with myTarget SDK version 5.8.2.
- Updated the adapter to support inline adaptive banner requests.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- MyTarget SDK version 5.8.2.

#### Version 5.8.1.0
- Verified compatibility with myTarget SDK version 5.8.1.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- MyTarget SDK version 5.8.1.

#### Version 5.8.0.0
- Verified compatibility with myTarget SDK version 5.8.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- MyTarget SDK version 5.8.0.

#### Version 5.7.1.0
- Verified compatibility with myTarget SDK version 5.7.1.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- MyTarget SDK version 5.7.1.

#### Version 5.7.0.0
- Verified compatibility with myTarget SDK version 5.7.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.1.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- MyTarget SDK version 5.7.0.

#### Version 5.6.3.0
- Verified compatibility with myTarget SDK version 5.6.3.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- MyTarget SDK version 5.6.3.

#### Version 5.6.2.0
- Verified compatibility with myTarget SDK version 5.6.2.
- Updated the minimum required Google Mobile Ads SDK version to 19.0.1.

Built and tested with:
- Google Mobile Ads SDK version 19.0.1.
- MyTarget SDK version 5.6.2.

#### Version 5.6.1.0
- Verified compatibility with myTarget SDK version 5.6.1.

Built and tested with:
- Google Mobile Ads SDK version 19.0.0.
- MyTarget SDK version 5.6.1.

#### Version 5.6.0.0
- Verified compatibility with myTarget SDK version 5.6.0.
- Updated the minimum required Google Mobile Ads SDK version to 19.0.0.
- Updated the minimum required Android API level to 16.

Built and tested with:
- Google Mobile Ads SDK version 19.0.0.
- MyTarget SDK version 5.6.0.

#### Version 5.5.5.0
- Verified compatibility with myTarget SDK version 5.5.5.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- MyTarget SDK version 5.5.5.

#### Version 5.4.6.0
- Verified compatibility with myTarget SDK version 5.4.6.
- Updated the minimum required Google Mobile Ads SDK version to 18.2.0.

#### Version 5.4.5.0
- Verified compatibility with myTarget SDK version 5.4.5.
- Updated the minimum required Google Mobile Ads SDK version to 18.1.0.

#### Version 5.4.0.0
- Verified compatibility with myTarget SDK version 5.4.0.

#### Version 5.3.9.1
- Added support for flexible banner ad sizes.

#### Version 5.3.9.0
- Verified compatibility with myTarget SDK version 5.3.9.
- Updated adapter to support new open-beta Rewarded API.
- Updated the minimum required Google Mobile Ads SDK version to 17.2.0.

#### Version 5.3.6.0
- Verified compatibility with myTarget SDK version 5.3.6.

#### Version 5.2.5.0
- Verified compatibility with myTarget SDK version 5.2.5.
- Fixed a bug where the adapter fails to request a Banner ad when using a custom size.

#### Version 5.2.2.0
- Verified compatibility with myTarget SDK version 5.2.2.

#### Version 5.2.1.0
- Verified compatibility with myTarget SDK version 5.2.1.

#### Version 5.2.0.0
- Verified compatibility with myTarget SDK version 5.2.0.

#### Version 5.1.4.0
- Verified compatibility with myTarget SDK version 5.1.4.

#### Version 5.1.3.0
- Verified compatibility with myTarget SDK version 5.1.3.

#### Version 5.1.2.0
- Verified compatibility with myTarget SDK version 5.1.2.

#### Version 5.1.1.0
- Verified compatibility with myTarget SDK version 5.1.1.

#### Version 5.1.0.1
- Updated adapter to use the Unified Native Ads adapter API.

#### Version 5.1.0.0
- Verified compatibility with myTarget SDK version 5.1.0.

#### Version 5.0.4.0
- Verified compatibility with myTarget SDK version 5.0.4.

#### Version 5.0.2.1
- Updated the adapter to make it compatible with Google Mobile Ads SDK version 15.0.0.

#### Version 5.0.2.0
- Verified compatibility with myTarget SDK version 5.0.2.

#### Version 5.0.0.0
- Verified compatibility with myTarget SDK version 5.0.0.
- Updated the adapter to make it compatible with myTarget SDK 5.0.0 and Android
  Studio 3.1.

#### Version 4.7.2.0
- Verified compatibility with myTarget SDK version 4.7.2.

#### Version 4.7.1.0
- Verified compatibility with myTarget SDK version 4.7.1.
- Added support for video and carousel ads inside MediaView.

#### Version 4.6.28.0
- Updated the adapter project for Android Studio 3.0.
- Verified compatibility with myTarget SDK version 4.6.28.

#### Version 4.6.27.0
- First release!
- Added support for banner, interstitial, rewarded, and native ads.
