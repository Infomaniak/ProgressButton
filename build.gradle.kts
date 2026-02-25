// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
    id("com.android.application") version "9.0.1" apply false
    id("com.android.library") version "9.0.1" apply false
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}

extra.apply {
    set("compileSdkVersion", 35)
    set("minSdkVersion", 21)
    set("targetSdkVersion", 35)
}
