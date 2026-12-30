package net.soulsweaponry.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.util.Identifier;
import net.soulsweaponry.compat.upgrade.ItemUpgradeEntry;

import java.util.List;

public class ItemUpgradeEmiRecipe implements EmiRecipe {

    private final Identifier id;
    private final EmiIngredient template;
    private final EmiIngredient addition;
    // Both cycle through the upgrade levels at the same time
    private final EmiIngredient base;
    private final EmiIngredient result;
    private final List<EmiStack> outputs;

    public ItemUpgradeEmiRecipe(ItemUpgradeEntry entry) {
        this.id = entry.id();
        this.template = EmiIngredient.of(entry.template());
        this.addition = EmiIngredient.of(entry.addition());
        this.outputs = entry.outputs().stream().map(EmiStack::of).toList();
        this.base = EmiIngredient.of(entry.inputs().stream().map(EmiStack::of).toList());
        this.result = EmiIngredient.of(this.outputs);
    }

    @Override
    public EmiRecipeCategory getCategory() {
        return SoulsWeaponryEmiPlugin.ITEM_UPGRADE;
    }

    @Override
    public Identifier getId() {
        return this.id;
    }

    @Override
    public List<EmiIngredient> getInputs() {
        return List.of(this.template, this.base, this.addition);
    }

    @Override
    public List<EmiStack> getOutputs() {
        return this.outputs;
    }

    // The input and output are the same item, so it can't be used in recipe trees
    @Override
    public boolean supportsRecipeTree() {
        return false;
    }

    @Override
    public int getDisplayWidth() {
        return 112;
    }

    @Override
    public int getDisplayHeight() {
        return 18;
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        widgets.addTexture(EmiTexture.EMPTY_ARROW, 62, 1);
        widgets.addSlot(this.template, 0, 0);
        widgets.addSlot(this.base, 18, 0);
        widgets.addSlot(this.addition, 36, 0);
        widgets.addSlot(this.result, 94, 0).recipeContext(this);
    }
}
