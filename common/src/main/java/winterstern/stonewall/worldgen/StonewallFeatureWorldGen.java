package winterstern.stonewall.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import winterstern.stonewall.Constants;

public final class StonewallFeatureWorldGen {
    public static final ResourceKey<ConfiguredFeature<?, ?>> NO_OP_CF = configuredFeatureKey("no_op_cf");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MALACHITE_ORE = configuredFeatureKey("malachite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MALACHITE_ORE_DRIPSTONE_CAVE = configuredFeatureKey("malachite_ore_dripstone_cave");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_MALACHITE_VEINS = configuredFeatureKey("calcite_malachite_veins");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_COAL_VEINS = configuredFeatureKey("calcite_coal_veins");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DRIPSTONE_VEINS = configuredFeatureKey("dripstone_veins");

    public static final ResourceKey<ConfiguredFeature<?, ?>> GRANITE_INTRUSION = configuredFeatureKey("granite_intrusion");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DIORITE_INTRUSION = configuredFeatureKey("diorite_intrusion");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANDESITE_DEPOSIT = configuredFeatureKey("andesite_deposit");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TUFF_DEPOSIT = configuredFeatureKey("tuff_deposit");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BASALT_DEPOSIT = configuredFeatureKey("basalt_deposit");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DRIPSTONE_DEPOSIT = configuredFeatureKey("dripstone_deposit");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_DEPOSIT = configuredFeatureKey("calcite_deposit");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_GRAVEL = configuredFeatureKey("cave_gravel");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_DIRT = configuredFeatureKey("cave_dirt");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_MUD = configuredFeatureKey("cave_mud");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_COARSE_DIRT = configuredFeatureKey("cave_coarse_dirt");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MOSSY_STONES = configuredFeatureKey("mossy_stones");

    public static final ResourceKey<ConfiguredFeature<?, ?>> STONY_CLIFFS = configuredFeatureKey("stony_cliffs");

    public static final ResourceKey<ConfiguredFeature<?, ?>> PACKED_SNOW = configuredFeatureKey("packed_snow");


    public static final ResourceKey<PlacedFeature> NO_OP_PF = placedFeatureKey("no_op_pf");

    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_OVERWORLD = placedFeatureKey("malachite_ore_placed");
    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_DRIPSTONE_CAVE = placedFeatureKey("malachite_ore_dripstone_cave_placed");

    public static final ResourceKey<PlacedFeature> CALCITE_MALACHITE_VEINS_PLACED = placedFeatureKey("calcite_malachite_veins_placed");
    public static final ResourceKey<PlacedFeature> CALCITE_COAL_VEINS_PLACED = placedFeatureKey("calcite_coal_veins_placed");
    public static final ResourceKey<PlacedFeature> DRIPSTONE_VEINS_PLACED = placedFeatureKey("dripstone_veins_placed");

    public static final ResourceKey<PlacedFeature> GRANITE_INTRUSION_PLACED = placedFeatureKey("granite_intrusion_placed");
    public static final ResourceKey<PlacedFeature> DIORITE_INTRUSION_PLACED = placedFeatureKey("diorite_intrusion_placed");
    public static final ResourceKey<PlacedFeature> ANDESITE_DEPOSIT_PLACED = placedFeatureKey("andesite_deposit_placed");
    public static final ResourceKey<PlacedFeature> TUFF_DEPOSIT_PLACED = placedFeatureKey("tuff_deposit_placed");
    public static final ResourceKey<PlacedFeature> BASALT_DEPOSIT_PLACED = placedFeatureKey("basalt_deposit_placed");
    public static final ResourceKey<PlacedFeature> DRIPSTONE_DEPOSIT_PLACED = placedFeatureKey("dripstone_deposit_placed");
    public static final ResourceKey<PlacedFeature> CALCITE_DEPOSIT_PLACED = placedFeatureKey("calcite_deposit_placed");

    public static final ResourceKey<PlacedFeature> CAVE_GRAVEL_PLACED = placedFeatureKey("cave_gravel_placed");
    public static final ResourceKey<PlacedFeature> CAVE_DIRT_PLACED = placedFeatureKey("cave_dirt_placed");
    public static final ResourceKey<PlacedFeature> CAVE_MUD_PLACED = placedFeatureKey("cave_mud_placed");
    public static final ResourceKey<PlacedFeature> CAVE_COARSE_DIRT_PLACED = placedFeatureKey("cave_coarse_dirt_placed");

    public static final ResourceKey<PlacedFeature> MOSSY_STONES_PLACED = placedFeatureKey("mossy_stones_placed");
    public static final ResourceKey<PlacedFeature> MOSSY_STONES_LUSH_PLACED = placedFeatureKey("mossy_stones_placed_lush");

    public static final ResourceKey<PlacedFeature> STONY_CLIFFS_PLACED = placedFeatureKey("stony_cliffs_placed");

    public static final ResourceKey<PlacedFeature> PACKED_SNOW_PLACED = placedFeatureKey("packed_snow_placed");

    private StonewallFeatureWorldGen() {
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
