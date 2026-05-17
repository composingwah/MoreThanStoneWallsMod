package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItems;
import winterstern.stonewall.services.NeoForgeRegistryHelper;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class StonewallLootTableProvider extends LootTableProvider {
    public StonewallLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(
                output,
                Set.of(),
                List.of(
                        new SubProviderEntry(StonewallBlockLootSubProvider::new, LootContextParamSets.BLOCK)
                ),
                registries
        );
    }

    private static final class StonewallBlockLootSubProvider extends BlockLootSubProvider {
        StonewallBlockLootSubProvider(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.DEFAULT_FLAGS, registries);
        }

        @Override
        protected void generate() {

            //Stone Set

            dropSelf(ModBlocks.STONE_WALL.block().get());
            dropSelf(ModBlocks.SMOOTH_STONE_STAIRS.block().get());
            dropSelf(ModBlocks.SMOOTH_STONE_WALL.block().get());
            dropSelf(ModBlocks.SMOOTH_STONE_BUTTON.block().get());
            dropSelf(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE.block().get());

            //Deepslate Set

            add(ModBlocks.DEEPSLATE_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.DEEPSLATE_STAIRS.block().get());
            dropSelf(ModBlocks.DEEPSLATE_WALL.block().get());
            dropSelf(ModBlocks.POLISHED_DEEPSLATE_BUTTON.block().get());
            dropSelf(ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.block().get());

            //Gilded Blackstone Set

            add(ModBlocks.GILDED_BLACKSTONE_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.GILDED_BLACKSTONE_STAIRS.block().get());
            dropSelf(ModBlocks.GILDED_BLACKSTONE_WALL.block().get());

            //Tuff Set

            dropSelf(ModBlocks.POLISHED_TUFF_BUTTON.block().get());
            dropSelf(ModBlocks.POLISHED_TUFF_PRESSURE_PLATE.block().get());

            //Granite Set

            dropSelf(ModBlocks.POlISHED_GRANITE_WALL.block().get());
            dropSelf(ModBlocks.POLISHED_GRANITE_BUTTON.block().get());
            dropSelf(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE.block().get());

            //Diorite Set

            dropSelf(ModBlocks.POlISHED_DIORITE_WALL.block().get());
            dropSelf(ModBlocks.POLISHED_DIORITE_BUTTON.block().get());
            dropSelf(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE.block().get());

            //Andesite Set

            dropSelf(ModBlocks.POlISHED_ANDESITE_WALL.block().get());
            dropSelf(ModBlocks.POLISHED_ANDESITE_BUTTON.block().get());
            dropSelf(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.block().get());

            //Dripstone Set

            add(ModBlocks.DRIPSTONE_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.DRIPSTONE_STAIRS.block().get());
            dropSelf(ModBlocks.DRIPSTONE_WALL.block().get());

            //Calcite Set

            add(ModBlocks.CALCITE_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.CALCITE_STAIRS.block().get());
            dropSelf(ModBlocks.CALCITE_WALL.block().get());

            //End Stone Set

            add(ModBlocks.END_STONE_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.END_STONE_STAIRS.block().get());
            dropSelf(ModBlocks.END_STONE_WALL.block().get());

            //Netherrack Set

            add(ModBlocks.NETHERRACK_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.NETHERRACK_STAIRS.block().get());
            dropSelf(ModBlocks.NETHERRACK_WALL.block().get());

            //Packed Mud Set

            add(ModBlocks.PACKED_MUD_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.PACKED_MUD_STAIRS.block().get());
            dropSelf(ModBlocks.PACKED_MUD_WALL.block().get());

            //Malachite Set

            add(ModBlocks.MALACHITE_ORE.block().get(), block ->  createOreDrop(block, ModItems.MALACHITE.get()));
            add(ModBlocks.MALACHITE_DEEPSLATE_ORE.block().get(), block ->  createOreDrop(block, ModItems.MALACHITE.get()));
            dropSelf(ModBlocks.MALACHITE_BLOCK.block().get());
            dropSelf(ModBlocks.MALACHITE_BUTTON.block().get());
            add(ModBlocks.MALACHITE_DOOR.block().get(), this::createDoorTable);
            dropSelf(ModBlocks.MALACHITE_FENCE.block().get());
            dropSelf(ModBlocks.MALACHITE_FENCE_GATE.block().get());
            dropSelf(ModBlocks.MALACHITE_PRESSURE_PLATE.block().get());
            add(ModBlocks.MALACHITE_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.MAlACHITE_STAIRS.block().get());
            dropSelf(ModBlocks.MALACHITE_TRAPDOOR.block().get());
            dropSelf(ModBlocks.MALACHITE_WALL.block().get());

        }

        @Override
        protected @NonNull Iterable<Block> getKnownBlocks() {
            return NeoForgeRegistryHelper.BLOCKS.getEntries()
                    .stream()
                    .map(entry ->(Block) entry.value())
                    .toList();
        }
    }
}
