plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "kr.ac.kopo.myapplication"
    // 💡 복잡한 코드 대신 숫자로 깔끔하게 36 고정!
    compileSdk = 36

    defaultConfig {
        applicationId = "kr.ac.kopo.myapplication"
        minSdk = 24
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
}

dependencies {
    // 💡 에러를 내던 범인(libs.androidx.core.ktx) 대신 36 버전과 호환되는 라이브러리를 직접 지정합니다.
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.core:core:1.13.1")

    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}