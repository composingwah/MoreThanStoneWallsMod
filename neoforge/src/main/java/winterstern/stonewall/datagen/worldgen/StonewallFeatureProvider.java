package winterstern.stonewall.datagen.worldgen;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Vec3i;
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
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import winterstern.stonewall.StonewallNeoForge;
import winterstern.stonewall.init.registry.ModBiomeTags;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.worldgen.ModFeatureWorldGen;
import winterstern.stonewall.worldgen.SmallNoiseVeinConfig;

import java.util.List;

public final class StonewallFeatureProvider {
    private StonewallFeatureProvider() {
    }

    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, int minY, int maxY, float stretchFactorXZ, float stretchFactorY,
                                                        float minRichness, float maxRichness, float threshold, float rawOreChance) {
        return new SmallNoiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, verticalStretch, minY, maxY, stretchFactorXZ, stretchFactorY, minRichness, maxRichness, threshold, rawOreChance);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, float stretchFactorXZ, float stretchFactorY,
                                                        float minRichness, float maxRichness, float threshold, float rawOreChance) {
        return noiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, verticalStretch, -63, 320, stretchFactorXZ, stretchFactorY, minRichness, maxRichness, threshold, rawOreChance);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, float stretchFactorXZ, float stretchFactorY,
                                                        float minRichness, float maxRichness, float threshold, float rawOreChance) {
        return noiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, radius, stretchFactorXZ, stretchFactorY, minRichness, maxRichness, threshold, rawOreChance);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, float stretchFactorXZ, float stretchFactorY, float threshold, float rawOreChance) {
        return noiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, radius, stretchFactorXZ, stretchFactorY, 0.1F, 0.3F, threshold, rawOreChance);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, int minY, int maxY, float stretchFactorXZ, float stretchFactorY,
                                                        float minRichness, float maxRichness, float threshold) {
        return noiseVeinConfig(ore, ore, filler, replaceable, biomes, radius, verticalStretch, minY, maxY, stretchFactorXZ, stretchFactorY, minRichness, maxRichness, threshold, 0);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, float stretchFactorXZ, float stretchFactorY,
                                                        float minRichness, float maxRichness, float threshold) {
        return noiseVeinConfig(ore, ore, filler, replaceable, biomes, radius, verticalStretch, stretchFactorXZ, stretchFactorY, minRichness, maxRichness, threshold, 0);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, float stretchFactorXZ, float stretchFactorY,
                                                        float minRichness, float maxRichness, float threshold) {
        return noiseVeinConfig(ore, ore, filler, replaceable, biomes, radius, stretchFactorXZ, stretchFactorY, minRichness, maxRichness, threshold, 0);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, float stretchFactorXZ, float stretchFactorY, float threshold) {
        return noiseVeinConfig(ore, ore, filler, replaceable, biomes, radius, stretchFactorXZ, stretchFactorY, threshold, 0);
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
    }
}
