package com.github.fib4ik.spongeforhemodynamics.compat.JEI;

import com.github.fib4ik.spongeforhemodynamics.ModItems;
import com.github.fib4ik.spongeforhemodynamics.Spongeforhemodynamics;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.List;

@JeiPlugin
public class ModJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(Spongeforhemodynamics.MODID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new ShearingRecipeCategory(registration.getJeiHelpers().getGuiHelper())
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
		List<ShearingRecipe> recipes = List.of(
				new ShearingRecipe(
					List.of(
						new ItemStack(Blocks.SPONGE),
						new ItemStack(Blocks.WET_SPONGE)
						),
					new ItemStack(Items.SHEARS),
					new ItemStack(ModItems.SPONGE.get())
					)
				);
        registration.addRecipes(ShearingRecipeCategory.TYPE, recipes);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(Items.SHEARS), ShearingRecipeCategory.TYPE);
    }
}

