package net.soulsweaponry.registry;

import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.soulsweaponry.SoulsWeaponry;

public class ParticleRegistry {
    
    public static final SimpleParticleType NIGHTFALL_PARTICLE = new SimpleParticleType(false);
    public static final SimpleParticleType DAZZLING_PARTICLE = new SimpleParticleType(false);
    public static final SimpleParticleType PURPLE_FLAME = new SimpleParticleType(false);
    public static final SimpleParticleType DARK_STAR = new SimpleParticleType(false);
    public static final SimpleParticleType BLACK_FLAME = new SimpleParticleType(false);
    public static final SimpleParticleType SUN_PARTICLE = new SimpleParticleType(false);
    public static final SimpleParticleType MOONVEIL_PARTICLE = new SimpleParticleType(false);
    public static final SimpleParticleType BLUE_FLAME = new SimpleParticleType(false);
    public static final SimpleParticleType SOUL_SPARK = new SimpleParticleType(false);
    public static final SimpleParticleType ECHO_SMOKE = new SimpleParticleType(false);
    public static final SimpleParticleType ECHO_SWEEP_ATTACK = new SimpleParticleType(false);

    public static void init() {
        registerParticle(NIGHTFALL_PARTICLE, "nightfall_particle");
        registerParticle(DAZZLING_PARTICLE, "dazzling_particle");
        registerParticle(PURPLE_FLAME, "purple_flame");
        registerParticle(DARK_STAR, "dark_star");
        registerParticle(BLACK_FLAME, "black_flame");
        registerParticle(SUN_PARTICLE, "sun_particle");
        registerParticle(MOONVEIL_PARTICLE, "moonveil_particle");
        registerParticle(BLUE_FLAME, "blue_flame");
        registerParticle(SOUL_SPARK, "soul_spark");
        registerParticle(ECHO_SMOKE, "echo_smoke");
        registerParticle(ECHO_SWEEP_ATTACK, "echo_sweep_attack");
    }

    public static void registerParticle(SimpleParticleType particle, String name) {
		Registry.register(Registries.PARTICLE_TYPE, Identifier.of(SoulsWeaponry.ModId, name), particle);
	}
}
