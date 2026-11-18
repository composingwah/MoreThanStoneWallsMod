package winterstern.stonewall.datagen.worldgen;

import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import winterstern.stonewall.StonewallNeoForge;
import winterstern.stonewall.init.registry.SWBiomeTags;
import winterstern.stonewall.init.registry.SWBlockTags;
import winterstern.stonewall.init.registry.SWBlocks;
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
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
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
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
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
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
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
        context.register(StonewallFeatureWorldGen.GRANITE_INTRUSION, new ConfiguredFeature<>(
           StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new SWCustomStoneGenerationConfig(
                        Blocks.GRANITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        10, -15, 319,
                        0.3F, 0.4F, 7, 15, 14
                )
        ));
        context.register(StonewallFeatureWorldGen.DIORITE_INTRUSION, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new SWCustomStoneGenerationConfig(
                        Blocks.DIORITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        20, -15, 319,
                        0.3F, 0.4F, 6, 8, 10
                )
        ));
        context.register(StonewallFeatureWorldGen.ANDESITE_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new SWCustomStoneGenerationConfig(
                        Blocks.ANDESITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        30, -15, 319,
                        0.4F, 0.3F, 7, 14, 3
                )
        ));
        context.register(StonewallFeatureWorldGen.TUFF_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new SWCustomStoneGenerationConfig(
                        Blocks.TUFF.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        40, -63, 25,
                        0.5F, 0.32F, 6, 16, 1.6F
                )
        ));
        context.register(StonewallFeatureWorldGen.BASALT_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new SWCustomStoneGenerationConfig(
                        Blocks.SMOOTH_BASALT.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        50, -15, 90,
                        0.15F, 0.1F, 10, 14, 1.5F
                )
        ));
        context.register(StonewallFeatureWorldGen.DRIPSTONE_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new SWCustomStoneGenerationConfig(
                        Blocks.DRIPSTONE_BLOCK.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        60, 16, 160,
                        0.15F, 0.1F, 4, 10, 1.3F
                )
        ));
        context.register(StonewallFeatureWorldGen.CALCITE_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new SWCustomStoneGenerationConfig(
                        Blocks.SMOOTH_BASALT.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        70, -30, 319,
                        0.08F, 0.6F, 10, 15, 3
                )
        ));
        context.register(StonewallFeatureWorldGen.CAVE_DIRT, new ConfiguredFeature<>(
                StonewallNeoForge.CAVE_FLOOR_FEATURE.get(),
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
                StonewallNeoForge.CAVE_FLOOR_FEATURE.get(),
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
                StonewallNeoForge.CAVE_FLOOR_FEATURE.get(),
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
                StonewallNeoForge.CAVE_FLOOR_FEATURE.get(),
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
                StonewallNeoForge.MOSSY_STONES_FEATURE.get(),
                new SWMossyStoneGenerationConfig(
                        10, 0.7F
                )
        ));
        context.register(StonewallFeatureWorldGen.STONY_CLIFFS, new ConfiguredFeature<>(
                StonewallNeoForge.STONY_CLIFFS_FEATURE.get(),
                new SWBetterCliffFacesConfig(
                        Blocks.STONE.defaultBlockState(),
                        Blocks.STONE.defaultBlockState(),
                        blocks.getOrThrow(SWBlockTags.STONY_CLIFFS_REPLACEABLE),
                        biomes.getOrThrow(SWBiomeTags.STONY_CLIFFS_WHITELIST),
                        biomes.getOrThrow(SWBiomeTags.STONY_CLIFFS_BLACKLIST)
                )
        ));
        context.register(StonewallFeatureWorldGen.PACKED_SNOW, new ConfiguredFeature<>(
                StonewallNeoForge.PACKED_SNOW_FEATURE.get(),
                new NoneFeatureConfiguration()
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
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(35), VerticalAnchor.top()),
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
        context.register(StonewallFeatureWorldGen.GRANITE_INTRUSION_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.GRANITE_INTRUSION),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.DIORITE_INTRUSION_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.DIORITE_INTRUSION),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.ANDESITE_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.ANDESITE_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.TUFF_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.TUFF_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.BASALT_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.BASALT_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.DRIPSTONE_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.DRIPSTONE_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(StonewallFeatureWorldGen.CALCITE_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(StonewallFeatureWorldGen.CALCITE_DEPOSIT),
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
    }
}
