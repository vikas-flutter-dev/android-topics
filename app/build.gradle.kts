plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.workmanagerexp"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.workmanagerexp"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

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
}

val kapt = configurations.maybeCreate("kapt")

fun DependencyHandler.kapt(dependencyNotation: Any) = add("kapt", dependencyNotation)

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    implementation(libs.work.manager)
    implementation(libs.work.manager.dagger)
    kapt(libs.work.manager.dagger.kapt)
    implementation(libs.hilt.compose.navigation)

    implementation(libs.dagger.hilt)
    kapt(libs.dagger.kapt)

    implementation(libs.retrofit)
    implementation(libs.retrofit.gson.convertor)

    implementation(libs.room.ktx)
    kapt(libs.room.compiler)
}
