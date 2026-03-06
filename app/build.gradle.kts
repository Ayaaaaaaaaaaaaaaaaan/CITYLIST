plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.listycity"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.listycity"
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

    testOptions {
        unitTests.all {
            it.useJUnitPlatform()
        }
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit.jupiter.api)
    testRuntimeOnly(libs.junit.jupiter.engine)
    testRuntimeOnly(libs.junit.platform.launcher)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}

tasks.register<Javadoc>("javadoc") {
    source = fileTree("src/main/java")
    
    // Use reflection to get bootClasspath safely across AGP versions
    val android = project.extensions.getByName("android")
    try {
        val bootClasspath = android.javaClass.getMethod("getBootClasspath").invoke(android) as List<*>
        classpath = files(bootClasspath)
    } catch (e: Exception) {
        // Fallback or handle error
    }

    doFirst {
        // Add dependencies to classpath
        configurations.findByName("debugCompileClasspath")?.let { 
            classpath += it
        }
    }

    destinationDir = file("javadocs")
    
    (options as StandardJavadocDocletOptions).apply {
        links("https://developer.android.com/reference")
        links("https://docs.oracle.com/en/java/javase/11/docs/api/")
        addStringOption("Xdoclint:none", "-quiet")
        addStringOption("encoding", "UTF-8")
        addStringOption("charSet", "UTF-8")
    }

    exclude("**/R.java", "**/BuildConfig.java", "**/CityListTest.java", "**/MainActivity.java")
}
