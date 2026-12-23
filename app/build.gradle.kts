import java.util.Properties

plugins {
    id("com.android.application")
    id("com.github.triplet.play")
    // Note: org.jetbrains.kotlin.android is NOT applied here — AGP 9.0+ has built-in
    // Kotlin support and throws an error if the standalone Kotlin plugin is also present.
}

// Signing key and Play access are the main app's: read from its gitignored keystore.properties in
// the sibling checkout, so no secret is copied into this repo. Without that file the release build
// just comes out unsigned.
val mainApp = rootProject.file("../saftssh")
val keystoreProps = Properties().apply {
    val f = File(mainApp, "keystore.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}
fun keystoreProp(key: String): String? =
    keystoreProps.getProperty(key)?.takeIf { it.isNotBlank() && !it.startsWith("CHANGE_ME") }
// Relative paths in that file are relative to the main app's module.
fun mainAppFile(path: String): File = File(path).let { if (it.isAbsolute) it else File(mainApp, "app/$path") }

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

    signingConfigs {
        if (keystoreProp("storeFile") != null) {
            create("release") {
                storeFile = mainAppFile(keystoreProp("storeFile")!!)
                storePassword = keystoreProp("storePassword")
                keyAlias = keystoreProp("keyAlias")
                keyPassword = keystoreProp("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            signingConfigs.findByName("release")?.let { signingConfig = it }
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

// ./gradlew publishReleaseBundle --track internal, then
// ./gradlew promoteReleaseArtifact --from-track internal --promote-track production
play {
    keystoreProp("playServiceAccountJson")?.let { serviceAccountCredentials.set(mainAppFile(it)) }
    track.set("internal")
    defaultToAppBundles.set(true)
}

dependencies {
    implementation("androidx.core:core-ktx:1.18.0")
    implementation("androidx.browser:browser:1.10.0")
}
