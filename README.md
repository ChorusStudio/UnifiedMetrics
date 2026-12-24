![UnifiedMetrics](.github/assets/banner.png)

[![License](https://img.shields.io/github/license/ChorusStudio/UnifiedMetrics?style=flat-square)](COPYING.LESSER)
[![Workflow Status](https://github.com/ChorusStudio/UnifiedMetrics/actions/workflows/preview.yml/badge.svg)](https://github.com/ChorusStudio/UnifiedMetrics/actions/workflows/preview.yml)

UnifiedMetrics collects Minecraft server metrics and exposes them to Prometheus.

This repository is a fork of [Cubxity/UnifiedMetrics](https://github.com/Cubxity/UnifiedMetrics). It is licensed under [GNU LGPLv3](COPYING.LESSER).

## Compatibility

- Minecraft 1.21.11 Paper/Spigot, including Paper forks
- Minecraft 1.21.11 Fabric
- Velocity
- Java 25+

Fabric also needs Fabric API and fabric-language-kotlin. `database-config-lib` is recommended for YAML config.

Velocity also needs MCKotlin.

## Install

Build the platform jar, then put it in:

- Bukkit/Paper: `plugins/`
- Velocity: `plugins/`
- Fabric: `mods/`

Use `unifiedmetrics-bukkit`, `unifiedmetrics-velocity`, or `unifiedmetrics-fabric`. For Bukkit and Velocity, load the jar without the `-plain` suffix.

On first start the plugin writes `config.yml` and `driver/prometheus.yml` under:

- Bukkit/Paper: `plugins/UnifiedMetrics/`
- Velocity: `plugins/unifiedmetrics/`
- Fabric: `config/unifiedmetrics/`

`server.name` defaults to `global`. The environment variable `UNIFIEDMETRICS_SERVER_NAME` overrides it.

The Prometheus HTTP exporter listens on `0.0.0.0:9100` by default and serves `/metrics`. `driver/prometheus.yml` can switch the driver to push gateway mode.

## Metrics

| Collector     | Description                                     | Platform         | Default |
| ------------- | ----------------------------------------------- | ---------------- | ------- |
| systemGc      | Garbage collection duration and freed bytes     | All              | true    |
| systemMemory  | Memory used, committed, max and init            | All              | true    |
| systemProcess | CPU load, seconds, and process start time       | All              | true    |
| systemThread  | Current, daemon, started, and peak thread count | All              | true    |
| events        | Login, join, quit, and chat event counter       | All              | true    |
| server        | Plugins count and player counts                 | All              | true    |
| ping          | Average, min, and max player latency            | All              | true    |
| tick          | Tick duration histogram                         | Bukkit, Fabric   | true    |
| world         | World entities, players, and chunks count       | Bukkit, Fabric   | true    |

Collectors can be turned off under `metrics.collectors` in `config.yml`.

## Building from source

Requirements: JDK 25+.

```bash
git clone https://github.com/ChorusStudio/UnifiedMetrics && cd UnifiedMetrics
./gradlew assemble
```

To build one platform:

```bash
./gradlew :bukkit:assemble
```

Jars are written to `<module>/build/libs`.

## API

Other plugins can compile against the `api` module. After UnifiedMetrics has loaded:

```kotlin
import dev.cubxity.plugins.metrics.api.UnifiedMetricsProvider

val api = UnifiedMetricsProvider.get()
```

Register extra collectors with `api.metricsManager.registerCollection(...)`.
