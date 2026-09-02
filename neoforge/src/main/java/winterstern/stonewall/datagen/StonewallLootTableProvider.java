package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.init.block.HorizontalPane;
import winterstern.stonewall.init.block.ModDoorBlock;
import winterstern.stonewall.init.block.ModSlabBlock;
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

    public static class StonewallBlockLootSubProvider extends BlockLootSubProvider {
        StonewallBlockLootSubProvider(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        protected @NonNull Iterable<Block> getKnownBlocks() { // gets every new block from Stonewall
            return NeoForgeRegistryHelper.BLOCKS.getEntries()
                    .stream()
                    .map(entry ->(Block) entry.value())
                    .toList();
        }

        protected LootTable.Builder createMultipleOreDrops (Block block, Item item, float min, float max) {
            HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
            return this.createSilkTouchDispatchTable(block,
                    this.applyExplosionDecay(block, LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
                    .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))));
        }

        protected void generate() { // generates reasonable BlockLootTables for every block
            getKnownBlocks().forEach(
                    block -> {
                        if (block.getDescriptionId().startsWith("glowstone")) { // glowstoneblocks should drop glowstone dust
                            if (block instanceof SlabBlock) {
                                this.add(block, createMultipleOreDrops(block, Items.GLOWSTONE_DUST, 1, 2));
                            } else {
                                this.add(block, createMultipleOreDrops(block, Items.GLOWSTONE_DUST, 1, 4));
                            }
                        } else if (block instanceof SlabBlock || block instanceof ModSlabBlock) {
                            this.add(block, createSlabItemTable(block));
                        } else if (block instanceof DoorBlock || block instanceof ModDoorBlock) {
                            this.add(block, createDoorTable(block));
                        } else if (block instanceof DropExperienceBlock || block instanceof RedStoneOreBlock) { // Adds the Ore drops
                            if (block.getDescriptionId().contains("coal_ore")) {
                                this.add(block, createOreDrop(block, Items.COAL));
                            } else if (block.getDescriptionId().contains("iron_ore")) {
                                this.add(block, createOreDrop(block, Items.RAW_IRON));
                            } else if (block.getDescriptionId().contains("copper_ore")) {
                                this.add(block, createCopperOreDrops(block));
                            } else if (block.getDescriptionId().contains("gold_ore")) {
                                this.add(block, createOreDrop(block, Items.RAW_GOLD));
                            } else if (block.getDescriptionId().contains("redstone_ore")) {
                                this.add(block, createRedstoneOreDrops(block));
                            } else if (block.getDescriptionId().contains("emerald_ore")) {
                                this.add(block, createOreDrop(block, Items.EMERALD));
                            } else if (block.getDescriptionId().contains("lapis_ore")) {
                                this.add(block, createLapisOreDrops(block));
                            } else if (block.getDescriptionId().contains("diamond_ore")) {
                                this.add(block, createOreDrop(block, Items.DIAMOND));
                            } else if (block.getDescriptionId().contains("malachite_ore")) {
                                this.add(block, createMultipleOreDrops(block, ModItems.MALACHITE.get(), 1.0F, 4.0F));
                            }
                        } else if (block instanceof HorizontalPane && block.getDescriptionId().contains("glass")) {
                            this.add(block, createSilkTouchOnlyTable(block));
                        } else {
                            this.dropSelf(block); // most blocks drop themselves
                        }
                    }
            );
        }
    }
}
