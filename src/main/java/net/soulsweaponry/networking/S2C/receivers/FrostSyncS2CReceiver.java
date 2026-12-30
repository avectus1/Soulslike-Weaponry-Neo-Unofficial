package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.FrostData;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.networking.S2C.packets.FrostSyncS2C;

public class FrostSyncS2CReceiver {

    public static void receive(FrostSyncS2C payload, IPayloadContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }
        ((IEntityDataSaver)client.player).soulsweapons$getData().putInt(FrostData.FROST_VALUE_ID, payload.frostValue());
        ((IEntityDataSaver)client.player).soulsweapons$getData().putBoolean(FrostData.FROST_COOLING_DOWN_ID, payload.isFrostCoolingDown());
    }
}
