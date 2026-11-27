package com.github.fib4ik.spongeforhemodynamics;

import breenihilation.hemodynamics.api.HemodynamicsAPI;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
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
            BlockState state = level.getBlockState(pos);

            // Wash the sponge in a water cauldron: restore full durability and use up one water level.
            if (state.is(Blocks.WATER_CAULDRON)) {
                if (stack.isDamaged()) {
                    restore_durability(stack, serverLevel, player);
                    LayeredCauldronBlock.lowerFillLevel(state, serverLevel, pos);
                }
                return InteractionResult.sidedSuccess(false);
            }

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

    @Override
    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        if (stack.isDamaged() && entity.isInWater() && entity.level() instanceof ServerLevel serverLevel) {
            restore_durability(stack, serverLevel, entity);

	    // Create a new copy of object for updating render
            entity.setItem(stack.copy());
        }

        return false;
    }

    private static void restore_durability(ItemStack stack, ServerLevel serverLevel, Entity entity) {
        stack.setDamageValue(0);
        serverLevel.playSound(null, entity.blockPosition(), SoundEvents.SPONGE_ABSORB, SoundSource.BLOCKS, 1.0F, 1.0F);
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
