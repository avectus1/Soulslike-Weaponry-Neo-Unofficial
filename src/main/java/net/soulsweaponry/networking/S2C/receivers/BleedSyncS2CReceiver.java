package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.BleedData;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.networking.S2C.packets.BleedSyncS2C;

public class BleedSyncS2CReceiver {

    public static void receive(BleedSyncS2C payload, IPayloadContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }
        int lvl = payload.bleedLevel();
        ((IEntityDataSaver) client.player).soulsweapons$getData().putInt(BleedData.BLEED_ID, lvl);
    }
}
