# Shared Gradle scripts for mediation adapters

This directory contains Gradle task definitions that are shared by the
mediation adapters under `ThirdPartyAdapters`, so that they are defined in a
single place instead of being duplicated in every adapter's `build.gradle`.

## adapter_publishing.gradle

Defines the tasks that publish and package an adapter for redistribution: the
`adapterPublications` Maven publication, `copyArtifactsForDistribution` and
`packageDistribution`.

See the header comment in
[adapter_publishing.gradle](adapter_publishing.gradle) for how to apply it, the
`ext` properties it reads, and how the adapter's dependencies are published.
