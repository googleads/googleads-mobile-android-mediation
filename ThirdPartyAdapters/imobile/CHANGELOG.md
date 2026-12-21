## i-mobile Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 2.3.2.6
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Updated the minimum required Android API level to 24.
- Fixed an issue where interstitial ad load and presentation callbacks were not forwarded because an empty listener was registered with the i-mobile SDK.

Built and tested with:
- Google Mobile Ads SDK version 25.6.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- IMobile SDK version 2.3.2.

#### Version 2.3.2.5
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).
- Fixed fall-through behavior on age-restricted failure branches during ad initialization and ad load requests.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- IMobile SDK version 2.3.2.

#### Version 2.3.2.4
- Filter age-restricted requests for i-mobile SDK when new `AgeRestrictedTreatment` is set to `CHILD`.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.0.
- IMobile SDK version 2.3.2.

#### Version 2.3.2.3
- Filter age-restricted requests for i-mobile SDK because it cannot receive age-restricted signals.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 1.1.0.
- IMobile SDK version 2.3.2.

#### Version 2.3.2.2
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Migrated banner, interstitial and native ad implementations from old API to
  new API.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- IMobile SDK version 2.3.2.

#### Version 2.3.2.1
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- IMobile SDK version 2.3.2.

#### Version 2.3.2.0
- Verified compatibility with i-mobile SDK v2.3.2.

Built and tested with:
- Google Mobile Ads SDK version 23.1.0.
- IMobile SDK version 2.3.2.

#### Version 2.3.1.2
- Updated the minimum required Google Mobile Ads SDK version to 23.0.0.
- Verified compatibility with i-mobile SDK v2.3.1.

Built and tested with:
- Google Mobile Ads SDK version 23.0.0.
- IMobile SDK version 2.3.1.

#### Version 2.3.1.1
- Updated adapter to use new `VersionInfo` class.
- Updated the minimum required Google Mobile Ads SDK version to 22.0.0.

Built and tested with:
- Google Mobile Ads SDK version 22.0.0.
- IMobile SDK version 2.3.1.

#### Version 2.3.1.0
- Verified compatibility with i-mobile SDK v2.3.1.
- Updated the minimum required Google Mobile Ads SDK version to 21.5.0.

Built and tested with:
- Google Mobile Ads SDK version 21.5.0.
- IMobile SDK version 2.3.1.

#### Version 2.3.0.0
- Verified compatibility with i-mobile SDK v2.3.0.
- Updated the minimum required Google Mobile Ads SDK version to 21.3.0.

Built and tested with:
- Google Mobile Ads SDK version 21.3.0.
- IMobile SDK version 2.3.0.

#### Version 2.0.23.1
- Updated `compileSdkVersion` and `targetSdkVersion` to API 31.
- Updated the minimum required Google Mobile Ads SDK version to 21.0.0.
- Updated the minimum required Android API level to 19.

Built and tested with:
- Google Mobile Ads SDK version 21.0.0.
- IMobile SDK version 2.0.23.

#### Version 2.0.23.0
- Verified compatibility with i-mobile SDK v2.0.23.
- Updated the minimum required Google Mobile Ads SDK version to 20.5.0.

Built and tested with
- Google Mobile Ads SDK version 20.5.0.
- IMobile SDK version 2.0.23.

#### Version 2.0.22.2
- Added standardized adapter error codes and messages.
- Updated the minimum required Google Mobile Ads SDK version to 20.1.0.

Built and tested with
- Google Mobile Ads SDK version 20.1.0.
- IMobile SDK version 2.0.22.

#### Version 2.0.22.1
- Updated the minimum required Google Mobile Ads SDK version to 20.0.0.

Built and tested with
- Google Mobile Ads SDK version 20.0.0.
- IMobile SDK version 2.0.22.

#### Version 2.0.22.0
- Verified compatibility with i-mobile SDK v2.0.22.
- Updated the adapter to support inline adaptive banner requests.

Built and tested with
- Google Mobile Ads SDK version 19.1.0.
- IMobile SDK version 2.0.22.

#### Version 2.0.21.0
- Verified compatibility with i-mobile SDK v2.0.21.
- Updated the minimum required Google Mobile Ads SDK version to 19.1.0.
- Added support for scaling adaptive banner ads.

Built and tested with
- Google Mobile Ads SDK version 19.1.0.
- IMobile SDK version 2.0.21.

#### Version 2.0.20.2
- Added support for flexible banner ad sizes.
- Updated the minimum required Google Mobile Ads SDK version to 18.3.0.

Built and tested with
- Google Mobile Ads SDK version 18.3.0.
- IMobile SDK version 2.0.20.

#### Version 2.0.20.1
- Adapter now returns a non-zero `mediaContent` aspect ratio.

Built and tested with
- Google Mobile Ads SDK version 18.2.0.
- IMobile SDK version 2.0.20.

#### Version 2.0.20.0
- Initial release!
- Added support for banner, interstitial, and native ads.
