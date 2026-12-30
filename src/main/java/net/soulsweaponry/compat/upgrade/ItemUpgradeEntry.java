package net.soulsweaponry.compat.upgrade;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.SmithingRecipe;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.soulsweaponry.SoulsWeaponry;
import net.soulsweaponry.config.ConfigConstructor;
import net.soulsweaponry.recipe.ItemUpgradeRecipe;
import net.soulsweaponry.registry.ComponentRegistry;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The upgrade of a single item, used by the JEI and EMI plugins. Both lists have one stack for each
 * upgrade level and the same size: {@code inputs.get(i)} is upgraded to {@code outputs.get(i)}.
 */
public record ItemUpgradeEntry(Identifier id, Ingredient template, Ingredient addition, List<ItemStack> inputs, List<ItemStack> outputs) {

    public static List<ItemUpgradeEntry> getAll() {
        if (MinecraftClient.getInstance().world == null) {
            return List.of();
        }
        return getAll(MinecraftClient.getInstance().world.getRecipeManager());
    }

    /**
     * Creates one entry for each upgradable item. Fallback recipes are only used for the items
     * without a specific recipe, as in {@link ItemUpgradeRecipe#matches}.
     */
    public static List<ItemUpgradeEntry> getAll(RecipeManager manager) {
        List<ItemUpgradeRecipe> recipes = new ArrayList<>();
        for (RecipeEntry<SmithingRecipe> entry : manager.listAllOfType(RecipeType.SMITHING)) {
            if (entry.value() instanceof ItemUpgradeRecipe recipe) {
                recipes.add(recipe);
            }
        }
        List<ItemUpgradeEntry> entries = new ArrayList<>();
        Set<Item> added = new HashSet<>();
        for (boolean fallback : new boolean[]{false, true}) {
            for (ItemUpgradeRecipe recipe : recipes) {
                if (recipe.fallback() != fallback || recipe.template().isEmpty() || recipe.addition().isEmpty()) {
                    continue;
                }
                for (ItemStack base : recipe.base().getMatchingStacks()) {
                    if (added.add(base.getItem())) {
                        ItemUpgradeEntry entry = create(recipe, base);
                        if (!entry.inputs().isEmpty()) {
                            entries.add(entry);
                        }
                    }
                }
            }
        }
        return entries;
    }

    private static ItemUpgradeEntry create(ItemUpgradeRecipe recipe, ItemStack base) {
        int maxLevel = (int) ConfigConstructor.item_upgrading_max_level;
        List<ItemStack> inputs = new ArrayList<>();
        List<ItemStack> outputs = new ArrayList<>();
        ItemStack current = base.copyWithCount(1);
        for (int level = current.getOrDefault(ComponentRegistry.ITEM_UPGRADE_LEVEL, 0); level < maxLevel; level++) {
            ItemStack upgraded = current.copy();
            recipe.applyUpgrades(upgraded, level + 1);
            inputs.add(current);
            outputs.add(upgraded);
            current = upgraded;
        }
        Identifier item = Registries.ITEM.getId(base.getItem());
        // Synthetic id, since many items share the same recipe
        Identifier id = Identifier.of(SoulsWeaponry.ModId, "/item_upgrade/" + item.getNamespace() + "/" + item.getPath());
        return new ItemUpgradeEntry(id, recipe.template(), recipe.addition(), List.copyOf(inputs), List.copyOf(outputs));
    }
}
