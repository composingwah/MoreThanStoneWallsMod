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
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import winterstern.stonewall.StonewallNeoForge;
import winterstern.stonewall.init.registry.ModBiomeTags;
import winterstern.stonewall.init.registry.ModBlockTags;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.worldgen.*;

import java.util.List;

public final class StonewallFeatureProvider {
    private StonewallFeatureProvider() {
    }

    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, int minY, int maxY, float stretchFactorXZ, float stretchFactorY,
                                                        float minRichness, float maxRichness, float threshold, float rawOreChance) {
        return new SmallNoiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, verticalStretch, minY, maxY, stretchFactorXZ, stretchFactorY, minRichness, maxRichness, threshold, rawOreChance);
    }

    public static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        List<OreConfiguration.TargetBlockState> malachiteList = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES),
                        ModBlocks.MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES),
                        ModBlocks.DEEPSLATE_MALACHITE_ORE.block().get().defaultBlockState()));

        context.register(ModFeatureWorldGen.MALACHITE_ORE,
                new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(malachiteList, 11)));
        context.register(ModFeatureWorldGen.MALACHITE_ORE_DRIPSTONE_CAVE,
                new ConfiguredFeature<>(Feature.SCATTERED_ORE, new OreConfiguration(malachiteList, 25)));

        HolderLookup.RegistryLookup<Block> blocks = (HolderLookup.RegistryLookup<Block>) context.lookup(Registries.BLOCK);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

        context.register(ModFeatureWorldGen.CALCITE_MALACHITE_VEINS, new ConfiguredFeature<>(
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        ModBlocks.CALCITE_MALACHITE_ORE.defaultBlockState(),
                        ModBlocks.CALCITE_GOLD_ORE.defaultBlockState(),
                        Blocks.CALCITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                        biomes.getOrThrow(ModBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                        14, 25, -10, 320, 4F, 15F,
                        0.0F, 0.2F, 0.2F, 0.3F
                )
        ));
        context.register(ModFeatureWorldGen.CALCITE_COAL_VEINS, new ConfiguredFeature<>(
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        Blocks.CALCITE.defaultBlockState(),
                        ModBlocks.CALCITE_COAL_ORE.defaultBlockState(),
                        Blocks.CALCITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                        biomes.getOrThrow(ModBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                        16, 15, 20, 320, 16F, 2F,
                        0.0F, 0.9F, 0.25F, 0.4F
                )
        ));
        context.register(ModFeatureWorldGen.DRIPSTONE_VEINS, new ConfiguredFeature<>(
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        ModBlocks.DRIPSTONE_COPPER_ORE.defaultBlockState(),
                        ModBlocks.DRIPSTONE_IRON_ORE.defaultBlockState(),
                        Blocks.DRIPSTONE_BLOCK.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                        biomes.getOrThrow(ModBiomeTags.GENERATES_DRIPSTONE_VEINS),
                        13, 12, -5, 320, 6F, 3F,
                        0.1F, 0.5F, 0.3F, 0.9F
                )
        ));
        context.register(ModFeatureWorldGen.GRANITE_INTRUSION, new ConfiguredFeature<>(
           StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new CustomStoneGenerationConfig(
                        Blocks.GRANITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        10, -15, 319,
                        0.3F, 0.4F, 7, 12, 12
                )
        ));
        context.register(ModFeatureWorldGen.DIORITE_INTRUSION, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new CustomStoneGenerationConfig(
                        Blocks.DIORITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        20, -15, 319,
                        0.3F, 0.4F, 6, 4, 10
                )
        ));
        context.register(ModFeatureWorldGen.ANDESITE_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new CustomStoneGenerationConfig(
                        Blocks.ANDESITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        30, -15, 319,
                        0.4F, 0.3F, 7, 12, 2.5F
                )
        ));
        context.register(ModFeatureWorldGen.TUFF_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new CustomStoneGenerationConfig(
                        Blocks.TUFF.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        40, -63, 25,
                        0.5F, 0.32F, 6, 16, 1.6F
                )
        ));
        context.register(ModFeatureWorldGen.BASALT_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new CustomStoneGenerationConfig(
                        Blocks.SMOOTH_BASALT.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        50, -15, 90,
                        0.15F, 0.1F, 10, 14, 1.5F
                )
        ));
        context.register(ModFeatureWorldGen.DRIPSTONE_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new CustomStoneGenerationConfig(
                        Blocks.DRIPSTONE_BLOCK.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        60, 16, 160,
                        0.15F, 0.1F, 4, 8, 1.5F
                )
        ));
        context.register(ModFeatureWorldGen.CALCITE_DEPOSIT, new ConfiguredFeature<>(
                StonewallNeoForge.CUSTOM_STONE_GENERATION_FEATURE.get(),
                new CustomStoneGenerationConfig(
                        Blocks.SMOOTH_BASALT.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        70, -30, 319,
                        0.08F, 0.6F, 10, 15, 2
                )
        ));
        context.register(ModFeatureWorldGen.CAVE_DIRT, new ConfiguredFeature<>(
                StonewallNeoForge.CAVE_FLOOR_FEATURE.get(),
                new CaveFloorGenerationConfig(
                        Blocks.DIRT.defaultBlockState(),
                        blocks.getOrThrow(ModBlockTags.STONES_OVERWORLD),
                        UniformInt.of(3, 12),
                        16,
                        320,
                        0.05F
                )
        ));
        context.register(ModFeatureWorldGen.CAVE_GRAVEL, new ConfiguredFeature<>(
                StonewallNeoForge.CAVE_FLOOR_FEATURE.get(),
                new CaveFloorGenerationConfig(
                        Blocks.GRAVEL.defaultBlockState(),
                        blocks.getOrThrow(ModBlockTags.STONES_OVERWORLD),
                        UniformInt.of(2, 14),
                        -63,
                        320,
                        0.4F
                )
        ));
        context.register(ModFeatureWorldGen.CAVE_MUD, new ConfiguredFeature<>(
                StonewallNeoForge.CAVE_FLOOR_FEATURE.get(),
                new CaveFloorGenerationConfig(
                        Blocks.MUD.defaultBlockState(),
                        blocks.getOrThrow(ModBlockTags.STONES_OVERWORLD),
                        UniformInt.of(3, 12),
                        0,
                        320,
                        0.1F
                )
        ));
        context.register(ModFeatureWorldGen.CAVE_COARSE_DIRT, new ConfiguredFeature<>(
                StonewallNeoForge.CAVE_FLOOR_FEATURE.get(),
                new CaveFloorGenerationConfig(
                        Blocks.COARSE_DIRT.defaultBlockState(),
                        blocks.getOrThrow(ModBlockTags.STONES_OVERWORLD),
                        UniformInt.of(2, 10),
                        16,
                        320,
                        0.15F
                )
        ));
        context.register(ModFeatureWorldGen.MOSSY_STONES, new ConfiguredFeature<>(
                StonewallNeoForge.MOSSY_STONES_FEATURE.get(),
                new MossyStoneGenerationConfig(
                        10, 0.7F
                )
        ));
        context.register(ModFeatureWorldGen.STONY_CLIFFS, new ConfiguredFeature<>(
                StonewallNeoForge.STONY_CLIFFS_FEATURE.get(),
                new BetterCliffFacesConfig(
                        Blocks.STONE.defaultBlockState(),
                        Blocks.STONE.defaultBlockState(),
                        blocks.getOrThrow(ModBlockTags.STONY_CLIFFS_REPLACEABLE),
                        biomes.getOrThrow(ModBiomeTags.STONY_CLIFFS_WHITELIST),
                        biomes.getOrThrow(ModBiomeTags.STONY_CLIFFS_BLACKLIST)
                )
        ));
    }

    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        context.register(ModFeatureWorldGen.MALACHITE_ORE_PLACED_OVERWORLD,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.MALACHITE_ORE),
                        List.of(
                                CountPlacement.of(ConstantInt.of(15)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.triangle(VerticalAnchor.absolute(-25), VerticalAnchor.absolute(25)),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.MALACHITE_ORE_DRIPSTONE_CAVE),
                        List.of(
                                CountPlacement.of(ConstantInt.of(20)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
                                BiomeFilter.biome()
                        )
                )
        );

        context.register(ModFeatureWorldGen.CALCITE_MALACHITE_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.CALCITE_MALACHITE_VEINS),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 3)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(35), VerticalAnchor.top()),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.CALCITE_COAL_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.CALCITE_COAL_VEINS),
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
        context.register(ModFeatureWorldGen.DRIPSTONE_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.DRIPSTONE_VEINS),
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
        context.register(ModFeatureWorldGen.GRANITE_INTRUSION_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.GRANITE_INTRUSION),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.DIORITE_INTRUSION_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.DIORITE_INTRUSION),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.ANDESITE_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.ANDESITE_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.TUFF_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.TUFF_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.BASALT_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.BASALT_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.DRIPSTONE_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.DRIPSTONE_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.CALCITE_DEPOSIT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.CALCITE_DEPOSIT),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.CAVE_DIRT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.CAVE_DIRT),
                        List.of(
                                CountPlacement.of(UniformInt.of(1, 4)),
                                RarityFilter.onAverageOnceEvery(4),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.CAVE_GRAVEL_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.CAVE_GRAVEL),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 18)),
                                RarityFilter.onAverageOnceEvery(5),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.CAVE_MUD_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.CAVE_MUD),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 6)),
                                RarityFilter.onAverageOnceEvery(9),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.CAVE_COARSE_DIRT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.CAVE_COARSE_DIRT),
                        List.of(
                                CountPlacement.of(UniformInt.of(1, 12)),
                                RarityFilter.onAverageOnceEvery(6),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.MOSSY_STONES_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.MOSSY_STONES),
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
        context.register(ModFeatureWorldGen.MOSSY_STONES_LUSH_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.MOSSY_STONES),
                        List.of(
                                NoiseBasedCountPlacement.of(5, 2, 0.1),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
                                EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.matchesTag(ModBlockTags.STONES_OVERWORLD),
                                        BlockPredicate.insideWorld(new Vec3i(0, 0, 0)), 32),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(ModFeatureWorldGen.STONY_CLIFFS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModFeatureWorldGen.STONY_CLIFFS),
                        List.of(
                                HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                                BiomeFilter.biome()
                        )
                )
        );
    }
}
