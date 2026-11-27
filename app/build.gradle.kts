import java.util.Properties


val localProperties = Properties().apply {
    load(rootProject.file("local.properties").inputStream())
}


plugins {
    alias(libs.plugins.android.application)
}

android {


    buildFeatures {
        buildConfig = true
    }

    namespace = "com.unichat.quizapijosequintero"
    compileSdk {
        version = release(37)
    }

    defaultConfig {



        applicationId = "com.unichat.quizapijosequintero"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}


dependencies {
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("com.squareup.picasso:picasso:2.71828")
    implementation("com.android.volley:volley:1.2.1")
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}