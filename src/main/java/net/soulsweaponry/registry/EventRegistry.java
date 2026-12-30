package net.soulsweaponry.registry;

import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.soulsweaponry.api.entitystats.EntityStatsUtil;
import net.soulsweaponry.api.trickweapon.TrickWeaponUtil;
import net.soulsweaponry.events.LivingEntityTickCallback;
import net.soulsweaponry.events.LivingEntityTickHandler;
import net.soulsweaponry.events.PlayerRespawnHandler;
import net.soulsweaponry.events.PlayerTickHandler;
import net.soulsweaponry.util.ModifyDamageUtil;

public class EventRegistry {

    public static void init(IEventBus gameBus) {
        LivingEntityTickCallback.register(new LivingEntityTickHandler());
        gameBus.addListener((ServerTickEvent.Pre event) -> PlayerTickHandler.onStartTick(event.getServer()));
        gameBus.addListener((PlayerEvent.Clone event) -> PlayerRespawnHandler.copyFromPlayer(event.getOriginal(), event.getEntity()));
        gameBus.addListener((ServerStartingEvent event) -> TrickWeaponUtil.loadMappings(event.getServer()));
        gameBus.addListener((AddReloadListenerEvent event) -> event.addListener(new EntityStatsUtil()));
        gameBus.addListener(EventPriority.HIGHEST, ModifyDamageUtil::onLivingDamage);
        gameBus.addListener(EffectRegistry::registerBrewingRecipes);
        gameBus.addListener(EventPriority.LOW, EffectRegistry::onUseItem);
    }
}
