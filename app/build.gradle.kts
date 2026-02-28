plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.instagram"
    compileSdk = 35 // Consider updating to the latest stable version

    defaultConfig {
        applicationId = "com.example.instagram"
        minSdk = 24 // Consider increasing if you don't need to support older devices
        targetSdk = 35 // Consider updating to the latest stable version
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true // Enable minification for release builds
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17 // Update to Java 17 or later
        targetCompatibility = JavaVersion.VERSION_17
    }

    // Add this to handle the META-INF/INDEX.LIST conflict
    packagingOptions {
        exclude("META-INF/INDEX.LIST")
        exclude("META-INF/io.netty.versions.properties") // Add this line
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)

    // Use a RecyclerView for efficient list display
    implementation("androidx.recyclerview:recyclerview:1.3.2") // Use the latest version

    // Use a Netty BOM to manage Netty dependencies
    implementation("io.netty:netty-bom:4.1.97.Final") // Use the latest version
    implementation("io.netty:netty-handler")
    implementation("io.netty:netty-codec-http")
    // ... add other necessary Netty dependencies

    // Image loading and JSON parsing
    implementation("com.github.bumptech.glide:glide:4.16.0") // Use the latest version
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")
    implementation("com.google.code.gson:gson:2.10.1") // Use the latest version

    // Consider removing if not needed
    implementation("com.airbnb.android:lottie:6.1.0") // Use the latest version if needed
    implementation("com.android.volley:volley:1.2.1") // Consider replacing with Retrofit
    implementation("org.asynchttpclient:async-http-client:2.12.3")

    // Consider removing if you're using AsyncHttpClient
    implementation("com.loopj.android:android-async-http:1.4.11")

    // CircleImageView for rounded profile pictures
    implementation("de.hdodenhof:circleimageview:3.1.0")

    // Pull-to-refresh
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")

    // Full-screen Reels (ViewPager2 + ExoPlayer)
    implementation("androidx.media3:media3-exoplayer:1.1.1")
    implementation("androidx.media3:media3-ui:1.1.1")

    // Add other dependencies as needed

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}