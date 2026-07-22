package winterstern.stonewall.worldgen;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import winterstern.stonewall.Constants;
import winterstern.stonewall.datagen.worldgen.StonewallFeatureProvider;
import winterstern.stonewall.init.registry.ModBiomeTags;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public final class StonewallNeoForgeBiomModifiers extends DatapackBuiltinEntriesProvider {
    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, StonewallFeatureProvider::bootstrapConfiguredFeatures)
            .add(Registries.PLACED_FEATURE, StonewallFeatureProvider::bootstrapPlacedFeatures)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, StonewallNeoForgeBiomModifiers::bootstrapBiomeModifiers);

    private static final ResourceKey<BiomeModifier> MALACHITE_ORE_MODIFIER = biomeModifierKey("malachite_ore");
    private static final ResourceKey<BiomeModifier> MALACHITE_ORE_MODIFIER_DRIPSTONE_CAVE = biomeModifierKey("malachite_ore_dripstone_cave");

    private static final ResourceKey<BiomeModifier> CALCITE_MALACHITE_VEIN_MODIFIER = biomeModifierKey("calcite_malachite_vein");
    private static final ResourceKey<BiomeModifier> CALCITE_COAL_VEIN_MODIFIER = biomeModifierKey("calcite_coal_vein");
    private static final ResourceKey<BiomeModifier> DRIPSTONE_VEIN_MODIFIER = biomeModifierKey("dripstone_vein");

    public StonewallNeoForgeBiomModifiers(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(Constants.MOD_ID));
    }

    private static void bootstrapBiomeModifiers(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        context.register(MALACHITE_ORE_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldGen.MALACHITE_ORE_PLACED_OVERWORLD)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(MALACHITE_ORE_MODIFIER_DRIPSTONE_CAVE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(ModBiomeTags.GENERATES_DRIPSTONE_MALACHITE),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldGen.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(CALCITE_MALACHITE_VEIN_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(ModBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldGen.CALCITE_MALACHITE_VEINS_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(CALCITE_COAL_VEIN_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(ModBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldGen.CALCITE_COAL_VEINS_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
        context.register(DRIPSTONE_VEIN_MODIFIER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(ModBiomeTags.GENERATES_DRIPSTONE_VEINS),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldGen.DRIPSTONE_VEINS_PLACED)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));
    }

    private static ResourceKey<BiomeModifier> biomeModifierKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Constants.id(name));
    }
}
