package net.soulsweaponry.client.registry;

import net.minecraft.client.gui.LayeredDrawer;
import net.minecraft.util.Identifier;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.soulsweaponry.SoulsWeaponry;
import net.soulsweaponry.client.hud.*;

public class HudRegistry {

    public static int OVERLAY_Y_OFFSET = 0;

    public static void registerLayers(RegisterGuiLayersEvent event) {
        registerEffectOverlay(event, "posture", new PostureHudOverlay());
        registerEffectOverlay(event, "bleed", new BleedHudOverlay());
        registerEffectOverlay(event, "frost", new FrostHudOverlay());
        CustomBossBar.init();
        register(event, "target_posture", new TargetPostureHudOverlay());
    }

    private static void registerEffectOverlay(RegisterGuiLayersEvent event, String id, EffectHudOverlay overlay) {
        overlay.setYOffset(OVERLAY_Y_OFFSET);
        register(event, id, overlay);
        OVERLAY_Y_OFFSET += 30;
    }

    private static void register(RegisterGuiLayersEvent event, String id, LayeredDrawer.Layer layer) {
        event.registerAboveAll(Identifier.of(SoulsWeaponry.ModId, id), layer);
    }
}
