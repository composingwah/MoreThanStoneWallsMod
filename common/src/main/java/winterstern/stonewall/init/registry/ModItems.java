package winterstern.stonewall.init.registry;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Blocks;
import winterstern.stonewall.init.item.BiomeCatalystItem;
import winterstern.stonewall.init.item.BiomeStaffItem;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.RegistryHandle;


public final class ModItems {
    private ModItems() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    public static final RegistryHandle<Item> MALACHITE = Services.REGISTRY.registerItem(
            "malachite",
            Item::new);
    public static final RegistryHandle<BiomeStaffItem> BASIC_BIOME_STAFF = Services.REGISTRY.registerItem(
            "basic_biome_staff",
            properties -> new BiomeStaffItem(properties
                    .repairable(Items.LAPIS_LAZULI),
                    false,
                    4,
                    false
            ));
    public static final RegistryHandle<BiomeStaffItem> ADVANCED_BIOME_STAFF = Services.REGISTRY.registerItem(
            "advanced_biome_staff",
            properties -> new BiomeStaffItem(properties
                    .repairable(Items.EMERALD),
                    false,
                    12,
                    true
            ));
    public static final RegistryHandle<BiomeStaffItem> GREATER_BIOME_STAFF = Services.REGISTRY.registerItem(
            "greater_biome_staff",
            properties -> new BiomeStaffItem(properties
                    .repairable(Items.AMETHYST_SHARD)
                    .rarity(Rarity.UNCOMMON)
                    .fireResistant(),
                    false,
                    32,
                    true
            ));
    public static final RegistryHandle<BiomeStaffItem> LEGENDARY_BIOME_STAFF = Services.REGISTRY.registerItem(
            "legendary_biome_staff",
            properties -> new BiomeStaffItem(properties
                    .repairable(Blocks.CRYING_OBSIDIAN.asItem())
                    .rarity(Rarity.RARE)
                    .fireResistant(),
                    true,
                    32,
                    true
            ));
    public static final RegistryHandle<Item> BASIC_BIOME_STAFF_BASE = Services.REGISTRY.registerItem(
            "basic_biome_staff_base",
            Item::new);
    public static final RegistryHandle<Item> ADVANCED_BIOME_STAFF_BASE = Services.REGISTRY.registerItem(
            "advanced_biome_staff_base",
            Item::new);
    public static final RegistryHandle<Item> GREATER_BIOME_STAFF_BASE = Services.REGISTRY.registerItem(
            "greater_biome_staff_base",
            properties -> new Item(properties
                    .fireResistant()
            ));
    public static final RegistryHandle<Item> BIOME_CRYSTAL = Services.REGISTRY.registerItem(
            "biome_crystal",
            Item::new);
    public static final RegistryHandle<BiomeCatalystItem> POWDERED_BIOME_CATALYST = Services.REGISTRY.registerItem(
            "powdered_biome_catalyst",
            BiomeCatalystItem::new);
    public static final RegistryHandle<BiomeCatalystItem> BIOME_CATALYST = Services.REGISTRY.registerItem(
            "biome_catalyst",
            BiomeCatalystItem::new);
}
