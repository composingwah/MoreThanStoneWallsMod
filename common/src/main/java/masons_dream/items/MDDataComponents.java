package masons_dream.items;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.level.biome.Biome;
import masons_dream.services.Services;
import masons_dream.services.util.RegistryHandle;

public class MDDataComponents {

    public static void load() {
    }

    public static final RegistryHandle<DataComponentType<Holder<Biome>>> SAVED_BIOME =
            Services.REGISTRY.registerDataComponentType("saved_biome",
            (b) -> b.persistent(Biome.CODEC));

    public static final RegistryHandle<DataComponentType<Integer>> BIOME_STAFF_RANGE =
            Services.REGISTRY.registerIntegerDataComponentType("biome_staff_range",
                    (b) -> b.persistent(Codec.INT));
}
