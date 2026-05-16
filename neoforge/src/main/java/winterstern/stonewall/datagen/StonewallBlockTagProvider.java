package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class StonewallBlockTagProvider extends BlockTagsProvider {
    public StonewallBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.STONE_WALL.block().get(),
                ModBlocks.SMOOTH_STONE_STAIRS.block().get(),
                ModBlocks.SMOOTH_STONE_WALL.block().get(),
                ModBlocks.SMOOTH_STONE_BUTTON.block().get(),
                ModBlocks.SMOOTH_STONE_PRESSURE_PLATE.block().get(),
                ModBlocks.DEEPSLATE_SLAB.block().get(),
                ModBlocks.DEEPSLATE_STAIRS.block().get(),
                ModBlocks.DEEPSLATE_WALL.block().get(),
                ModBlocks.POLISHED_DEEPSLATE_BUTTON.block().get(),
                ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.block().get(),
                ModBlocks.MALACHITE_ORE.block().get(),
                ModBlocks.MALACHITE_DEEPSLATE_ORE.block().get(),
                ModBlocks.MALACHITE_BLOCK.block().get(),
                ModBlocks.MALACHITE_BUTTON.block().get(),
                ModBlocks.MALACHITE_DOOR.block().get(),
                ModBlocks.MALACHITE_FENCE.block().get(),
                ModBlocks.MALACHITE_FENCE_GATE.block().get(),
                ModBlocks.MALACHITE_PRESSURE_PLATE.block().get(),
                ModBlocks.MALACHITE_SLAB.block().get(),
                ModBlocks.MAlACHITE_STAIRS.block().get(),
                ModBlocks.MALACHITE_TRAPDOOR.block().get(),
                ModBlocks.MALACHITE_WALL.block().get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.MALACHITE_ORE.block().get(),
                ModBlocks.MALACHITE_DEEPSLATE_ORE.block().get());
        tag(BlockTags.BUTTONS).add(
                ModBlocks.SMOOTH_STONE_BUTTON.block().get(),
                ModBlocks.POLISHED_DEEPSLATE_BUTTON.block().get(),
                ModBlocks.MALACHITE_BUTTON.block().get());
        tag(BlockTags.DOORS).add(
                ModBlocks.MALACHITE_DOOR.block().get());
        tag(BlockTags.FENCES).add(
                ModBlocks.MALACHITE_FENCE.block().get());
        tag(BlockTags.FENCE_GATES).add(
                ModBlocks.MALACHITE_FENCE_GATE.block().get());
        tag(BlockTags.PRESSURE_PLATES).add(
                ModBlocks.SMOOTH_STONE_PRESSURE_PLATE.block().get(),
                ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.block().get(),
                ModBlocks.MALACHITE_PRESSURE_PLATE.block().get());
        tag(BlockTags.SLABS).add(
                ModBlocks.DEEPSLATE_SLAB.block().get(),
                ModBlocks.MALACHITE_SLAB.block().get());
        tag(BlockTags.STAIRS).add(
                ModBlocks.SMOOTH_STONE_STAIRS.block().get(),
                ModBlocks.DEEPSLATE_STAIRS.block().get(),
                ModBlocks.MAlACHITE_STAIRS.block().get());
        tag(BlockTags.TRAPDOORS).add(
                ModBlocks.MALACHITE_TRAPDOOR.block().get());
        tag(BlockTags.WALLS).add(
                ModBlocks.STONE_WALL.block().get(),
                ModBlocks.SMOOTH_STONE_WALL.block().get(),
                ModBlocks.DEEPSLATE_WALL.block().get(),
                ModBlocks.MALACHITE_WALL.block().get());
        tag(BlockTags.STONE_BUTTONS).add(
                ModBlocks.MALACHITE_BUTTON.block().get());
        tag(BlockTags.STONE_PRESSURE_PLATES).add(
                ModBlocks.MALACHITE_PRESSURE_PLATE.block().get());
    }
}
