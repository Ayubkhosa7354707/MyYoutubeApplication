import java.util.Properties
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.dagger.hilt.android") version "2.61" apply true
    alias(libs.plugins.ksp)
   // alias(libs.plugins.google.services)
}
// Load local.properties
val localProperties = Properties().apply {
    val file = rootProject.file("secrets.properties")
    if (file.exists()) {
        load(file.inputStream())
    }
}
android {
    namespace = "com.ayub.khosa.myyoutubeapplication"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.ayub.khosa.myyoutubeapplication"
        minSdk = 31
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
        val youtubeApiKey = localProperties.getProperty("YOUTUBE_API_KEY") ?: ""
        buildConfigField("String", "YOUTUBE_API_KEY", "\"$youtubeApiKey\"")
        manifestPlaceholders["auth0Domain"] = "https://oauth2.googleapis.com/"
        manifestPlaceholders["auth0Scheme"] = "https"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    packaging {
        resources {
            excludes += "META-INF/INDEX.LIST"
            excludes += "META-INF/DEPENDENCIES"
            excludes += "META-INF/LICENSE"
            excludes += "META-INF/LICENSE.txt"
            excludes += "META-INF/notice.txt"
        }
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // dagger hilt
    implementation("com.google.dagger:hilt-android:2.61")
    ksp("com.google.dagger:hilt-compiler:2.61")
    ksp("org.jetbrains.kotlin:kotlin-metadata-jvm:2.5.0")

    //    Inject ViewModel objects with Hilt
    implementation("androidx.hilt:hilt-navigation-compose:1.4.0")

    implementation("com.google.code.gson:gson:2.15.0")

    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    implementation("com.google.apis:google-api-services-youtube:v3-rev20261204-2.9.4")
// http ok
    implementation("com.squareup.okhttp3:okhttp:4.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.10.0")
    implementation("com.squareup.okhttp3:okhttp-urlconnection:3.8.1")
// google o auth
    implementation("com.auth0.android:auth0:2.5.1")
    implementation("com.google.auth:google-auth-library-oauth2-http:1.8.0")

    // android-youtube-player
    implementation("com.pierfrancescosoffritti.androidyoutubeplayer:core:13.0.0")

    implementation("io.coil-kt.coil3:coil-compose:3.7.0")
    implementation("io.coil-kt.coil3:coil-network-okhttp:3.7.0")
}

tasks.matching { it.name.contains("AarMetadata") }.configureEach {
    enabled = false
}
