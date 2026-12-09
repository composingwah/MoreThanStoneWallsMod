package stonewall.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import stonewall.Constants;
import stonewall.services.Services;
import stonewall.services.util.RegistryHandle;

import java.util.Objects;

public final class SWCreativeTabs {
    private SWCreativeTabs() {
        throw new UnsupportedOperationException("This class is a registry class");
    }


    public static final RegistryHandle<CreativeModeTab> STONEWALL_TAB =
            Services.REGISTRY.registerCreativeTab("stonewall_tab", () -> new ItemStack(SWBlocks.PRIDE_BRICK_WALL.item().get()),
                    output -> BuiltInRegistries.ITEM.stream()
                            .filter(entry -> Objects.equals(BuiltInRegistries.ITEM.getKey(entry).getNamespace(), Constants.MOD_ID))
                            .forEachOrdered(output::accept));

    public static void load() {
    }
}
