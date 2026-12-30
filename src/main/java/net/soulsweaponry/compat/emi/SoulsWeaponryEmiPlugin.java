package net.soulsweaponry.compat.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.soulsweaponry.SoulsWeaponry;
import net.soulsweaponry.compat.upgrade.ItemUpgradeEntry;
import net.soulsweaponry.registry.ItemRegistry;

@EmiEntrypoint
public class SoulsWeaponryEmiPlugin implements EmiPlugin {

    public static final EmiRecipeCategory ITEM_UPGRADE = new EmiRecipeCategory(
            Identifier.of(SoulsWeaponry.ModId, "smithing_item_upgrade"), EmiStack.of(ItemRegistry.TWINKLING_TITANITE)) {
        @Override
        public Text getName() {
            return Text.translatable("container.upgrade");
        }
    };

    @Override
    public void register(EmiRegistry registry) {
        registry.addCategory(ITEM_UPGRADE);
        registry.addWorkstation(ITEM_UPGRADE, EmiStack.of(Items.SMITHING_TABLE));
        registry.addRecipeHandler(ScreenHandlerType.SMITHING, new ItemUpgradeEmiHandler());
        for (ItemUpgradeEntry entry : ItemUpgradeEntry.getAll(registry.getRecipeManager())) {
            registry.addRecipe(new ItemUpgradeEmiRecipe(entry));
        }
    }
}
