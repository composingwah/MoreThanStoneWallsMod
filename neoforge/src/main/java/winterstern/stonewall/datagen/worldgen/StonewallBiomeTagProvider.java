package winterstern.stonewall.datagen.worldgen;

import biomesoplenty.api.biome.BOPBiomes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.Tags;
import net.regions_unexplored.registry.data.RUBiomes;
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
                .addOptional(Biomes.DRIPSTONE_CAVES);
        tag(ModBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS)
                .addOptional(Biomes.MEADOW)
                .addOptional(Biomes.STONY_PEAKS)
                .addOptional(Biomes.DESERT)
                .addOptionalTag(Tags.Biomes.IS_DESERT);
        tag(ModBiomeTags.GENERATES_CALCITE_COAL_VEINS)
                .addOptional(Biomes.LUSH_CAVES)
                .addOptional(Biomes.BIRCH_FOREST)
                .addOptional(Biomes.OLD_GROWTH_BIRCH_FOREST)
                .addOptionalTag(Tags.Biomes.IS_BIRCH_FOREST)
                .addOptional(Biomes.JUNGLE)
                .addOptional(Biomes.BAMBOO_JUNGLE)
                .addOptional(Biomes.SPARSE_JUNGLE)
                .addOptionalTag(BiomeTags.IS_JUNGLE);
        tag(ModBiomeTags.GENERATES_DRIPSTONE_VEINS)
                .addOptional(Biomes.SWAMP)
                .addOptional(Biomes.MANGROVE_SWAMP)
                .addOptionalTag(Tags.Biomes.IS_SWAMP);
        tag(ModBiomeTags.GENERATES_MOSSY_STONES)
                .addOptionalTags(Tags.Biomes.IS_TEMPERATE_OVERWORLD,
                        Tags.Biomes.IS_PLAINS,
                        Tags.Biomes.IS_FOREST,
                        BiomeTags.IS_FOREST,
                        BiomeTags.IS_JUNGLE,
                        Tags.Biomes.IS_JUNGLE,
                        Tags.Biomes.IS_SWAMP,
                        Tags.Biomes.IS_STONY_SHORES,
                        Tags.Biomes.IS_FLORAL)
                .addOptional(BOPBiomes.CRAG)
                .addOptional(BOPBiomes.JADE_CLIFFS)
                .addOptional(BOPBiomes.HIGHLAND)
                .addOptional(RUBiomes.CHALK_CLIFFS)
                .addOptional(RUBiomes.TROPICAL_RIVER)
                .addOptional(RUBiomes.MUDDY_RIVER)
                .addOptional(RUBiomes.ANCIENT_DELTA)
                .addOptional(Biomes.RIVER)
                .addOptional(Biomes.DRIPSTONE_CAVES)
                .addOptional(Biomes.LUSH_CAVES)
                .addOptional(Biomes.WINDSWEPT_GRAVELLY_HILLS)
                .addOptional(Biomes.WINDSWEPT_HILLS)
                .addOptional(Biomes.WINDSWEPT_FOREST);
        tag(ModBiomeTags.GENERATES_LUSH_MOSSY_STONES)
                .addOptional(Biomes.LUSH_CAVES)
                .addOptional(RUBiomes.ANCIENT_DELTA);
    }
}
