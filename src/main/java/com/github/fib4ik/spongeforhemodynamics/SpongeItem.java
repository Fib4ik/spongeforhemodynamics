package com.github.fib4ik.spongeforhemodynamics;

import breenihilation.hemodynamics.api.HemodynamicsAPI;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class SpongeItem extends Item {
    // Number of uses before the sponge breaks.
    public static final int MAX_DAMAGE = 16;

    // Size of the cleaned area around the clicked block / player.
    private static final double CLEAN_RADIUS = 2.0;

    // Maximum amount of blood removed from the area in one use.
    private static final double SOAK_AMOUNT = 16.0;


    public SpongeItem(Properties properties) {
        super(properties.durability(MAX_DAMAGE));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();

        if (level instanceof ServerLevel serverLevel) {
            BlockPos pos = context.getClickedPos();
            soak(player, Vec3.atCenterOf(pos), stack, serverLevel);
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);

        if (level instanceof ServerLevel serverLevel) {
            Vec3 origin = player.position().add(0.0, player.getBbHeight() * 0.5, 0.0);
            soak(player, origin, stack, serverLevel);
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    private static void soak(Player player, Vec3 origin, ItemStack stack, ServerLevel serverLevel) {
        if (player == null) {
            return;
        }

        double soaked = HemodynamicsAPI.soak(player, origin, CLEAN_RADIUS, SOAK_AMOUNT);

        if (soaked > 0.0) {
            stack.hurtAndBreak(1, serverLevel, player, item -> { });
            serverLevel.playSound(null, player.blockPosition(), SoundEvents.SPONGE_ABSORB, SoundSource.BLOCKS, 1.0F, 1.0F);
        }
    }


}
