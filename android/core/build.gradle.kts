import org.gradle.api.publish.maven.MavenPublication

plugins {
    id("opencode.android.library")
    `maven-publish`
}

android {
    namespace = "ai.opencode.core"
    // Shared test support (TestIsolationGuard, eventually) for every module's unit tests.
    testFixtures { enable = true }
    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "ai.opencode"
                artifactId = "core"
                version = "1.0.0"
            }
        }
    }
}

dependencies {
    api(platform(libs.compose.bom))
    api(libs.kotlinx.coroutines.core)
    api(libs.kotlinx.serialization.json)
    api(libs.compose.ui)
    api(libs.compose.foundation)
    api(libs.compose.animation)
    api(libs.compose.material3)
    api(libs.compose.ui.tooling.preview)
    debugApi(libs.compose.ui.tooling)
    api(libs.androidx.core.ktx)
    api(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.datastore.preferences)
    // ProviderIcon/TemplateAssetImage draw the bundled provider and MCP SVG marks (assets/).
    implementation(libs.coil.compose)
    implementation(libs.coil.svg)
    testFixturesApi(libs.junit)
    testFixturesApi(libs.kotlinx.coroutines.test)
    // ProcessLifecycleOwner + Vibrator (LiveHaptics' foreground gate) in the ported LiveHapticsTests.
    testImplementation(libs.robolectric)
}
