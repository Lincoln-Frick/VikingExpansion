package com.example.vikingexpansion.armor;

import com.example.vikingexpansion.VikingExpansion;
import java.util.function.Function;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.ArmorType;

public class ModArmor {
    public static final Item VIKING_HELMET = register(
            "viking_helmet",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(VikingArmorMaterial.INSTANCE, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(VikingArmorMaterial.BASE_DURABILITY))
    );

    private static <T extends Item> T register(String name, Function<Item.Properties, T> factory,
                                                Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, VikingExpansion.id(name));
        T item = factory.apply(props.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register(output -> output.insertAfter(Items.IRON_HELMET, VIKING_HELMET));
    }
}
