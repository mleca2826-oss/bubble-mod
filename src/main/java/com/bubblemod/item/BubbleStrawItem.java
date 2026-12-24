package com.bubblemod.item;

import com.bubblemod.entity.GroundedBubbleEntity;
import com.bubblemod.entity.ModEntities;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class BubbleStrawItem extends Item {
    public BubbleStrawItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient()) {
            Vec3d forward = user.getRotationVector();
            Vec3d spawnPos = user.getEntityPos()
                .add(forward.multiply(2.0))
                .add(0.0, 0.2, 0.0);

            GroundedBubbleEntity bubble = new GroundedBubbleEntity(ModEntities.GROUNDED_BUBBLE, world);
            bubble.refreshPositionAndAngles(spawnPos.x, spawnPos.y, spawnPos.z, user.getYaw(), 0.0f);
            bubble.setVelocity(forward.multiply(0.25).add(0.0, 0.06, 0.0));
            world.spawnEntity(bubble);

            world.playSound(
                null,
                user.getBlockPos(),
                SoundEvents.BLOCK_BUBBLE_COLUMN_BUBBLE_POP,
                SoundCategory.PLAYERS,
                0.8f,
                1.2f
            );
        }
        return ActionResult.SUCCESS;
    }
}
