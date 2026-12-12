package com.enderdevelopment.strengtharsenal;

import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;

public final class ModEvents {
    private ModEvents() {
    }

    public static void init() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            if (!player.getItemInHand(hand).is(ModItems.STRENGTH_POTION)) {
                return InteractionResult.PASS;
            }
            if (!level.isClientSide()) {
                player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 3600, 1));
                if (!player.isCreative()) {
                    player.getItemInHand(hand).shrink(1);
                }
            }
            return InteractionResult.SUCCESS;
        });

        AttackEntityCallback.EVENT.register((player, level, hand, target, hitResult) -> {
            if (level.isClientSide() || !(target instanceof LivingEntity livingTarget)) {
                return InteractionResult.PASS;
            }
            if (player.getItemInHand(hand).is(Items.DIAMOND_SWORD)) {
                livingTarget.setRemainingFireTicks(Math.max(livingTarget.getRemainingFireTicks(), 100));
            } else if (player.getItemInHand(hand).is(Items.NETHERITE_SWORD)) {
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 100, 0));
            } else if (player.getItemInHand(hand).is(Items.TRIDENT)) {
                livingTarget.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
            }
            return InteractionResult.PASS;
        });
    }
}
