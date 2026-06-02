package winterstern.stonewall.datagen;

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
import winterstern.stonewall.datagen.bootstrap.StonewallWorldgenBootstrapper;
import winterstern.stonewall.init.registry.ModBiomeTags;
import winterstern.stonewall.worldgen.ModWorldGen;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public final class StonewallWorldgenProvider extends DatapackBuiltinEntriesProvider {
    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, StonewallWorldgenBootstrapper::bootstrapConfiguredFeatures)
            .add(Registries.PLACED_FEATURE, StonewallWorldgenBootstrapper::bootstrapPlacedFeatures)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, StonewallWorldgenProvider::bootstrapBiomeModifiers);

    private static final ResourceKey<BiomeModifier> MALACHITE_ORE_MODIFIER = biomeModifierKey("malachite_ore");
    private static final ResourceKey<BiomeModifier> MALACHITE_ORE_MODIFIER_DRIPSTONE_CAVE = biomeModifierKey("malachite_ore_dripstone_cave");
    private static final ResourceKey<BiomeModifier> MALACHITE_ORE_MODIFIER_SWAMPS = biomeModifierKey("malachite_ore_swamps");

    public StonewallWorldgenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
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
        context.register(MALACHITE_ORE_MODIFIER_SWAMPS, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(ModBiomeTags.GENERATES_SWAMP_MALACHITE),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldGen.MALACHITE_ORE_PLACED_SWAMPS)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
    }

    private static ResourceKey<BiomeModifier> biomeModifierKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Constants.id(name));
    }
}
