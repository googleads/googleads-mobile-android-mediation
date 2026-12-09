# Gradle convention plugins for mediation adapters

This directory is an included Gradle build that contains convention plugins
shared by the mediation adapters under `ThirdPartyAdapters`, so that common
build logic is defined in a single place instead of being duplicated in every
adapter's `build.gradle`.

The plugins are compiled against the Android Gradle Plugin (AGP) API only
(`compileOnly`), so each adapter keeps its own AGP, Kotlin, `compileSdk` and
`minSdk` versions.

## Using a plugin in an adapter

Include this build in the adapter's `settings.gradle`:

```groovy
pluginManagement {
    includeBuild('../build-logic')
    // ...
}
```

Adapters nested one directory deeper need one more `../`. Builds that include an
adapter module as a subproject (e.g. a test app) also need to include this build
in their own `settings.gradle`.

Then apply the plugin in the adapter module's `build.gradle`, after
`com.android.library`:

```groovy
plugins {
    id 'com.android.library'
    id 'com.google.ads.mediation.adapter-publishing'
}
```

## Plugins

### com.google.ads.mediation.adapter-publishing

Defines the tasks that publish and package an adapter for redistribution: the
`adapterPublications` Maven publication, `copyArtifactsForDistribution` and
`packageDistribution`.

See the class comment in
[AdapterPublishingPlugin.java](src/main/java/com/google/ads/mediation/gradle/AdapterPublishingPlugin.java)
for the `ext` properties it reads and how the adapter's dependencies are
published.

## Testing

The plugins have [Gradle TestKit](https://docs.gradle.org/current/userguide/test_kit.html)
tests under `src/test`, which build a sample adapter that applies the plugin.
Run them from any adapter that includes this build:

```shell
./gradlew :build-logic:test
```

The tests need the Android SDK (`ANDROID_HOME`) and network access, and build
the sample adapter with AGP 8.2.2 by default. To check compatibility with
another AGP version, pass `-PtestAgpVersion=<version>`.

On GitHub, the `test-build-logic` job of the Mediation Adapters CI workflow runs
these tests when this directory changes.
