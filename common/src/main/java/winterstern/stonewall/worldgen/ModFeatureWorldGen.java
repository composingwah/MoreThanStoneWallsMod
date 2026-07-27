package winterstern.stonewall.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import winterstern.stonewall.Constants;

public final class ModFeatureWorldGen {
    public static final ResourceKey<ConfiguredFeature<?, ?>> MALACHITE_ORE = configuredFeatureKey("malachite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MALACHITE_ORE_DRIPSTONE_CAVE = configuredFeatureKey("malachite_ore_dripstone_cave");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_MALACHITE_VEINS = configuredFeatureKey("calcite_malachite_veins");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_COAL_VEINS = configuredFeatureKey("calcite_coal_veins");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DRIPSTONE_VEINS = configuredFeatureKey("dripstone_veins");

    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_OVERWORLD = placedFeatureKey("malachite_ore_placed");
    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_DRIPSTONE_CAVE = placedFeatureKey("malachite_ore_dripstone_cave_placed");

    public static final ResourceKey<PlacedFeature> CALCITE_MALACHITE_VEINS_PLACED = placedFeatureKey("calcite_malachite_veins_placed");
    public static final ResourceKey<PlacedFeature> CALCITE_COAL_VEINS_PLACED = placedFeatureKey("calcite_coal_veins_placed");
    public static final ResourceKey<PlacedFeature> DRIPSTONE_VEINS_PLACED = placedFeatureKey("dripstone_veins_placed");

    private ModFeatureWorldGen() {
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
