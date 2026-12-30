package net.soulsweaponry;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.ResourcePackSource;
import net.minecraft.resource.ResourceType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.Unit;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.soulsweaponry.client.SoulsWeaponryClient;
import net.soulsweaponry.config.*;
import net.soulsweaponry.items.misc.TestItem;
import net.soulsweaponry.networking.PacketRegistry;
import net.soulsweaponry.registry.*;
import net.soulsweaponry.world.gen.WorldGen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

@Mod(SoulsWeaponry.ModId)
public class SoulsWeaponry {

    public static final String ModId = "soulsweapons";
    public static final String CONFIG_FOLDER = "soulsweapons/";
    public static final Logger LOGGER = LoggerFactory.getLogger("Soulslike Weaponry");
    public static final ArrayList<Item> ITEM_GROUP_LIST = new ArrayList<>();

    /** Pack id of the built-in resource pack that is enabled by default. */
    public static final String DEFAULT_PACK_ID = "mod/" + Identifier.of(ModId, "resourcepacks/enhanced_gow");

    private static boolean contentRegistered = false;

    public SoulsWeaponry(IEventBus modBus) {
        MidnightConfig.init(CONFIG_FOLDER + ModId, ConfigConstructor.class);
        MidnightConfig.init(CONFIG_FOLDER + "soulsweapons_chungus_tonic_whitelist", ChungusTonicWhitelist.class);
        MidnightConfig.init(CONFIG_FOLDER + ModId + "_client", ClientConfig.class);
        MidnightConfig.init(CONFIG_FOLDER + ModId + "_boss_config", BossConfig.class);
        LOGGER.info("Config initialized!");

        modBus.addListener(EventPriority.LOW, SoulsWeaponry::onRegister);
        modBus.addListener(EntityRegistry::registerAttributes);
        modBus.addListener(AttributeRegistry::addPlayerAttributes);
        modBus.addListener(SpawnInit::registerSpawnPlacements);
        modBus.addListener(FluidRegistry::registerCauldronFluidContent);
        modBus.addListener(PacketRegistry::registerPackets);
        modBus.addListener(SoulsWeaponry::modifyDefaultComponents);
        modBus.addListener(SoulsWeaponry::addBuiltinResourcePacks);
        EventRegistry.init(NeoForge.EVENT_BUS);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            SoulsWeaponryClient.init(modBus);
        }
    }

    /**
     * All registries are unlocked while the {@link RegisterEvent}s are fired. The content of this mod is heavily
     * cross-referenced through static fields, so everything is registered together and in the original order
     * when the first of these events is fired.
     */
    private static void onRegister(RegisterEvent event) {
        FluidRegistry.registerFluidType(event);
        WorldGen.register(event);
        if (contentRegistered) {
            return;
        }
        contentRegistered = true;
        registerContent();
    }

    private static void registerContent() {
        long start = System.currentTimeMillis();
        AttributeRegistry.init();
        DamageSourceRegistry.init();
        ComponentRegistry.init();
        BlockRegistry.init();
        ItemRegistry.init();
        FluidRegistry.init();
        FluidRegistry.registerCauldronBehavior();
        EffectRegistry.init();
        EnchantRegistry.init();
        EntityRegistry.init();
        ParticleRegistry.init();
        WeaponRegistry.init();
        ArmorRegistry.init();
        RecipeSerializerRegistry.init();
        GunRegistry.init();
        SoundRegistry.init();

        if (!FMLEnvironment.production) {
            ItemRegistry.registerItem(new TestItem(new Item.Settings().fireproof().rarity(Rarity.RARE)), "test_item");
        }

        Registry.register(Registries.ITEM_GROUP, Identifier.of(ModId, "general"),
                ItemGroup.builder().displayName(Text.translatable("itemGroup.soulsweapons.general"))
                        .icon(() -> new ItemStack(ItemRegistry.MOONSTONE)).entries(((displayContext, entries) -> {
                            for (Item item : ITEM_GROUP_LIST) {
                                entries.add(item);
                            }
                        })).build());

        LOGGER.info("Successfully registered SoulsWeapons content, time taken: {}ms", System.currentTimeMillis() - start);
    }

    private static void modifyDefaultComponents(ModifyDefaultComponentsEvent event) {
        event.modifyMatching(ItemRegistry.FIREPROOF_ITEMS::contains, builder -> builder.add(DataComponentTypes.FIRE_RESISTANT, Unit.INSTANCE));
    }

    private static void addBuiltinResourcePacks(AddPackFindersEvent event) {
        addBuiltinResourcePack(event, "2d_weapons", "2D Weapon Models");
        addBuiltinResourcePack(event, "legacy_2d", "Legacy 2D Models");
        addBuiltinResourcePack(event, "legacy_3d", "Legacy 3D Models");
        addBuiltinResourcePack(event, "fresh_animations_compat", "Fresh Animations Compat.");
        addBuiltinResourcePack(event, "enhanced_gow", "Szombie's 3D GOW Weapons");
    }

    private static void addBuiltinResourcePack(AddPackFindersEvent event, String id, String name) {
        event.addPackFinders(Identifier.of(ModId, "resourcepacks/" + id), ResourceType.CLIENT_RESOURCES, Text.literal(name),
                ResourcePackSource.BUILTIN, false, ResourcePackProfile.InsertionPosition.TOP);
    }
}
