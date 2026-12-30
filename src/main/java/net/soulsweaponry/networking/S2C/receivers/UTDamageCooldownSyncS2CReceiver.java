package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.soulsweaponry.entitydata.IEntityDataSaver;
import net.soulsweaponry.entitydata.UmbralTrespassData;
import net.soulsweaponry.networking.S2C.packets.UTDamageCooldownSyncS2C;

/**
 * Receiver for determining the effects upon exiting Umbral Trespass ability used in {@link net.soulsweaponry.items.abilities.use.UmbralTrespass}.
 */
public class UTDamageCooldownSyncS2CReceiver {

    public static void receive(UTDamageCooldownSyncS2C payload, IPayloadContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }
        ((IEntityDataSaver)client.player).soulsweapons$getData().putFloat(UmbralTrespassData.UMBRAL_DAMAGE_ID, payload.damage());
        ((IEntityDataSaver)client.player).soulsweapons$getData().putInt(UmbralTrespassData.COOLDOWN_ID, payload.cooldown());
        ((IEntityDataSaver)client.player).soulsweapons$getData().putFloat(UmbralTrespassData.HEAL_ID, payload.heal());
        ((IEntityDataSaver)client.player).soulsweapons$getData().putDouble(UmbralTrespassData.MAX_HEALTH_DAMAGE_ID, payload.maxHealthBonus());
    }
}
