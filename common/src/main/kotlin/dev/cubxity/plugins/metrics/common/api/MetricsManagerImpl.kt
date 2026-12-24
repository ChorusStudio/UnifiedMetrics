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

package dev.cubxity.plugins.metrics.common.api

import dev.cubxity.plugins.metrics.api.metric.MetricsManager
import dev.cubxity.plugins.metrics.api.metric.collector.CollectorCollection
import dev.cubxity.plugins.metrics.api.metric.collector.collect
import dev.cubxity.plugins.metrics.api.metric.data.Metric
import dev.cubxity.plugins.metrics.api.util.fastForEach
import dev.cubxity.plugins.metrics.common.config.yaml
import dev.cubxity.plugins.metrics.common.plugin.AbstractUnifiedMetricsPlugin
import dev.cubxity.plugins.metrics.common.plugin.dispatcher.CurrentThreadDispatcher
import dev.cubxity.plugins.metrics.prometheus.PrometheusMetricsDriver
import dev.cubxity.plugins.metrics.prometheus.config.PrometheusConfig
import kotlinx.coroutines.withContext
import java.nio.file.Files
import kotlin.system.measureTimeMillis

class MetricsManagerImpl(private val plugin: AbstractUnifiedMetricsPlugin) : MetricsManager {
    private val driverDirectory = plugin.bootstrap.dataDirectory.resolve("driver")

    private var driver: PrometheusMetricsDriver? = null

    override val collections: List<CollectorCollection>
        field: MutableList<CollectorCollection> = ArrayList()

    override fun initialize() {
        Files.createDirectories(driverDirectory)
        plugin.bootstrap.logger.info("Initializing driver 'prometheus'.")
        val time = measureTimeMillis {
            try {
                val file = driverDirectory.toFile().resolve("prometheus.yml")
                val serializer = PrometheusConfig.serializer()
                val config = if (file.exists()) {
                    yaml.decodeFromString(serializer, file.readText())
                } else {
                    PrometheusConfig()
                }

                try {
                    file.writeText(yaml.encodeToString(serializer, config))
                } catch (exception: Exception) {
                    plugin.apiProvider.logger.error("An error occurred whilst saving driver config file ", exception)
                }

                val driver = PrometheusMetricsDriver(plugin.apiProvider, config)
                driver.initialize()
                this.driver = driver
            } catch (error: Throwable) {
                plugin.apiProvider.logger.error("An error occurred whilst initializing metrics driver prometheus", error)
            }
        }
        plugin.bootstrap.logger.info("Driver 'prometheus' initialized ($time ms).")
    }

    override fun registerCollection(collection: CollectorCollection) {
        try {
            collection.initialize()
            collections.add(collection)
        } catch (error: Throwable) {
            plugin.bootstrap.logger.warn("An error occurred whilst registering metric", error)
        }
    }

    override fun unregisterCollection(collection: CollectorCollection) {
        try {
            collections.remove(collection)
            collection.dispose()
        } catch (error: Throwable) {
            plugin.bootstrap.logger.warn("An error occurred whilst unregistering metric", error)
        }
    }

    override suspend fun collect(): List<Metric> {
        val list = ArrayList<Metric>()
        val dispatcher = plugin.apiProvider.dispatcher

        if (dispatcher is CurrentThreadDispatcher) {
            collections.fastForEach { collection ->
                list.addAll(collection.collect())
            }
        } else {
            withContext(dispatcher) {
                collections.fastForEach { collection ->
                    if (!collection.isAsync) {
                        list.addAll(collection.collect())
                    }
                }
            }
            collections.fastForEach { collection ->
                if (collection.isAsync) {
                    list.addAll(collection.collect())
                }
            }
        }
        return list
    }

    override fun dispose() {
        collections.toList().fastForEach { collection ->
            unregisterCollection(collection)
        }

        driver?.close()
        driver = null
    }
}
