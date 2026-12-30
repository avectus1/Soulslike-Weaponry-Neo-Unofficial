package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.entitydata.UmbralTrespassData;
import net.soulsweaponry.networking.S2C.packets.ShouldDamageRidingSyncS2C;

public class ShouldDamageRidingSyncS2CReceiver {

    public static void receive(ShouldDamageRidingSyncS2C payload, IPayloadContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }
        ((IEntityDataSaver)client.player).soulsweapons$getData().putBoolean(UmbralTrespassData.DAMAGE_RIDING_ID, payload.damageRiding());
    }
}
