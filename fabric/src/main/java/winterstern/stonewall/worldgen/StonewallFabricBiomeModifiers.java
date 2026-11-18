package winterstern.stonewall.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModificationContext;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import winterstern.stonewall.Constants;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.SWBiomeTags;

public final class StonewallFabricBiomeModifiers { // Modifies Biomes so that they place the specified features
    private StonewallFabricBiomeModifiers() {
    }

    public static void load() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                StonewallFeatureWorldGen.MALACHITE_ORE_PLACED_OVERWORLD
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(SWBiomeTags.GENERATES_DRIPSTONE_MALACHITE),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                StonewallFeatureWorldGen.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE
        );
        if (SWConfigAccess.generateCustomOreVeins()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.CALCITE_MALACHITE_VEINS_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.CALCITE_COAL_VEINS_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_DRIPSTONE_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.DRIPSTONE_VEINS_PLACED
            );
        }
        if (SWConfigAccess.customStoneGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.GRANITE_INTRUSION_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.DIORITE_INTRUSION_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.ANDESITE_DEPOSIT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.TUFF_DEPOSIT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.BASALT_DEPOSIT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.DRIPSTONE_DEPOSIT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    StonewallFeatureWorldGen.CALCITE_DEPOSIT_PLACED
            );
        }
        if (SWConfigAccess.customCaveFloorGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_CAVE_DIRT),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    StonewallFeatureWorldGen.CAVE_DIRT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_CAVE_GRAVEL),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    StonewallFeatureWorldGen.CAVE_GRAVEL_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_CAVE_MUD),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    StonewallFeatureWorldGen.CAVE_MUD_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_CAVE_COARSE_DIRT),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    StonewallFeatureWorldGen.CAVE_COARSE_DIRT_PLACED
            );
        }
        if (SWConfigAccess.mossyStoneGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_MOSSY_STONES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    StonewallFeatureWorldGen.MOSSY_STONES_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.GENERATES_LUSH_MOSSY_STONES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    StonewallFeatureWorldGen.MOSSY_STONES_LUSH_PLACED
            );
        }
        if (SWConfigAccess.stonyCliffs()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.OVERWORLD_BIOMES),
                    GenerationStep.Decoration.RAW_GENERATION,
                    StonewallFeatureWorldGen.STONY_CLIFFS_PLACED
            );
        }
        if (SWConfigAccess.packedSnowGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(SWBiomeTags.OVERWORLD_BIOMES),
                    GenerationStep.Decoration.RAW_GENERATION,
                    StonewallFeatureWorldGen.PACKED_SNOW_PLACED
            );
        }
        if (SWConfigAccess.disableVanillaStoneBlobs()) {
            BiomeModifications.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "remove_vanilla_stone_blobs"))
                    .add(ModificationPhase.REMOVALS,
                            BiomeSelectors.tag(SWBiomeTags.OVERWORLD_BIOMES),
                            context -> {
                                BiomeModificationContext.GenerationSettingsContext genSettings = context.getGenerationSettings();
                                GenerationStep.Decoration step = GenerationStep.Decoration.UNDERGROUND_ORES;

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_granite_upper")));
                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_granite_lower")));

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_diorite_upper")));
                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_diorite_lower")));

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_andesite_upper")));
                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_andesite_lower")));

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_tuff")));
                            }
                    );
        }
        if (SWConfigAccess.disableVanillaDirtBlobs()) {
            BiomeModifications.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "remove_vanilla_dirt_blobs"))
                    .add(ModificationPhase.REMOVALS,
                            BiomeSelectors.tag(SWBiomeTags.OVERWORLD_BIOMES),
                            context -> {
                                BiomeModificationContext.GenerationSettingsContext genSettings = context.getGenerationSettings();
                                GenerationStep.Decoration step = GenerationStep.Decoration.UNDERGROUND_ORES;

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_gravel")));
                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_dirt")));
                            }
                    );
        }
    }
}
