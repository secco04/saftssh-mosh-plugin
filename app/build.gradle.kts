plugins {
    id("com.android.application")
    // Note: org.jetbrains.kotlin.android is NOT applied here — AGP 9.0+ has built-in
    // Kotlin support and throws an error if the standalone Kotlin plugin is also present.
}

android {
    namespace  = "de.lobianco.saftssh.mosh"
    compileSdk = 37

    defaultConfig {
        applicationId   = "de.lobianco.saftssh.mosh"
        minSdk          = 26
        targetSdk       = 37
        versionCode     = 15
        versionName     = "1.0.15"

        // Only arm64 atm
        ndk { abiFilters += listOf("arm64-v8a") }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.18.0")
    implementation("androidx.browser:browser:1.10.0")
}
