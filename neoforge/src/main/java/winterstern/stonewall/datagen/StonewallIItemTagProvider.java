package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class StonewallIItemTagProvider extends ItemTagsProvider {
    public StonewallIItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        /*tag(ItemTags.MALACHITE).add(
                ModItems.MALACHITE.get(),
                ModBlocks.MALACHITE_ORE.item().get(),
                ModBlocks.MALACHITE_DEEPSLATE_ORE.item().get(),
                ModBlocks.MALACHITE_BLOCK.item().get(),
                ModBlocks.MALACHITE_BUTTON.item().get(),
                ModBlocks.MALACHITE_DOOR.item().get(),
                ModBlocks.MALACHITE_FENCE.item().get(),
                ModBlocks.MALACHITE_FENCE_GATE.item().get(),
                ModBlocks.MALACHITE_PRESSURE_PLATE.item().get(),
                ModBlocks.MALACHITE_SLAB.item().get(),
                ModBlocks.MAlACHITE_STAIRS.item().get(),
                ModBlocks.MALACHITE_TRAPDOOR.item().get(),
                ModBlocks.MALACHITE_WALL.item().get());
        tag(ItemTags.MALACHITE_ORES).add(
                ModBlocks.MALACHITE_ORE.item().get(),
                ModBlocks.MALACHITE_DEEPSLATE_ORE.item().get());*/
        tag(ItemTags.BUTTONS).add(
                ModBlocks.SMOOTH_STONE_BUTTON.item().get(),
                ModBlocks.POLISHED_DEEPSLATE_BUTTON.item().get(),
                ModBlocks.MALACHITE_BUTTON.item().get());
        tag(ItemTags.DOORS).add(
                ModBlocks.MALACHITE_DOOR.item().get());
        tag(ItemTags.FENCES).add(
                ModBlocks.MALACHITE_FENCE.item().get());
        tag(ItemTags.FENCE_GATES).add(
                ModBlocks.MALACHITE_FENCE_GATE.item().get());
        tag(ItemTags.SLABS).add(
                ModBlocks.DEEPSLATE_SLAB.item().get(),
                ModBlocks.MALACHITE_SLAB.item().get());
        tag(ItemTags.STAIRS).add(
                ModBlocks.SMOOTH_STONE_STAIRS.item().get(),
                ModBlocks.DEEPSLATE_STAIRS.item().get(),
                ModBlocks.MAlACHITE_STAIRS.item().get());
        tag(ItemTags.TRAPDOORS).add(
                ModBlocks.MALACHITE_TRAPDOOR.item().get());
        tag(ItemTags.WALLS).add(
                ModBlocks.STONE_WALL.item().get(),
                ModBlocks.SMOOTH_STONE_WALL.item().get(),
                ModBlocks.DEEPSLATE_WALL.item().get(),
                ModBlocks.MALACHITE_WALL.item().get());
        tag(ItemTags.STONE_BUTTONS).add(
                ModBlocks.SMOOTH_STONE_BUTTON.item().get(),
                ModBlocks.POLISHED_DEEPSLATE_BUTTON.item().get(),
                ModBlocks.MALACHITE_BUTTON.item().get());
    }
}
