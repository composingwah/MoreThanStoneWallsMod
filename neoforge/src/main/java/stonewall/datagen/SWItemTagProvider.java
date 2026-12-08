package stonewall.datagen;

import biomesoplenty.api.block.BOPBlocks;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.regions_unexplored.registry.RUBlocks;
import org.jspecify.annotations.NonNull;
import stonewall.Constants;
import stonewall.registry.SWItemTags;
import stonewall.registry.SWItems;
import stonewall.services.NeoForgeRegistryHelper;

import java.util.concurrent.CompletableFuture;

public class SWItemTagProvider extends ItemTagsProvider {
    public SWItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    protected @NonNull Iterable<Item> getKnownItems() { // gets every new item from Stonewall
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    protected Boolean isStone(String itemName) { // Checks if the item is from a stonelike material
        boolean isStone = false;
        if (itemName.contains("deepslate")
                || itemName.contains("granite")
                || itemName.contains("diorite")
                || itemName.contains("andesite")
                || itemName.contains("calcite")
                || itemName.contains("netherrack")
                || itemName.contains("basalt")
                || itemName.contains("prismarine")
                || itemName.contains("purpur")
                || itemName.contains("quartz")
                || itemName.contains("malachite")
                || itemName.contains("lapis")
                || itemName.contains("ice")
                || itemName.contains("coal")
                || itemName.contains("obsidian")
                || itemName.contains("bone")
                || itemName.contains("amethyst")
                || itemName.contains("citrine")
                || itemName.contains("emerald")
                || itemName.contains("diamond")
                || itemName.contains("iron")
                || itemName.contains("copper")
                || itemName.contains("gold")
                || itemName.contains("stone")
                || itemName.contains("brick")
                || itemName.contains("tiles")
                || itemName.contains("chalk")
                || itemName.contains("argillite")
                || itemName.contains("travertine")
                || itemName.contains("chert")
        ) {
            if (!itemName.contains("snow")
                    && !itemName.contains("glow")) {
                isStone = true;
            }
        }
        return isStone;
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        // provides each item with reasonable tags
        getKnownItems().forEach(
                item -> {

                    String itemName = item.getDescriptionId().replace("item.stonewall.", "");

                    if (isStone(itemName)) {
                        if (itemName.contains("button")) {
                            tag(ItemTags.STONE_BUTTONS).addOptional(item);
                        }

                        if (itemName.contains("cobbled")
                                && !itemName.contains("stairs")
                                && !itemName.contains("slab")
                                && !itemName.contains("wall")
                                && !itemName.contains("button")
                                && !itemName.contains("pressure_plate")
                                && !itemName.contains("fence")
                                && !itemName.contains("door")) {
                            tag(Tags.Items.COBBLESTONES).addOptional(item);
                            if (itemName.contains("granite"))
                                tag(SWItemTags.COBBLESTONES_GRANITE).addOptional(item);
                            else if (itemName.contains("diorite"))
                                tag(SWItemTags.COBBLESTONES_DIORITE).addOptional(item);
                            else if (itemName.contains("andesite"))
                                tag(SWItemTags.COBBLESTONES_ANDESITE).addOptional(item);
                            else if (itemName.contains("tuff"))
                                tag(SWItemTags.COBBLESTONES_TUFF).addOptional(item);
                            else if (itemName.contains("dripstone"))
                                tag(SWItemTags.COBBLESTONES_DRIPSTONE).addOptional(item);
                            else if (itemName.contains("calcite"))
                                tag(SWItemTags.COBBLESTONES_CALCITE).addOptional(item);
                            else if (itemName.contains("chalk"))
                                tag(SWItemTags.COBBLESTONES_CHALK).addOptional(item);
                            else if (itemName.contains("argillite"))
                                tag(SWItemTags.COBBLESTONES_ARGILLITE).addOptional(item);
                            else if (itemName.contains("travertine"))
                                tag(SWItemTags.COBBLESTONES_TRAVERTINE).addOptional(item);
                            else if (itemName.contains("chert"))
                                tag(SWItemTags.COBBLESTONES_CHERT).addOptional(item);
                        }

                        if (!itemName.contains("adorned")
                                && !itemName.contains("budding")
                                && !itemName.contains("cluster")
                                && !itemName.contains("_bud")
                                && !itemName.contains("button")
                                && !itemName.contains("pressure_plate")
                                && !itemName.contains("fence")) {
                            if (itemName.contains("slab")) {
                                if (itemName.contains("amethyst")) tag(SWItemTags.AMETHYST_SLABS).addOptional(item);
                                else if (itemName.contains("malachite")) tag(SWItemTags.MALACHITE_SLABS).addOptional(item);
                                else if (itemName.contains("coal")) tag(SWItemTags.COAL_SLABS).addOptional(item);
                                else if (itemName.contains("redstone")) tag(SWItemTags.REDSTONE_SLABS).addOptional(item);
                                else if (itemName.contains("lapis")) tag(SWItemTags.LAPIS_SLABS).addOptional(item);
                                else if (itemName.contains("rose_quartz")) tag(SWItemTags.ROSE_QUARTZ_SLABS).addOptional(item);
                                else if (itemName.contains("quartz")) tag(SWItemTags.QUARTZ_SLABS).addOptional(item);
                                else if (itemName.contains("citrine")) tag(SWItemTags.CITRINE_SLABS).addOptional(item);
                                else if (itemName.contains("emerald")) tag(SWItemTags.EMERALD_SLABS).addOptional(item);
                                else if (itemName.contains("prismarine_crystal")) tag(SWItemTags.PRISMARINE_CRYSTAL_SLABS).addOptional(item);
                            } else {
                                if (itemName.contains("amethyst")) tag(SWItemTags.AMETHYST_BLOCKS).addOptional(item);
                                else if (itemName.contains("malachite") && !itemName.startsWith("malachite_block")) tag(SWItemTags.MALACHITE_BLOCKS).addOptional(item);
                                else if (itemName.contains("coal")) tag(SWItemTags.COAL_BLOCKS).addOptional(item);
                                else if (itemName.contains("redstone")) tag(SWItemTags.REDSTONE_BLOCKS).addOptional(item);
                                else if (itemName.contains("lapis")) tag(SWItemTags.LAPIS_BLOCKS).addOptional(item);
                                else if (itemName.contains("rose_quartz")) tag(SWItemTags.ROSE_QUARTZ_BLOCKS).addOptional(item);
                                else if (itemName.contains("quartz")) tag(SWItemTags.QUARTZ_BLOCKS).addOptional(item);
                                else if (itemName.contains("citrine")) tag(SWItemTags.CITRINE_BLOCKS).addOptional(item);
                                else if (itemName.contains("emerald")) tag(SWItemTags.EMERALD_BLOCKS).addOptional(item);
                                else if (itemName.contains("prismarine_crystal")) tag(SWItemTags.PRISMARINE_CRYSTAL_BLOCKS).addOptional(item);
                            }

                        }
                    }

                    if (itemName.contains("wool")
                            || itemName.contains("concrete")
                            || itemName.contains("terracotta")
                            || itemName.contains("glass")
                            || itemName.contains("kaolin")
                            || itemName.contains("lamp")) {
                        if (itemName.contains("wool"))
                            tag(ItemTags.DAMPENS_VIBRATIONS).addOptional(item);
                        if (itemName.contains("white"))
                            tag(Tags.Items.DYED_WHITE).addOptional(item);
                        else if (itemName.contains("light_gray"))
                            tag(Tags.Items.DYED_LIGHT_GRAY).addOptional(item);
                        else if (itemName.contains("gray"))
                            tag(Tags.Items.DYED_GRAY).addOptional(item);
                        else if (itemName.contains("black"))
                            tag(Tags.Items.DYED_BLACK).addOptional(item);
                        else if (itemName.contains("brown"))
                            tag(Tags.Items.DYED_BROWN).addOptional(item);
                        else if (itemName.contains("red"))
                            tag(Tags.Items.DYED_RED).addOptional(item);
                        else if (itemName.contains("orange"))
                            tag(Tags.Items.DYED_ORANGE).addOptional(item);
                        else if (itemName.contains("yellow"))
                            tag(Tags.Items.DYED_YELLOW).addOptional(item);
                        else if (itemName.contains("lime"))
                            tag(Tags.Items.DYED_LIME).addOptional(item);
                        else if (itemName.contains("green"))
                            tag(Tags.Items.DYED_GREEN).addOptional(item);
                        else if (itemName.contains("cyan"))
                            tag(Tags.Items.DYED_CYAN).addOptional(item);
                        else if (itemName.contains("light_blue"))
                            tag(Tags.Items.DYED_LIGHT_BLUE).addOptional(item);
                        else if (itemName.contains("blue"))
                            tag(Tags.Items.DYED_BLUE).addOptional(item);
                        else if (itemName.contains("purple"))
                            tag(Tags.Items.DYED_PURPLE).addOptional(item);
                        else if (itemName.contains("magenta"))
                            tag(Tags.Items.DYED_MAGENTA).addOptional(item);
                        else if (itemName.contains("pink"))
                            tag(Tags.Items.DYED_PINK).addOptional(item);
                    }

                    if (itemName.contains("slab")) {
                        tag(ItemTags.SLABS).addOptional(item);
                        if (itemName.contains("lamp")) tag(SWItemTags.LAMP_SLABS).addOptional(item);
                        else if (itemName.contains("wool")) tag(SWItemTags.WOOL_SLABS).addOptional(item);
                        else if (itemName.contains("sandstone")) {
                            tag(Tags.Items.SANDSTONE_SLABS).addOptional(item);
                            if (itemName.contains("red_sandstone"))
                                tag(Tags.Items.SANDSTONE_RED_SLABS).addOptional(item);
                            else if (itemName.contains("soul_sandstone"))
                                tag(SWItemTags.SOUL_SANDSTONE_SLABS).addOptional(item);
                            else if (itemName.contains("white_sandstone")) ;
                            else if (itemName.contains("orange_sandstone")) ;
                            else if (itemName.contains("black_sandstone")) ;
                            else if (itemName.contains("pink_sandstone")) ;
                            else tag(Tags.Items.SANDSTONE_UNCOLORED_SLABS).addOptional(item);
                        }
                    } else if (itemName.contains("stair")) {
                        tag(ItemTags.STAIRS).addOptional(item);
                        if (itemName.contains("lamp")) tag(SWItemTags.LAMP_STAIRS).addOptional(item);
                        else if (itemName.contains("wool")) tag(SWItemTags.WOOL_STAIRS).addOptional(item);
                        else if (itemName.contains("sandstone")) {
                            tag(Tags.Items.SANDSTONE_STAIRS).addOptional(item);
                            if (itemName.contains("red_sandstone"))
                                tag(Tags.Items.SANDSTONE_RED_STAIRS).addOptional(item);
                            else if (itemName.contains("soul_sandstone"))
                                tag(SWItemTags.SOUL_SANDSTONE_STAIRS).addOptional(item);
                            else if (itemName.contains("white_sandstone")) ;
                            else if (itemName.contains("orange_sandstone")) ;
                            else if (itemName.contains("black_sandstone")) ;
                            else if (itemName.contains("pink_sandstone")) ;
                            else tag(Tags.Items.SANDSTONE_UNCOLORED_STAIRS).addOptional(item);
                        }
                    } else if (itemName.contains("wall")) {
                        tag(ItemTags.WALLS).addOptional(item);
                        if (itemName.contains("sandstone")) {
                            tag(SWItemTags.SANDSTONE_WALLS).addOptional(item);
                            if (itemName.contains("red_sandstone"))
                                tag(SWItemTags.RED_SANDSTONE_WALLS).addOptional(item);
                            else if (itemName.contains("soul_sandstone"))
                                tag(SWItemTags.SOUL_SANDSTONE_WALLS).addOptional(item);
                            else if (itemName.contains("white_sandstone")) ;
                            else if (itemName.contains("orange_sandstone")) ;
                            else if (itemName.contains("black_sandstone")) ;
                            else if (itemName.contains("pink_sandstone")) ;
                            else tag(SWItemTags.UNCOLORED_SANDSTONE_WALLS).addOptional(item);
                        }
                    } else if (itemName.contains("trapdoor")) {
                        tag(ItemTags.TRAPDOORS).addOptional(item);
                    } else if (itemName.contains("door")) {
                        tag(ItemTags.DOORS).addOptional(item);
                    } else if (itemName.contains("fence_gate")) {
                        tag(ItemTags.FENCE_GATES).addOptional(item);
                    } else if (itemName.contains("fence")) {
                        tag(ItemTags.FENCES).addOptional(item);
                    } else if (itemName.contains("button")) {
                        tag(ItemTags.BUTTONS).addOptional(item);
                    } else if (itemName.contains("ore")) {
                        tag(Tags.Items.ORES).addOptional(item);
                        if (itemName.contains("coal")) {
                            tag(ItemTags.COAL_ORES).addOptional(item);
                            tag(Tags.Items.ORES_COAL).addOptional(item);
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                        } else if (itemName.contains("iron")) {
                            tag(ItemTags.IRON_ORES).addOptional(item);
                            tag(Tags.Items.ORES_IRON).addOptional(item);
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                        } else if (itemName.contains("copper")) {
                            tag(ItemTags.COPPER_ORES).addOptional(item);
                            tag(Tags.Items.ORES_COPPER).addOptional(item);
                            tag(Tags.Items.ORE_RATES_DENSE).addOptional(item);
                        } else if (itemName.contains("gold")) {
                            tag(ItemTags.GOLD_ORES).addOptional(item);
                            tag(Tags.Items.ORES_GOLD).addOptional(item);
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                        } else if (itemName.contains("redstone")) {
                            tag(ItemTags.REDSTONE_ORES).addOptional(item);
                            tag(Tags.Items.ORES_REDSTONE).addOptional(item);
                            tag(Tags.Items.ORE_RATES_DENSE).addOptional(item);
                        } else if (itemName.contains("emerald")) {
                            tag(ItemTags.EMERALD_ORES).addOptional(item);
                            tag(Tags.Items.ORES_EMERALD).addOptional(item);
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                        } else if (itemName.contains("lapis")) {
                            tag(ItemTags.LAPIS_ORES).addOptional(item);
                            tag(Tags.Items.ORES_LAPIS).addOptional(item);
                            tag(Tags.Items.ORE_RATES_DENSE).addOptional(item);
                        } else if (itemName.contains("diamond")) {
                            tag(ItemTags.DIAMOND_ORES).addOptional(item);
                            tag(Tags.Items.ORES_DIAMOND).addOptional(item);
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                        } else if (itemName.contains("malachite")) {
                            tag(SWItemTags.MALACHITE_ORES).addOptional(item);
                            tag(SWItemTags.C_MALACHITE_ORES).addOptional(item);
                            tag(Tags.Items.ORE_RATES_DENSE).addOptional(item);
                        }
                        if (itemName.contains("deepslate")) {
                            tag(Tags.Items.ORES_IN_GROUND_DEEPSLATE).addOptional(item);
                        } else if (itemName.contains("tuff")) {
                            tag(SWItemTags.ORES_IN_GROUND_TUFF).addOptional(item);
                        } else if (itemName.contains("granite")) {
                            tag(SWItemTags.ORES_IN_GROUND_GRANITE).addOptional(item);
                        } else if (itemName.contains("diorite")) {
                            tag(SWItemTags.ORES_IN_GROUND_DIORITE).addOptional(item);
                        } else if (itemName.contains("andesite")) {
                            tag(SWItemTags.ORES_IN_GROUND_ANDESITE).addOptional(item);
                        } else if (itemName.contains("dripstone")) {
                            tag(SWItemTags.ORES_IN_GROUND_DRIPSTONE).addOptional(item);
                        } else if (itemName.contains("calcite")) {
                            tag(SWItemTags.ORES_IN_GROUND_CALCITE).addOptional(item);
                        } else if (itemName.contains("basalt")) {
                            tag(SWItemTags.ORES_IN_GROUND_BASALT).addOptional(item);
                        } else if (itemName.contains("chalk")) {
                            tag(SWItemTags.ORES_IN_GROUND_CHALK).addOptional(item);
                        } else if (itemName.contains("argillite")) {
                            tag(SWItemTags.ORES_IN_GROUND_ARGILLITE).addOptional(item);
                        } else if (itemName.contains("travertine")) {
                            tag(SWItemTags.ORES_IN_GROUND_TRAVERTINE).addOptional(item);
                        } else if (itemName.contains("chert")) {
                            tag(SWItemTags.ORES_IN_GROUND_CHERT).addOptional(item);
                        } else {
                            tag(Tags.Items.ORES_IN_GROUND_STONE).addOptional(item);
                        }

                    } else if (itemName.contains("sandstone")) {
                        tag(Tags.Items.SANDSTONE_BLOCKS).addOptional(item);
                        if (itemName.contains("red_sandstone"))
                            tag(Tags.Items.SANDSTONE_RED_BLOCKS).addOptional(item);
                        else if (itemName.contains("soul_sandstone"))
                            tag(SWItemTags.SOUL_SANDSTONE_BLOCKS).addOptional(item);
                        else if (itemName.contains("white_sandstone")) ;
                        else if (itemName.contains("orange_sandstone")) ;
                        else if (itemName.contains("black_sandstone")) ;
                        else if (itemName.contains("pink_sandstone")) ;
                        else tag(Tags.Items.SANDSTONE_UNCOLORED_BLOCKS).addOptional(item);
                    } else if (itemName.contains("lamp"))
                        tag(SWItemTags.LAMPS).addOptional(item);
                    else if (itemName.contains("mossy_")) {
                        tag(SWItemTags.MOSSY).addOptional(item);
                    }
                }
        );
        // Adds items to tags manually
        tag(SWItemTags.SANDSTONE_WALLS).addOptional(Blocks.SANDSTONE_WALL.asItem()).addOptional(Blocks.RED_SANDSTONE_WALL.asItem());
        tag(SWItemTags.UNCOLORED_SANDSTONE_WALLS).addOptional(Blocks.SANDSTONE_WALL.asItem());
        tag(SWItemTags.RED_SANDSTONE_WALLS).addOptional(Blocks.RED_SANDSTONE_WALL.asItem());
        tag(SWItemTags.MOSSY)
                .addOptional(Blocks.MOSSY_COBBLESTONE.asItem())
                .addOptional(Blocks.MOSSY_STONE_BRICKS.asItem())
                .addOptional(RUBlocks.MOSSY_STONE.get().asItem())
                .addOptional(NSBlocks.TRAVERTINE.getMossyBricks().asItem())
                .addOptional(NSBlocks.TRAVERTINE.getMossyCobbled().asItem());
        tag(SWItemTags.ORES_IN_GROUND_CHERT)
                .addOptional(NSBlocks.CHERT_COAL_ORE.asItem())
                .addOptional(NSBlocks.CHERT_COPPER_ORE.asItem())
                .addOptional(NSBlocks.CHERT_IRON_ORE.asItem())
                .addOptional(NSBlocks.CHERT_GOLD_ORE.asItem())
                .addOptional(NSBlocks.CHERT_REDSTONE_ORE.asItem())
                .addOptional(NSBlocks.CHERT_LAPIS_ORE.asItem())
                .addOptional(NSBlocks.CHERT_EMERALD_ORE.asItem())
                .addOptional(NSBlocks.CHERT_DIAMOND_ORE.asItem());
        tag(Tags.Items.DYED)
                .addOptionalTag(Tags.Items.DYED_WHITE)
                .addOptionalTag(Tags.Items.DYED_LIGHT_GRAY)
                .addOptionalTag(Tags.Items.DYED_GRAY)
                .addOptionalTag(Tags.Items.DYED_BLACK)
                .addOptionalTag(Tags.Items.DYED_BROWN)
                .addOptionalTag(Tags.Items.DYED_RED)
                .addOptionalTag(Tags.Items.DYED_ORANGE)
                .addOptionalTag(Tags.Items.DYED_YELLOW)
                .addOptionalTag(Tags.Items.DYED_LIME)
                .addOptionalTag(Tags.Items.DYED_GREEN)
                .addOptionalTag(Tags.Items.DYED_CYAN)
                .addOptionalTag(Tags.Items.DYED_LIGHT_BLUE)
                .addOptionalTag(Tags.Items.DYED_BLUE)
                .addOptionalTag(Tags.Items.DYED_PURPLE)
                .addOptionalTag(Tags.Items.DYED_MAGENTA)
                .addOptionalTag(Tags.Items.DYED_PINK);
        tag(SWItemTags.C_MALACHITE)
                .addOptional(SWItems.MALACHITE.get());
        tag(Tags.Items.GEMS)
                .addOptional(SWItems.MALACHITE.get());
        tag(SWItemTags.LAMPS)
                .addOptional(Blocks.REDSTONE_LAMP.asItem());
        tag(SWItemTags.C_CITRINE)
                .addOptional(SWItems.CITRINE_SHARD.get());
        tag(SWItemTags.AMETHYST_BLOCKS)
                .addOptional(Blocks.AMETHYST_BLOCK.asItem());
        tag(SWItemTags.QUARTZ_BLOCKS)
                .addOptional(Blocks.QUARTZ_BLOCK.asItem())
                .addOptional(Blocks.QUARTZ_PILLAR.asItem())
                .addOptional(Blocks.QUARTZ_BRICKS.asItem())
                .addOptional(Blocks.QUARTZ_STAIRS.asItem())
                .addOptional(Blocks.SMOOTH_QUARTZ.asItem())
                .addOptional(Blocks.SMOOTH_QUARTZ_STAIRS.asItem())
                .addOptional(Blocks.CHISELED_QUARTZ_BLOCK.asItem());
        tag(SWItemTags.QUARTZ_SLABS)
                .addOptional(Blocks.QUARTZ_SLAB.asItem())
                .addOptional(Blocks.SMOOTH_QUARTZ_SLAB.asItem());
        tag(SWItemTags.ROSE_QUARTZ_BLOCKS)
                .addOptional(BOPBlocks.ROSE_QUARTZ_BLOCK.asItem());
        tag(ItemTags.TRIM_MATERIALS)
                .addOptional(SWItems.MALACHITE.get())
                .addOptional(SWItems.CITRINE_SHARD.get());
    }
}
