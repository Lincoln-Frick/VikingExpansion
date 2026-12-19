# Viking Shields add-on (MC 26.4 / Fabric Loader 0.20.1)

## Build

This Gradle project builds the shield addon together with the matching
`vikingexpansion-26.4.1` base project in this repository. It uses the base
mod's entrypoint, armor material, metadata, and helmet resources; the addon's
`ModItems.java` and `en_us.json` replace the base versions.

Run `./gradlew build` from this directory. The mod jar is written to
`build/libs/`.

To apply the addon manually instead, copy `src/` over the matching base
project. `ModItems.java` and `en_us.json` are full replacements that still
include the helm.

Recipe (any planks, P):  P Dye P / P Iron P / P P P   ->  design depends on dye

| Dye | Design |
|---|---|
| white | Vegvísir |
| orange | Sun Wheel |
| magenta | Triskele |
| light_blue | Jörmungandr |
| yellow | Sól |
| lime | Yggdrasil |
| pink | Valknut |
| gray | Mjölnir |
| light_gray | Ægishjálmur |
| cyan | Ægir's Waves |
| purple | Rune Ring |
| blue | Quartered |
| brown | Iron-Banded |
| green | Gyronny |
| red | Raven Banner |
| black | Borre Knot |

Durability 672 (vanilla shield 336). Repair with planks. Unbreaking/Mending via anvil.

Held/blocking poses live in `models/item/viking_shield_template.json` and
`viking_shield_blocking_template.json` (`display`). Tune them in Blockbench's Display tab.
