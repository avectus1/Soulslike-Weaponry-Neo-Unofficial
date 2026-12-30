package net.soulsweaponry.world.gen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.SpawnSettings;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.soulsweaponry.config.ConfigConstructor;
import net.soulsweaponry.registry.EntityRegistry;

/**
 * Adds the natural spawns of this mod with the weights from the config.
 */
public record ConfigSpawnsBiomeModifier(RegistryEntryList<Biome> overworld, RegistryEntryList<Biome> nether) implements BiomeModifier {

    public static final MapCodec<ConfigSpawnsBiomeModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            RegistryCodecs.entryList(RegistryKeys.BIOME).fieldOf("overworld").forGetter(ConfigSpawnsBiomeModifier::overworld),
            RegistryCodecs.entryList(RegistryKeys.BIOME).fieldOf("nether").forGetter(ConfigSpawnsBiomeModifier::nether)
    ).apply(instance, ConfigSpawnsBiomeModifier::new));

    @Override
    public void modify(RegistryEntry<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.ADD) {
            return;
        }
        if (this.overworld.contains(biome)) {
            add(builder, EntityRegistry.BIG_CHUNGUS, (int) ConfigConstructor.moderatly_sized_chungus_spawnweight, 4, 8);
        }
        if (this.nether.contains(biome)) {
            add(builder, EntityRegistry.WITHERED_DEMON, (int) ConfigConstructor.withered_demon_spawnweight, 1, 1);
            add(builder, EntityRegistry.EVIL_FORLORN, (int) ConfigConstructor.evil_forlorn_spawnweight, 1, 1);
        }
    }

    private static void add(ModifiableBiomeInfo.BiomeInfo.Builder builder, EntityType<?> type, int weight, int min, int max) {
        if (weight > 0) {
            builder.getMobSpawnSettings().spawn(SpawnGroup.MONSTER, new SpawnSettings.SpawnEntry(type, weight, min, max));
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}
