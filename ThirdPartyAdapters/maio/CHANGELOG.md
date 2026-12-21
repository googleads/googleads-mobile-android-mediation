## maio Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 2.0.10.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Updated the minimum required Android API level to 24.
- Verified compatibility with maio SDK version 2.0.10.

Built and tested with:
- Google Mobile Ads SDK version 25.6.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Maio SDK version 2.0.10.0.

#### Version 2.0.9.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).
- Fixed fall-through behavior on age-restricted failure branches during ad initialization and ad load requests.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- Maio SDK version 2.0.9.1.

#### Version 2.0.9.0
- Filter age-restricted requests for maio SDK when new `AgeRestrictedTreatment` is set to `CHILD`.
- Verified compatibility with maio SDK version 2.0.9.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- Maio SDK version 2.0.9.0.

#### Version 2.0.8.2
- Filter age-restricted requests for maio SDK because it cannot receive age-restricted signals.
- Added property to build the adapter with GMA Next-Gen SDK dependency.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 1.1.0.
- Maio SDK version 2.0.8.2.

#### Version 2.0.8.1
- Added Banner ad format support

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- Maio SDK version 2.0.8.1.

#### Version 2.0.8.0
- Verified compatibility with maio SDK version 2.0.8.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Maio SDK version 2.0.8.0.

#### Version 2.0.7.0
- Verified compatibility with maio SDK version 2.0.7.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Maio SDK version 2.0.7.0.

#### Version 2.0.6.0
- Removed class-level references to Context. Can help reduce memory leak issues
- Verified compatibility with maio SDK version 2.0.6.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Maio SDK version 2.0.6.0.

#### Version 2.0.5.0
- Verified compatibility with maio SDK version 2.0.5.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Maio SDK version 2.0.5.0.

#### Version 2.0.4.0
- Verified compatibility with maio SDK version 2.0.4.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- Maio SDK version 2.0.4.0.

#### Version 2.0.3.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Maio SDK version 2.0.3.0.

#### Version 2.0.3.0
- Verified compatibility with maio SDK version 2.0.3.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Maio SDK version 2.0.3.0.

#### Version 1.1.16.3
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with maio SDK version 1.1.16.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- Maio SDK version 1.1.16.

#### Version 1.1.16.2
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- Maio SDK version 1.1.16.

#### Version 1.1.16.1
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- Maio SDK version 1.1.16.

#### Version 1.1.16.0
- Updated error codes to capture additional maio errors.
- Verified compatibility with maio SDK version 1.1.16.
- Updated the minimum required Google Mobile Ads SDK version to 20.4.0.

Built and tested with:
- Google Mobile Ads SDK version 20.4.0.
- Maio SDK version 1.1.16.

#### Version 1.1.15.0
- Verified compatibility with maio SDK version 1.1.15.
- Updated the minimum required Google Mobile Ads SDK version to 20.0.0.

Built and tested with:
- Google Mobile Ads SDK version 20.0.0.
- Maio SDK version 1.1.15.

#### Version 1.1.14.0
- Added standardized adapter error codes and messages.
- Verified compatibility with maio SDK version 1.1.14.
- Updated the minimum required Google Mobile Ads SDK version to 19.8.0.

Built and tested with:
- Google Mobile Ads SDK version 19.8.0.
- Maio SDK version 1.1.14.

#### Version 1.1.13.0
- Verified compatibility with maio SDK version 1.1.13.
- Updated the minimum required Google Mobile Ads SDK version to 19.5.0.

Built and tested with:
- Google Mobile Ads SDK version 19.5.0.
- Maio SDK version 1.1.13.

#### Version 1.1.12.0
- Updated the minimum required Google Mobile Ads SDK version to 19.4.0.

Built and tested with:
- Google Mobile Ads SDK version 19.4.0.
- Maio SDK version 1.1.12.

#### Version 1.1.11.1
- To limit timouts, ad requests will now immediately fail if maio does not have an ad ready to be shown.
- Updated the minimum required Google Mobile Ads SDK version to 19.1.0.

Built and tested with:
- Google Mobile Ads SDK version 19.1.0.
- Maio SDK version 1.1.11.

#### Version 1.1.11.0
- Verified compatibility with maio SDK version 1.1.11.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.

Built and tested with:
- Google Mobile Ads SDK version 18.3.0.
- Maio SDK version 1.1.11.

#### Version 1.1.10.0
- Verified compatibility with maio SDK version 1.1.10.
- Updated the minimum required Google Mobile Ads SDK version to 18.2.0.

#### Version 1.1.8.0
- Verified compatibility with maio SDK version 1.1.8.
- Updated the minimum required Google Mobile Ads SDK version to 18.1.0.

#### Version 1.1.7.0
- Bug Fixes.
- Verified compatibility with maio SDK version 1.1.7.

#### Version 1.1.6.1
- Updated adapter to support new Rewarded API.
- Updated the minimum required Google Mobile Ads SDK version to 17.2.0.

#### Version 1.1.6.0
- Verified compatibility with maio SDK version 1.1.6.

#### Version 1.1.5.0
- Verified compatibility with maio SDK version 1.1.5.

#### Version 1.1.4.0
- Verified compatibility with maio SDK version 1.1.4.

#### Version 1.1.3.1
- Updated the adapter to work with instance class instead of singleton.

#### Version 1.1.3.0
- Verified compatibility with maio SDK version 1.1.3.

#### Version 1.1.2.1
- Updated the adapter with updated initialize functions.

#### Version 1.1.2.0
- Verified compatibility with maio SDK version 1.1.2.

#### Version 1.1.1.1
- Updated the adapter to invoke the `onRewardedVideoComplete()` ad event.

#### Version 1.1.1.0
- Verified compatibility with maio SDK version 1.1.1.

#### Version 1.1.0.0
- Verified compatibility with maio SDK version 1.1.0.

#### Version 1.0.8.0
- Verified compatibility with maio SDK version 1.0.8.

#### Version 1.0.7.1
- Fixed an issue that could cause NullPointerExceptions to occur when ads fail
  to load.

#### Version 1.0.7.0
- Added ability to enable test mode by adding test device id to `AdRequest`.
- Verified compatibility with maio SDK version 1.0.7.

#### Version 1.0.6.0
- First release!
- Added support for interstitials and rewarded video ads.
