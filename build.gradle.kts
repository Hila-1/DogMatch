// build.gradle (Project)
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:8.9.1") // עדכון ל-AGP 8.9.1
        classpath("com.google.gms:google-services:4.4.0")  // Firebase plugin
    }
}

plugins {
    // לא חובה כאן אם כבר מוגדר ב-module
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}
