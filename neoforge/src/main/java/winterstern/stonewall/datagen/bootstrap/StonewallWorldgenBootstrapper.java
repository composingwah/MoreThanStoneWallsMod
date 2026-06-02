package winterstern.stonewall.datagen.bootstrap;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import winterstern.stonewall.init.registry.ModBlockTags;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.worldgen.ModWorldGen;

import java.util.List;

public final class StonewallWorldgenBootstrapper {
    private StonewallWorldgenBootstrapper() {
    }

    public static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        context.register(ModWorldGen.MALACHITE_ORE,
                new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(List.of(
                        OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), ModBlocks.MALACHITE_ORE.block().get().defaultBlockState()),
                        OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES), ModBlocks.DEEPSLATE_MALACHITE_ORE.block().get().defaultBlockState()),
                        OreConfiguration.target(new TagMatchTest(ModBlockTags.DRIPSTONE_ORE_REPLACEABLE), ModBlocks.DRIPSTONE_MALACHITE_ORE.block().get().defaultBlockState())
                ), 11)));
        context.register(ModWorldGen.MALACHITE_ORE_DRIPSTONE_CAVE,
                new ConfiguredFeature<>(Feature.SCATTERED_ORE, new OreConfiguration(List.of(
                        OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), ModBlocks.MALACHITE_ORE.block().get().defaultBlockState()),
                        OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES), ModBlocks.DEEPSLATE_MALACHITE_ORE.block().get().defaultBlockState()),
                        OreConfiguration.target(new TagMatchTest(ModBlockTags.DRIPSTONE_ORE_REPLACEABLE), ModBlocks.DRIPSTONE_MALACHITE_ORE.block().get().defaultBlockState())
                ), 25)));
        context.register(ModWorldGen.MALACHITE_ORE_SWAMPS,
                new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(List.of(
                        OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), ModBlocks.MALACHITE_ORE.block().get().defaultBlockState()),
                        OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES), ModBlocks.DEEPSLATE_MALACHITE_ORE.block().get().defaultBlockState()),
                        OreConfiguration.target(new TagMatchTest(ModBlockTags.DRIPSTONE_ORE_REPLACEABLE), ModBlocks.DRIPSTONE_MALACHITE_ORE.block().get().defaultBlockState())
                ), 12)));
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
                                CountPlacement.of(ConstantInt.of(50)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
                                BiomeFilter.biome()
                        )));
        context.register(ModWorldGen.MALACHITE_ORE_PLACED_SWAMPS,
                new PlacedFeature(configuredFeatures.getOrThrow(ModWorldGen.MALACHITE_ORE_SWAMPS),
                        List.of(
                                CountPlacement.of(ConstantInt.of(30)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.absolute(20), VerticalAnchor.absolute(80)),
                                BiomeFilter.biome()
                        )));
    }
}
