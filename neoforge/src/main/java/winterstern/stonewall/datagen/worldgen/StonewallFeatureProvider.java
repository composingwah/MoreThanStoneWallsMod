package winterstern.stonewall.datagen.worldgen;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import winterstern.stonewall.StonewallNeoForge;
import winterstern.stonewall.init.registry.ModBiomeTags;
import winterstern.stonewall.init.registry.ModBlockTags;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.worldgen.ModWorldGen;
import winterstern.stonewall.worldgen.SmallNoiseVeinConfig;

import java.util.List;

public final class StonewallFeatureProvider {
    private StonewallFeatureProvider() {
    }

    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, int minY, int maxY, float squishFactorXZ, float squishFactorY,
                                                        float minRichness, float maxRichness, float threshold, float rawOreChance) {
        return new SmallNoiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, verticalStretch, minY, maxY, squishFactorXZ, squishFactorY, minRichness, maxRichness, threshold, rawOreChance);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, float squishFactorXZ, float squishFactorY,
                                                        float minRichness, float maxRichness, float threshold, float rawOreChance) {
        return noiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, verticalStretch, -63, 320, squishFactorXZ, squishFactorY, minRichness, maxRichness, threshold, rawOreChance);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, float squishFactorXZ, float squishFactorY,
                                                        float minRichness, float maxRichness, float threshold, float rawOreChance) {
        return noiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, radius, squishFactorXZ, squishFactorY, minRichness, maxRichness, threshold, rawOreChance);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState rawOre, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, float squishFactorXZ, float squishFactorY, float threshold, float rawOreChance) {
        return noiseVeinConfig(ore, rawOre, filler, replaceable, biomes, radius, radius, squishFactorXZ, squishFactorY, 0.1F, 0.3F, threshold, rawOreChance);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, int minY, int maxY, float squishFactorXZ, float squishFactorY,
                                                        float minRichness, float maxRichness, float threshold) {
        return noiseVeinConfig(ore, ore, filler, replaceable, biomes, radius, verticalStretch, minY, maxY, squishFactorXZ, squishFactorY, minRichness, maxRichness, threshold, 0);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, int verticalStretch, float squishFactorXZ, float squishFactorY,
                                                        float minRichness, float maxRichness, float threshold) {
        return noiseVeinConfig(ore, ore, filler, replaceable, biomes, radius, verticalStretch, squishFactorXZ, squishFactorY, minRichness, maxRichness, threshold, 0);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, float squishFactorXZ, float squishFactorY,
                                                        float minRichness, float maxRichness, float threshold) {
        return noiseVeinConfig(ore, ore, filler, replaceable, biomes, radius, squishFactorXZ, squishFactorY, minRichness, maxRichness, threshold, 0);
    }
    private static SmallNoiseVeinConfig noiseVeinConfig(BlockState ore, BlockState filler, HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                                        int radius, float squishFactorXZ, float squishFactorY, float threshold) {
        return noiseVeinConfig(ore, ore, filler, replaceable, biomes, radius, squishFactorXZ, squishFactorY, threshold, 0);
    }

    public static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        List<OreConfiguration.TargetBlockState> malachiteList = List.of(
                OreConfiguration.target(new TagMatchTest(ModBlockTags.TUFF_ORE_REPLACEABLE), ModBlocks.TUFF_MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(ModBlockTags.GRANITE_ORE_REPLACEABLE), ModBlocks.GRANITE_MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(ModBlockTags.DIORITE_ORE_REPLACEABLE), ModBlocks.DIORITE_MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(ModBlockTags.ANDESITE_ORE_REPLACEABLE), ModBlocks.ANDESITE_MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(ModBlockTags.DRIPSTONE_ORE_REPLACEABLE), ModBlocks.DRIPSTONE_MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(ModBlockTags.CALCITE_ORE_REPLACEABLE), ModBlocks.CALCITE_MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), ModBlocks.MALACHITE_ORE.block().get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES), ModBlocks.DEEPSLATE_MALACHITE_ORE.block().get().defaultBlockState()));

        context.register(ModWorldGen.MALACHITE_ORE,
                new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(malachiteList, 11)));
        context.register(ModWorldGen.MALACHITE_ORE_DRIPSTONE_CAVE,
                new ConfiguredFeature<>(Feature.SCATTERED_ORE, new OreConfiguration(malachiteList, 25)));

        HolderLookup.RegistryLookup<Block> blocks = (HolderLookup.RegistryLookup<Block>) context.lookup(Registries.BLOCK);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

        HolderSet<Biome> defaultSet = biomes.getOrThrow(BiomeTags.IS_OVERWORLD);

        context.register(ModWorldGen.CALCITE_MALACHITE_VEINS, new ConfiguredFeature<>(
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        ModBlocks.CALCITE_MALACHITE_ORE.defaultBlockState(),
                        ModBlocks.CALCITE_GOLD_ORE.defaultBlockState(),
                        Blocks.CALCITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                        biomes.getOrThrow(ModBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                        14, 40, -10, 320, 0.02F, 0.01F,
                        0.0F, 0.2F, 0.10F, 0.1F
                )
        ));
        context.register(ModWorldGen.CALCITE_COAL_VEINS, new ConfiguredFeature<>(
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        Blocks.CALCITE.defaultBlockState(),
                        ModBlocks.CALCITE_COAL_ORE.defaultBlockState(),
                        Blocks.CALCITE.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                        biomes.getOrThrow(ModBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                        15, 40, 20, 320, 0.04F, 0.8F,
                        0.0F, 0.4F, 0.12F, 0.1F
                )
        ));
        context.register(ModWorldGen.DRIPSTONE_VEINS, new ConfiguredFeature<>(
                StonewallNeoForge.NOISE_VEIN_FEATURE.get(),
                noiseVeinConfig(
                        ModBlocks.DRIPSTONE_COPPER_ORE.defaultBlockState(),
                        ModBlocks.DRIPSTONE_IRON_ORE.defaultBlockState(),
                        Blocks.DRIPSTONE_BLOCK.defaultBlockState(),
                        blocks.getOrThrow(BlockTags.BASE_STONE_OVERWORLD),
                        biomes.getOrThrow(ModBiomeTags.GENERATES_DRIPSTONE_VEINS),
                        13, 40, -63, 320, 0.03F, 0.01F,
                        0.1F, 0.4F, 0.15F, 0.4F
                )
        ));
    }

    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        context.register(ModWorldGen.MALACHITE_ORE_PLACED_OVERWORLD,
                new PlacedFeature(configuredFeatures.getOrThrow(ModWorldGen.MALACHITE_ORE),
                        List.of(
                                CountPlacement.of(ConstantInt.of(15)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.triangle(VerticalAnchor.absolute(-25), VerticalAnchor.absolute(25)),
                                BiomeFilter.biome()
                        )));
        context.register(ModWorldGen.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE,
                new PlacedFeature(configuredFeatures.getOrThrow(ModWorldGen.MALACHITE_ORE_DRIPSTONE_CAVE),
                        List.of(
                                CountPlacement.of(ConstantInt.of(20)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
                                BiomeFilter.biome()
                        )));

        context.register(ModWorldGen.CALCITE_MALACHITE_VEINS_PLACED, new PlacedFeature(
                configuredFeatures.getOrThrow(ModWorldGen.CALCITE_MALACHITE_VEINS),
                List.of(
                        NoiseBasedCountPlacement.of(10, 150, 0.6),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.triangle(VerticalAnchor.absolute(-10), VerticalAnchor.absolute(220)),
                        BiomeFilter.biome()
                )
        ));
        context.register(ModWorldGen.CALCITE_COAL_VEINS_PLACED, new PlacedFeature(
                configuredFeatures.getOrThrow(ModWorldGen.CALCITE_COAL_VEINS),
                List.of(
                        NoiseBasedCountPlacement.of(6, 50, 0.7),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.triangle(VerticalAnchor.absolute(-20), VerticalAnchor.absolute(220)),
                        BiomeFilter.biome()
                )
        ));
        context.register(ModWorldGen.DRIPSTONE_VEINS_PLACED, new PlacedFeature(
                configuredFeatures.getOrThrow(ModWorldGen.DRIPSTONE_VEINS),
                List.of(
                        NoiseBasedCountPlacement.of(10, 40, 0.5),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.triangle(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(100)),
                        BiomeFilter.biome()
                )
        ));
    }
}
