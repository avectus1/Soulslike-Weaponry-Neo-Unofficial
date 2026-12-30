package net.soulsweaponry.registry;

import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.ClampedEntityAttribute;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.soulsweaponry.SoulsWeaponry;

public class AttributeRegistry {

    public static RegistryEntry<EntityAttribute> POSTURE_BUILDUP_RESISTANCE;
    public static RegistryEntry<EntityAttribute> BASE_POSTURE_INCREASE;
    public static RegistryEntry<EntityAttribute> BLEED_BUILDUP_RESISTANCE;
    public static RegistryEntry<EntityAttribute> BLEED_DAMAGE_RESISTANCE;
    public static RegistryEntry<EntityAttribute> FROST_BUILDUP_RESISTANCE;
    public static RegistryEntry<EntityAttribute> FROST_DAMAGE_RESISTANCE;

    public static void init() {
        POSTURE_BUILDUP_RESISTANCE = register("posture_buildup_resistance", 0.0, -10000.0, 10000.0);
        BASE_POSTURE_INCREASE = register("base_posture_increase", 0.0, -10000.0, 10000.0);
        BLEED_BUILDUP_RESISTANCE = register("bleed_buildup_resistance", 0.0, -10000.0, 10000.0);
        BLEED_DAMAGE_RESISTANCE = register("bleed_damage_resistance", 0.0, -10000.0, 10000.0);
        FROST_BUILDUP_RESISTANCE = register("frost_buildup_resistance", 0.0, -10000.0, 10000.0);
        FROST_DAMAGE_RESISTANCE = register("frost_damage_resistance", 0.0, -10000.0, 10000.0);
    }

    public static void addPlayerAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, POSTURE_BUILDUP_RESISTANCE);
        event.add(EntityType.PLAYER, BASE_POSTURE_INCREASE);
        event.add(EntityType.PLAYER, BLEED_BUILDUP_RESISTANCE);
        event.add(EntityType.PLAYER, BLEED_DAMAGE_RESISTANCE);
        event.add(EntityType.PLAYER, FROST_BUILDUP_RESISTANCE);
        event.add(EntityType.PLAYER, FROST_DAMAGE_RESISTANCE);
    }

    public static RegistryEntry<EntityAttribute> register(String id, double fallback, double min, double max) {
        return register(id, createClampedAttribute(id, fallback, min, max));
    }

    public static RegistryEntry<EntityAttribute> register(String id, EntityAttribute attribute) {
        return Registry.registerReference(Registries.ATTRIBUTE, Identifier.of(SoulsWeaponry.ModId, id), attribute);
    }

    public static ClampedEntityAttribute createClampedAttribute(String attributeName, double fallback, double min, double max) {
        return new ClampedEntityAttribute("attribute." + SoulsWeaponry.ModId + "." + attributeName, fallback, min, max);
    }
}
