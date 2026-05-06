package winterstern.stonewall.init.registry;

import net.minecraft.world.item.Item;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.RegistryHandle;


public final class ModItems {
    private ModItems() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    public static final RegistryHandle<Item> EXAMPLE_ITEM = Services.REGISTRY.registerItem("example_item",
        properties -> new Item(properties.stacksTo (32)));

    public static final RegistryHandle<Item> EXAMPLE_ITEM2 = Services.REGISTRY.registerItem("example_item2",
            properties -> new Item(properties));
}
