package net.soulsweaponry.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.MutableText;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.neoforged.neoforge.common.util.AttributeUtil;
import net.soulsweaponry.SoulsWeaponry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AttributeUtil.class)
public class ItemStackTooltipMixin {

    /**
     * Makes this mod's custom attributes a different color. This is because a new row of attributes would
     * be added instead of adding to existing lines, like instead of +2 and +3 resulting in a single +5, it would be 2 separate
     * rows of +2 and +3 with the same generic name, so to make the distinction clearer the color is different.
     * <p>
     * NeoForge replaces the attribute tooltips of ItemStack with the ones in {@link AttributeUtil}.
     */
    @WrapOperation(
            method = "applyTextFor",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/attribute/EntityAttribute;toComponent(Lnet/minecraft/entity/attribute/EntityAttributeModifier;Lnet/minecraft/item/tooltip/TooltipType;)Lnet/minecraft/text/MutableText;"
            )
    )
    private static MutableText sw$colorUpgradeAttributeTooltip(EntityAttribute attribute, EntityAttributeModifier modifier, TooltipType flag, Operation<MutableText> original) {
        MutableText text = original.call(attribute, modifier, flag);
        Identifier id = modifier.id();
        if (id != null && SoulsWeaponry.ModId.equals(id.getNamespace()) && id.getPath().contains("upgrade")) {
            return text.formatted(Formatting.AQUA);
        }
        return text;
    }
}
