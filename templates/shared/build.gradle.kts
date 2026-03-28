plugins {
    kotlin("multiplatform")
    id("com.android.library")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
    kotlin("plugin.serialization")
}

kotlin {
    applyDefaultHierarchyTemplate()

    androidTarget {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach {
        it.binaries.framework {
            baseName = "shared"
            isStatic = true
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                // Compose Multiplatform
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material)
                implementation(compose.material3)
                implementation(compose.materialIconsExtended)
                @OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)
                implementation(compose.components.resources)

                // Coroutines
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")

                // Ktor - HTTP Client
                implementation("io.ktor:ktor-client-core:2.3.12")
                implementation("io.ktor:ktor-client-content-negotiation:2.3.12")
                implementation("io.ktor:ktor-client-logging:2.3.12")
                implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.12")

                // Serialization
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")

                // DateTime
                implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.6.1")

                // Multiplatform Settings - SharedPreferences/UserDefaults
                implementation("com.russhwolf:multiplatform-settings:1.2.0")
                implementation("com.russhwolf:multiplatform-settings-no-arg:1.2.0")

                // Navigation
                implementation("org.jetbrains.androidx.navigation:navigation-compose:2.8.0-alpha10")

                // Koin for DI
                implementation("io.insert-koin:koin-core:4.0.2")
                implementation("io.insert-koin:koin-compose:4.0.2")

                // Lifecycle ViewModel (official KMP support)
                implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")

                // SQL Delight will be commented out as it requires a gradle plugin
                // implementation("app.cash.sqldelight:runtime:2.0.0")

                // Image Loading (commented out as it might not be compatible with all platforms)
                // implementation("io.github.qdsfdhvh:image-loader:1.6.7")
            }
        }

        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.9.0")
                implementation("io.insert-koin:koin-test:4.0.2")
                implementation("app.cash.turbine:turbine:1.1.0")
            }
        }

        val androidMain by getting {
            dependencies {
                // Android specific dependencies
                implementation("androidx.appcompat:appcompat:1.7.0")
                implementation("androidx.activity:activity-compose:1.9.3")
                implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

                // Koin for Android
                implementation("io.insert-koin:koin-android:4.0.2")

                // Ktor Android Engine
                implementation("io.ktor:ktor-client-android:2.3.12")
                implementation("io.ktor:ktor-client-okhttp:2.3.12")

                // AndroidX Security Crypto (for secure storage)
                implementation("androidx.security:security-crypto:1.0.0")

                // WorkManager for background tasks
                implementation("androidx.work:work-runtime-ktx:2.9.1")

                // Room will be commented out as it requires annotation processor setup
                // implementation("androidx.room:room-runtime:2.6.0")
            }
        }

        val androidUnitTest by getting {
            dependencies {
                implementation("junit:junit:4.13.2")
                implementation("androidx.test:core:1.6.1")
                implementation("org.robolectric:robolectric:4.13")
            }
        }

        val iosMain by getting {
            dependencies {
                // iOS specific dependencies
                implementation("io.ktor:ktor-client-darwin:2.3.12")
            }
        }
    }
}

android {
    namespace = "{{PACKAGE_NAME}}"
    compileSdk = 35
    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
