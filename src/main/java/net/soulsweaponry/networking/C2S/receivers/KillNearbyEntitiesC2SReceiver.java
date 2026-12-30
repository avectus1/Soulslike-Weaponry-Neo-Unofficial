package net.soulsweaponry.networking.C2S.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.soulsweaponry.networking.C2S.packets.KillNearbyEntitiesC2S;

public class KillNearbyEntitiesC2SReceiver {

    public static void receive(KillNearbyEntitiesC2S pkt, IPayloadContext ctx) {
        MinecraftServer server = ctx.player().getServer();
        if (server == null) {
            return;
        }
        ServerPlayerEntity player = (ServerPlayerEntity) ctx.player();
        ServerWorld serverWorld = player.getServerWorld();
        server.execute(() -> {
            for (Entity entity : serverWorld.getOtherEntities(player, player.getBoundingBox().expand(100D))) {
                entity.kill();
            }
        });
    }
}
