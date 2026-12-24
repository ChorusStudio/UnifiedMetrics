plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    plugin(libs.plugins.kotlin.jvm)
    plugin(libs.plugins.shadow)
    plugin(libs.plugins.detekt)
}

fun DependencyHandler.plugin(plugin: Provider<PluginDependency>) {
    implementation(plugin.map { "${it.pluginId}:${it.pluginId}.gradle.plugin:${it.version}" })
}
