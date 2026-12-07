pluginManagement {
    repositories {
        mavenCentral()
        google()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("com.android.settings") version "9.6.0-rc01"
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

apply(from = "gradle/shared.settings.gradle.kts")

android {
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    minSdk { version = release(24) }
}

rootProject.name = "gradle-test-aggregation-plugin"

includeBuild("plugin")
include("demo-project:app")
include("demo-project:domain")
include("demo-project:login")
include("demo-project:kmp")
include("demo-project:ui-tests")
