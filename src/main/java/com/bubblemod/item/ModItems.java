package com.bubblemod.item;

import com.bubblemod.BubbleMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final RegistryKey<Item> BUBBLE_WAND_KEY =
        RegistryKey.of(RegistryKeys.ITEM, Identifier.of(BubbleMod.MOD_ID, "bubble_wand"));

    public static final Item BUBBLE_WAND = Registry.register(
        Registries.ITEM,
        BUBBLE_WAND_KEY,
        new BubbleWandItem(new Item.Settings().registryKey(BUBBLE_WAND_KEY).maxCount(1))
    );

    public static final RegistryKey<Item> BUBBLE_STRAW_KEY =
        RegistryKey.of(RegistryKeys.ITEM, Identifier.of(BubbleMod.MOD_ID, "bubble_straw"));

    public static final Item BUBBLE_STRAW = Registry.register(
        Registries.ITEM,
        BUBBLE_STRAW_KEY,
        new BubbleStrawItem(new Item.Settings().registryKey(BUBBLE_STRAW_KEY).maxCount(1))
    );

    public static void register() {
        BubbleMod.LOGGER.info("Registering BubbleMod items");
    }
}
