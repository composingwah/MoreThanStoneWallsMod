package winterstern.stonewall.datagen.worldgen;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import winterstern.stonewall.Constants;
import winterstern.stonewall.configConditions.*;
import winterstern.stonewall.init.registry.SWBiomeTags;
import winterstern.stonewall.worldgen.StonewallFeatureWorldGen;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public final class StonewallNeoForgeBiomeModifiers {
    // Modifies Biomes so that they generate the specified Features, done seperately for NeoForge (using Datagen) and Fabric

    private StonewallNeoForgeBiomeModifiers() {
    }

    private static final ResourceKey<BiomeModifier> MALACHITE_ORE_MODIFIER = biomeModifierKey("malachite_ore");
    private static final ResourceKey<BiomeModifier> MALACHITE_ORE_MODIFIER_DRIPSTONE_CAVE = biomeModifierKey("malachite_ore_dripstone_cave");

    private static final ResourceKey<BiomeModifier> CALCITE_MALACHITE_VEIN_MODIFIER = biomeModifierKey("calcite_malachite_vein");
    private static final ResourceKey<BiomeModifier> CALCITE_COAL_VEIN_MODIFIER = biomeModifierKey("calcite_coal_vein");
    private static final ResourceKey<BiomeModifier> DRIPSTONE_VEIN_MODIFIER = biomeModifierKey("dripstone_vein");

    private static final ResourceKey<BiomeModifier> STONE_CUSTOM_GENERATION = biomeModifierKey("stone_custom_generation");
    private static final ResourceKey<BiomeModifier> MOSSY_STONE_GENERATION = biomeModifierKey("mossy_stone_generation");
    private static final ResourceKey<BiomeModifier> LUSH_MOSSY_STONE_GENERATION = biomeModifierKey("lush_mossy_stone_generation");

    private static final ResourceKey<BiomeModifier> CAVE_DIRT_GENERATION = biomeModifierKey("cave_dirt_generation");
    private static final ResourceKey<BiomeModifier> CAVE_GRAVEL_GENERATION = biomeModifierKey("cave_gravel_generation");
    private static final ResourceKey<BiomeModifier> CAVE_MUD_GENERATION = biomeModifierKey("cave_mud_generation");
    private static final ResourceKey<BiomeModifier> CAVE_COARSE_DIRT_GENERATION = biomeModifierKey("cave_coarse_dirt_generation");

    private static final ResourceKey<BiomeModifier> STONY_CLIFFS_GENERATION = biomeModifierKey("stony_cliffs_generation");

    private static final ResourceKey<BiomeModifier> PACKED_SNOW_GENERATION = biomeModifierKey("packed_snow_generation");

    private static final ResourceKey<BiomeModifier> CITRINE_GEODE_GENERATION = biomeModifierKey("citrine_geode_generation");
    private static final ResourceKey<BiomeModifier> EMERALD_GEODE_GENERATION = biomeModifierKey("emerald_geode_generation");
    private static final ResourceKey<BiomeModifier> PRISMARINE_GEODE_GENERATION = biomeModifierKey("prismarine_geode_generation");
    private static final ResourceKey<BiomeModifier> EXPOSED_PRISMARINE_GEODE_GENERATION = biomeModifierKey("exposed_prismarine_geode_generation");

    private static final ResourceKey<BiomeModifier> REMOVE_VANILLA_STONE_BLOBS = biomeModifierKey("remove_vanilla_stone_blobs");
    private static final ResourceKey<BiomeModifier> REMOVE_VANILLA_DIRT_BLOBS = biomeModifierKey("remove_vanilla_dirt_blobs");

    public static void addConditions(BiConsumer<ResourceKey<?>, ICondition> conditions) {
                    conditions.accept(CALCITE_MALACHITE_VEIN_MODIFIER, new EnableCustomOreVeinsCondition());
                    conditions.accept(CALCITE_COAL_VEIN_MODIFIER, new EnableCustomOreVeinsCondition());
                    conditions.accept(DRIPSTONE_VEIN_MODIFIER, new EnableCustomOreVeinsCondition());
                    conditions.accept(STONE_CUSTOM_GENERATION, new EnableCustomStoneGenerationCondition());
                    conditions.accept(MOSSY_STONE_GENERATION, new EnableMossyStoneGenerationCondition());
                    conditions.accept(LUSH_MOSSY_STONE_GENERATION, new EnableMossyStoneGenerationCondition());
                    conditions.accept(CAVE_DIRT_GENERATION, new EnableCaveDirtCondition());
                    conditions.accept(CAVE_GRAVEL_GENERATION, new EnableCaveDirtCondition());
                    conditions.accept(CAVE_MUD_GENERATION, new EnableCaveDirtCondition());
                    conditions.accept(CAVE_COARSE_DIRT_GENERATION, new EnableCaveDirtCondition());
                    conditions.accept(STONY_CLIFFS_GENERATION, new EnableStonyCliffsCondition());
                    conditions.accept(REMOVE_VANILLA_STONE_BLOBS, new DisableVanillaStoneBlobsCondition());
                    conditions.accept(REMOVE_VANILLA_STONE_BLOBS, new DisableVanillaDirtBlobsCondition());
                    conditions.accept(PACKED_SNOW_GENERATION, new EnablePackedSnowCondition());
                    conditions.accept(CITRINE_GEODE_GENERATION, new EnableCitrineGeodeCondition());
                    conditions.accept(EMERALD_GEODE_GENERATION, new EnableEmeraldGeodeCondition());
                    conditions.accept(PRISMARINE_GEODE_GENERATION, new EnablePrismarineGeodeCondition());
                    conditions.accept(EXPOSED_PRISMARINE_GEODE_GENERATION, new EnablePrismarineGeodeCondition());
    }

    public static void bootstrapBiomeModifiers(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        context.register(MALACHITE_ORE_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.MALACHITE_ORE_PLACED_OVERWORLD)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(MALACHITE_ORE_MODIFIER_DRIPSTONE_CAVE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_DRIPSTONE_MALACHITE),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(CALCITE_MALACHITE_VEIN_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.CALCITE_MALACHITE_VEINS_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(CALCITE_COAL_VEIN_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.CALCITE_COAL_VEINS_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(DRIPSTONE_VEIN_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_DRIPSTONE_VEINS),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.DRIPSTONE_VEINS_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(STONE_CUSTOM_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.OVERWORLD_BIOMES),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.STONE_VARIANTS_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(CAVE_DIRT_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_CAVE_DIRT),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.CAVE_DIRT_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION
        ));
        context.register(CAVE_GRAVEL_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_CAVE_GRAVEL),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.CAVE_GRAVEL_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION
        ));
        context.register(CAVE_MUD_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_CAVE_MUD),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.CAVE_MUD_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION
        ));
        context.register(CAVE_COARSE_DIRT_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_CAVE_COARSE_DIRT),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.CAVE_COARSE_DIRT_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION
        ));
        context.register(MOSSY_STONE_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_MOSSY_STONES),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.MOSSY_STONES_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION
        ));
        context.register(LUSH_MOSSY_STONE_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_LUSH_MOSSY_STONES),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.MOSSY_STONES_LUSH_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION
        ));
        context.register(STONY_CLIFFS_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.OVERWORLD_BIOMES),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.STONY_CLIFFS_PLACED)),
                GenerationStep.Decoration.RAW_GENERATION
        ));
        context.register(PACKED_SNOW_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.OVERWORLD_BIOMES),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.PACKED_SNOW_PLACED)),
                GenerationStep.Decoration.RAW_GENERATION
        ));
        context.register(CITRINE_GEODE_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_CITRINE_GEODES),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.CITRINE_GEODE_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(EMERALD_GEODE_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_EMERALD_GEODES),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.EMERALD_GEODE_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(PRISMARINE_GEODE_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(SWBiomeTags.GENERATES_PRISMARINE_GEODES),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.PRISMARINE_GEODE_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(EXPOSED_PRISMARINE_GEODE_GENERATION, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_DEEP_OCEAN),
                HolderSet.direct(placedFeatures.getOrThrow(StonewallFeatureWorldGen.EXPOSED_PRISMARINE_GEODE_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(REMOVE_VANILLA_STONE_BLOBS, BiomeModifiers.RemoveFeaturesBiomeModifier.allSteps(
                biomes.getOrThrow(SWBiomeTags.OVERWORLD_BIOMES),
                HolderSet.direct(
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_granite_upper"))),
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_granite_lower"))),
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_diorite_upper"))),
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_diorite_lower"))),
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_andesite_upper"))),
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_andesite_lower"))),
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_tuff")))
                )
        ));
        context.register(REMOVE_VANILLA_DIRT_BLOBS, BiomeModifiers.RemoveFeaturesBiomeModifier.allSteps(
                biomes.getOrThrow(SWBiomeTags.OVERWORLD_BIOMES),
                HolderSet.direct(
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_dirt"))),
                        placedFeatures.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                                Identifier.withDefaultNamespace("ore_gravel")))
                )
        ));
    }

    private static ResourceKey<BiomeModifier> biomeModifierKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Constants.id(name));
    }
}
