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
                ModBlocks.EXAMPLE_BUTTON.block().get(),
                ModBlocks.EXAMPLE_CHAIN.block().get(),
                ModBlocks.EXAMPLE_DOOR.block().get(),
                ModBlocks.EXAMPLE_FENCE.block().get(),
                ModBlocks.EXAMPLE_FENCE_GATE.block().get(),
                ModBlocks.EXAMPLE_LADDER.block().get(),
                ModBlocks.EXAMPLE_PILLAR_BLOCK.block().get(),
                ModBlocks.EXAMPlE_PRESSURE_PLATE.block().get(),
                ModBlocks.EXAMPLE_SLAB.block().get(),
                ModBlocks.EXAMPLE_STAIRS.block().get(),
                ModBlocks.EXAMPLE_TRAPDOOR.block().get(),
                ModBlocks.EXAMPLE_WALL.block().get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.EXAMPLE_BLOCK.block().get(),
                ModBlocks.EXAMPLE_BUTTON.block().get(),
                ModBlocks.EXAMPLE_CHAIN.block().get(),
                ModBlocks.EXAMPLE_DOOR.block().get(),
                ModBlocks.EXAMPLE_FENCE.block().get(),
                ModBlocks.EXAMPLE_FENCE_GATE.block().get(),
                ModBlocks.EXAMPLE_LADDER.block().get(),
                ModBlocks.EXAMPLE_PILLAR_BLOCK.block().get(),
                ModBlocks.EXAMPlE_PRESSURE_PLATE.block().get(),
                ModBlocks.EXAMPLE_SLAB.block().get(),
                ModBlocks.EXAMPLE_STAIRS.block().get(),
                ModBlocks.EXAMPLE_TRAPDOOR.block().get(),
                ModBlocks.EXAMPLE_WALL.block().get());
        tag(BlockTags.BUTTONS).add(
                ModBlocks.EXAMPLE_BUTTON.block().get());
        tag(BlockTags.CHAINS).add(
                ModBlocks.EXAMPLE_CHAIN.block().get());
        tag(BlockTags.DOORS).add(
                ModBlocks.EXAMPLE_DOOR.block().get());
        tag(BlockTags.FENCES).add(
                ModBlocks.EXAMPLE_FENCE.block().get());
        tag(BlockTags.FENCE_GATES).add(
                ModBlocks.EXAMPLE_FENCE_GATE.block().get());
        tag(BlockTags.CLIMBABLE).add(
                ModBlocks.EXAMPLE_LADDER.block().get());
        tag(BlockTags.PRESSURE_PLATES).add(
                ModBlocks.EXAMPlE_PRESSURE_PLATE.block().get());
        tag(BlockTags.SLABS).add(
                ModBlocks.EXAMPLE_SLAB.block().get());
        tag(BlockTags.STAIRS).add(
                ModBlocks.EXAMPLE_STAIRS.block().get());
        tag(BlockTags.TRAPDOORS).add(
                ModBlocks.EXAMPLE_TRAPDOOR.block().get());
        tag(BlockTags.WALLS).add(
                ModBlocks.EXAMPLE_WALL.block().get());
        tag(BlockTags.STONE_BUTTONS).add(
                ModBlocks.EXAMPLE_BUTTON.block().get());
        tag(BlockTags.STONE_PRESSURE_PLATES).add(
                ModBlocks.EXAMPlE_PRESSURE_PLATE.block().get());
    }
}
