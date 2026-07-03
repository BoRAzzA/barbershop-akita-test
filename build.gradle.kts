plugins {
    java
    id("io.qameta.allure") version("2.12.0")
}

group = "com.oldboy.barbershop"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    // Selenide
    implementation("com.codeborne:selenide:${property("selenideVersion")}") {
        exclude(group = "org.slf4j")
    }

    // Cucumber
    testImplementation("io.cucumber:cucumber-java:${property("cucumberVersion")}")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:${property("cucumberVersion")}")
    testImplementation("io.cucumber:cucumber-junit:${property("cucumberVersion")}")

    // JUnit5
    testImplementation("org.junit.jupiter:junit-jupiter:${property("junitVersion")}")
    testImplementation("org.junit.platform:junit-platform-suite:1.11.3")

    // Allure
    testImplementation("io.qameta.allure:allure-cucumber7-jvm:${property("allureCucumberVersion")}")
    testImplementation("io.qameta.allure:allure-junit5:${property("allureVersion")}")

    // AssertJ
    testImplementation("org.assertj:assertj-core:${property("assertjVersion")}")

    // Owner
    testImplementation("org.aeonbits.owner:owner:${property("ownerVersion")}")

    // Logging
    testImplementation("org.slf4j:slf4j-simple:2.0.16")
}

allure {
    adapter.set("junit5")
    allureJavaVersion = property("allureVersion") as String
}

tasks.test {
    useJUnitPlatform()
    systemProperties(System.getProperties().toMap() as Map<String, Any>)
    testLogging {
        events("PASSED", "FAILED", "SKIPPED")
        showStandardStreams = true
    }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(11))
    }
}
