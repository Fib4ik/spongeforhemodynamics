package com.github.fib4ik.spongeforhemodynamics;

import net.minecraft.world.item.Item;

public class SpongeItem extends Item {
    // Number of uses before the sponge breaks.
    public static final int MAX_DAMAGE = 16;

    public SpongeItem(Properties properties) {
        super(properties.durability(MAX_DAMAGE));
    }
}
