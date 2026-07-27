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
                .add(Biomes.MEADOW)
                .add(Biomes.STONY_PEAKS)
                .add(Biomes.DESERT)
                .addTag(Tags.Biomes.IS_DESERT);
        tag(ModBiomeTags.GENERATES_CALCITE_COAL_VEINS)
                .add(Biomes.LUSH_CAVES)
                .add(Biomes.BIRCH_FOREST)
                .add(Biomes.OLD_GROWTH_BIRCH_FOREST)
                .addTag(Tags.Biomes.IS_BIRCH_FOREST)
                .add(Biomes.JUNGLE)
                .add(Biomes.BAMBOO_JUNGLE)
                .add(Biomes.SPARSE_JUNGLE)
                .addTag(BiomeTags.IS_JUNGLE);
        tag(ModBiomeTags.GENERATES_DRIPSTONE_VEINS)
                .add(Biomes.SWAMP)
                .add(Biomes.MANGROVE_SWAMP)
                .addTag(Tags.Biomes.IS_SWAMP);
    }
}
