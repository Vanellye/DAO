plugins {
    kotlin("jvm") version "2.0.21"
    application
}

group = "org.dao.oracle"
version = "0.2.0-dev"

repositories { mavenCentral() }

dependencies {
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.2")
}

kotlin { jvmToolchain(17) }

application { mainClass.set("org.dao.oracle.MainKt") }

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
    }
}
