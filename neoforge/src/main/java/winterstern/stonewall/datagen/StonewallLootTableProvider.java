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
