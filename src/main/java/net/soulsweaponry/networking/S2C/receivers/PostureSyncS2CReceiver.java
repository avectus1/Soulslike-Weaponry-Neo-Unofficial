package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.entitydata.PostureData;
import net.soulsweaponry.networking.S2C.packets.PostureSyncS2C;

public class PostureSyncS2CReceiver {

    public static void receive(PostureSyncS2C payload, IPayloadContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }
        int lvl = payload.posture();
        ((IEntityDataSaver) client.player).soulsweapons$getData().putInt(PostureData.POSTURE_ID, lvl);
    }
}
