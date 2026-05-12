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
            dropSelf(ModBlocks.EXAMPLE_BLOCK.block().get());
            dropSelf(ModBlocks.EXAMPLE_BUTTON.block().get());
            dropSelf(ModBlocks.EXAMPLE_CHAIN.block().get());
            add(ModBlocks.EXAMPLE_DOOR.block().get(), this::createDoorTable);
            dropSelf(ModBlocks.EXAMPLE_FENCE.block().get());
            dropSelf(ModBlocks.EXAMPLE_FENCE_GATE.block().get());
            dropSelf(ModBlocks.EXAMPLE_LADDER.block().get());
            dropSelf(ModBlocks.EXAMPLE_PILLAR_BLOCK.block().get());
            dropSelf(ModBlocks.EXAMPlE_PRESSURE_PLATE.block().get());
            add(ModBlocks.EXAMPLE_SLAB.block().get(), this::createSlabItemTable);
            dropSelf(ModBlocks.EXAMPLE_STAIRS.block().get());
            dropSelf(ModBlocks.EXAMPLE_TRAPDOOR.block().get());
            dropSelf(ModBlocks.EXAMPLE_WALL.block().get());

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
