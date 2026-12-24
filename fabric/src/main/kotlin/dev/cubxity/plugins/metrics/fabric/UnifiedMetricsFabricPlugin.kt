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

package dev.cubxity.plugins.metrics.fabric

import dev.cubxity.plugins.metrics.api.metric.collector.asCollection
import dev.cubxity.plugins.metrics.common.plugin.AbstractUnifiedMetricsPlugin
import dev.cubxity.plugins.metrics.fabric.bootstrap.UnifiedMetricsFabricBootstrap
import dev.cubxity.plugins.metrics.fabric.metrics.events.EventsCollection
import dev.cubxity.plugins.metrics.fabric.metrics.server.PingCollector
import dev.cubxity.plugins.metrics.fabric.metrics.server.ServerCollector
import dev.cubxity.plugins.metrics.fabric.metrics.tick.TickCollection
import dev.cubxity.plugins.metrics.fabric.metrics.world.WorldCollector

class UnifiedMetricsFabricPlugin(
    override val bootstrap: UnifiedMetricsFabricBootstrap
) : AbstractUnifiedMetricsPlugin() {
    override fun registerPlatformMetrics() {
        super.registerPlatformMetrics()

        apiProvider.metricsManager.apply {
            with(config.metrics.collectors) {
                if (server) registerCollection(ServerCollector(bootstrap).asCollection())
                if (world) registerCollection(WorldCollector(bootstrap).asCollection())
                if (tick) registerCollection(TickCollection())
                if (events) registerCollection(EventsCollection())
                if (ping) registerCollection(PingCollector(bootstrap).asCollection())
            }
        }
    }
}
