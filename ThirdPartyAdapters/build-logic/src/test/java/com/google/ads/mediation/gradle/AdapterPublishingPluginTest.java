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

import static com.google.common.truth.Truth.assertThat;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.Assume.assumeTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.gradle.testkit.runner.BuildResult;
import org.gradle.testkit.runner.GradleRunner;
import org.gradle.testkit.runner.TaskOutcome;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

/**
 * Functional tests for {@link AdapterPublishingPlugin}.
 *
 * <p>Each test builds a sample adapter that applies the plugin with Gradle TestKit, so the tests
 * need the Android SDK ({@code ANDROID_HOME} or {@code ANDROID_SDK_ROOT}) and are skipped without
 * it.
 */
@RunWith(JUnit4.class)
public final class AdapterPublishingPluginTest {

  private static final String ADAPTER_MODULE = "testadapter";
  private static final String VERSION = "1.2.3.0";
  private static final String GROUP_ID = "com.google.ads.mediation";
  private static final String REQUIRED_PROPERTIES =
      """
          adapterName = "Test Network"
          stringVersion = "%s"
          stringGroupId = "%s"
      """
          .formatted(VERSION, GROUP_ID);

  @Rule public final TemporaryFolder temporaryFolder = new TemporaryFolder();

  private File projectDir;

  @Before
  public void setUp() throws IOException {
    String sdkDir = System.getenv("ANDROID_HOME");
    if (sdkDir == null) {
      sdkDir = System.getenv("ANDROID_SDK_ROOT");
    }
    assumeTrue("The Android SDK is required (set ANDROID_HOME).", sdkDir != null);

    projectDir = temporaryFolder.getRoot();
    writeFile("local.properties", "sdk.dir=" + sdkDir.replace("\\", "\\\\") + "\n");
    writeFile("gradle.properties", "org.gradle.jvmargs=-Xmx2g\nandroid.useAndroidX=true\n");
    writeFile(
        "settings.gradle",
        """
        pluginManagement {
            repositories {
                google()
                mavenCentral()
                gradlePluginPortal()
            }
        }
        dependencyResolutionManagement {
            repositories {
                google()
                mavenCentral()
            }
        }
        rootProject.name = 'testadapter-root'
        include ':%s'
        """
            .formatted(ADAPTER_MODULE));
    writeFile(
        ADAPTER_MODULE + "/src/main/java/com/google/ads/mediation/testadapter/TestAdapter.java",
        """
        package com.google.ads.mediation.testadapter;

        public final class TestAdapter {}
        """);
  }

  @Test
  public void packageDistribution_zipContainsArtifactsMatchingModuleMetadata() throws Exception {
    writeAdapterBuildFile(REQUIRED_PROPERTIES);

    BuildResult result = runner("packageDistribution").build();

    assertThat(result.task(":" + ADAPTER_MODULE + ":packageDistribution").getOutcome())
        .isEqualTo(TaskOutcome.SUCCESS);
    Map<String, byte[]> entries = readZip("TestNetworkAndroidAdapter-" + VERSION + ".zip");
    String prefix = ADAPTER_MODULE + "-" + VERSION;
    assertThat(entries.keySet())
        .containsExactly(
            prefix + ".aar", prefix + "-sources.jar", prefix + ".pom", prefix + ".module");

    // The aar and sources jar in the zip must match the files recorded in the .module file, so
    // that consumers using Gradle Module Metadata can verify them.
    JsonObject module = parseJson(entries.get(prefix + ".module"));
    JsonObject component = module.getAsJsonObject("component");
    assertThat(component.get("group").getAsString()).isEqualTo(GROUP_ID);
    assertThat(component.get("module").getAsString()).isEqualTo(ADAPTER_MODULE);
    assertThat(component.get("version").getAsString()).isEqualTo(VERSION);
    Map<String, JsonObject> moduleFiles = moduleFilesByName(module);
    assertThat(moduleFiles.keySet()).containsExactly(prefix + ".aar", prefix + "-sources.jar");
    for (Map.Entry<String, JsonObject> moduleFile : moduleFiles.entrySet()) {
      byte[] content = entries.get(moduleFile.getKey());
      assertThat(content.length).isEqualTo(moduleFile.getValue().get("size").getAsLong());
      assertThat(sha256(content)).isEqualTo(moduleFile.getValue().get("sha256").getAsString());
    }

    String pom = new String(entries.get(prefix + ".pom"), UTF_8);
    assertThat(pom).contains("<groupId>" + GROUP_ID + "</groupId>");
    assertThat(pom).contains("<artifactId>" + ADAPTER_MODULE + "</artifactId>");
    assertThat(pom).contains("<version>" + VERSION + "</version>");
    assertThat(pom).contains("<packaging>aar</packaging>");
    assertThat(pom)
        .contains("<name>Test Network mediation adapter for the Google Mobile Ads SDK</name>");
    assertThat(pom)
        .contains(
            "<description>The Test Network mediation adapter is a library that handles"
                + " communication between the Google Mobile Ads SDK and the Test Network SDK. It"
                + " enables you to load ads from Test Network using the mediation feature in the"
                + " Google Mobile Ads SDK.</description>");
    assertThat(pom)
        .contains("<url>https://developers.google.com/admob/android/mediation/testadapter</url>");
    assertThat(pom).contains("<name>Apache-2.0</name>");
  }

  @Test
  public void packageDistribution_usesCustomArtifactIdAndPomDescriptionSuffix() throws Exception {
    writeAdapterBuildFile(
        REQUIRED_PROPERTIES
            + """
                stringArtifactId = "custom-artifact"
                pomDescriptionSuffix = " Custom suffix."
            """);

    runner("packageDistribution").build();

    Map<String, byte[]> entries = readZip("TestNetworkAndroidAdapter-" + VERSION + ".zip");
    String prefix = "custom-artifact-" + VERSION;
    assertThat(entries.keySet())
        .containsExactly(
            prefix + ".aar", prefix + "-sources.jar", prefix + ".pom", prefix + ".module");
    assertThat(
            parseJson(entries.get(prefix + ".module"))
                .getAsJsonObject("component")
                .get("module")
                .getAsString())
        .isEqualTo("custom-artifact");
    String pom = new String(entries.get(prefix + ".pom"), UTF_8);
    assertThat(pom).contains("<artifactId>custom-artifact</artifactId>");
    assertThat(pom).contains("Google Mobile Ads SDK. Custom suffix.</description>");
  }

  @Test
  public void publication_includesDependenciesAndConstraints() throws Exception {
    writeAdapterBuildFile(
        REQUIRED_PROPERTIES,
        """
        dependencies {
            constraints {
                api 'com.example:constrained-sdk:2.0.0'
            }
        }
        """);

    runner(
            "generatePomFileForAdapterPublicationsPublication",
            "generateMetadataFileForAdapterPublicationsPublication")
        .build();

    File publicationDir =
        new File(projectDir, ADAPTER_MODULE + "/build/publications/adapterPublications");
    JsonObject module =
        parseJson(Files.readAllBytes(new File(publicationDir, "module.json").toPath()));
    List<String> constraints = new ArrayList<>();
    for (JsonElement variant : module.getAsJsonArray("variants")) {
      JsonArray variantConstraints =
          variant.getAsJsonObject().getAsJsonArray("dependencyConstraints");
      if (variantConstraints == null) {
        continue;
      }
      for (JsonElement constraint : variantConstraints) {
        JsonObject constraintObject = constraint.getAsJsonObject();
        constraints.add(
            constraintObject.get("group").getAsString()
                + ":"
                + constraintObject.get("module").getAsString()
                + ":"
                + constraintObject.getAsJsonObject("version").get("requires").getAsString());
      }
    }
    assertThat(constraints).contains("com.example:constrained-sdk:2.0.0");

    String pom = Files.readString(new File(publicationDir, "pom-default.xml").toPath());
    assertThat(pom).contains("<dependencyManagement>");
    assertThat(pom).contains("<artifactId>constrained-sdk</artifactId>");
  }

  @Test
  public void packageDistribution_doesNotRunCleanAndSucceedsInParallel() throws Exception {
    writeAdapterBuildFile(REQUIRED_PROPERTIES);

    BuildResult result = runner("packageDistribution", "--parallel").build();

    assertThat(result.task(":" + ADAPTER_MODULE + ":clean")).isNull();
    assertThat(result.task(":" + ADAPTER_MODULE + ":build")).isNotNull();
    assertThat(result.task(":" + ADAPTER_MODULE + ":cleanDistributionStaging")).isNotNull();
    assertThat(
            result
                .task(
                    ":"
                        + ADAPTER_MODULE
                        + ":publishAdapterPublicationsPublicationToDistributionStagingRepository")
                .getOutcome())
        .isEqualTo(TaskOutcome.SUCCESS);
    assertThat(result.task(":" + ADAPTER_MODULE + ":packageDistribution").getOutcome())
        .isEqualTo(TaskOutcome.SUCCESS);

    Map<String, byte[]> entries = readZip("TestNetworkAndroidAdapter-" + VERSION + ".zip");
    String prefix = ADAPTER_MODULE + "-" + VERSION;
    assertThat(entries.keySet())
        .containsExactly(
            prefix + ".aar", prefix + "-sources.jar", prefix + ".pom", prefix + ".module");
  }

  @Test
  public void packageDistribution_cleansStaleArtifactsFromStagingDirectory() throws Exception {
    writeAdapterBuildFile(REQUIRED_PROPERTIES);
    writeFile(
        ADAPTER_MODULE
            + "/build/distributionStaging/"
            + GROUP_ID.replace('.', '/')
            + "/"
            + ADAPTER_MODULE
            + "/"
            + VERSION
            + "/stale-0.0.1.aar",
        "stale");

    runner("packageDistribution").build();

    Map<String, byte[]> entries = readZip("TestNetworkAndroidAdapter-" + VERSION + ".zip");
    String prefix = ADAPTER_MODULE + "-" + VERSION;
    assertThat(entries.keySet())
        .containsExactly(
            prefix + ".aar", prefix + "-sources.jar", prefix + ".pom", prefix + ".module");
  }

  @Test
  public void missingRequiredProperty_failsWithClearMessage() throws Exception {
    writeAdapterBuildFile(
        """
            adapterName = "Test Network"
            stringVersion = "%s"
        """
            .formatted(VERSION));

    BuildResult result = runner("help").buildAndFail();

    assertThat(result.getOutput())
        .contains("The adapter publishing plugin requires the `stringGroupId` property.");
  }

  private void writeAdapterBuildFile(String extProperties) throws IOException {
    writeAdapterBuildFile(extProperties, "");
  }

  private void writeAdapterBuildFile(String extProperties, String extraContent) throws IOException {
    writeFile(
        ADAPTER_MODULE + "/build.gradle",
        """
        plugins {
            id 'com.android.library'
            id 'com.google.ads.mediation.adapter-publishing'
        }

        ext {
        %s
        }

        android {
            namespace 'com.google.ads.mediation.testadapter'
            compileSdk 34

            defaultConfig {
                minSdk 21
            }
        }

        %s
        """
            .formatted(extProperties, extraContent));
  }

  private GradleRunner runner(String... tasks) {
    List<String> arguments = new ArrayList<>(List.of(tasks));
    arguments.add("--stacktrace");
    return GradleRunner.create()
        .withProjectDir(projectDir)
        .withPluginClasspath()
        .withArguments(arguments)
        .forwardOutput();
  }

  private void writeFile(String path, String content) throws IOException {
    File file = new File(projectDir, path);
    file.getParentFile().mkdirs();
    Files.writeString(file.toPath(), content);
  }

  private Map<String, byte[]> readZip(String zipName) throws IOException {
    File zip = new File(projectDir, "build/distribution/" + zipName);
    assertThat(zip.exists()).isTrue();
    Map<String, byte[]> entries = new HashMap<>();
    try (ZipFile zipFile = new ZipFile(zip)) {
      for (ZipEntry entry : zipFile.stream().toList()) {
        try (InputStream inputStream = zipFile.getInputStream(entry)) {
          entries.put(entry.getName(), inputStream.readAllBytes());
        }
      }
    }
    return entries;
  }

  private static JsonObject parseJson(byte[] content) {
    return JsonParser.parseString(new String(content, UTF_8)).getAsJsonObject();
  }

  private static Map<String, JsonObject> moduleFilesByName(JsonObject module) {
    Map<String, JsonObject> files = new HashMap<>();
    for (JsonElement variant : module.getAsJsonArray("variants")) {
      JsonArray variantFiles = variant.getAsJsonObject().getAsJsonArray("files");
      if (variantFiles == null) {
        continue;
      }
      for (JsonElement file : variantFiles) {
        JsonObject fileObject = file.getAsJsonObject();
        files.put(fileObject.get("name").getAsString(), fileObject);
      }
    }
    return files;
  }

  private static String sha256(byte[] content) throws NoSuchAlgorithmException {
    return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(content));
  }
}
