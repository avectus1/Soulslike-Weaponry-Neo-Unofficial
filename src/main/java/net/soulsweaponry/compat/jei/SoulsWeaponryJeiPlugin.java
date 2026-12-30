package net.soulsweaponry.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.SmithingScreenHandler;
import net.minecraft.util.Identifier;
import net.soulsweaponry.SoulsWeaponry;
import net.soulsweaponry.compat.upgrade.ItemUpgradeEntry;

@JeiPlugin
public class SoulsWeaponryJeiPlugin implements IModPlugin {

    public static final RecipeType<ItemUpgradeEntry> ITEM_UPGRADE = RecipeType.create(SoulsWeaponry.ModId, "smithing_item_upgrade", ItemUpgradeEntry.class);

    @Override
    public Identifier getPluginUid() {
        return Identifier.of(SoulsWeaponry.ModId, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new ItemUpgradeJeiCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(ITEM_UPGRADE, ItemUpgradeEntry.getAll());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(Items.SMITHING_TABLE), ITEM_UPGRADE);
    }

    @Override
    public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
        // 0-2 inputs, 3 output, 4-39 player inventory
        registration.addRecipeTransferHandler(SmithingScreenHandler.class, ScreenHandlerType.SMITHING, ITEM_UPGRADE, 0, 3, 4, 36);
    }
}
