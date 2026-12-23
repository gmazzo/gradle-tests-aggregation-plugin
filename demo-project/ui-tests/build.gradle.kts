plugins {
    alias(libs.plugins.android.test)
    alias(libs.plugins.android.baseline)
    id("io.github.gmazzo.test.aggregation")
}

java.toolchain.languageVersion.set(JavaLanguageVersion.of(libs.versions.java.get().toInt()))

android {
    namespace = "com.example.app.test"
    targetProjectPath = projects.demoProject.app.path

    defaultConfig {
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        missingDimensionStrategy("environment", "stage")
    }
}

baselineProfile {
    useConnectedDevices = false
    managedDevices += "emulator"
}

dependencies {
    implementation(libs.androidx.test.junit)
    implementation(libs.androidx.test.espresso)
}
