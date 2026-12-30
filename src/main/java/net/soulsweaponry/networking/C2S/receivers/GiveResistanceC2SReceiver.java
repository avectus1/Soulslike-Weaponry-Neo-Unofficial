package net.soulsweaponry.networking.C2S.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.soulsweaponry.networking.C2S.packets.GiveResistanceC2S;

public class GiveResistanceC2SReceiver {

    public static void receive(GiveResistanceC2S pkt, IPayloadContext ctx) {
        MinecraftServer server = ctx.player().getServer();
        if (server == null) {
            return;
        }
        ServerPlayerEntity player = (ServerPlayerEntity) ctx.player();
        server.execute(() -> {
            if (player.hasStatusEffect(StatusEffects.RESISTANCE)) {
                player.removeStatusEffect(StatusEffects.RESISTANCE);
            } else {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 400000, 30, false, true));
            }
        });
    }
}
