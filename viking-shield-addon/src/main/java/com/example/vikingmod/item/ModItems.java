package com.example.vikingmod.item;

import com.example.vikingmod.VikingMod;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.equipment.ArmorType;

public class ModItems {
    /** Vanilla shield = 336. Viking shield = double. */
    public static final int VIKING_SHIELD_DURABILITY = 336 * 2;

    public static final Item VIKING_HELMET = register(
            "viking_helmet",
            Item::new,
            new Item.Properties()
                    .humanoidArmor(VikingArmorMaterial.INSTANCE, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(VikingArmorMaterial.BASE_DURABILITY))
    );

    /** One round shield per dye colour, each with its own Nordic design. */
    public static final Map<DyeColor, Item> VIKING_SHIELDS = new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {
            VIKING_SHIELDS.put(color,
                    register(color.getSerializedName() + "_viking_shield", Item::new, vikingShieldProperties()));
        }
    }

    /**
     * Same blocking behaviour as the vanilla shield (copied from Items.SHIELD),
     * double durability, repairable with any planks. A plain Item with the
     * BLOCKS_ATTACKS component blocks on right-click - no ShieldItem subclass needed.
     */
    private static Item.Properties vikingShieldProperties() {
        return new Item.Properties()
                .durability(VIKING_SHIELD_DURABILITY)
                .repairable(ItemTags.PLANKS)
                .equippableUnswappable(EquipmentSlot.OFFHAND)
                .component(DataComponents.BLOCKS_ATTACKS, new BlocksAttacks(
                        0.25F,   // block delay (seconds)
                        1.0F,    // axe disable-cooldown scale
                        List.of(new BlocksAttacks.DamageReduction(90.0F, Optional.empty(), 0.0F, 1.0F)),
                        new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 1.0F),
                        Optional.of(DamageTypeTags.BYPASSES_SHIELD),
                        Optional.of(SoundEvents.SHIELD_BLOCK),
                        Optional.of(SoundEvents.SHIELD_BREAK)))
                .component(DataComponents.BREAK_SOUND, SoundEvents.SHIELD_BREAK);
    }

    private static <T extends Item> T register(String name, Function<Item.Properties, T> factory,
                                                Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, VikingMod.id(name));
        T item = factory.apply(props.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
            output.insertAfter(Items.IRON_HELMET, VIKING_HELMET);
            Item previous = Items.SHIELD;
            for (DyeColor color : DyeColor.values()) {
                Item shield = VIKING_SHIELDS.get(color);
                output.insertAfter(previous, shield);
                previous = shield;
            }
        });
    }
}
