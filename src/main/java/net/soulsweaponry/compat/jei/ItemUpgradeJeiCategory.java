package net.soulsweaponry.compat.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.soulsweaponry.compat.upgrade.ItemUpgradeEntry;
import net.soulsweaponry.registry.ItemRegistry;

public class ItemUpgradeJeiCategory implements IRecipeCategory<ItemUpgradeEntry> {

    private final IDrawable icon;
    private final IDrawable slot;
    private final IDrawableStatic arrow;

    public ItemUpgradeJeiCategory(IGuiHelper guiHelper) {
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ItemRegistry.TWINKLING_TITANITE));
        this.slot = guiHelper.getSlotDrawable();
        this.arrow = guiHelper.getRecipeArrow();
    }

    @Override
    public RecipeType<ItemUpgradeEntry> getRecipeType() {
        return SoulsWeaponryJeiPlugin.ITEM_UPGRADE;
    }

    @Override
    public Text getTitle() {
        return Text.translatable("container.upgrade");
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public int getWidth() {
        return 112;
    }

    @Override
    public int getHeight() {
        return 18;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, ItemUpgradeEntry entry, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 1, 1).setBackground(this.slot, -1, -1).addIngredients(entry.template());
        IRecipeSlotBuilder base = builder.addSlot(RecipeIngredientRole.INPUT, 19, 1).setBackground(this.slot, -1, -1).addItemStacks(entry.inputs());
        builder.addSlot(RecipeIngredientRole.INPUT, 37, 1).setBackground(this.slot, -1, -1).addIngredients(entry.addition());
        IRecipeSlotBuilder result = builder.addSlot(RecipeIngredientRole.OUTPUT, 95, 1).setBackground(this.slot, -1, -1).addItemStacks(entry.outputs());
        // Show the same upgrade level on both sides
        builder.createFocusLink(base, result);
    }

    @Override
    public void draw(ItemUpgradeEntry entry, IRecipeSlotsView slots, DrawContext context, double mouseX, double mouseY) {
        this.arrow.draw(context, 62, 1);
    }

    @Override
    public Identifier getRegistryName(ItemUpgradeEntry entry) {
        return entry.id();
    }
}
