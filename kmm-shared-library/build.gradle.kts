plugins {
    kotlin("multiplatform") version "1.9.10" apply false
    id("com.android.library") version "8.1.2" apply false
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
