package net.soulsweaponry.networking;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.soulsweaponry.networking.C2S.packets.*;
import net.soulsweaponry.networking.C2S.receivers.*;
import net.soulsweaponry.networking.S2C.packets.*;

public class PacketRegistry {

    private static final String PROTOCOL_VERSION = "1";

    public static void registerPackets(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(PROTOCOL_VERSION);

        // Client to Server
        registrar.playToServer(MoonlightC2S.TYPE, MoonlightC2S.CODEC, MoonlightC2SReceiver::receive);
        registrar.playToServer(ReturnFreyrSwordC2S.TYPE, ReturnFreyrSwordC2S.CODEC, ReturnFreyrSwordC2SReceiver::receive);
        registrar.playToServer(StationaryFreyrSwordC2S.TYPE, StationaryFreyrSwordC2S.CODEC, StationaryFreyrSwordC2SReceiver::receive);
        registrar.playToServer(CollectSummonsC2S.TYPE, CollectSummonsC2S.CODEC, CollectSummonsC2SReceiver::receive);
        registrar.playToServer(SwitchTrickWeaponC2S.TYPE, SwitchTrickWeaponC2S.CODEC, SwitchTrickWeaponC2SReceiver::receive);
        registrar.playToServer(KeybindAbilityC2S.TYPE, KeybindAbilityC2S.CODEC, KeybindAbilityC2SReceiver::receive);
        registrar.playToServer(ParryC2S.TYPE, ParryC2S.CODEC, ParryC2SReceiver::receive);
        registrar.playToServer(ReturnThrownWeaponC2S.TYPE, ReturnThrownWeaponC2S.CODEC, ReturnThrownWeaponC2SReceiver::receive);
        registrar.playToServer(AttackClickC2S.TYPE, AttackClickC2S.CODEC, AttackClickC2SReceiver::receive);

        // Packet ids used for debugging in dev environment only
        if (!FMLEnvironment.production) {
            registrar.playToServer(KillNearbyEntitiesC2S.TYPE, KillNearbyEntitiesC2S.CODEC, KillNearbyEntitiesC2SReceiver::receive);
            registrar.playToServer(GiveResistanceC2S.TYPE, GiveResistanceC2S.CODEC, GiveResistanceC2SReceiver::receive);
        }

        // Server to Client. The receivers use client classes, so a dedicated server only registers the payload types.
        if (FMLEnvironment.dist == Dist.CLIENT) {
            PacketReceiverRegistry.registerS2CReceivers(registrar);
        } else {
            registerWithoutReceiver(registrar, ParticleSphereS2C.TYPE, ParticleSphereS2C.CODEC);
            registerWithoutReceiver(registrar, ParticleOutburstS2C.TYPE, ParticleOutburstS2C.CODEC);
            registerWithoutReceiver(registrar, FlashParticleS2C.TYPE, FlashParticleS2C.CODEC);
            registerWithoutReceiver(registrar, SingleParticleS2C.TYPE, SingleParticleS2C.CODEC);
            registerWithoutReceiver(registrar, ParrySyncS2C.TYPE, ParrySyncS2C.CODEC);
            registerWithoutReceiver(registrar, PostureSyncS2C.TYPE, PostureSyncS2C.CODEC);
            registerWithoutReceiver(registrar, SummonUUIDsSyncS2C.TYPE, SummonUUIDsSyncS2C.CODEC);
            registerWithoutReceiver(registrar, FreyrSwordSummonDataSyncS2C.TYPE, FreyrSwordSummonDataSyncS2C.CODEC);
            registerWithoutReceiver(registrar, ShouldDamageRidingSyncS2C.TYPE, ShouldDamageRidingSyncS2C.CODEC);
            registerWithoutReceiver(registrar, ReturningProjectileDataSyncS2C.TYPE, ReturningProjectileDataSyncS2C.CODEC);
            registerWithoutReceiver(registrar, UTDamageCooldownSyncS2C.TYPE, UTDamageCooldownSyncS2C.CODEC);
            registerWithoutReceiver(registrar, StopBossMusicS2C.TYPE, StopBossMusicS2C.CODEC);
            registerWithoutReceiver(registrar, ChainLightningS2C.TYPE, ChainLightningS2C.CODEC);
            registerWithoutReceiver(registrar, BleedSyncS2C.TYPE, BleedSyncS2C.CODEC);
            registerWithoutReceiver(registrar, TargetPostureSyncS2C.TYPE, TargetPostureSyncS2C.CODEC);
            registerWithoutReceiver(registrar, MaxPostureSyncS2C.TYPE, MaxPostureSyncS2C.CODEC);
            registerWithoutReceiver(registrar, FrostSyncS2C.TYPE, FrostSyncS2C.CODEC);
            registerWithoutReceiver(registrar, EchoDamageSyncS2C.TYPE, EchoDamageSyncS2C.CODEC);
        }
    }

    private static <T extends CustomPayload> void registerWithoutReceiver(PayloadRegistrar registrar, CustomPayload.Id<T> type, PacketCodec<? super RegistryByteBuf, T> codec) {
        registrar.playToClient(type, codec, (payload, context) -> {});
    }
}
