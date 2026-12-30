package net.soulsweaponry.registry;

import net.minecraft.entity.SpawnLocationTypes;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.world.Heightmap;
import net.soulsweaponry.entity.mobs.BigChungus;
import net.soulsweaponry.entity.mobs.DarkSorcerer;
import net.soulsweaponry.entity.mobs.EvilForlorn;

public class SpawnInit {
    /**
     * The biome spawns themselves are added in {@link net.soulsweaponry.world.gen.ConfigSpawnsBiomeModifier},
     * since the weights are read from the config.
     */
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        RegisterSpawnPlacementsEvent.Operation op = RegisterSpawnPlacementsEvent.Operation.REPLACE;
        event.register(EntityRegistry.WITHERED_DEMON, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark, op);
        event.register(EntityRegistry.BIG_CHUNGUS, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, BigChungus::canSpawnInDark, op);
        event.register(EntityRegistry.EVIL_FORLORN, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, EvilForlorn::canSpawn, op);
        event.register(EntityRegistry.DARK_SORCERER, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, DarkSorcerer::canSpawn, op);
    }
}
