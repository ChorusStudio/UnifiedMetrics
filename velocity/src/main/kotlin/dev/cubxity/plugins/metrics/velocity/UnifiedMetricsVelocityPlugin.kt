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

package dev.cubxity.plugins.metrics.velocity

import dev.cubxity.plugins.metrics.api.metric.collector.asCollection
import dev.cubxity.plugins.metrics.common.plugin.AbstractUnifiedMetricsPlugin
import dev.cubxity.plugins.metrics.velocity.bootstrap.UnifiedMetricsVelocityBootstrap
import dev.cubxity.plugins.metrics.velocity.metric.events.EventsCollection
import dev.cubxity.plugins.metrics.velocity.metric.server.PingCollector
import dev.cubxity.plugins.metrics.velocity.metric.server.ServerCollector

class UnifiedMetricsVelocityPlugin(
    override val bootstrap: UnifiedMetricsVelocityBootstrap
) : AbstractUnifiedMetricsPlugin() {
    override fun registerPlatformMetrics() {
        super.registerPlatformMetrics()

        apiProvider.metricsManager.apply {
            with(config.metrics.collectors) {
                if (server) registerCollection(ServerCollector(bootstrap).asCollection())
                if (events) registerCollection(EventsCollection(bootstrap))
                if (ping) registerCollection(PingCollector(bootstrap).asCollection())
            }
        }
    }
}
