package com.bubblemod;

import com.bubblemod.entity.ModEntities;
import com.bubblemod.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BubbleMod implements ModInitializer {
    public static final String MOD_ID = "bubblemod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModItems.register();
        LOGGER.info("BubbleMod initialized");
    }
}
