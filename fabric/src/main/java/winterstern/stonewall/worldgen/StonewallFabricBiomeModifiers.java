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
import winterstern.stonewall.config.ConfigAccess;
import winterstern.stonewall.init.registry.ModBiomeTags;

public final class StonewallFabricBiomeModifiers { // Modifies Biomes so that they place the specified features
    private StonewallFabricBiomeModifiers() {
    }

    public static void load() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModFeatureWorldGen.MALACHITE_ORE_PLACED_OVERWORLD
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(ModBiomeTags.GENERATES_DRIPSTONE_MALACHITE),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModFeatureWorldGen.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE
        );
        if (ConfigAccess.generateCustomOreVeins()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.CALCITE_MALACHITE_VEINS_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.CALCITE_COAL_VEINS_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_DRIPSTONE_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.DRIPSTONE_VEINS_PLACED
            );
        }
        if (ConfigAccess.customStoneGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.GRANITE_INTRUSION_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.DIORITE_INTRUSION_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.ANDESITE_DEPOSIT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.TUFF_DEPOSIT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.BASALT_DEPOSIT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.DRIPSTONE_DEPOSIT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    ModFeatureWorldGen.CALCITE_DEPOSIT_PLACED
            );
        }
        if (ConfigAccess.customCaveFloorGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_CAVE_DIRT),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    ModFeatureWorldGen.CAVE_DIRT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_CAVE_GRAVEL),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    ModFeatureWorldGen.CAVE_GRAVEL_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_CAVE_MUD),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    ModFeatureWorldGen.CAVE_MUD_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_CAVE_COARSE_DIRT),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    ModFeatureWorldGen.CAVE_COARSE_DIRT_PLACED
            );
        }
        if (ConfigAccess.mossyStoneGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_MOSSY_STONES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    ModFeatureWorldGen.MOSSY_STONES_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(ModBiomeTags.GENERATES_LUSH_MOSSY_STONES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    ModFeatureWorldGen.MOSSY_STONES_LUSH_PLACED
            );
        }
        if (ConfigAccess.stonyCliffs()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.foundInOverworld(),
                    GenerationStep.Decoration.RAW_GENERATION,
                    ModFeatureWorldGen.STONY_CLIFFS_PLACED
            );
        }
        if (ConfigAccess.disableVanillaStoneBlobs()) {
            BiomeModifications.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "remove_vanilla_stone_blobs"))
                    .add(ModificationPhase.REMOVALS,
                            BiomeSelectors.foundInOverworld(),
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
        if (ConfigAccess.disableVanillaDirtBlobs()) {
            BiomeModifications.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "remove_vanilla_dirt_blobs"))
                    .add(ModificationPhase.REMOVALS,
                            BiomeSelectors.foundInOverworld(),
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
