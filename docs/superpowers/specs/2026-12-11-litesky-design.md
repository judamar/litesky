# LiteSky: diseño corto

## Intención
Mod LiteLoader 1.12.2 que dibuja los cielos personalizados del resource pack activo (`JudamarPackV2`), sin OptiFine (incompatible con el otro mod del usuario, LiteOptimizer).

## Objetivos
- Leer `assets/minecraft/optifine/sky/world<N>/sky*.properties` con el `IResourceManager`: `source`, `startFadeIn`, `endFadeIn`, `startFadeOut`, `endFadeOut`, `blend` (`add`, `screen`, `replace`, `alpha`), `rotate`.
- Dibujar cada capa sobre un cubo con la opacidad según la hora del mundo, después del cielo vanilla y antes del sol y la luna.
- Recargar al cambiar de resource pack.
- Página «LiteSky» en el menú de opciones de Sodium de LiteOptimizer (`SodiumGameOptionPages`/`SodiumOptionsGUI`): activar cielos, opacidad, recargar.

## No objetivos
Formato MCPatcher, shaders de cualquier tipo, el End y otras dimensiones, campos `axis`, `speed`, `days`, `weather`.

## Restricciones
- Build copiado de `UsefulMod`: ForgeGradle 2.3, Mixin, mappings `stable_39`, Gradle 4.10.3, JDK 8 (hay que bajarlo; solo hay 17).
- Mixin en `RenderGlobal.renderSky` con `@Inject` en `RETURN` y prioridad propia. LiteOptimizer no toca `renderSky` (solo `renderEntities`).
- No se puede probar el render desde acá. Solo el parser, con los `.properties` reales del pack.

## Enfoques
1. **Leer el formato OptiFine que el pack ya trae (elegido).** Sin trabajo extra para el usuario.
2. Formato propio: obliga a reescribir el pack. Descartado.
3. Depender de OptiFine: incompatible con LiteOptimizer. Descartado.

## Decisiones mías (a revisar)
- Nombre: LiteSky.
- La página del menú se agrega por Mixin a las clases de Sodium de LiteOptimizer; si no existe el mod, LiteSky funciona sin menú.
- Config propia en un archivo del directorio de config.

## Para el constructor
Nombres de paquete, formato exacto de la config, detalle de los modos de mezcla y la geometría del cubo.
