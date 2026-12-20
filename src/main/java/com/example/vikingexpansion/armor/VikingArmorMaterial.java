package com.example.vikingexpansion.armor;

import com.example.vikingexpansion.VikingExpansion;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public class VikingArmorMaterial {
    // Helmet durability = 11 x BASE_DURABILITY = 198 (iron helmet is 165)
    public static final int BASE_DURABILITY = 18;

    public static final ResourceKey<EquipmentAsset> VIKING_ASSET_KEY =
            ResourceKey.create(EquipmentAssets.ROOT_ID, VikingExpansion.id("viking"));

    public static final TagKey<Item> REPAIRS_VIKING_ARMOR =
            TagKey.create(Registries.ITEM, VikingExpansion.id("repairs_viking_armor"));

    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 3,      // iron = 2, diamond = 3
                    ArmorType.CHESTPLATE, 6,
                    ArmorType.LEGGINGS, 5,
                    ArmorType.BOOTS, 2
            ),
            12,                                // enchantability
            SoundEvents.ARMOR_EQUIP_IRON,
            1.0F,                              // toughness
            0.05F,                             // knockback resistance
            REPAIRS_VIKING_ARMOR,
            VIKING_ASSET_KEY
    );
}
