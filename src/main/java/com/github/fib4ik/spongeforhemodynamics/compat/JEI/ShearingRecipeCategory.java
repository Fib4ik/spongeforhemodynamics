package com.github.fib4ik.spongeforhemodynamics.compat.JEI;

import com.github.fib4ik.spongeforhemodynamics.Spongeforhemodynamics;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ShearingRecipeCategory implements IRecipeCategory<ShearingRecipe> {
    public static final RecipeType<ShearingRecipe> TYPE = 
        RecipeType.create(Spongeforhemodynamics.MODID, "shearing_block", ShearingRecipe.class);

    private static final int WIDTH = 120;
    private static final int HEIGHT = 50;

    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable arrowDrawable;

	public ShearingRecipeCategory(IGuiHelper guiHelper) {
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(Items.SHEARS));
        this.slotDrawable = guiHelper.getSlotDrawable();
        this.arrowDrawable = guiHelper.getRecipeArrow();
	}

    @Override
    public RecipeType<ShearingRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei." + Spongeforhemodynamics.MODID + ".category.shearing_block");
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, ShearingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 10, 10)
            .setBackground(slotDrawable, -1, -1)
            .addItemStacks(recipe.input());
        builder.addSlot(RecipeIngredientRole.INPUT, 40, 10)
            .setBackground(slotDrawable, -1, -1)
            .addItemStack(recipe.tool());
        builder.addSlot(RecipeIngredientRole.OUTPUT, 100, 10)
            .setBackground(slotDrawable, -1, -1)
            .addItemStack(recipe.output());
    }

    @Override
    public void draw(ShearingRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        arrowDrawable.draw(guiGraphics, 70, 10);

        Component hint = Component.translatable("jei." + Spongeforhemodynamics.MODID + ".hint.right_click_shears");
        Font minecraft_font = Minecraft.getInstance().font;
        int textX = (WIDTH - minecraft_font.width(hint)) / 2;
        guiGraphics.drawString(minecraft_font, hint, textX, 60, 0xFF404040, false);
    }
}
