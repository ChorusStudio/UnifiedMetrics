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

package dev.cubxity.plugins.metrics.fabric.metrics.tick

import dev.cubxity.plugins.metrics.api.metric.collector.Collector
import dev.cubxity.plugins.metrics.api.metric.collector.CollectorCollection
import dev.cubxity.plugins.metrics.api.metric.collector.Histogram
import dev.cubxity.plugins.metrics.api.metric.collector.MILLISECONDS_PER_SECOND
import dev.cubxity.plugins.metrics.api.metric.collector.NANOSECONDS_PER_MILLISECOND
import dev.cubxity.plugins.metrics.api.metric.store.VolatileDoubleStore
import dev.cubxity.plugins.metrics.api.metric.store.VolatileLongStore
import dev.cubxity.plugins.metrics.common.metric.Metrics
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents

class TickCollection : CollectorCollection {
    private val tickDuration = Histogram(
        Metrics.Server.TICK_DURATION_SECONDS,
        sumStoreFactory = VolatileDoubleStore,
        countStoreFactory = VolatileLongStore
    )

    override val collectors: List<Collector> = listOf(tickDuration)

    @Volatile
    private var lastTick = 0L

    override fun initialize() {
        ServerTickEvents.START_SERVER_TICK.register {
            lastTick = System.nanoTime()
        }
        ServerTickEvents.END_SERVER_TICK.register {
            onTick((System.nanoTime() - lastTick) / NANOSECONDS_PER_MILLISECOND / MILLISECONDS_PER_SECOND)
        }
    }

    fun onTick(duration: Double) {
        tickDuration += duration
    }
}
