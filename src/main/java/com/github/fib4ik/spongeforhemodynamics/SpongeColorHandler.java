package com.github.fib4ik.spongeforhemodynamics;

import net.minecraft.util.FastColor;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

/**
 * Tints the sponge redder the more durability it has lost.
 */
@EventBusSubscriber(modid = Spongeforhemodynamics.MODID, value = Dist.CLIENT)
public final class SpongeColorHandler {
    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register(SpongeColorHandler::getColor, ModItems.SPONGE.get());
    }

    private static int getColor(ItemStack stack, int tintIndex) {
        if (tintIndex != 0) {
            return -1;
        }

        int maxDamage = stack.getMaxDamage();
        if (maxDamage <= 0) {
            return -1;
        }

        float wear = (float) stack.getDamageValue() / (float) maxDamage;
        int greenBlue = Math.round(255.0F * (1.0F - wear));

        // Full durability is untinted (white), fully damaged is pure red.
        return FastColor.ARGB32.color(255, 255, greenBlue, greenBlue);
    }
}
