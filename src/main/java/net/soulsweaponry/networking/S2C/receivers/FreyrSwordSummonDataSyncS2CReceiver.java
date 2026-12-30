package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.FreyrSwordSummonData;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.networking.S2C.packets.FreyrSwordSummonDataSyncS2C;

public class FreyrSwordSummonDataSyncS2CReceiver {

    public static void receive(FreyrSwordSummonDataSyncS2C payload, IPayloadContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }
        ((IEntityDataSaver)client.player).soulsweapons$getData().putUuid(FreyrSwordSummonData.SUMMON_ID, payload.freyrSwordUuid());
    }
}
