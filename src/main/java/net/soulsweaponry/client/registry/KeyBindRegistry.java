package net.soulsweaponry.client.registry;

import com.mrcrayfish.controllable.client.binding.ButtonBindings;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.fml.loading.FMLEnvironment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.soulsweaponry.SoulsWeaponry;
import net.soulsweaponry.items.abilities.HasAbilitiesClientHooks;
import net.soulsweaponry.items.abilities.IHasAbilities;
import net.soulsweaponry.networking.C2S.packets.*;
import net.soulsweaponry.registry.EffectRegistry;
import net.soulsweaponry.registry.ItemRegistry;
import net.soulsweaponry.util.WeaponUtil;
import org.lwjgl.glfw.GLFW;

public class KeyBindRegistry {

    public static KeyBinding returnFreyrSword;
    public static KeyBinding stationaryFreyrSword;
    public static KeyBinding collectSummons;
    public static KeyBinding switchWeapon;
    public static KeyBinding keybindAbility;
    public static KeyBinding parry;
    public static KeyBinding effectShootMoonlight;
    public static KeyBinding returnThrownWeapon;
    public static KeyBinding showItemTooltip;
    public static KeyBinding showItemLore;

    public static KeyBinding killNearbyEntities;
    public static KeyBinding giveResistance;

    public static void registerKeys(RegisterKeyMappingsEvent event) {
        returnFreyrSword = registerKeyboard(event, "return_freyr_sword", GLFW.GLFW_KEY_Z);
        stationaryFreyrSword = registerKeyboard(event, "freyr_sword_stationary", GLFW.GLFW_KEY_RIGHT_ALT);
        collectSummons = registerKeyboard(event, "collect_summons_soul_reaper", GLFW.GLFW_KEY_V);
        switchWeapon = registerKeyboard(event, "switch_weapon", GLFW.GLFW_KEY_B);
        keybindAbility = registerKeyboard(event, "keybind_ability", GLFW.GLFW_KEY_LEFT_ALT);
        parry = registerKeyboard(event, "parry", GLFW.GLFW_KEY_R);
        effectShootMoonlight = registerKeyboard(event, "effect_shoot_moonlight", GLFW.GLFW_KEY_H);
        returnThrownWeapon = registerKeyboard(event, "return_thrown_weapon", GLFW.GLFW_KEY_N);
        showItemTooltip = registerKeyboard(event, "show_tooltip", GLFW.GLFW_KEY_UNKNOWN);
        showItemLore = registerKeyboard(event, "show_lore", GLFW.GLFW_KEY_UNKNOWN);

        if (!FMLEnvironment.production) {
            killNearbyEntities = registerKeyboard(event, "kill_nearby_entities", GLFW.GLFW_KEY_K);
            giveResistance = registerKeyboard(event, "give_or_clear_resistance", GLFW.GLFW_KEY_J);
        }
    }

    public static void registerTickHandlers(IEventBus gameBus) {
        if (!FMLEnvironment.production) {
            gameBus.addListener((ClientTickEvent.Post event) -> {
                while (killNearbyEntities.wasPressed()) {
                    PacketDistributor.sendToServer(new KillNearbyEntitiesC2S());
                }
            });
            gameBus.addListener((ClientTickEvent.Post event) -> {
                while (giveResistance.wasPressed()) {
                    PacketDistributor.sendToServer(new GiveResistanceC2S());
                }
            });
        }

        gameBus.addListener((ClientTickEvent.Post event) -> {
            while (returnFreyrSword.wasPressed()) {
                PacketDistributor.sendToServer(new ReturnFreyrSwordC2S());
            }
        });
        gameBus.addListener((ClientTickEvent.Post event) -> {
            while (stationaryFreyrSword.wasPressed()) {
                PacketDistributor.sendToServer(new StationaryFreyrSwordC2S());
            }
        });
        gameBus.addListener((ClientTickEvent.Post event) -> {
            while (collectSummons.wasPressed()) {
                PacketDistributor.sendToServer(new CollectSummonsC2S());
            }
        });
        gameBus.addListener((ClientTickEvent.Post event) -> {
            while (switchWeapon.wasPressed()) {
                PacketDistributor.sendToServer(new SwitchTrickWeaponC2S());
            }
        });
        gameBus.addListener((ClientTickEvent.Post event) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            while (keybindAbility.wasPressed()) {
                PacketDistributor.sendToServer(new KeybindAbilityC2S());
                if (client.player != null) {
                    ClientPlayerEntity player = client.player;
                    for (ItemStack armorStack : player.getArmorItems()) {
                        if (armorStack.getItem() instanceof IHasAbilities abilityItem) {
                            HasAbilitiesClientHooks.useKeybindAbilityClient(abilityItem, client.world, armorStack, player, null);
                        }
                    }
                    for (Hand hand : Hand.values()) {
                        ItemStack stack = player.getStackInHand(hand);
                        if (stack.getItem() instanceof IHasAbilities abilityItem) {
                            HasAbilitiesClientHooks.useKeybindAbilityClient(abilityItem, client.world, stack, player, hand);
                        }
                    }
                }
            }
        });
        gameBus.addListener((ClientTickEvent.Post event) -> {
            while (parry.wasPressed()) {
                try {
                    PacketDistributor.sendToServer(new ParryC2S());
                } catch (Exception ignored) {}
            }
        });
        gameBus.addListener((ClientTickEvent.Post event) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (effectShootMoonlight.isPressed()) {
                if (client.player != null) {
                    boolean accept = client.player.hasStatusEffect(EffectRegistry.MOON_HERALD)
                            && !client.player.getItemCooldownManager().isCoolingDown(ItemRegistry.MOONSTONE_RING);
                    if (accept) {
                        PacketDistributor.sendToServer(new MoonlightC2S());
                    }
                }
            }
        });
        gameBus.addListener((ClientTickEvent.Post event) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            boolean melee = client.options.attackKey.isPressed() && client.mouse.isCursorLocked();
            boolean controller = false;
            if (WeaponUtil.isModLoaded("controllable")) {
                controller = ButtonBindings.ATTACK.isButtonDown();
            }
            if (client.player == null) {
                return;
            }
            if (melee || controller) {
                // Can only attack with main hand
                ItemStack stack = client.player.getStackInHand(Hand.MAIN_HAND);
                if (stack.getItem() instanceof IHasAbilities hasAbilities) {
                    HasAbilitiesClientHooks.onAttackClickClient(hasAbilities, client.world, stack, client.player);
                }
                PacketDistributor.sendToServer(new AttackClickC2S());
            }
        });
        gameBus.addListener((ClientTickEvent.Post event) -> {
            while (returnThrownWeapon.wasPressed()) {
                PacketDistributor.sendToServer(new ReturnThrownWeaponC2S());
            }
        });
    }

    private static KeyBinding registerKeyboard(RegisterKeyMappingsEvent event, String name, int keycode) {
        KeyBinding key = new KeyBinding("key." + SoulsWeaponry.ModId + "." + name, InputUtil.Type.KEYSYM, keycode, "category." + SoulsWeaponry.ModId + ".main");
        event.register(key);
        return key;
    }
}
