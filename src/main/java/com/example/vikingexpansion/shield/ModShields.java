package com.example.vikingexpansion.shield;

import com.example.vikingexpansion.VikingExpansion;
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
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BlocksAttacks;

public class ModShields {
    /** Vanilla shield = 336. Viking shield = double. */
    public static final int VIKING_SHIELD_DURABILITY = 336 * 2;

    public static final Map<DyeColor, Item> VIKING_SHIELDS = new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {
            VIKING_SHIELDS.put(color,
                    register(color.getSerializedName() + "_viking_shield", Item::new, vikingShieldProperties()));
        }
    }

    private static Item.Properties vikingShieldProperties() {
        return new Item.Properties()
                .durability(VIKING_SHIELD_DURABILITY)
                .repairable(ItemTags.PLANKS)
                .equippableUnswappable(EquipmentSlot.OFFHAND)
                // Built directly: Items.SHIELD's components aren't bound yet during mod init.
                // Values match the vanilla shield. Damage-type filters are left empty because
                // 26.4 wants a HolderSet<DamageType>, which can't be created before worlds load.
                .component(DataComponents.BLOCKS_ATTACKS, new BlocksAttacks(
                        0.25F,                                   // raise delay (seconds)
                        1.0F,                                    // disable cooldown scale (axes)
                        List.of(new BlocksAttacks.DamageReduction(
                                90.0F,                           // blocks within 90 degrees in front
                                Optional.empty(),                // all damage types
                                0.0F, 1.0F)),                    // block 100% of damage
                        new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 1.0F),
                        Optional.empty(),                        // bypassed-by (see note above)
                        Optional.of(SoundEvents.SHIELD_BLOCK),
                        Optional.of(SoundEvents.SHIELD_BREAK)))
                .component(DataComponents.BREAK_SOUND, SoundEvents.SHIELD_BREAK);
    }

    private static <T extends Item> T register(String name, Function<Item.Properties, T> factory,
                                                Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, VikingExpansion.id(name));
        T item = factory.apply(props.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
            Item previous = Items.SHIELD;
            for (DyeColor color : DyeColor.values()) {
                Item shield = VIKING_SHIELDS.get(color);
                output.insertAfter(previous, shield);
                previous = shield;
            }
        });
    }
}
