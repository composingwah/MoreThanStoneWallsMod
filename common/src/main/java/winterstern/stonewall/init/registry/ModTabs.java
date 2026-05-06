package winterstern.stonewall.init.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import winterstern.stonewall.Constants;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.RegistryHandle;

import java.util.Objects;
import java.util.function.BiConsumer;

public class ModTabs {
    private ModTabs() {
        throw new UnsupportedOperationException("This class is a registry class");
    }


    public static final RegistryHandle<CreativeModeTab> EXAMPLE_TAB =
            Services.REGISTRY.registerCreativeTab("example_tab", () -> new ItemStack(ModItems.EXAMPLE_ITEM.get()),
                    output -> BuiltInRegistries.ITEM.stream()
                            .filter(item -> Objects.equals(BuiltInRegistries.ITEM.getKey(item).getNamespace(), Constants.MOD_ID))
                            .forEachOrdered(output::accept));

    public static void load() {
    }
}
