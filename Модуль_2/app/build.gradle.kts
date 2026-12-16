plugins {
    id("com.android.application") version "9.5.1"
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.21"
}
android {
    namespace = "ru.study.module2"
    compileSdk { version = release(37) { minorApiLevel = 0 } }
    defaultConfig {
        applicationId = "ru.study.module2"
        minSdk = 24
        targetSdk = 36
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    flavorDimensions += "greeting"
    productFlavors {
        create("named") { dimension = "greeting"; buildConfigField("boolean", "WITH_NAME", "true") }
        create("unnamed") { dimension = "greeting"; buildConfigField("boolean", "WITH_NAME", "false") }
    }
    buildFeatures { compose = true; buildConfig = true }
}
dependencies {
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation(platform("androidx.compose:compose-bom:2026.09.00"))
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.compose.material3:material3")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation(platform("androidx.compose:compose-bom:2026.09.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
dependencies {
    constraints {
        implementation("androidx.core:core-ktx:1.19.1")
        implementation("androidx.core:core:1.19.1")
        implementation("androidx.savedstate:savedstate:1.4.0")
        implementation("androidx.tracing:tracing:1.2.0")
        for (module in listOf("lifecycle-common-java8", "lifecycle-runtime-compose", "lifecycle-viewmodel-ktx",
            "lifecycle-runtime-ktx", "lifecycle-viewmodel-savedstate", "lifecycle-process", "lifecycle-viewmodel", "lifecycle-runtime")) {
            implementation("androidx.lifecycle:$module:2.11.0")
        }
    }
}









