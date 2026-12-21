// Kotlin wird vom Android-Gradle-Plugin (ab AGP 9) direkt unterstützt;
// ein separates Kotlin-Plugin ist nicht nötig.
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "de.joerg_ruedenauer.dsasuite.metrik"
    compileSdk = 37

    defaultConfig {
        // Bisherige Paket-ID beibehalten, damit installierte Versionen aktualisiert werden.
        applicationId = "de.joerg_ruedenauer.dsasuite.metrik"
        minSdk = 23
        targetSdk = 37
        versionCode = 4
        versionName = "0.4"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        lintConfig = file("lint.xml")
    }
}

dependencies {
    testImplementation(libs.junit)
}
