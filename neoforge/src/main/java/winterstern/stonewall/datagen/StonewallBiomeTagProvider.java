package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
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
        tag(ModBiomeTags.GENERATES_DRIPSTONE_MALACHITE).add(Biomes.DRIPSTONE_CAVES);
        tag(ModBiomeTags.GENERATES_SWAMP_MALACHITE).addTag(Tags.Biomes.IS_SWAMP);
    }
}
