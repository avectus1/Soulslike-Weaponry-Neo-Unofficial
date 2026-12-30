package net.soulsweaponry.events;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.entitydata.ReturningProjectileData;

import java.util.UUID;

public class PlayerRespawnHandler {

    public static void copyFromPlayer(PlayerEntity oldPlayer, PlayerEntity newPlayer) {
        NbtCompound oldData = ((IEntityDataSaver) oldPlayer).soulsweapons$getData();
        NbtCompound newData = ((IEntityDataSaver) newPlayer).soulsweapons$getData();

        if (oldData.contains(ReturningProjectileData.PROJECTILE_ID)) {
            UUID uuid = oldData.getUuid(ReturningProjectileData.PROJECTILE_ID);
            newData.putUuid(ReturningProjectileData.PROJECTILE_ID, uuid);
            if (newPlayer instanceof ServerPlayerEntity serverPlayer) {
                ReturningProjectileData.syncData(uuid, serverPlayer);
            }
        }
    }
}
