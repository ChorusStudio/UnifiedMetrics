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

pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://maven.fabricmc.net/")
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://libraries.minecraft.net/")
    }
}

rootProject.name = "UnifiedMetrics"

include("unifiedmetrics-api")
include("unifiedmetrics-common")
include("unifiedmetrics-core")
include("unifiedmetrics-platform-bukkit")
include("unifiedmetrics-platform-velocity")
include("unifiedmetrics-platform-fabric")
include("unifiedmetrics-driver-prometheus")

project(":unifiedmetrics-api").projectDir = file("api")
project(":unifiedmetrics-common").projectDir = file("common")
project(":unifiedmetrics-core").projectDir = file("core")
project(":unifiedmetrics-platform-bukkit").projectDir = file("platforms/bukkit")
project(":unifiedmetrics-platform-velocity").projectDir = file("platforms/velocity")
project(":unifiedmetrics-platform-fabric").projectDir = file("platforms/fabric")
project(":unifiedmetrics-driver-prometheus").projectDir = file("drivers/prometheus")
