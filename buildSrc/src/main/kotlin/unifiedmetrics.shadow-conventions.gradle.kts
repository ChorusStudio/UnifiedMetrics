plugins {
    id("unifiedmetrics.java-conventions")
    id("com.gradleup.shadow")
}

tasks {
    shadowJar {
        archiveClassifier.set("")
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
        filesMatching("META-INF/*.kotlin_module") {
            duplicatesStrategy = DuplicatesStrategy.INCLUDE
        }
        relocate("com.charleskorn", "dev.cubxity.plugins.metrics.libs.com.charleskorn")
        relocate("it.krzeminski", "dev.cubxity.plugins.metrics.libs.it.krzeminski")
        relocate("okio", "dev.cubxity.plugins.metrics.libs.okio")
        relocate("kotlinx.serialization", "dev.cubxity.plugins.metrics.libs.kotlinx.serialization")
        relocate("net.thauvin.erik", "dev.cubxity.plugins.metrics.libs.net.thauvin.erik")
        relocate("io.prometheus", "dev.cubxity.plugins.metrics.libs.io.prometheus")
    }
    jar {
        archiveClassifier.set("plain")
    }
    assemble {
        dependsOn(shadowJar)
    }
}
