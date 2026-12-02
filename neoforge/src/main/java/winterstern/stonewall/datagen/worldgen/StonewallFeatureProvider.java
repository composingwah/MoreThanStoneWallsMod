package winterstern.stonewall.datagen.worldgen;

import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.GeodeConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraft.world.level.material.Fluids;
import winterstern.stonewall.init.registry.SWBiomeTags;
import winterstern.stonewall.init.registry.SWBlockTags;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.registry.SWFeatureTypes;
import winterstern.stonewall.worldgen.*;

import java.util.List;

public final class StonewallFeatureProvider {
    private StonewallFeatureProvider() {
    }

    private static SWSmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                          int radius, int verticalStretch, int minY, int maxY, float stretchFactorXZ, float stretchFactorY,
                                                          float minRichness, float maxRichness, float threshold, float rawOreChance) {
        return new SWSmallNoiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, verticalStretch, minY, maxY, stretchFactorXZ, stretchFactorY, minRichness, maxRichness, threshold, rawOreChance);
    }

    public static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        List<OreConfiguration.TargetBlockState> malachiteList = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES),
                        SWBlocks.MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES),
                        SWBlocks.DEEPSLATE_MALACHITE_ORE.block().get().defaultBlockState()));

        context.register(StonewallFeatureWorldGen.MALACHITE_ORE,
                new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(malachiteList, 11)));
        context.register(StonewallFeatureWorldGen.MALACHITE_ORE_DRIPSTONE_CAVE,
                new ConfiguredFeature<>(Feature.SCATTERED_ORE, new OreConfiguration(malachiteList, 25)));

        HolderLookup.RegistryLookup<Block> blocks = (HolderLookup.RegistryLookup<Block>) context.lookup(Registries.BLOCK);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

        context.register(StonewallFeatureWorldGen.CALCITE_MALACHITE_VEINS, new ConfiguredFeature<>(
                SWFeatureTypes.SMALL_NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        SWBlocks.CALCITE_MALACHITE_ORE.defaultBlockState(),
                        SWBlocks.CALCITE_GOLD_ORE.defaultBlockState(),
                        Blocks.CALCITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                        biomes.getOrThrow(SWBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                        14, 25, -10, 320, 4F, 15F,
                        0.0F, 0.2F, 0.2F, 0.3F
                )
        ));
        context.register(StonewallFeatureWorldGen.CALCITE_COAL_VEINS, new ConfiguredFeature<>(
                SWFeatureTypes.SMALL_NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        Blocks.CALCITE.defaultBlockState(),
                        SWBlocks.CALCITE_COAL_ORE.defaultBlockState(),
                        Blocks.CALCITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                        biomes.getOrThrow(SWBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                        16, 15, 20, 320, 16F, 2F,
                        0.0F, 0.9F, 0.25F, 0.4F
                )
        ));
        context.register(StonewallFeatureWorldGen.DRIPSTONE_VEINS, new ConfiguredFeature<>(
                SWFeatureTypes.SMALL_NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        SWBlocks.DRIPSTONE_COPPER_ORE.defaultBlockState(),
                        SWBlocks.DRIPSTONE_IRON_ORE.defaultBlockState(),
                        Blocks.DRIPSTONE_BLOCK.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                        biomes.getOrThrow(SWBiomeTags.GENERATES_DRIPSTONE_VEINS),
                        13, 12, -5, 320, 6F, 3F,
                        0.1F, 0.5F, 0.3F, 0.9F
                )
        ));
        context.register(StonewallFeatureWorldGen.STONE_VARIANTS, new ConfiguredFeature<>(
                SWFeatureTypes.CUSTOM_STONE_GENERATION_FEATURE.get(),
           new SWCustomStoneGenerationConfig(
                   blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                   List.of(
                           new SWCustomStoneGenerationConfig.StoneTarget(
                                   Blocks.DRIPSTONE_BLOCK.defaultBlockState(),
                                   60, 16, 160,
                                   0.10F, 0.10F, 4, 10, 1.3F
                           ),
                           new SWCustomStoneGenerationConfig.StoneTarget(
                                   Blocks.CALCITE.defaultBlockState(),
                                   70, 0, 320,
                                   0.08F, 0.60F, 10, 15, 3
                           ),
                           new SWCustomStoneGenerationConfig.StoneTarget(
                                   Blocks.ANDESITE.defaultBlockState(),
                                   30, -15, 320,
                                   0.40F, 0.30F, 7, 14, 3
                           ),
                           new SWCustomStoneGenerationConfig.StoneTarget(
                                   Blocks.TUFF.defaultBlockState(),
                                   40, -64, 64,
                                   0.50F, 0.32F, 6, 16, 1.6F
                           ),
                           new SWCustomStoneGenerationConfig.StoneTarget(
                                   Blocks.SMOOTH_BASALT.defaultBlockState(),
                                   50, -20, 100,
                                   0.12F, 0.15F, 10, 14, 1.5F
                           ),
                           new SWCustomStoneGenerationConfig.StoneTarget (
                                   Blocks.GRANITE.defaultBlockState(),
                                   10, -15, 320,
                                   0.3F, 0.40F, 7, 15, 14
                           ),
                           new SWCustomStoneGenerationConfig.StoneTarget(
                                   Blocks.DIORITE.defaultBlockState(),
                                   20, -15, 320,
                                   0.3F, 0.40F, 6, 8, 10
                           )
                   )
           )
        ));
        context.register(StonewallFeatureWorldGen.CAVE_DIRT, new ConfiguredFeature<>(
                SWFeatureTypes.CAVE_FLOOR_FEATURE.get(),
                new SWCaveFloorGenerationConfig(
                        Blocks.DIRT.defaultBlockState(),
                        blocks.getOrThrow(SWBlockTags.STONES_OVERWORLD),
                        UniformInt.of(3, 12),
                        16,
                        320,
                        0.05F
                )
        ));
        context.register(StonewallFeatureWorldGen.CAVE_GRAVEL, new ConfiguredFeature<>(
                SWFeatureTypes.CAVE_FLOOR_FEATURE.get(),
                new SWCaveFloorGenerationConfig(
                        Blocks.GRAVEL.defaultBlockState(),
                        blocks.getOrThrow(SWBlockTags.STONES_OVERWORLD),
                        UniformInt.of(2, 14),
                        -63,
                        320,
                        0.4F
                )
        ));
        context.register(StonewallFeatureWorldGen.CAVE_MUD, new ConfiguredFeature<>(
                SWFeatureTypes.CAVE_FLOOR_FEATURE.get(),
                new SWCaveFloorGenerationConfig(
                        Blocks.MUD.defaultBlockState(),
                        blocks.getOrThrow(SWBlockTags.STONES_OVERWORLD),
                        UniformInt.of(3, 12),
                        0,
                        320,
                        0.1F
                )
        ));
        context.register(StonewallFeatureWorldGen.CAVE_COARSE_DIRT, new ConfiguredFeature<>(
                SWFeatureTypes.CAVE_FLOOR_FEATURE.get(),
                new SWCaveFloorGenerationConfig(
                        Blocks.COARSE_DIRT.defaultBlockState(),
                        blocks.getOrThrow(SWBlockTags.STONES_OVERWORLD),
                        UniformInt.of(2, 10),
                        16,
                        320,
                        0.15F
                )
        ));
        context.register(StonewallFeatureWorldGen.MOSSY_STONES, new ConfiguredFeature<>(
                SWFeatureTypes.MOSSY_STONE_FEATURE.get(),
                new SWMossyStoneGenerationConfig(
                        5, 0.7F
                )
        ));
        context.register(StonewallFeatureWorldGen.STONY_CLIFFS, new ConfiguredFeature<>(
                SWFeatureTypes.STONY_CLIFFS_FEATURE.get(),
                new SWBetterCliffFacesConfig(
                        Blocks.STONE.defaultBlockState(),
                        Blocks.STONE.defaultBlockState(),
                        blocks.getOrThrow(SWBlockTags.STONY_CLIFFS_REPLACEABLE),
                        biomes.getOrThrow(SWBiomeTags.STONY_CLIFFS_WHITELIST),
                        biomes.getOrThrow(SWBiomeTags.STONY_CLIFFS_BLACKLIST)
                )
        ));
        context.register(StonewallFeatureWorldGen.PACKED_SNOW, new ConfiguredFeature<>(
                SWFeatureTypes.PACKED_SNOW_FEATURE.get(),
                new NoneFeatureConfiguration()
        ));
        context.register(StonewallFeatureWorldGen.CITRINE_GEODE, new ConfiguredFeature<>(
                Feature.GEODE,
                new GeodeConfiguration(
                        new GeodeBlockSettings(
                                BlockStateProvider.simple(Blocks.CAVE_AIR),
                                BlockStateProvider.simple(SWBlocks.CITRINE_BLOCK.defaultBlockState()),
                                BlockStateProvider.simple(SWBlocks.BUDDING_CITRINE.defaultBlockState()),
                                BlockStateProvider.simple(Blocks.SMOOTH_QUARTZ.defaultBlockState()),
                                BlockStateProvider.simple(Blocks.SMOOTH_BASALT.defaultBlockState()),
                                List.of(
                                        SWBlocks.SMALL_CITRINE_BUD.defaultBlockState(),
                                        SWBlocks.MEDIUM_CITRINE_BUD.defaultBlockState(),
                                        SWBlocks.LARGE_CITRINE_BUD.defaultBlockState(),
                                        SWBlocks.CITRINE_CLUSTER.defaultBlockState()
                                ),
                                BlockTags.FEATURES_CANNOT_REPLACE,
                                BlockTags.GEODE_INVALID_BLOCKS
                        ),
                        new GeodeLayerSettings(
                                1.5,
                                2.0,
                                3.0,
                                4.0
                        ),
                        new GeodeCrackSettings(
                                0.8,
                                3.0,
                                2
                        ),
                        0.038,
                        0.09,
                        false,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.06,
                        1
                )
        ));
        context.register(StonewallFeatureWorldGen.EMERALD_GEODE, new ConfiguredFeature<>(
                Feature.GEODE,
                new GeodeConfiguration(
                        new GeodeBlockSettings(
                                BlockStateProvider.simple(Blocks.CAVE_AIR),
                                new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(Blocks.CALCITE.defaultBlockState(), 10)
                                        .add(SWBlocks.CALCITE_EMERALD_ORE.defaultBlockState(), 3)
                                        .build()
                                ),
                                RuleBasedStateProvider
                                        .builder(
                                                BlockStateProvider.simple(Blocks.CALCITE)
                                        )
                                        .ifTrueThenProvide(
                                                BlockPredicate.not(
                                                        BlockPredicate.anyOf(
                                                                BlockPredicate.matchesFluids(Direction.UP.getUnitVec3i(), Fluids.LAVA),
                                                                BlockPredicate.matchesFluids(Direction.DOWN.getUnitVec3i(), Fluids.LAVA),
                                                                BlockPredicate.matchesFluids(Direction.NORTH.getUnitVec3i(), Fluids.LAVA),
                                                                BlockPredicate.matchesFluids(Direction.EAST.getUnitVec3i(), Fluids.LAVA),
                                                                BlockPredicate.matchesFluids(Direction.SOUTH.getUnitVec3i(), Fluids.LAVA),
                                                                BlockPredicate.matchesFluids(Direction.WEST.getUnitVec3i(), Fluids.LAVA)
                                                        )
                                                ),
                                                new WeightedStateProvider(WeightedList.<BlockState>builder()
                                                        .add(SWBlocks.RAW_EMERALD.defaultBlockState(), 20)
                                                        .add(SWBlocks.CALCITE_EMERALD_ORE.defaultBlockState(), 10)
                                                        .add(SWBlocks.BUDDING_EMERALD.defaultBlockState(), 3)
                                                        .build()
                                                )
                                        )
                                        .build(),
                                RuleBasedStateProvider.ifTrueThenProvide(
                                        BlockPredicate.solid(),
                                        new WeightedStateProvider(WeightedList.<BlockState>builder()
                                                .add(Blocks.CALCITE.defaultBlockState(), 30)
                                                .add(SWBlocks.CALCITE_EMERALD_ORE.defaultBlockState(), 1)
                                                .build()
                                        )
                                ),
                                RuleBasedStateProvider.ifTrueThenProvide(
                                        BlockPredicate.solid(),
                                        BlockStateProvider.simple(Blocks.SMOOTH_BASALT.defaultBlockState())
                                ),
                                List.of(
                                        SWBlocks.SMALL_EMERALD_BUD.defaultBlockState(),
                                        SWBlocks.MEDIUM_EMERALD_BUD.defaultBlockState(),
                                        SWBlocks.LARGE_EMERALD_BUD.defaultBlockState(),
                                        SWBlocks.EMERALD_CLUSTER.defaultBlockState()
                                ),
                                BlockTags.FEATURES_CANNOT_REPLACE,
                                BlockTags.GEODE_INVALID_BLOCKS
                        ),
                        new GeodeLayerSettings(
                                1.5,
                                2.0,
                                2.5,
                                3.2
                        ),
                        new GeodeCrackSettings(
                                0.5,
                                2.5,
                                2
                        ),
                        0.06,
                        0.1,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.03,
                        1
                )
        ));

        context.register(StonewallFeatureWorldGen.PRISMARINE_GEODE, new ConfiguredFeature<>(
                Feature.GEODE,
                new GeodeConfiguration(
                        new GeodeBlockSettings(
                                BlockStateProvider.simple(Blocks.CAVE_AIR),
                                BlockStateProvider.simple(SWBlocks.PRISMARINE_CRYSTAL_BLOCK.defaultBlockState()),
                                BlockStateProvider.simple(SWBlocks.BUDDING_PRISMARINE_CRYSTAL.defaultBlockState()),
                                BlockStateProvider.simple(Blocks.CALCITE.defaultBlockState()),
                                BlockStateProvider.simple(Blocks.SMOOTH_BASALT.defaultBlockState()),
                                List.of(
                                        SWBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                        SWBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                        SWBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                        SWBlocks.PRISMARINE_CRYSTAL_CLUSTER.defaultBlockState()
                                ),
                                BlockTags.FEATURES_CANNOT_REPLACE,
                                BlockTags.GEODE_INVALID_BLOCKS
                        ),
                        new GeodeLayerSettings(
                                1.4,
                                2.0,
                                2.8,
                                3.9
                        ),
                        new GeodeCrackSettings(
                                0.2,
                                3.0,
                                2
                        ),
                        0.9,
                        0.04,
                        true,
                        UniformInt.of(3, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.04,
                        1
                )
        ));
        context.register(StonewallFeatureWorldGen.EXPOSED_PRISMARINE_GEODE, new ConfiguredFeature<>(
                Feature.GEODE,
                new GeodeConfiguration(
                        new GeodeBlockSettings(
                                BlockStateProvider.simple(Blocks.WATER),
                                new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(Blocks.PRISMARINE.defaultBlockState())
                                        .add(SWBlocks.PRISMARINE_CRYSTAL_BLOCK.defaultBlockState())
                                        .build()
                                ),
                                BlockStateProvider.simple(SWBlocks.BUDDING_PRISMARINE_CRYSTAL.defaultBlockState()),
                                BlockStateProvider.simple(Blocks.CALCITE),
                                BlockStateProvider.simple(Blocks.SMOOTH_BASALT),
                                List.of(
                                        SWBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                        SWBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                        SWBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                        SWBlocks.PRISMARINE_CRYSTAL_CLUSTER.defaultBlockState()
                                ),
                                SWBlockTags.EXPOSED_PRISMARINE_GEODE_CANNOT_REPLACE,
                                BlockTags.GEODE_INVALID_BLOCKS
                        ),
                        new GeodeLayerSettings(
                                1.8,
                                2.3,
                                3.1,
                                3.9
                        ),
                        new GeodeCrackSettings(
                                0.0,
                                3.0,
                                2
                        ),
                        0.9,
                        0.08,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.03,
                        1
                )
        ));
    }

    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        context.register(StonewallFeatureWorldGen.MALACHITE_ORE_PLACED_OVERWORLD,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.MALACHITE_ORE),
                        List.of(
                                CountPlacement.of(ConstantInt.of(15)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.triangle(VerticalAnchor.absolute(-25), VerticalAnchor.absolute(25)),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.MALACHITE_ORE_DRIPSTONE_CAVE),
                        List.of(
                                CountPlacement.of(ConstantInt.of(20)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
                                BiomeFilter.biome()
                        )
                )
        );

        context.register(StonewallFeatureWorldGen.CALCITE_MALACHITE_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.CALCITE_MALACHITE_VEINS),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 3)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.absolute(-10), VerticalAnchor.top()),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.CALCITE_COAL_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.CALCITE_COAL_VEINS),
                        List.of(
                                CountPlacement.of(UniformInt.of(1, 3)),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                RandomOffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                RandomOffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                RandomOffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                BlockPredicateFilter.forPredicate(BlockPredicate.insideWorld(new Vec3i(0, 0, 0))),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.DRIPSTONE_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.DRIPSTONE_VEINS),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 4)),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                RandomOffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                BlockPredicateFilter.forPredicate(BlockPredicate.insideWorld(new Vec3i(0, 0, 0))),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.STONE_VARIANTS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.STONE_VARIANTS),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.CAVE_DIRT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.CAVE_DIRT),
                        List.of(
                                CountPlacement.of(UniformInt.of(1, 4)),
                                RarityFilter.onAverageOnceEvery(4),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.CAVE_GRAVEL_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.CAVE_GRAVEL),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 18)),
                                RarityFilter.onAverageOnceEvery(5),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.CAVE_MUD_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.CAVE_MUD),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 6)),
                                RarityFilter.onAverageOnceEvery(9),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.CAVE_COARSE_DIRT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.CAVE_COARSE_DIRT),
                        List.of(
                                CountPlacement.of(UniformInt.of(1, 12)),
                                RarityFilter.onAverageOnceEvery(6),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.MOSSY_STONES_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.MOSSY_STONES),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 4)),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                RandomOffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                BlockPredicateFilter.forPredicate(BlockPredicate.insideWorld(new Vec3i(0, 0, 0))),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.MOSSY_STONES_LUSH_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.MOSSY_STONES),
                        List.of(
                                NoiseBasedCountPlacement.of(5, 2, 0.1),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
                                EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.matchesTag(SWBlockTags.STONES_OVERWORLD),
                                        BlockPredicate.insideWorld(new Vec3i(0, 0, 0)), 32),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.STONY_CLIFFS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.STONY_CLIFFS),
                        List.of(
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.PACKED_SNOW_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.PACKED_SNOW),
                        List.of(
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.CITRINE_GEODE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.CITRINE_GEODE),
                        List.of(
                                RarityFilter.onAverageOnceEvery(16),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(40)),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.EMERALD_GEODE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.EMERALD_GEODE),
                        List.of(
                                RarityFilter.onAverageOnceEvery(20),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(40)),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.PRISMARINE_GEODE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.PRISMARINE_GEODE),
                        List.of(
                                RarityFilter.onAverageOnceEvery(20),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(10)),
                                BlockPredicateFilter.forPredicate(
                                        BlockPredicate.solid(new Vec3i(0, 15, 0))
                                ),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.EXPOSED_PRISMARINE_GEODE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.EXPOSED_PRISMARINE_GEODE),
                        List.of(
                                RarityFilter.onAverageOnceEvery(16),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                EnvironmentScanPlacement.scanningFor(
                                        Direction.DOWN,
                                        BlockPredicate.not(
                                                BlockPredicate.matchesTag(BlockTags.GEODE_INVALID_BLOCKS)
                                        ), 16
                                        ),
                                RandomOffsetPlacement.vertical(UniformInt.of(-8, 8)),
                                BlockPredicateFilter.forPredicate(
                                        BlockPredicate.not(
                                                BlockPredicate.matchesTag(new Vec3i(0, 15, 0), BlockTags.AIR)
                                        )
                                ),
                                BiomeFilter.biome()
                        )
                )
        );
    }
}
