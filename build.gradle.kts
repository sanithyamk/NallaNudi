buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.amazon.ion:ion-java:1.10.2")
    }
    configurations.all {
        resolutionStrategy {
            force("com.amazon.ion:ion-java:1.10.2")
        }
    }
}

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

allprojects {
    configurations.all {
        resolutionStrategy {
            force("com.amazon.ion:ion-java:1.10.2")
        }
    }
}
