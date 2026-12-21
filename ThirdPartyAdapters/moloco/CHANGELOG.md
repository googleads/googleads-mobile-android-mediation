## Moloco Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 4.15.0.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Added error code `104: Moloco SDK failed to initialize`.
- Verified compatibility with Moloco SDK 4.15.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Moloco SDK version 4.15.0.

#### Version 4.14.1.0
- Updated how the Google Mobile Ads SDK `tagForUnderAgeOfConsent` and
`tagForChildDirectedTreatment` parameters are forwarded to the Moloco SDK.
- Verified compatibility with Moloco SDK 4.14.1.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- Moloco SDK version 4.14.1.

#### Version 4.14.0.0
- Verified compatibility with Moloco SDK 4.14.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- Moloco SDK version 4.14.0.

#### Version 4.13.0.0
- Verified compatibility with Moloco SDK 4.13.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- Moloco SDK version 4.13.0.

#### Version 4.12.0.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Moloco SDK version 4.12.0.

#### Version 4.12.0.0
- Verified compatibility with Moloco SDK 4.12.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Moloco SDK version 4.12.0.

#### Version 4.11.1.0
- Updated to report an ad impression when a native ad is displayed.
- Fixed banner ads to call the `onAdOpened` callback when clicked instead of shown.
- Verified compatibility with Moloco SDK 4.11.1.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- Moloco SDK version 4.11.1.

#### Version 4.11.0.0
- Adds adaptive banner support to the Moloco mediation adapter.
- Verified compatibility with Moloco SDK 4.11.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.1.
- Moloco SDK version 4.11.0.

#### Version 4.10.1.0
- Verified compatibility with Moloco SDK 4.10.1.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Moloco SDK version 4.10.1.

#### Version 4.10.0.0
- Maps `AgeRestrictedTreatment` to Moloco's age restricted settings.
- Verified compatibility with Moloco SDK 4.10.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Moloco SDK version 4.10.0.

#### Version 4.9.0.0
- Verified compatibility with Moloco SDK 4.9.0.

Built and tested with:
- Google Mobile Ads SDK version 25.3.0.
- Google Mobile Ads Next-Gen SDK version 1.1.1.
- Moloco SDK version 4.9.0.

#### Version 4.9.0.0 (In progress)

#### Version 4.8.1.0
- Verified compatibility with Moloco SDK 4.8.1.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.0.1.
- Moloco SDK version 4.8.1.

#### Version 4.8.0.0
- Updated to pass in application context to Moloco.initialize() instead of
  activity context to avoid memory leak.
- Verified compatibility with Moloco SDK 4.8.0.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- Moloco SDK version 4.8.0.

#### Version 4.7.0.0
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Verified compatibility with Moloco SDK 4.7.0.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Google Mobile Ads Next-Gen SDK version 0.25.0-beta01.
- Moloco SDK version 4.7.0.

#### Version 4.6.0.0
- Verified compatibility with Moloco SDK 4.6.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Moloco SDK version 4.6.0.

#### Version 4.5.0.0
- Verified compatibility with Moloco SDK 4.5.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Moloco SDK version 4.5.0.

#### Version 4.4.0.0
- Verified compatibility with Moloco SDK 4.4.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Moloco SDK version 4.4.0.

#### Version 4.3.1.0
- Verified compatibility with Moloco SDK 4.3.1.

Built and tested with:
- Google Mobile Ads SDK version 24.8.0.
- Moloco SDK version 4.3.1.

#### Version 4.2.1.0
- Verified compatibility with Moloco SDK 4.2.1.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Moloco SDK version 4.2.1.

#### Version 4.2.0.0
- Verified compatibility with Moloco SDK 4.2.0.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Moloco SDK version 4.2.0.

#### Version 4.1.1.0
- Verified compatibility with Moloco SDK 4.1.1.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Moloco SDK version 4.1.1.

#### Version 4.1.0.0
- Verified compatibility with Moloco SDK 4.1.0.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Moloco SDK version 4.1.0.

#### Version 4.0.0.0
- Verified compatibility with Moloco SDK 4.0.0.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Moloco SDK version 4.0.0.

#### Version 3.12.1.0
- Verified compatibility with Moloco SDK 3.12.1.

Built and tested with:
- Google Mobile Ads SDK version 24.5.0.
- Moloco SDK version 3.12.1.

#### Version 3.12.0.0
- Verified compatibility with Moloco SDK 3.12.0.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Moloco SDK version 3.12.0.

#### Version 3.11.0.0
- Verified compatibility with Moloco SDK 3.11.0.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Moloco SDK version 3.11.0.

#### Version 3.10.0.0
- Verified compatibility with Moloco SDK 3.10.0.

Built and tested with:
- Google Mobile Ads SDK version 24.3.0.
- Moloco SDK version 3.10.0.

#### Version 3.9.0.0
- Verified compatibility with Moloco SDK 3.9.0.

Built and tested with:
- Google Mobile Ads SDK version 24.2.0.
- Moloco SDK version 3.9.0.

#### Version 3.8.0.1
- Added support for medium rectangle banner ad size.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- Moloco SDK version 3.8.0.

#### Version 3.8.0.0
- Added bidding support for native ad format.
- Verified compatibility with Moloco SDK 3.8.0.

Built and tested with:
- Google Mobile Ads SDK version 24.1.0.
- Moloco SDK version 3.8.0.

#### Version 3.7.2.0
- Verified compatibility with Moloco SDK 3.7.2.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Moloco SDK version 3.7.2.

#### Version 3.7.1.0
- Updated the minimum required Android API level to 23.
- Updated the minimum required Google Mobile Ads SDK version to 24.0.0.
- Verified compatibility with Moloco SDK 3.7.1.

Built and tested with:
- Google Mobile Ads SDK version 24.0.0.
- Moloco SDK version 3.7.1.

#### Version 3.7.0.0
- Verified compatibility with Moloco SDK 3.7.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Moloco SDK version 3.7.0.

#### Version 3.6.1.0
- Verified compatibility with Moloco SDK 3.6.1.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Moloco SDK version 3.6.1.

#### Version 3.6.0.0
- Verified compatibility with Moloco SDK 3.6.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Moloco SDK version 3.6.0.

#### Version 3.5.0.0
- Initial release.
- Added bidding support for banner, interstitial and rewarded ad formats.
- Verified compatibility with Moloco SDK 3.5.0.

Built and tested with:
- Google Mobile Ads SDK version 23.6.0.
- Moloco SDK version 3.5.0.
