package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.entitydata.ReturningProjectileData;
import net.soulsweaponry.networking.S2C.packets.ReturningProjectileDataSyncS2C;

public class ReturningProjectileDataSyncS2CReceiver {

    public static void receive(ReturningProjectileDataSyncS2C payload, IPayloadContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }
        ((IEntityDataSaver)client.player).soulsweapons$getData().putUuid(ReturningProjectileData.PROJECTILE_ID, payload.projectileUuid());
    }
}
