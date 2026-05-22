package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItemTags;
import winterstern.stonewall.init.registry.ModItems;
import winterstern.stonewall.services.NeoForgeRegistryHelper;

import java.util.concurrent.CompletableFuture;

public class StonewallIItemTagProvider extends ItemTagsProvider {
    public StonewallIItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    protected @NonNull Iterable<Item> getKnownItems() {
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    protected Boolean isStone(Item item) {
        boolean isStone = false;
        if (item.getDescriptionId().contains("deepslate")
                || item.getDescriptionId().contains("granite")
                || item.getDescriptionId().contains("diorite")
                || item.getDescriptionId().contains("andesite")
                || item.getDescriptionId().contains("calcite")
                || item.getDescriptionId().contains("netherrack")
                || item.getDescriptionId().contains("basalt")
                || item.getDescriptionId().contains("prismarine")
                || item.getDescriptionId().contains("purpur")
                || item.getDescriptionId().contains("quartz")
                || item.getDescriptionId().contains("malachite")
                || item.getDescriptionId().contains("lapis")
                || item.getDescriptionId().contains("ice")
                || item.getDescriptionId().contains("coal")
                || item.getDescriptionId().contains("obsidian")
                || item.getDescriptionId().contains("bone")
                || item.getDescriptionId().contains("amethyst")
                || item.getDescriptionId().contains("iron")
                || item.getDescriptionId().contains("copper")
                || item.getDescriptionId().contains("gold")
                || item.getDescriptionId().contains("stone")
                || item.getDescriptionId().contains("brick")
                || item.getDescriptionId().contains("tiles")) {
            if (!item.getDescriptionId().contains("snow")
                    && !item.getDescriptionId().contains("glow")) {
                isStone = true;
            }
        }
        return isStone;
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        getKnownItems().forEach(
                item -> {
                    if (isStone(item)) {
                        if (item.getDescriptionId().contains("button")) {
                            tag(ItemTags.STONE_BUTTONS).add(item);
                        }
                    }
                    if (item.getDescriptionId().contains("slab")) {
                        tag(ItemTags.SLABS).add(item);
                    } else if (item.getDescriptionId().contains("stair")) {
                        tag(ItemTags.STAIRS).add(item);
                    } else if (item.getDescriptionId().contains("wall")) {
                        tag(ItemTags.WALLS).add(item);
                    } else if (item.getDescriptionId().contains("trapdoor")) {
                        tag(ItemTags.TRAPDOORS).add(item);
                    } else if (item.getDescriptionId().contains("door")) {
                        tag(ItemTags.DOORS).add(item);
                    } else if (item.getDescriptionId().contains("fence_gate")) {
                        tag(ItemTags.FENCE_GATES).add(item);
                    } else if (item.getDescriptionId().contains("fence")) {
                        tag(ItemTags.FENCES).add(item);
                    } else if (item.getDescriptionId().contains("button")) {
                        tag(ItemTags.BUTTONS).add(item);
                    } else if (item.getDescriptionId().contains("ore")) {
                        tag(Tags.Items.ORES).add(item);
                        if (item.getDescriptionId().contains("malachite")) {
                            tag(ModItemTags.MALACHITE_ORES).add(item);
                            tag(ModItemTags.C_MALACHITE_ORES).add(item);
                            tag(Tags.Items.ORE_RATES_DENSE).add(item);
                        }
                        if (item.getDescriptionId().contains("deepslate")) {
                            tag(Tags.Items.ORES_IN_GROUND_DEEPSLATE).add(item);
                        } else {
                            tag(Tags.Items.ORES_IN_GROUND_STONE).add(item);
                        }
                    }
                }
        );
        tag(ModItemTags.MALACHITE_BLOCKS).add(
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
        tag(ModItemTags.C_MALACHITE)
                .add(ModItems.MALACHITE.get());
        tag(Tags.Items.GEMS)
                .add(ModItems.MALACHITE.get());
    }
}
