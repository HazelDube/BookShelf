plugins {
    kotlin("jvm") version "2.4.20"
    application
    jacoco
    id("org.jetbrains.dokka") version "2.3.0"
    id("org.jlleitschuh.gradle.ktlint") version "14.2.0"
}

group = "ie.setu"
version = "0.4.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("tools.jackson.core:jackson-databind:3.1.4")
    implementation("tools.jackson.module:jackson-module-kotlin:3.1.4")
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("MainKt")
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}

tasks.test {
    useJUnitPlatform()
    finalizedBy("jacocoTestReport")
}

tasks.jacocoTestReport {
    dependsOn("test")

    reports {
        html.required.set(true)
        xml.required.set(true)
    }
}

tasks.register("projectInfo") {
    group = "documentation"
    description = "Displays BookShelf project information"

    doLast {
        println("BookShelf - Personal Library Manager")
        println("Version: 0.4.0")
        println("Language: Kotlin")
        println("Java: 21")
    }
}

tasks.register("qualityCheck") {
    group = "verification"
    description = "Runs tests, coverage and documentation"

    dependsOn(
        "test",
        "jacocoTestReport",
        "dokkaGeneratePublicationHtml",
    )
}

tasks.jar {
    manifest {
        attributes("Main-Class" to "MainKt")
    }

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    from({
        configurations.runtimeClasspath.get().map {
            if (it.isDirectory) it else zipTree(it)
        }
    })

    exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA")

    archiveFileName.set("BookShelf.jar")
}
