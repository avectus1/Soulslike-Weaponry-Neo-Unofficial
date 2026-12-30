package net.soulsweaponry.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.entity.EndPortalBlockEntityRenderer;
import net.minecraft.block.Block;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.soulsweaponry.SoulsWeaponry;
import net.soulsweaponry.client.registry.*;
import net.soulsweaponry.items.abilities.posthit.SwitchPostHit;
import net.soulsweaponry.registry.BlockRegistry;
import net.soulsweaponry.registry.FluidRegistry;
import net.soulsweaponry.registry.WeaponRegistry;

import static net.minecraft.client.render.RenderPhase.END_PORTAL_PROGRAM;

public class SoulsWeaponryClient {

    public static final RenderLayer NIGHT_PROWLER_PORTAL = RenderLayer.of(
            "night_prowler_portal",
            VertexFormats.POSITION,
            VertexFormat.DrawMode.QUADS,
            256,
            false,
            false,
            RenderLayer.MultiPhaseParameters.builder()
                    .program(END_PORTAL_PROGRAM)
                    .texture(
                            RenderPhase.Textures.create()
                                    // 2-3x .add(EndPortalBlockEntityRenderer.SKY_TEXTURE, false, false) alone gives blue-white-ish dimension looking like an orbital strike preparing, kinda cool
                                    //.add(EndPortalBlockEntityRenderer.SKY_TEXTURE, false, false)
                                    //.add(EndPortalBlockEntityRenderer.SKY_TEXTURE, false, false)
                                    .add(EndPortalBlockEntityRenderer.PORTAL_TEXTURE, false, false)
                                    .add(EndPortalBlockEntityRenderer.PORTAL_TEXTURE, false, false)
                                    .build()
                    )
                    .build(false)
    );

    public static void init(IEventBus modBus) {
        modBus.addListener(SoulsWeaponryClient::onClientSetup);
        modBus.addListener(SoulsWeaponryClient::registerClientExtensions);
        modBus.addListener(SoulsWeaponryClient::registerItemColors);
        modBus.addListener(EntityModelLayerModRegistry::registerLayers);
        modBus.addListener(EntityModelRegistry::registerRenderers);
        modBus.addListener(ParticleClientRegistry::registerParticles);
        modBus.addListener(HudRegistry::registerLayers);
        modBus.addListener(KeyBindRegistry::registerKeys);
        KeyBindRegistry.registerTickHandlers(NeoForge.EVENT_BUS);
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            setLayer(RenderLayer.getCutout(), BlockRegistry.WITHERED_GRASS, BlockRegistry.WITHERED_TALL_GRASS,
                    BlockRegistry.WITHERED_FERN, BlockRegistry.WITHERED_LARGE_FERN, BlockRegistry.WITHERED_BERRY_BUSH,
                    BlockRegistry.HYDRANGEA, BlockRegistry.OLEANDER);
            setLayer(RenderLayer.getTranslucent(), BlockRegistry.VERGLAS_BLOCK);
            RenderLayers.setRenderLayer(FluidRegistry.STILL_PURIFIED_BLOOD, RenderLayer.getTranslucent());
            RenderLayers.setRenderLayer(FluidRegistry.FLOWING_PURIFIED_BLOOD, RenderLayer.getTranslucent());
            PredicateRegistry.initClient();
        });
    }

    @SuppressWarnings("deprecation")
    private static void setLayer(RenderLayer layer, Block... blocks) {
        for (Block block : blocks) {
            RenderLayers.setRenderLayer(block, layer);
        }
    }

    private static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            private static final Identifier STILL = Identifier.of(SoulsWeaponry.ModId, "block/purified_blood_still");
            private static final Identifier UNDERWATER = Identifier.ofVanilla("textures/misc/underwater.png");
            private static final Identifier FLOW = Identifier.of(SoulsWeaponry.ModId, "block/purified_blood_flow");

            @Override
            public Identifier getStillTexture() {
                return STILL;
            }

            @Override
            public Identifier getFlowingTexture() {
                return FLOW;
            }

            @Override
            public Identifier getRenderOverlayTexture(MinecraftClient client) {
                return UNDERWATER;
            }
        }, FluidRegistry.PURIFIED_BLOOD_TYPE);
    }

    private static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> {
            if (tintIndex > 0) {
                return ColorHelper.Argb.fullAlpha(SwitchPostHit.getModelColor(stack));
            }
            return -1;
        }, WeaponRegistry.NIGHTLORDS_SWORD);
    }
}
