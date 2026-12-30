package net.soulsweaponry.client.registry;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.minecraft.client.particle.FlameParticle;
import net.soulsweaponry.client.particles.CyanSweepAttackParticle;
import net.soulsweaponry.client.particles.factory.EchoSmokeFactory;
import net.soulsweaponry.client.particles.factory.SoulSparkFactory;
import net.soulsweaponry.registry.ParticleRegistry;

public class ParticleClientRegistry {
    
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ParticleRegistry.PURPLE_FLAME, FlameParticle.Factory::new);
        event.registerSpriteSet(ParticleRegistry.NIGHTFALL_PARTICLE, FlameParticle.Factory::new);
        event.registerSpriteSet(ParticleRegistry.DAZZLING_PARTICLE, FlameParticle.Factory::new);
        event.registerSpriteSet(ParticleRegistry.DARK_STAR, FlameParticle.Factory::new);
        event.registerSpriteSet(ParticleRegistry.BLACK_FLAME, FlameParticle.Factory::new);
        event.registerSpriteSet(ParticleRegistry.SUN_PARTICLE, FlameParticle.Factory::new);
        event.registerSpriteSet(ParticleRegistry.MOONVEIL_PARTICLE, FlameParticle.Factory::new);
        event.registerSpriteSet(ParticleRegistry.BLUE_FLAME, FlameParticle.Factory::new);
        event.registerSpriteSet(ParticleRegistry.SOUL_SPARK, SoulSparkFactory::new);
        event.registerSpriteSet(ParticleRegistry.ECHO_SMOKE, EchoSmokeFactory::new);
        event.registerSpriteSet(ParticleRegistry.ECHO_SWEEP_ATTACK, CyanSweepAttackParticle.Factory::new);
    }
}
