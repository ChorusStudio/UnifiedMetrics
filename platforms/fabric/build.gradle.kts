/*
 *     This file is part of UnifiedMetrics.
 *
 *     UnifiedMetrics is free software: you can redistribute it and/or modify
 *     it under the terms of the GNU Lesser General Public License as published by
 *     the Free Software Foundation, either version 3 of the License, or
 *     (at your option) any later version.
 *
 *     UnifiedMetrics is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *     GNU Lesser General Public License for more details.
 *
 *     You should have received a copy of the GNU Lesser General Public License
 *     along with UnifiedMetrics.  If not, see <https://www.gnu.org/licenses/>.
 */

plugins {
    alias(libs.plugins.loom.remap)
}

dependencies {
    minecraft(libs.minecraft)
    mappings(loom.officialMojangMappings())
    modImplementation(libs.bundles.fabric)

    api(project(":unifiedmetrics-core"))
    implementation(libs.kotaml)
    implementation(libs.snakeyaml.engine)
    implementation(libs.okio)

    include(project(":unifiedmetrics-api"))
    include(project(":unifiedmetrics-common"))
    include(project(":unifiedmetrics-core"))
    include(project(":unifiedmetrics-driver-prometheus"))
    include(libs.bundles.fabric.include)
}

loom {
    serverOnlyMinecraftJar()
}

tasks {
    processResources {
        val pluginVersion = project.version.toString()
        inputs.property("version", pluginVersion)
        filesMatching("fabric.mod.json") {
            expand("version" to pluginVersion)
        }
    }
}
