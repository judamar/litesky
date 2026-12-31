# LiteSky

Custom skies for Minecraft 1.12.2 with LiteLoader, without OptiFine. LiteSky draws the OptiFine-format sky layers of your active resource pack, so it can be used next to [LiteOptimizer](https://github.com/froyln/LiteOptimizer).

## Install

1. Install [LiteLoader](https://www.liteloader.com/) for Minecraft 1.12.2.
2. Download the `.litemod` from [Releases](https://github.com/judamar/litesky/releases) and put it in `mods/1.12.2/`.
3. Turn on a resource pack with an OptiFine custom sky.

LiteOptimizer is optional. With it, LiteSky adds a page to the video settings. Without it, edit the config file.

## Options

They are saved in `litesky.json`, in the LiteLoader config folder (`liteconfig/common/`).

| Option | Key | What it does |
|---|---|---|
| Custom skies | `enabled` | Draws the sky layers. |
| Opacity | `opacity` | Multiplies the opacity of every layer, from `0` to `1`. |
| Sky rotation X / Y / Z | `rotX`, `rotY`, `rotZ` | Turns the rotating layers, in degrees. Useful to move a bright spot away from the rotation axis. |
| (file only) | `fixedSources` | Layers whose image name contains one of these words ignore the sky rotation. Default: `["sunflare"]`, so the sun glare stays with the sun. |

The rotation is the same for every resource pack.

## Supported sky format

LiteSky reads `assets/minecraft/optifine/sky/world0/sky1.properties`, `sky2.properties` and so on. Numbers must be consecutive.

| Supported | Not supported |
|---|---|
| `source` (a file in the same folder), `rotate` | `speed`, `axis` |
| `startFadeIn`, `endFadeIn`, `startFadeOut`, `endFadeOut` | `days`, `weather`, `biomes`, `heights` |
| `blend`: `alpha`, `add`, `subtract`, `multiply`, `dodge`, `burn`, `screen`, `overlay`, `replace` | the older `mcpatcher/sky` folder |

Skies are drawn in the Overworld only, and fade out when it rains.

## Build

You need JDK 8.

```sh
./gradlew build
```

The mod is written to `build/libs/`.

## License

LGPL-3.0, see [COPYING.LESSER](COPYING.LESSER) and [COPYING](COPYING). `src/litestub` holds compile-only API classes copied from LiteOptimizer, © 2026 froyln, also LGPL-3.0. They are not included in the built mod.
