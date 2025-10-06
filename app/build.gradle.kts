plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.aj.api_integration"
    compileSdk = 36

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        applicationId = "com.aj.api_integration"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        val rk = project.findProperty("RAPIDAPI_KEY") as String? ?: ""
        val rh = project.findProperty("RAPIDAPI_HOST") as String? ?: "calendarific.p.rapidapi.com"
        buildConfigField("String", "RAPIDAPI_KEY", "\"$rk\"")
        buildConfigField("String", "RAPIDAPI_HOST", "\"$rh\"")
        buildConfigField("String","CALENDARIFIC_API_KEY","\"${project.findProperty("CALENDARIFIC_API_KEY") ?: ""}\"")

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
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    // Networking
    implementation(libs.bundles.network)

    // UI widgets
    implementation(libs.androidx.recyclerview)

}