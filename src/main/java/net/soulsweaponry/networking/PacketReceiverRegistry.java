package net.soulsweaponry.networking;

import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.soulsweaponry.networking.S2C.packets.*;
import net.soulsweaponry.networking.S2C.receivers.*;

/**
 * Only load this class on the physical client.
 */
public class PacketReceiverRegistry {

    public static void registerS2CReceivers(PayloadRegistrar registrar) {
        registrar.playToClient(ParticleSphereS2C.TYPE, ParticleSphereS2C.CODEC, ParticleSphereS2CReceiver::receive);
        registrar.playToClient(ParticleOutburstS2C.TYPE, ParticleOutburstS2C.CODEC, ParticleOutburstS2CReceiver::receive);
        registrar.playToClient(FlashParticleS2C.TYPE, FlashParticleS2C.CODEC, FlashParticleS2CReceiver::receive);
        registrar.playToClient(SingleParticleS2C.TYPE, SingleParticleS2C.CODEC, SingleParticleS2CReceiver::receive);
        registrar.playToClient(ParrySyncS2C.TYPE, ParrySyncS2C.CODEC, ParrySyncS2CReceiver::receive);
        registrar.playToClient(PostureSyncS2C.TYPE, PostureSyncS2C.CODEC, PostureSyncS2CReceiver::receive);
        registrar.playToClient(SummonUUIDsSyncS2C.TYPE, SummonUUIDsSyncS2C.CODEC, SummonUUIDsSyncS2CReceiver::receive);
        registrar.playToClient(FreyrSwordSummonDataSyncS2C.TYPE, FreyrSwordSummonDataSyncS2C.CODEC, FreyrSwordSummonDataSyncS2CReceiver::receive);
        registrar.playToClient(ShouldDamageRidingSyncS2C.TYPE, ShouldDamageRidingSyncS2C.CODEC, ShouldDamageRidingSyncS2CReceiver::receive);
        registrar.playToClient(ReturningProjectileDataSyncS2C.TYPE, ReturningProjectileDataSyncS2C.CODEC, ReturningProjectileDataSyncS2CReceiver::receive);
        registrar.playToClient(UTDamageCooldownSyncS2C.TYPE, UTDamageCooldownSyncS2C.CODEC, UTDamageCooldownSyncS2CReceiver::receive);
        registrar.playToClient(StopBossMusicS2C.TYPE, StopBossMusicS2C.CODEC, StopBossMusicS2CReceiver::receive);
        registrar.playToClient(ChainLightningS2C.TYPE, ChainLightningS2C.CODEC, ChainLightningS2CReceiver::receive);
        registrar.playToClient(BleedSyncS2C.TYPE, BleedSyncS2C.CODEC, BleedSyncS2CReceiver::receive);
        registrar.playToClient(TargetPostureSyncS2C.TYPE, TargetPostureSyncS2C.CODEC, TargetPostureSyncS2CReceiver::receive);
        registrar.playToClient(MaxPostureSyncS2C.TYPE, MaxPostureSyncS2C.CODEC, MaxPostureSyncS2CReceiver::receive);
        registrar.playToClient(FrostSyncS2C.TYPE, FrostSyncS2C.CODEC, FrostSyncS2CReceiver::receive);
        registrar.playToClient(EchoDamageSyncS2C.TYPE, EchoDamageSyncS2C.CODEC, EchoDamageSyncS2CReceiver::receive);
    }
}
