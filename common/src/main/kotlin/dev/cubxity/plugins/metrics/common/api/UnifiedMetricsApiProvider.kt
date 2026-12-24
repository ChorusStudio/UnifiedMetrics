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

import dev.cubxity.plugins.metrics.api.UnifiedMetrics
import dev.cubxity.plugins.metrics.api.metric.MetricsManager
import dev.cubxity.plugins.metrics.api.platform.Platform
import dev.cubxity.plugins.metrics.api.platform.PlatformType
import dev.cubxity.plugins.metrics.common.plugin.AbstractUnifiedMetricsPlugin
import kotlinx.coroutines.CoroutineDispatcher
import org.slf4j.Logger

class UnifiedMetricsApiProvider(val plugin: AbstractUnifiedMetricsPlugin) : UnifiedMetrics {
    override val platform: Platform = object : Platform {
        override val type: PlatformType get() = plugin.bootstrap.type
    }

    override val serverName: String get() = plugin.config.server.name

    override val logger: Logger get() = plugin.bootstrap.logger

    override val dispatcher: CoroutineDispatcher get() = plugin.bootstrap.dispatcher

    override val metricsManager: MetricsManager = MetricsManagerImpl(plugin)
}
