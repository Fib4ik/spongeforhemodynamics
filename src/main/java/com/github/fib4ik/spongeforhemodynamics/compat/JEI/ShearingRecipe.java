package com.github.fib4ik.spongeforhemodynamics.compat.JEI;

import net.minecraft.world.item.ItemStack;
import java.util.List;

// for storing cutting sponge recipe in JEI
public record ShearingRecipe(List<ItemStack> input, ItemStack tool, ItemStack output) { }
