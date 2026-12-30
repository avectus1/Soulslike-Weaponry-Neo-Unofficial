package net.soulsweaponry.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.handler.StandardRecipeHandler;
import net.minecraft.screen.SmithingScreenHandler;
import net.minecraft.screen.slot.Slot;

import java.util.List;

/** Allows EMI to move the items into the smithing table. */
public class ItemUpgradeEmiHandler implements StandardRecipeHandler<SmithingScreenHandler> {

    @Override
    public List<Slot> getInputSources(SmithingScreenHandler handler) {
        // 0-2 inputs, 3 output, 4-39 player inventory
        return java.util.stream.IntStream.range(0, 40).filter(i -> i != 3).mapToObj(handler::getSlot).toList();
    }

    @Override
    public List<Slot> getCraftingSlots(SmithingScreenHandler handler) {
        return List.of(handler.getSlot(0), handler.getSlot(1), handler.getSlot(2));
    }

    @Override
    public Slot getOutputSlot(SmithingScreenHandler handler) {
        return handler.getSlot(3);
    }

    @Override
    public boolean supportsRecipe(EmiRecipe recipe) {
        return recipe.getCategory() == SoulsWeaponryEmiPlugin.ITEM_UPGRADE;
    }
}
