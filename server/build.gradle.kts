plugins {
    kotlin("jvm")
    application
    id("org.jetbrains.dokka")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.ktor:ktor-server-core-jvm:3.1.2")
    implementation("io.ktor:ktor-server-netty-jvm:3.1.2")
}

application {
    mainClass.set("com.example.imagedb.ApplicationKt")
}

dokka {
    moduleName.set("server")
    modulePath.set("server")
}
