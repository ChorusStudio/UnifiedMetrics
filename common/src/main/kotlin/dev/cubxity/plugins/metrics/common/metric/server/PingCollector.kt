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

package dev.cubxity.plugins.metrics.common.metric.server

import dev.cubxity.plugins.metrics.api.metric.collector.Collector
import dev.cubxity.plugins.metrics.api.metric.collector.MILLISECONDS_PER_SECOND
import dev.cubxity.plugins.metrics.api.metric.data.GaugeMetric
import dev.cubxity.plugins.metrics.api.metric.data.Metric
import dev.cubxity.plugins.metrics.common.metric.Metrics

class PingCollector(private val pings: () -> Collection<Number>) : Collector {
    override fun collect(): List<Metric> {
        var count = 0
        var sum = 0.0
        var min = Double.POSITIVE_INFINITY
        var max = Double.NEGATIVE_INFINITY

        for (ping in pings()) {
            val value = ping.toDouble()
            if (value < 0) continue
            count++
            sum += value
            if (value < min) min = value
            if (value > max) max = value
        }

        if (count == 0) return emptyList()

        return listOf(
            GaugeMetric(Metrics.Server.PLAYERS_PING_SECONDS, avgLabels, (sum / count) / MILLISECONDS_PER_SECOND),
            GaugeMetric(Metrics.Server.PLAYERS_PING_SECONDS, minLabels, min / MILLISECONDS_PER_SECOND),
            GaugeMetric(Metrics.Server.PLAYERS_PING_SECONDS, maxLabels, max / MILLISECONDS_PER_SECOND)
        )
    }

    private companion object {
        val avgLabels = mapOf("type" to "avg")
        val minLabels = mapOf("type" to "min")
        val maxLabels = mapOf("type" to "max")
    }
}
