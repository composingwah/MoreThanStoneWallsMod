package winterstern.stonewall.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.level.levelgen.GenerationStep;
import winterstern.stonewall.init.registry.ModBiomeTags;

public final class StonewallFabricBiomeModifiers {
    private StonewallFabricBiomeModifiers() {
    }

    public static void load() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModWorldGen.MALACHITE_ORE_PLACED_OVERWORLD
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(ModBiomeTags.GENERATES_DRIPSTONE_MALACHITE),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModWorldGen.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(ModBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                ModWorldGen.CALCITE_MALACHITE_VEINS_PLACED
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(ModBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                ModWorldGen.CALCITE_COAL_VEINS_PLACED
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(ModBiomeTags.GENERATES_DRIPSTONE_VEINS),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                ModWorldGen.DRIPSTONE_VEINS_PLACED
        );
    }
}
