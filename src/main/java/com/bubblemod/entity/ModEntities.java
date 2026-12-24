package com.bubblemod.entity;

import com.bubblemod.BubbleMod;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final RegistryKey<EntityType<GroundedBubbleEntity>> GROUNDED_BUBBLE_KEY =
        RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(BubbleMod.MOD_ID, "grounded_bubble"));

    public static final EntityType<GroundedBubbleEntity> GROUNDED_BUBBLE = Registry.register(
        Registries.ENTITY_TYPE,
        GROUNDED_BUBBLE_KEY,
        EntityType.Builder.<GroundedBubbleEntity>create(GroundedBubbleEntity::new, SpawnGroup.MISC)
            .dimensions(1.2f, 1.2f)
            .build(GROUNDED_BUBBLE_KEY)
    );

    public static void register() {
        BubbleMod.LOGGER.info("Registering BubbleMod entities");
    }
}
