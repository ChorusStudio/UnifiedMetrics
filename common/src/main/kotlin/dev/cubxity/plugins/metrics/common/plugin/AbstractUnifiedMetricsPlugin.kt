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

package dev.cubxity.plugins.metrics.common.plugin

import dev.cubxity.plugins.metrics.api.UnifiedMetrics
import dev.cubxity.plugins.metrics.api.UnifiedMetricsProvider
import dev.cubxity.plugins.metrics.api.metric.collector.asCollection
import dev.cubxity.plugins.metrics.common.UnifiedMetricsBootstrap
import dev.cubxity.plugins.metrics.common.api.UnifiedMetricsApiProvider
import dev.cubxity.plugins.metrics.common.config.UnifiedMetricsConfig
import dev.cubxity.plugins.metrics.common.config.yaml
import dev.cubxity.plugins.metrics.common.metric.system.gc.GCCollection
import dev.cubxity.plugins.metrics.common.metric.system.memory.MemoryCollector
import dev.cubxity.plugins.metrics.common.metric.system.process.ProcessCollector
import dev.cubxity.plugins.metrics.common.metric.system.thread.ThreadCollector
import java.nio.file.Files
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString

abstract class AbstractUnifiedMetricsPlugin {
    abstract val bootstrap: UnifiedMetricsBootstrap

    private var _config: UnifiedMetricsConfig? = null
    private var _apiProvider: UnifiedMetricsApiProvider? = null

    val config: UnifiedMetricsConfig
        get() = _config ?: error("The UnifiedMetrics plugin is not loaded.")

    val apiProvider: UnifiedMetricsApiProvider
        get() = _apiProvider ?: error("The UnifiedMetrics plugin is not loaded.")

    fun enable() {
        Files.createDirectories(bootstrap.dataDirectory)

        _config = loadConfig()
        _apiProvider = UnifiedMetricsApiProvider(this)

        try {
            saveConfig()
        } catch (exception: Exception) {
            apiProvider.logger.error("An error occurred whilst saving plugin config file", exception)
        }

        UnifiedMetricsProvider.register(apiProvider)
        registerPlatformService(apiProvider)

        if (config.metrics.enabled) {
            registerPlatformMetrics()
            apiProvider.metricsManager.initialize()
        }
    }

    fun disable() {
        if (config.metrics.enabled) {
            apiProvider.metricsManager.dispose()
        }

        UnifiedMetricsProvider.unregister()
        _apiProvider = null
        _config = null
    }

    open fun registerPlatformService(api: UnifiedMetrics) {
    }

    open fun registerPlatformMetrics() {
        apiProvider.metricsManager.apply {
            with(config.metrics.collectors) {
                if (systemGc) registerCollection(GCCollection())
                if (systemMemory) registerCollection(MemoryCollector().asCollection(isAsync = true))
                if (systemProcess) registerCollection(ProcessCollector().asCollection(isAsync = true))
                if (systemThread) registerCollection(ThreadCollector().asCollection(isAsync = true))
            }
        }
    }

    private fun loadConfig(): UnifiedMetricsConfig {
        val file = bootstrap.dataDirectory.toFile().resolve("config.yml")
        return if (file.exists()) yaml.decodeFromString(file.readText()) else UnifiedMetricsConfig()
    }

    private fun saveConfig() {
        val file = bootstrap.dataDirectory.toFile().resolve("config.yml")
        file.writeText(yaml.encodeToString(config))
    }
}
