plugins {    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // The "kotlin-compose" plugin is essential for Compose to work.
    id("org.jetbrains.kotlin.plugin.compose")
    // Keep kapt for Glide if you are using it in XML-based views.
    // If your entire UI is in Compose, you might use a different image loading library like Coil.
    id("kotlin-kapt")
}

android {
    namespace = "com.example.raceme"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.raceme"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }
    buildFeatures {
        viewBinding = true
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        // This line is CRITICAL: It tells the Android Gradle Plugin to enable Jetpack Compose.
        compose = true
    }
    // This block is needed to specify the version of the Kotlin Compose compiler.
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1" // Check for the latest compatible version
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Your existing dependencies for core functionality and views (if you have a hybrid app)
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Glide Dependencies (for XML views)
    implementation("com.github.bumptech.glide:glide:4.16.0")
    kapt("com.github.bumptech.glide:compiler:4.16.0")

    // Navigation Dependencies (for XML-based navigation)
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

    // --- Add Essential Jetpack Compose Dependencies ---

    // Import the Compose BOM (Bill of Materials)
    val composeBom = platform(libs.androidx.compose.bom)
    implementation(composeBom)
    androidTestImplementation(composeBom)

    // Core Compose dependencies
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // Android Studio Preview support
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    // Test dependencies
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    // Compose-specific testing dependencies
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
}


