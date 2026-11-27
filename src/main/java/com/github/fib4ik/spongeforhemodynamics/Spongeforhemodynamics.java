package com.github.fib4ik.spongeforhemodynamics;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(Spongeforhemodynamics.MODID)
public class Spongeforhemodynamics {
    public static final String MODID = "spongeforhemodynamics";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Spongeforhemodynamics(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.register(modEventBus);
    }
}
