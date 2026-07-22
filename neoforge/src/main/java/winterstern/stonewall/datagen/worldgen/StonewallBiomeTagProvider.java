package winterstern.stonewall.datagen.worldgen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.Tags;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBiomeTags;

import java.util.concurrent.CompletableFuture;

public class StonewallBiomeTagProvider extends BiomeTagsProvider {
    public StonewallBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        tag(ModBiomeTags.GENERATES_DRIPSTONE_MALACHITE)
                .add(Biomes.DRIPSTONE_CAVES);
        tag(ModBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS)
                .add(Biomes.FLOWER_FOREST)
                .add(Biomes.MEADOW)
                .add(Biomes.DESERT)
                .add(Biomes.STONY_PEAKS)
                .addTag(Tags.Biomes.IS_SWAMP);
        tag(ModBiomeTags.GENERATES_CALCITE_COAL_VEINS)
                .add(Biomes.LUSH_CAVES)
                .addTag(Tags.Biomes.IS_BIRCH_FOREST)
                .addTag(BiomeTags.IS_JUNGLE);
        tag(ModBiomeTags.GENERATES_DRIPSTONE_VEINS)
                .addTag(BiomeTags.IS_OCEAN);
    }
}
