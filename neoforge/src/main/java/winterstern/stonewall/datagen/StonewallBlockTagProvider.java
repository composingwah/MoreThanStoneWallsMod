package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class StonewallBlockTagProvider extends BlockTagsProvider {
    public StonewallBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.EXAMPLE_BLOCK.block().get(),
                ModBlocks.EXAMPLE_FENCE.block().get(),
                ModBlocks.EXAMPLE_FENCE_GATE.block().get(),
                ModBlocks.EXAMPLE_SLAB.block().get(),
                ModBlocks.EXAMPLE_STAIR.block().get(),
                ModBlocks.EXAMPLE_WALL.block().get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.EXAMPLE_BLOCK.block().get(),
                ModBlocks.EXAMPLE_FENCE.block().get(),
                ModBlocks.EXAMPLE_FENCE_GATE.block().get(),
                ModBlocks.EXAMPLE_SLAB.block().get(),
                ModBlocks.EXAMPLE_STAIR.block().get(),
                ModBlocks.EXAMPLE_WALL.block().get());
        tag(BlockTags.FENCES).add(
                ModBlocks.EXAMPLE_FENCE.block().get());
        tag(BlockTags.FENCE_GATES).add(
                ModBlocks.EXAMPLE_FENCE_GATE.block().get());
        tag(BlockTags.SLABS).add(
                ModBlocks.EXAMPLE_SLAB.block().get());
        tag(BlockTags.STAIRS).add(
                ModBlocks.EXAMPLE_STAIR.block().get());
        tag(BlockTags.WALLS).add(
                ModBlocks.EXAMPLE_WALL.block().get());
    }
}
