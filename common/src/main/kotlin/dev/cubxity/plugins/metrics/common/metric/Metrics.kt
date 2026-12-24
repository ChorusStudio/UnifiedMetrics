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

package dev.cubxity.plugins.metrics.common.metric

object Metrics {
    object Events {
        const val LOGIN = "minecraft_events_login_total"
        const val JOIN = "minecraft_events_join_total"
        const val QUIT = "minecraft_events_quit_total"
        const val CHAT = "minecraft_events_chat_total"
    }

    object Server {
        const val PLUGINS = "minecraft_plugins"
        const val PLAYERS_COUNT = "minecraft_players_count"
        const val PLAYERS_MAX = "minecraft_players_max"
        const val PLAYERS_PING_SECONDS = "minecraft_players_ping_seconds"
        const val TICK_DURATION_SECONDS = "minecraft_tick_duration_seconds"
        const val WORLD_ENTITIES_COUNT = "minecraft_world_entities_count"
        const val WORLD_PLAYERS_COUNT = "minecraft_world_players_count"
        const val WORLD_LOADED_CHUNKS = "minecraft_world_loaded_chunks"
    }
}
