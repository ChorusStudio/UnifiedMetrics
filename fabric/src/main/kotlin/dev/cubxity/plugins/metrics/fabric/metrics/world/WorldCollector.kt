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

package dev.cubxity.plugins.metrics.fabric.metrics.world

import dev.cubxity.plugins.metrics.api.metric.collector.Collector
import dev.cubxity.plugins.metrics.api.metric.data.GaugeMetric
import dev.cubxity.plugins.metrics.api.metric.data.Metric
import dev.cubxity.plugins.metrics.common.metric.Metrics
import dev.cubxity.plugins.metrics.fabric.bootstrap.UnifiedMetricsFabricBootstrap

class WorldCollector(private val bootstrap: UnifiedMetricsFabricBootstrap) : Collector {
    override fun collect(): List<Metric> {
        val levels = bootstrap.server.allLevels
        val samples = ArrayList<Metric>(levels.count() * 3)

        levels.forEach { world ->
            val tags = mapOf("world" to world.dimension().identifier().toString())
            samples.add(GaugeMetric(Metrics.Server.WORLD_ENTITIES_COUNT, tags, world.allEntities.count()))
            samples.add(GaugeMetric(Metrics.Server.WORLD_PLAYERS_COUNT, tags, world.players().size))
            samples.add(GaugeMetric(Metrics.Server.WORLD_LOADED_CHUNKS, tags, world.chunkSource.loadedChunksCount))
        }

        return samples
    }
}