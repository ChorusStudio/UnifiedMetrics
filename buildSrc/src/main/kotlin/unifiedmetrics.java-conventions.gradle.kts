import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `java-library`
    id("org.jetbrains.kotlin.jvm")
    id("dev.detekt")
}

val detektFormatting = the<VersionCatalogsExtension>().named("libs").findLibrary("detekt-formatting").get()

dependencies {
    detektPlugins(detektFormatting)
}

group = "dev.cubxity.plugins"
description = "Fully featured metrics collector agent for Minecraft servers."
version = "0.3.10-SNAPSHOT"

base {
    archivesName.set("unifiedmetrics-${project.name}")
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_25)
        freeCompilerArgs.add("-opt-in=kotlin.RequiresOptIn")
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(25)
    options.encoding = "UTF-8"
}

tasks.withType<ProcessResources>().configureEach {
    val pluginVersion = project.version.toString()
    inputs.property("version", pluginVersion)
    filesMatching(listOf("plugin.yml", "velocity-plugin.json", "fabric.mod.json")) {
        expand("version" to pluginVersion)
    }
}

detekt {
    config.setFrom(layout.settingsDirectory.file("config/detekt/detekt.yml"))
    buildUponDefaultConfig.set(true)
    parallel.set(true)
    autoCorrect.set(true)
}
