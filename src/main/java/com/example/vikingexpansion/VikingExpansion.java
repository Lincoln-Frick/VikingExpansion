package com.example.vikingexpansion;

import com.example.vikingexpansion.armor.ModArmor;
import com.example.vikingexpansion.shield.ModShields;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Master entrypoint for Viking Expansion.
 * Each feature lives in its own package and is switched on here.
 */
public class VikingExpansion implements ModInitializer {
    // Kept as "vikingmod" so helmets already saved in worlds still load.
    public static final String MOD_ID = "vikingmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModArmor.initialize();      // Viking helm
        ModShields.initialize();    // 16 Viking shields
        // Add new features here, e.g. ModWeapons.initialize();

        LOGGER.info("Skål! Viking Expansion loaded: helm + {} shields.", ModShields.VIKING_SHIELDS.size());
    }
}
