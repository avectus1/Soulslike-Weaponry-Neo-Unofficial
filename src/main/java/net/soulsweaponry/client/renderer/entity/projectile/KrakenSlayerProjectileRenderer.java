package net.soulsweaponry.client.renderer.entity.projectile;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.entity.ProjectileEntityRenderer;
import net.minecraft.util.Identifier;
import net.soulsweaponry.entity.projectile.arrow.TrueDamageArrow;

@OnlyIn(Dist.CLIENT)
public class KrakenSlayerProjectileRenderer extends ProjectileEntityRenderer<TrueDamageArrow> {

    private static final Identifier TEXTURE = Identifier.of("soulsweapons", "textures/entity/kraken_slayer_projectile.png");

    public KrakenSlayerProjectileRenderer(Context context) {
        super(context);
    }

    public Identifier getTexture(TrueDamageArrow entity) {
        return TEXTURE;
    }
}
