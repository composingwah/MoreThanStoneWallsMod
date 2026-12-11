package masons_dream.registry;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Blocks;
import masons_dream.items.MDBiomeCatalystItem;
import masons_dream.items.MDBiomeStaffItem;
import masons_dream.services.Services;
import masons_dream.services.util.RegistryHandle;


public final class MDItems {
    private MDItems() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    public static final RegistryHandle<Item> MALACHITE = Services.REGISTRY.registerItem(
            "malachite",
            properties -> new Item(
                    properties.trimMaterial(MDArmorTrimMaterials.MALACHITE)
            ));
    public static final RegistryHandle<Item> CITRINE_SHARD = Services.REGISTRY.registerItem(
            "citrine_shard",
            properties -> new Item(
                    properties.trimMaterial(MDArmorTrimMaterials.CITRINE)
            ));
    public static final RegistryHandle<MDBiomeStaffItem> BASIC_BIOME_STAFF = Services.REGISTRY.registerItem(
            "basic_biome_staff",
            properties -> new MDBiomeStaffItem(properties
                    .repairable(Items.LAPIS_LAZULI),
                    false,
                    4,
                    false
            ));
    public static final RegistryHandle<MDBiomeStaffItem> ADVANCED_BIOME_STAFF = Services.REGISTRY.registerItem(
            "advanced_biome_staff",
            properties -> new MDBiomeStaffItem(properties
                    .repairable(Items.EMERALD),
                    false,
                    12,
                    true
            ));
    public static final RegistryHandle<MDBiomeStaffItem> GREATER_BIOME_STAFF = Services.REGISTRY.registerItem(
            "greater_biome_staff",
            properties -> new MDBiomeStaffItem(properties
                    .repairable(Items.AMETHYST_SHARD)
                    .rarity(Rarity.UNCOMMON)
                    .fireResistant(),
                    false,
                    32,
                    true
            ));
    public static final RegistryHandle<MDBiomeStaffItem> LEGENDARY_BIOME_STAFF = Services.REGISTRY.registerItem(
            "legendary_biome_staff",
            properties -> new MDBiomeStaffItem(properties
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
    public static final RegistryHandle<MDBiomeCatalystItem> POWDERED_BIOME_CATALYST = Services.REGISTRY.registerItem(
            "powdered_biome_catalyst",
            MDBiomeCatalystItem::new);
    public static final RegistryHandle<MDBiomeCatalystItem> BIOME_CATALYST = Services.REGISTRY.registerItem(
            "biome_catalyst",
            MDBiomeCatalystItem::new);
}
