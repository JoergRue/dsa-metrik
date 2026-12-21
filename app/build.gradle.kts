import java.util.Properties

// Kotlin wird vom Android-Gradle-Plugin (ab AGP 9) direkt unterstützt;
// ein separates Kotlin-Plugin ist nicht nötig.
plugins {
    alias(libs.plugins.android.application)
}

// Signing-Daten liegen nur lokal in keystore.properties im Projektroot (nicht im Repo):
//   storeFile=dsa_keystore
//   storePassword=…
//   keyAlias=ares
//   keyPassword=…
// Ohne diese Datei bleibt der Release-Build unsigniert.
val keystoreProperties = Properties().apply {
    val file = rootProject.file("keystore.properties")
    if (file.exists()) file.inputStream().use { load(it) }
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

    signingConfigs {
        if (keystoreProperties.isNotEmpty()) {
            create("release") {
                storeFile = rootProject.file(keystoreProperties.getProperty("storeFile"))
                storePassword = keystoreProperties.getProperty("storePassword")
                keyAlias = keystoreProperties.getProperty("keyAlias")
                keyPassword = keystoreProperties.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            signingConfigs.findByName("release")?.let { signingConfig = it }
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
