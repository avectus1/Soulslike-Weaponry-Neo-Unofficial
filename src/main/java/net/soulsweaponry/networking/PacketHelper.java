package net.soulsweaponry.networking;

import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

public class PacketHelper {

    public static <T extends CustomPayload> void sendToAllPlayersS2C(ServerWorld world, BlockPos pos, T packet) {
        PacketDistributor.sendToPlayersTrackingChunk(world, new ChunkPos(pos), packet);
    }
}