plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("org.jetbrains.kotlin.kapt")
}

android {
    namespace = "com.example.mywishlistapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.mywishlistapp"
        minSdk = 25
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.compose.material)
    implementation(libs.ui)
    val room_version = "2.6.1" // Or the latest stable version

    implementation("androidx.room:room-runtime:$room_version")
    annotationProcessor("androidx.room:room-compiler:$room_version") // For Java
    kapt("androidx.room:room-compiler:$room_version") // For Kotlin

    // Optional: Room KTX extensions for Kotlin coroutine support
    implementation("androidx.room:room-ktx:$room_version")

    // Optional: Testing Room migrations
    androidTestImplementation("androidx.room:room-testing:$room_version")

    val lifecycle_version = "2.6.2"
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:${lifecycle_version}")

    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
// or the latest stable version
    implementation("androidx.navigation:navigation-ui-ktx:2.9.3")
// or the latest stable version

//    implementation ("androidx.compose.ui:ui:1.4.3")
    implementation ("androidx.compose.material3:material3:1.3.2")
//    implementation ("androidx.compose.ui:ui-tooling-preview:1.4.3")
//    debugImplementation ("androidx.compose.ui:ui-tooling:1.4.3")

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // (Optional) Material 3 — you can use both in one project
    implementation ("androidx.compose.material3:material3:1.2.1")

    // Required for Compose
    implementation ("androidx.compose.ui:ui:1.6.8")
    implementation( "androidx.compose.ui:ui-tooling-preview:1.6.8")
    debugImplementation ("androidx.compose.ui:ui-tooling:1.6.8")

    implementation ("androidx.compose.ui:ui")
    implementation ("androidx.compose.ui:ui-tooling-preview")
    debugImplementation ("androidx.compose.ui:ui-tooling")

    implementation ("androidx.compose.material:material:1.6.8")
    implementation ("androidx.compose.material3:material3:1.2.1")
    implementation ("androidx.compose.ui:ui:1.6.8")
    implementation ("androidx.compose.ui:ui-tooling-preview:1.6.8")
    debugImplementation ("androidx.compose.ui:ui-tooling:1.6.8")
}