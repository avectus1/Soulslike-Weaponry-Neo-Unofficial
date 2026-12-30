package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.entitydata.TargetPostureData;
import net.soulsweaponry.networking.S2C.packets.TargetPostureSyncS2C;

public class TargetPostureSyncS2CReceiver {

    public static void receive(TargetPostureSyncS2C payload, IPayloadContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }
        ((IEntityDataSaver)client.player).soulsweapons$getData().putInt(TargetPostureData.POSTURE_ID, payload.posture());
        ((IEntityDataSaver)client.player).soulsweapons$getData().putString(TargetPostureData.NAME_ID, payload.name());
        ((IEntityDataSaver)client.player).soulsweapons$getData().putInt(TargetPostureData.MAX_POSTURE_ID, payload.maxPosture());
    }
}
