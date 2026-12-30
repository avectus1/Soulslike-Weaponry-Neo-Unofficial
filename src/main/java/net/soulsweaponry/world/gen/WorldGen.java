package net.soulsweaponry.world.gen;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.Identifier;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.soulsweaponry.SoulsWeaponry;

/**
 * Ores and mob spawns are added through biome modifiers, see {@code data/soulsweapons/neoforge/biome_modifier}.
 */
public class WorldGen {

    public static final MapCodec<ConfigSpawnsBiomeModifier> CONFIG_SPAWNS_CODEC = ConfigSpawnsBiomeModifier.CODEC;

    public static void register(RegisterEvent event) {
        event.register(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, Identifier.of(SoulsWeaponry.ModId, "config_spawns"), () -> CONFIG_SPAWNS_CODEC);
    }
}
