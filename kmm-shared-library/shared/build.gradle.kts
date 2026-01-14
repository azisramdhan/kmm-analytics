plugins {
    kotlin("multiplatform")
    id("com.android.library")
}

kotlin {
    android {
        compilations.all {
            kotlinOptions {
                jvmTarget = "11"
            }
        }
        publishLibraryVariants("release")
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
        val commonMain by getting
        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
            }
        }
        val androidMain by getting
        val androidUnitTest by getting
        val iosX64Main by getting
        val iosArm64Main by getting
        val iosSimulatorArm64Main by getting
        val iosMain by creating {
            dependsOn(commonMain)
            iosX64Main.dependsOn(this)
            iosArm64Main.dependsOn(this)
            iosSimulatorArm64Main.dependsOn(this)
        }
        val iosX64Test by getting
        val iosArm64Test by getting
        val iosSimulatorArm64Test by getting
        val iosTest by creating {
            dependsOn(commonTest)
            iosX64Test.dependsOn(this)
            iosArm64Test.dependsOn(this)
            iosSimulatorArm64Test.dependsOn(this)
        }
    }
}

android {
    namespace = "com.azisramdhan.analytics"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

// Task to build XCFramework (Apple Silicon Macs)
tasks.register("assembleXCFramework") {
    dependsOn("linkReleaseFrameworkIosArm64")
    dependsOn("linkReleaseFrameworkIosSimulatorArm64")
    
    doLast {
        val xcframeworkDir = File(buildDir, "XCFrameworks/release")
        xcframeworkDir.mkdirs()
        
        exec {
            commandLine(
                "xcodebuild", "-create-xcframework",
                "-framework", "${buildDir}/bin/iosArm64/releaseFramework/shared.framework",
                "-framework", "${buildDir}/bin/iosSimulatorArm64/releaseFramework/shared.framework",
                "-output", "${xcframeworkDir}/shared.xcframework"
            )
        }
    }
}

// Alternative task for Intel Macs (if needed)
tasks.register("assembleXCFrameworkIntel") {
    dependsOn("linkReleaseFrameworkIosArm64")
    dependsOn("linkReleaseFrameworkIosX64")
    
    doLast {
        val xcframeworkDir = File(buildDir, "XCFrameworks/release")
        xcframeworkDir.mkdirs()
        
        exec {
            commandLine(
                "xcodebuild", "-create-xcframework",
                "-framework", "${buildDir}/bin/iosArm64/releaseFramework/shared.framework",
                "-framework", "${buildDir}/bin/iosX64/releaseFramework/shared.framework",
                "-output", "${xcframeworkDir}/shared.xcframework"
            )
        }
    }
}
