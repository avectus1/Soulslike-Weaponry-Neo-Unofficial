package net.soulsweaponry.client.renderer.entity.projectile;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.minecraft.client.render.entity.ProjectileEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;

import net.minecraft.util.Identifier;

import net.soulsweaponry.entity.projectile.arrow.ChargedArrow;

@OnlyIn(Dist.CLIENT)
public class ChargedArrowRenderer extends ProjectileEntityRenderer<ChargedArrow> {

    private static final Identifier TEXTURE = Identifier.of("soulsweapons", "textures/entity/charged_arrow.png");

    public ChargedArrowRenderer(Context context) {
        super(context);
    }

    public Identifier getTexture(ChargedArrow entity) {
        return TEXTURE;
    }
   
}
