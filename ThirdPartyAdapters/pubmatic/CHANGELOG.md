## PubMatic Android Mediation Adapter Changelog

#### Next version

- The published artifacts now include Gradle Module Metadata (`.module` file).

#### Version 5.6.0.0
- Verified compatibility with Pubmatic SDK 5.6.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.7.0.
- Pubmatic SDK version 5.6.0

#### Version 5.5.0.0
- Updated the adapter to use the `InitializationCompleteCallback.onInitializationFailed(AdError)` API.
- Verified compatibility with Pubmatic SDK 5.5.0.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.6.0.
- Pubmatic SDK version 5.5.0

#### Version 5.4.1.0
- Updated the minimum required Android API level to 24.
- Verified compatibility with Pubmatic SDK 5.4.1.

Built and tested with:
- Google Mobile Ads SDK version 25.5.0.
- Google Mobile Ads Next-Gen SDK version 1.5.0.
- Pubmatic SDK version 5.4.1

#### Version 5.4.0.0
- Verified compatibility with Pubmatic SDK 5.4.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Pubmatic SDK version 5.4.0

#### Version 5.3.0.1
- Pin the adapter's Kotlin dependency to 1.9.0 (the min Kotlin version supported
  by GMA NextGen SDK).

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Pubmatic SDK version 5.3.0

#### Version 5.3.0.0
- Verified compatibility with Pubmatic SDK 5.3.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.4.0.
- Pubmatic SDK version 5.3.0

#### Version 5.2.0.0
- Verified compatibility with Pubmatic SDK 5.2.0.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.3.0.
- Pubmatic SDK version 5.2.0

#### Version 5.1.2.2
- Maps `AgeRestrictedTreatment` to PubMatic's COPPA API.

Built and tested with:
- Google Mobile Ads SDK version 25.4.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Pubmatic SDK version 5.1.2

#### Version 5.1.2.1
- Added native ad video(VAST) support using PubMatic OpenWrapSDK MediaView API.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.2.1.
- Pubmatic SDK version 5.1.2

#### Version 5.1.2.0
- Verified compatibility with Pubmatic SDK 5.1.2.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.1.0.
- Pubmatic SDK version 5.1.2

#### Version 5.1.1.0
- Verified compatibility with Pubmatic SDK 5.1.1.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Google Mobile Ads Next-Gen SDK version 1.0.1.
- Pubmatic SDK version 5.1.1

#### Version 5.1.0.0
- Verified compatibility with Pubmatic SDK 5.1.0.

Built and tested with:
- Google Mobile Ads SDK version 25.2.0.
- Pubmatic SDK version 5.1.0

#### Version 5.0.0.1
- Added property to build the adapter with GMA Next-Gen SDK dependency.
- Fixed a bug where the `mediationUtils` object wasn't being initialized.

Built and tested with:
- Google Mobile Ads SDK version 25.1.0.
- Pubmatic SDK version 5.0.0

#### Version 5.0.0.0
- Verified compatibility with Pubmatic SDK 5.0.0.

Built and tested with:
- Google Mobile Ads SDK version 25.0.0.
- Pubmatic SDK version 5.0.0

#### Version 4.12.0.0
- Verified compatibility with Pubmatic SDK 4.12.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Pubmatic SDK version 4.12.0

#### Version 4.11.0.1
- Added support for forwarding the `tagForUnderAgeOfConsent` Google Mobile Ads SDK
parameter to the PubMatic SDK.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Pubmatic SDK version 4.11.0

#### Version 4.11.0.0
- Verified compatibility with Pubmatic SDK 4.11.0.

Built and tested with:
- Google Mobile Ads SDK version 24.9.0.
- Pubmatic SDK version 4.11.0

#### Version 4.10.0.1
- Added list of assets for waterfall native ad format.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Pubmatic SDK version 4.10.0

#### Version 4.10.0.0
- Verified compatibility with Pubmatic SDK 4.10.0.

Built and tested with:
- Google Mobile Ads SDK version 24.7.0.
- Pubmatic SDK version 4.10.0

#### Version 4.9.1.0
- Verified compatibility with Pubmatic SDK 4.9.1.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Pubmatic SDK version 4.9.1

#### Version 4.8.0.1
- Adds support for waterfall interstitial ads.
- Adds support for waterfall rewarded ads.
- Adds support for waterfall banner ads.
- Adds support for waterfall native ads.
- Verified compatibility with Pubmatic SDK 4.8.0.

Built and tested with:
- Google Mobile Ads SDK version 24.6.0.
- Pubmatic SDK version 4.8.0

#### Version 4.8.0.0
- Verified compatibility with Pubmatic SDK 4.8.0.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Pubmatic SDK version 4.8.0.

#### Version 4.7.1.1
- Fixed size of AdChoices Icon

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Pubmatic SDK version 4.7.1.

#### Version 4.7.1.0
- Verified compatibility with Pubmatic SDK 4.7.1.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Pubmatic SDK version 4.7.1.

#### Version 4.7.0.1
- Fixed internal dependencies.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Pubmatic SDK version 4.7.0.

#### Version 4.7.0.0
- Initial release.
- Added bidding support for banner, interstitial, rewarded and native ad formats.
- Verified compatibility with Pubmatic SDK 4.7.0.

Built and tested with:
- Google Mobile Ads SDK version 24.4.0.
- Pubmatic SDK version 4.7.0.