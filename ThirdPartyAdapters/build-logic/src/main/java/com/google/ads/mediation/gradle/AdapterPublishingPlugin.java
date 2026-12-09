// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.ads.mediation.gradle;

import com.android.build.api.dsl.LibraryExtension;
import java.io.File;
import kotlin.Unit;
import org.gradle.api.GradleException;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.publish.PublishingExtension;
import org.gradle.api.publish.maven.MavenPublication;
import org.gradle.api.tasks.Copy;
import org.gradle.api.tasks.TaskProvider;
import org.gradle.api.tasks.bundling.Zip;

/**
 * Publishes and packages a mediation adapter for redistribution.
 *
 * <p>To use, include the {@code build-logic} build in the adapter's {@code settings.gradle}:
 *
 * <pre>
 * pluginManagement {
 *     includeBuild('../build-logic')
 * }
 * </pre>
 *
 * <p>and apply the plugin in the adapter module's {@code build.gradle}, after {@code
 * com.android.library}:
 *
 * <pre>
 * plugins {
 *     id 'com.android.library'
 *     id 'com.google.ads.mediation.adapter-publishing'
 * }
 * </pre>
 *
 * <p>The adapter must define these properties in its {@code ext} block:
 *
 * <ul>
 *   <li>{@code adapterName}: Proper name of the mediation network adapter.
 *   <li>{@code stringVersion}: Adapter version.
 *   <li>{@code stringGroupId}: Maven group ID.
 * </ul>
 *
 * <p>It may also define these optional properties:
 *
 * <ul>
 *   <li>{@code stringArtifactId}: Maven artifact ID. Defaults to {@code project.name}.
 *   <li>{@code pomDescriptionSuffix}: Text appended to the description in the pom file.
 * </ul>
 *
 * <p>The publication uses AGP's {@code release} software component, so the pom file and Gradle
 * Module Metadata (.module file) are generated from the adapter's dependencies. Dependencies
 * declared with {@code api} are published with {@code compile} scope, and dependencies declared
 * with {@code implementation} are published with {@code runtime} scope.
 *
 * <p>Run {@code ./gradlew packageDistribution} to create the zip file for redistribution under the
 * {@code build/distribution} directory.
 */
public final class AdapterPublishingPlugin implements Plugin<Project> {

  private static final String PUBLICATION_NAME = "adapterPublications";
  private static final String RELEASE_VARIANT = "release";

  @Override
  public void apply(Project project) {
    project.getPluginManager().apply("maven-publish");
    project
        .getPluginManager()
        .withPlugin(
            "com.android.library",
            unused -> {
              configureReleaseComponent(project);
              // The adapter's `ext` properties are set in its build.gradle after the plugins are
              // applied, and AGP creates the `release` component after the project is evaluated.
              project.afterEvaluate(AdapterPublishingPlugin::configurePublishing);
            });
  }

  /**
   * Exposes the release variant as a software component so that the publication includes Gradle
   * Module Metadata (.module file).
   */
  private static void configureReleaseComponent(Project project) {
    LibraryExtension android = project.getExtensions().getByType(LibraryExtension.class);
    android
        .getPublishing()
        .singleVariant(
            RELEASE_VARIANT,
            variant -> {
              variant.withSourcesJar();
              return Unit.INSTANCE;
            });
  }

  private static void configurePublishing(Project project) {
    String adapterName = requiredProperty(project, "adapterName");
    String stringVersion = requiredProperty(project, "stringVersion");
    String stringGroupId = requiredProperty(project, "stringGroupId");
    String adapterArtifactId = optionalProperty(project, "stringArtifactId", project.getName());
    String pomDescriptionSuffix = optionalProperty(project, "pomDescriptionSuffix", "");

    createPublication(
        project,
        adapterName,
        stringVersion,
        stringGroupId,
        adapterArtifactId,
        pomDescriptionSuffix);
    registerDistributionTasks(project, adapterName, stringVersion, adapterArtifactId);
  }

  private static void createPublication(
      Project project,
      String adapterName,
      String stringVersion,
      String stringGroupId,
      String adapterArtifactId,
      String pomDescriptionSuffix) {
    PublishingExtension publishing = project.getExtensions().getByType(PublishingExtension.class);
    publishing
        .getPublications()
        .create(
            PUBLICATION_NAME,
            MavenPublication.class,
            publication -> {
              publication.setGroupId(stringGroupId);
              publication.setArtifactId(adapterArtifactId);
              publication.setVersion(stringVersion);

              // Publish the release component. This adds the aar and sources jar artifacts,
              // generates the pom dependencies and constraints, and publishes Gradle Module
              // Metadata.
              publication.from(project.getComponents().getByName(RELEASE_VARIANT));

              // Generate the pom file.
              publication.pom(pom -> {
                pom.getName().set(adapterName + " mediation adapter for the Google Mobile Ads SDK");
                pom.getDescription()
                    .set(
                        "The "
                            + adapterName
                            + " mediation adapter is a library that handles communication"
                            + " between the Google Mobile Ads SDK and the "
                            + adapterName
                            + " SDK. It enables you to load ads from "
                            + adapterName
                            + " using the mediation feature in the Google Mobile Ads SDK."
                            + pomDescriptionSuffix);
                pom.getUrl()
                    .set(
                        "https://developers.google.com/admob/android/mediation/"
                            + project.getName());
                pom.licenses(licenses ->
                    licenses.license(license -> {
                      license.getName().set("Apache-2.0");
                      license
                          .getUrl()
                          .set(
                              "https://github.com/googleads/googleads-mobile-android-mediation/blob/main/LICENSE");
                      license.getDistribution().set("repo");
                    }));
              });
            });
  }

  private static void registerDistributionTasks(
      Project project, String adapterName, String stringVersion, String adapterArtifactId) {
    File buildDir = project.getLayout().getBuildDirectory().get().getAsFile();
    File distributionDir = new File(buildDir, "distribution");
    String projectName = project.getName();

    // Copy artifacts into a single directory for redistribution.
    TaskProvider<Copy> copyArtifactsForDistribution =
        project
            .getTasks()
            .register(
                "copyArtifactsForDistribution",
                Copy.class,
                task -> {
                  task.from(
                      new File(buildDir, "outputs/aar/" + projectName + "-release.aar"),
                      new File(buildDir, "publications/" + PUBLICATION_NAME + "/pom-default.xml"),
                      new File(buildDir, "publications/" + PUBLICATION_NAME + "/module.json"));
                  // Use the sources jar generated by AGP (via `withSourcesJar()`) so that it
                  // matches the size and checksums recorded in the Gradle Module Metadata.
                  task.from(project.getTasks().named("sourceReleaseJar"));
                  task.into(distributionDir);
                });

    // Create `zip` file for redistribution under `build/distribution` directory.
    TaskProvider<Zip> packageDistribution =
        project
            .getTasks()
            .register(
                "packageDistribution",
                Zip.class,
                task -> {
                  String prefix = adapterArtifactId + "-" + stringVersion;
                  task.from(
                      distributionDir,
                      spec -> {
                        spec.rename(projectName + "-release.aar", prefix + ".aar");
                        spec.rename("release-sources.jar", prefix + "-sources.jar");
                        spec.rename("pom-default.xml", prefix + ".pom");
                        spec.rename("module.json", prefix + ".module");
                      });

                  String trimmedAdapterName = adapterName.replace(" ", "");
                  task.getArchiveFileName()
                      .set(trimmedAdapterName + "AndroidAdapter-" + stringVersion + ".zip");
                  task.getDestinationDirectory()
                      .set(
                          project
                              .getRootProject()
                              .getLayout()
                              .getProjectDirectory()
                              .dir("build/distribution"));
                });

    TaskProvider<Task> build = project.getTasks().named("build");
    TaskProvider<Task> clean = project.getTasks().named("clean");
    build.configure(task -> {
      task.dependsOn(clean);
      task.mustRunAfter(clean);
    });
    String capitalizedPublicationName =
        Character.toUpperCase(PUBLICATION_NAME.charAt(0)) + PUBLICATION_NAME.substring(1);
    copyArtifactsForDistribution.configure(task ->
        task.dependsOn(
            build,
            "sourceReleaseJar",
            "generatePomFileFor" + capitalizedPublicationName + "Publication",
            "generateMetadataFileFor" + capitalizedPublicationName + "Publication"));
    packageDistribution.configure(task -> task.dependsOn(copyArtifactsForDistribution));
  }

  private static String requiredProperty(Project project, String name) {
    Object value = project.findProperty(name);
    if (value == null) {
      throw new GradleException(
          "The adapter publishing plugin requires the `"
              + name
              + "` property. Define it in the `ext` block of "
              + project.getBuildFile());
    }
    return value.toString();
  }

  private static String optionalProperty(Project project, String name, String defaultValue) {
    Object value = project.findProperty(name);
    return value == null ? defaultValue : value.toString();
  }
}
