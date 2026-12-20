package com.example.vikingshields;

import com.example.vikingshields.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VikingShields implements ModInitializer {
    public static final String MOD_ID = "vikingshields";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModItems.initialize();
        LOGGER.info("Shield wall formed: {} Viking shields loaded.", ModItems.VIKING_SHIELDS.size());
    }
}
