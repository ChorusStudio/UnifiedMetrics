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
    id("unifiedmetrics.shadow-conventions")
}

dependencies {
    api(project(":common"))
    compileOnly(libs.velocity.api)
}

tasks {
    shadowJar {
        exclude(
            "kotlin/**",
            "kotlinx/coroutines/**",
            "META-INF/kotlin-stdlib*.kotlin_module",
            "META-INF/kotlinx-coroutines-*.kotlin_module",
            "META-INF/services/kotlinx.coroutines.**",
            "META-INF/kotlinx_coroutines_core.version",
            "META-INF/proguard/coroutines.pro",
            "META-INF/com.android.tools/**",
            "_COROUTINE/**",
            "DebugProbesKt.bin",
        )
    }
}
