plugins {
    kotlin("jvm") version "2.1.21" apply false
    id("org.jetbrains.dokka") version "2.2.0"
}

repositories {
    mavenCentral()
}

allprojects {
    group = "com.example.imagedb"
    version = "1.0.0"

    repositories {
        mavenCentral()
    }
}

dependencies {
    dokka(project(":server"))
}

dokka {
    moduleName.set("ImageDBDocumentationDemo")

    dokkaPublications.html {
        outputDirectory.set(layout.buildDirectory.dir("dokka/html"))
    }
}
