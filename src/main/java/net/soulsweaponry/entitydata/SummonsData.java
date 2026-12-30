package net.soulsweaponry.entitydata;

import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.entity.LivingEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.soulsweaponry.networking.S2C.packets.SummonUUIDsSyncS2C;
import net.soulsweaponry.util.NbtHelper;

import java.util.UUID;

public class SummonsData {

    public static UUID[] addSummonUUID(IEntityDataSaver entity, UUID uuid, String listId) {
        NbtCompound nbt = entity.soulsweapons$getData();
        NbtHelper.addUUIDToArr(nbt, uuid, listId);
        if (entity instanceof ServerPlayerEntity player) {
            syncUUIDArr(NbtHelper.getUUIDArr(nbt, listId), listId, player);
        }
        return NbtHelper.getUUIDArr(nbt, listId);
    }

    public static UUID[] getAliveSummons(LivingEntity entity, String listId) {
        return NbtHelper.getUUIDArr(((IEntityDataSaver)entity).soulsweapons$getData(), listId);
    }

    public static UUID[] removeSummonUUID(IEntityDataSaver entity, UUID uuid, String listId) {
        NbtCompound nbt = entity.soulsweapons$getData();
        NbtHelper.removeUUIDFromArr(nbt, uuid, listId);
        if (entity instanceof ServerPlayerEntity player) {
            syncUUIDArr(NbtHelper.getUUIDArr(nbt, listId), listId, player);
        }
        return NbtHelper.getUUIDArr(nbt, listId);
    }

    public static void syncUUIDArr(UUID[] uuids, String listId, ServerPlayerEntity player) {
        PacketDistributor.sendToPlayer(player, new SummonUUIDsSyncS2C(listId, uuids));
    }
}