package winterstern.stonewall.init.registry;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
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
    public static final RegistryHandle<BiomeStaffItem> BIOME_STAFF = Services.REGISTRY.registerItem(
            "biome_staff",
            properties -> new BiomeStaffItem(properties
                    .rarity(Rarity.RARE)
                    .fireResistant()
            ));
    public static final RegistryHandle<Item> BIOME_STAFF_BASE = Services.REGISTRY.registerItem(
            "biome_staff_base",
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
