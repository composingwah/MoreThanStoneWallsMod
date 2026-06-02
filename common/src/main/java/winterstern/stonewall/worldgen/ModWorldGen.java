package winterstern.stonewall.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import winterstern.stonewall.Constants;

public final class ModWorldGen {
    public static final ResourceKey<ConfiguredFeature<?, ?>> MALACHITE_ORE = configuredFeatureKey("malachite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MALACHITE_ORE_DRIPSTONE_CAVE = configuredFeatureKey("malachite_ore_dripstone_cave");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MALACHITE_ORE_SWAMPS = configuredFeatureKey("malachite_ore_swamps");

    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_OVERWORLD = placedFeatureKey("malachite_ore");
    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_DRIPSTONE_CAVE = placedFeatureKey("malachite_ore_dripstone_cave");
    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_SWAMPS = placedFeatureKey("malachite_ore_swamps");

    private ModWorldGen() {
    }

    public static void load() {
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> configuredFeatureKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.id(name));
    }
    private static ResourceKey<PlacedFeature> placedFeatureKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Constants.id(name));
    }
}
