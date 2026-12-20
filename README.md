# Viking Expansion (Fabric, MC 26.4)

One mod, one jar: Viking helm + 16 Viking shields. Mod ID: `vikingmod`.

## Layout
```
src/main/java/com/example/vikingexpansion/
  VikingExpansion.java        master entrypoint (calls every feature)
  armor/  ModArmor.java, VikingArmorMaterial.java
  shield/ ModShields.java
src/main/resources/
  fabric.mod.json
  assets/vikingmod/   models, textures, items, lang (one en_us.json)
  data/vikingmod/     recipes, tags
```

## Setup
1. Set `fabric_api_version` in `gradle.properties` if needed.
2. Run `./gradlew clean runClient`.
3. Jar: `build/libs/viking-expansion-1.0.0+26.4.jar` (or `./gradlew installMod`).

Remove the old `viking-shields` jar from your mods folder: this mod replaces it.

## Adding a feature
Create a package (e.g. `weapon/ModWeapons.java` with `initialize()`), call it in
`VikingExpansion.onInitialize()`, and put assets under `assets/vikingmod/`.
