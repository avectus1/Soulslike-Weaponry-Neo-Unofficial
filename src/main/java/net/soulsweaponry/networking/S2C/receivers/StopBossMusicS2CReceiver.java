package net.soulsweaponry.networking.S2C.receivers;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundCategory;
import net.soulsweaponry.networking.S2C.packets.StopBossMusicS2C;

public class StopBossMusicS2CReceiver {

    public static void receive(StopBossMusicS2C packet, IPayloadContext ctx) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;
        client.execute(() -> client.getSoundManager().stopSounds(packet.soundId(), SoundCategory.MUSIC));
    }
}
