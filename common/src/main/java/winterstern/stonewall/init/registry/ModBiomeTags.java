package winterstern.stonewall.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import winterstern.stonewall.Constants;

public class ModBiomeTags {
    private ModBiomeTags() {
}

    public static final TagKey<Biome> GENERATES_SWAMP_MALACHITE = create("generates_swamp_malachite");
    public static final TagKey<Biome> GENERATES_DRIPSTONE_MALACHITE = create("generates_dripstone_malachite");

    public static TagKey<Biome> create(String name) {
        return TagKey.create(Registries.BIOME, Constants.id(name));
    }
    public static TagKey<Biome> createCommon(String name) {
        return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("c", name));
    }
}
