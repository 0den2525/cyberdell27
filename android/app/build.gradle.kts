plugins {
    id("com.android.application")
}

android {
    namespace = "ai.godmod3.mobile"
    compileSdk = 35

    defaultConfig {
        applicationId = "ai.godmod3.mobile"
        minSdk = 31
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
