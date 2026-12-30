plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

fun korConfig(name: String): String = providers.gradleProperty(name).orNull ?: System.getenv(name) ?: ""
fun quoted(value: String): String = "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"") + "\""
val firebaseAppId = korConfig("KOR_FIREBASE_APP_ID")
val firebaseApiKey = korConfig("KOR_FIREBASE_API_KEY")
val firebaseProjectId = korConfig("KOR_FIREBASE_PROJECT_ID")
val firebaseSenderId = korConfig("KOR_FIREBASE_SENDER_ID")
val serviceBaseUrl = korConfig("KOR_SERVICE_BASE_URL")
val oidcIssuer = korConfig("KOR_OIDC_ISSUER")
val oidcClientId = korConfig("KOR_OIDC_CLIENT_ID")
val oidcRedirectUri = korConfig("KOR_OIDC_REDIRECT_URI").ifBlank { "kor://oauth2redirect" }
val educationPortal = korConfig("KOR_EDUCATION_URL")
val oidcScopes = korConfig("KOR_OIDC_SCOPES").ifBlank { "openid profile offline_access" }
android {
    namespace = "org.koali.kor"
    compileSdk = 36
    defaultConfig {
        applicationId = "org.koali.kor"
        minSdk = 26
        targetSdk = 36
        versionCode = 7
        versionName = "0.7.0"
        buildConfigField("String", "FIREBASE_APP_ID", quoted(firebaseAppId))
        buildConfigField("String", "FIREBASE_API_KEY", quoted(firebaseApiKey))
        buildConfigField("String", "FIREBASE_PROJECT_ID", quoted(firebaseProjectId))
        buildConfigField("String", "FIREBASE_SENDER_ID", quoted(firebaseSenderId))
        buildConfigField("String", "KOR_SERVICE_BASE_URL", quoted(serviceBaseUrl))
        buildConfigField("String", "OIDC_ISSUER", quoted(oidcIssuer))
        buildConfigField("String", "OIDC_CLIENT_ID", quoted(oidcClientId))
        buildConfigField("String", "OIDC_REDIRECT_URI", quoted(oidcRedirectUri))
        buildConfigField("String", "OIDC_SCOPES", quoted(oidcScopes))
        buildConfigField("String", "EDUCATION_URL", quoted(educationPortal))
        resValue("string", "google_app_id", firebaseAppId)
        resValue("string", "google_api_key", firebaseApiKey)
        resValue("string", "project_id", firebaseProjectId)
        resValue("string", "gcm_defaultSenderId", firebaseSenderId)
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures { compose = true; buildConfig = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    buildTypes {
        debug { manifestPlaceholders["usesCleartextTraffic"] = "true" }
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            manifestPlaceholders["usesCleartextTraffic"] = "false"
        }
    }
}
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
dependencies {
    implementation(platform("androidx.compose:compose-bom:2025.08.01"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.biometric:biometric:1.1.0")
    implementation("androidx.fragment:fragment-ktx:1.8.9")
    implementation("androidx.camera:camera-core:1.5.0")
    implementation("androidx.camera:camera-camera2:1.5.0")
    implementation("androidx.camera:camera-lifecycle:1.5.0")
    implementation("androidx.camera:camera-view:1.5.0")
    implementation("com.google.mlkit:barcode-scanning:17.3.0")
    implementation("com.google.firebase:firebase-messaging:25.0.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.3")
    implementation("androidx.room:room-runtime:2.7.2")
    implementation("androidx.room:room-ktx:2.7.2")
    ksp("androidx.room:room-compiler:2.7.2")
    implementation("androidx.work:work-runtime-ktx:2.10.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    testImplementation("junit:junit:4.13.2")
}
