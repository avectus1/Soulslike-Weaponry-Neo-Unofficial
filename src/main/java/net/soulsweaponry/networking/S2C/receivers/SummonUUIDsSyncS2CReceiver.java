package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.networking.S2C.packets.SummonUUIDsSyncS2C;
import net.soulsweaponry.util.NbtHelper;

public class SummonUUIDsSyncS2CReceiver {

    public static void receive(SummonUUIDsSyncS2C packet, IPayloadContext ctx) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        client.execute(() -> {
            NbtHelper.saveUUIDArr(
                    ((IEntityDataSaver) client.player).soulsweapons$getData(),
                    packet.uuids(),
                    packet.listId()
            );
        });
    }
}
