package net.soulsweaponry.mixin;

import net.minecraft.client.option.GameOptions;
import net.minecraft.resource.ResourcePackManager;
import net.neoforged.fml.loading.FMLPaths;
import net.soulsweaponry.SoulsWeaponry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * NeoForge has no equivalent to Fabric's {@code ResourcePackActivationType.DEFAULT_ENABLED} (enabled by default,
 * but the player can still disable it). This enables the pack once, the first time the game is started with the mod.
 */
@Mixin(GameOptions.class)
public class GameOptionsMixin {

    @Unique
    private static final String VANILLA = "vanilla";
    @Unique
    private static final String MOD_RESOURCES = "mod_resources";

    @Shadow
    public List<String> resourcePacks;

    @Inject(method = "addResourcePackProfilesToManager", at = @At("HEAD"))
    private void soulsweapons$enableDefaultPack(ResourcePackManager manager, CallbackInfo info) {
        Path marker = FMLPaths.CONFIGDIR.get().resolve(SoulsWeaponry.CONFIG_FOLDER + ".default_resourcepack_applied");
        if (Files.exists(marker) || !manager.hasProfile(SoulsWeaponry.DEFAULT_PACK_ID)) {
            return;
        }
        if (!this.resourcePacks.contains(SoulsWeaponry.DEFAULT_PACK_ID)) {
            // The pack has to be right above the resources of the mods, but below the packs chosen by the player
            List<String> packs = new ArrayList<>(this.resourcePacks);
            if (!packs.contains(VANILLA)) {
                packs.add(0, VANILLA);
            }
            if (!packs.contains(MOD_RESOURCES)) {
                packs.add(packs.indexOf(VANILLA) + 1, MOD_RESOURCES);
            }
            packs.add(packs.indexOf(MOD_RESOURCES) + 1, SoulsWeaponry.DEFAULT_PACK_ID);
            this.resourcePacks = packs;
        }
        try {
            Files.createDirectories(marker.getParent());
            Files.createFile(marker);
        } catch (IOException e) {
            SoulsWeaponry.LOGGER.warn("Could not save that the default resource pack was enabled", e);
        }
    }
}
