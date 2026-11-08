package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItemTags;
import winterstern.stonewall.init.registry.ModItems;
import winterstern.stonewall.services.NeoForgeRegistryHelper;

import java.util.concurrent.CompletableFuture;

public class StonewallItemTagProvider extends ItemTagsProvider {
    public StonewallItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    protected @NonNull Iterable<Item> getKnownItems() { // gets every new item from Stonewall
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    protected Boolean isStone(Item item) { // Checks if the item is from a stonelike material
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
                || item.getDescriptionId().contains("tiles")
                || item.getDescriptionId().contains("chalk")
                || item.getDescriptionId().contains("argillite")
        ) {
            if (!item.getDescriptionId().contains("snow")
                    && !item.getDescriptionId().contains("glow")) {
                isStone = true;
            }
        }
        return isStone;
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        // provides each item with reasonable tags
        getKnownItems().forEach(
                item -> {
                    boolean isLamp = item.getDescriptionId().contains("lamp");
                    boolean isWool = item.getDescriptionId().contains("wool");
                    if (isStone(item)) {
                        if (item.getDescriptionId().contains("button")) {
                            tag(ItemTags.STONE_BUTTONS).addOptional(item);
                        }
                        if (item.getDescriptionId().contains("cobbled")
                                && !item.getDescriptionId().contains("stairs")
                                && !item.getDescriptionId().contains("slab")
                                && !item.getDescriptionId().contains("wall")
                                && !item.getDescriptionId().contains("button")
                                && !item.getDescriptionId().contains("pressure_plate")
                                && !item.getDescriptionId().contains("fence")
                                && !item.getDescriptionId().contains("door")) {
                            tag(Tags.Items.COBBLESTONES).addOptional(item);
                            if (item.getDescriptionId().contains("granite"))
                                tag(ModItemTags.COBBLESTONES_GRANITE).addOptional(item);
                            else if (item.getDescriptionId().contains("diorite"))
                                tag(ModItemTags.COBBLESTONES_DIORITE).addOptional(item);
                            else if (item.getDescriptionId().contains("andesite"))
                                tag(ModItemTags.COBBLESTONES_ANDESITE).addOptional(item);
                            else if (item.getDescriptionId().contains("tuff"))
                                tag(ModItemTags.COBBLESTONES_TUFF).addOptional(item);
                            else if (item.getDescriptionId().contains("dripstone"))
                                tag(ModItemTags.COBBLESTONES_DRIPSTONE).addOptional(item);
                            else if (item.getDescriptionId().contains("calcite"))
                                tag(ModItemTags.COBBLESTONES_CALCITE).addOptional(item);
                            else if (item.getDescriptionId().contains("chalk"))
                                tag(ModItemTags.COBBLESTONES_CHALK).addOptional(item);
                            else if (item.getDescriptionId().contains("argillite"))
                                tag(ModItemTags.COBBLESTONES_ARGILLITE).addOptional(item);
                        }
                        if (isWool
                                || item.getDescriptionId().contains("concrete")
                                || item.getDescriptionId().contains("terracotta")
                                || item.getDescriptionId().contains("glass")
                                || isLamp) {
                            if (isWool) tag(ItemTags.DAMPENS_VIBRATIONS).addOptional(item);
                            if (item.getDescriptionId().contains("white")) tag(Tags.Items.DYED_WHITE).addOptional(item);
                            else if (item.getDescriptionId().contains("light_gray"))
                                tag(Tags.Items.DYED_LIGHT_GRAY).addOptional(item);
                            else if (item.getDescriptionId().contains("gray")) tag(Tags.Items.DYED_GRAY).addOptional(item);
                            else if (item.getDescriptionId().contains("black")) tag(Tags.Items.DYED_BLACK).addOptional(item);
                            else if (item.getDescriptionId().contains("brown")) tag(Tags.Items.DYED_BROWN).addOptional(item);
                            else if (item.getDescriptionId().contains("red")) tag(Tags.Items.DYED_RED).addOptional(item);
                            else if (item.getDescriptionId().contains("orange")) tag(Tags.Items.DYED_ORANGE).addOptional(item);
                            else if (item.getDescriptionId().contains("yellow")) tag(Tags.Items.DYED_YELLOW).addOptional(item);
                            else if (item.getDescriptionId().contains("lime")) tag(Tags.Items.DYED_LIME).addOptional(item);
                            else if (item.getDescriptionId().contains("green")) tag(Tags.Items.DYED_GREEN).addOptional(item);
                            else if (item.getDescriptionId().contains("cyan")) tag(Tags.Items.DYED_CYAN).addOptional(item);
                            else if (item.getDescriptionId().contains("light_blue"))
                                tag(Tags.Items.DYED_LIGHT_BLUE).addOptional(item);
                            else if (item.getDescriptionId().contains("blue")) tag(Tags.Items.DYED_BLUE).addOptional(item);
                            else if (item.getDescriptionId().contains("purple")) tag(Tags.Items.DYED_PURPLE).addOptional(item);
                            else if (item.getDescriptionId().contains("magenta"))
                                tag(Tags.Items.DYED_MAGENTA).addOptional(item);
                            else if (item.getDescriptionId().contains("pink")) tag(Tags.Items.DYED_PINK).addOptional(item);
                        }
                        if (item.getDescriptionId().contains("slab")) {
                            tag(ItemTags.SLABS).addOptional(item);
                            if (isLamp) tag(ModItemTags.LAMP_SLABS).addOptional(item);
                            else if (isWool) tag(ModItemTags.WOOL_SLABS).addOptional(item);
                            else if (item.getDescriptionId().contains("sandstone")) {
                                tag(Tags.Items.SANDSTONE_SLABS);
                                if (item.getDescriptionId().contains("red_sandstone"))
                                    tag(Tags.Items.SANDSTONE_RED_SLABS);
                                else if (item.getDescriptionId().contains("soul_sandstone"))
                                    tag(ModItemTags.SOULSANDSTONE_SLABS);
                                else if (item.getDescriptionId().contains("white_sandstone"));
                                else if (item.getDescriptionId().contains("orange_sandstone"));
                                else if (item.getDescriptionId().contains("black_sandstone"));
                                else tag(Tags.Items.SANDSTONE_UNCOLORED_SLABS);
                            }
                        } else if (item.getDescriptionId().contains("stair")) {
                            tag(ItemTags.STAIRS).addOptional(item);
                            if (isLamp) tag(ModItemTags.LAMP_STAIRS).addOptional(item);
                            else if (isWool) tag(ModItemTags.WOOL_STAIRS).addOptional(item);
                            else if (item.getDescriptionId().contains("sandstone")) {
                                tag(Tags.Items.SANDSTONE_STAIRS);
                                if (item.getDescriptionId().contains("red_sandstone"))
                                    tag(Tags.Items.SANDSTONE_RED_STAIRS);
                                else if (item.getDescriptionId().contains("soul_sandstone"))
                                    tag(ModItemTags.SOULSANDSTONE_STAIRS);
                                else if (item.getDescriptionId().contains("white_sandstone"));
                                else if (item.getDescriptionId().contains("orange_sandstone"));
                                else if (item.getDescriptionId().contains("black_sandstone"));
                                else tag(Tags.Items.SANDSTONE_UNCOLORED_STAIRS);
                            }
                        } else if (item.getDescriptionId().contains("wall")) {
                            tag(ItemTags.WALLS).addOptional(item);
                            if (item.getDescriptionId().contains("sandstone")) {
                                tag(ModItemTags.SANDSTONE_WALLS);
                                if (item.getDescriptionId().contains("red_sandstone"))
                                    tag(ModItemTags.RED_SANDSTONE_WALLS);
                                else if (item.getDescriptionId().contains("soul_sandstone"))
                                    tag(ModItemTags.SOULSANDSTONE_WALLS);
                                else if (item.getDescriptionId().contains("white_sandstone"));
                                else if (item.getDescriptionId().contains("orange_sandstone"));
                                else if (item.getDescriptionId().contains("black_sandstone"));
                                else tag(ModItemTags.UNCOLORED_SANDSTONE_WALLS);
                            }
                        } else if (item.getDescriptionId().contains("trapdoor")) {
                            tag(ItemTags.TRAPDOORS).addOptional(item);
                        } else if (item.getDescriptionId().contains("door")) {
                            tag(ItemTags.DOORS).addOptional(item);
                        } else if (item.getDescriptionId().contains("fence_gate")) {
                            tag(ItemTags.FENCE_GATES).addOptional(item);
                        } else if (item.getDescriptionId().contains("fence")) {
                            tag(ItemTags.FENCES).addOptional(item);
                        } else if (item.getDescriptionId().contains("button")) {
                            tag(ItemTags.BUTTONS).addOptional(item);
                        } else if (item.getDescriptionId().contains("ore")) {
                            tag(Tags.Items.ORES).addOptional(item);
                            if (item.getDescriptionId().contains("coal")) {
                                tag(ItemTags.COAL_ORES).addOptional(item);
                                tag(Tags.Items.ORES_COAL).addOptional(item);
                                tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                            } else if (item.getDescriptionId().contains("iron")) {
                                tag(ItemTags.IRON_ORES).addOptional(item);
                                tag(Tags.Items.ORES_IRON).addOptional(item);
                                tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                            } else if (item.getDescriptionId().contains("copper")) {
                                tag(ItemTags.COPPER_ORES).addOptional(item);
                                tag(Tags.Items.ORES_COPPER).addOptional(item);
                                tag(Tags.Items.ORE_RATES_DENSE).addOptional(item);
                            } else if (item.getDescriptionId().contains("gold")) {
                                tag(ItemTags.GOLD_ORES).addOptional(item);
                                tag(Tags.Items.ORES_GOLD).addOptional(item);
                                tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                            } else if (item.getDescriptionId().contains("redstone")) {
                                tag(ItemTags.REDSTONE_ORES).addOptional(item);
                                tag(Tags.Items.ORES_REDSTONE).addOptional(item);
                                tag(Tags.Items.ORE_RATES_DENSE).addOptional(item);
                            } else if (item.getDescriptionId().contains("emerald")) {
                                tag(ItemTags.EMERALD_ORES).addOptional(item);
                                tag(Tags.Items.ORES_EMERALD).addOptional(item);
                                tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                            } else if (item.getDescriptionId().contains("lapis")) {
                                tag(ItemTags.LAPIS_ORES).addOptional(item);
                                tag(Tags.Items.ORES_LAPIS).addOptional(item);
                                tag(Tags.Items.ORE_RATES_DENSE).addOptional(item);
                            } else if (item.getDescriptionId().contains("diamond")) {
                                tag(ItemTags.DIAMOND_ORES).addOptional(item);
                                tag(Tags.Items.ORES_DIAMOND).addOptional(item);
                                tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(item);
                            } else if (item.getDescriptionId().contains("malachite")) {
                                tag(ModItemTags.MALACHITE_ORES).addOptional(item);
                                tag(ModItemTags.C_MALACHITE_ORES).addOptional(item);
                                tag(Tags.Items.ORE_RATES_DENSE).addOptional(item);
                            }
                            if (item.getDescriptionId().contains("deepslate")) {
                                tag(Tags.Items.ORES_IN_GROUND_DEEPSLATE).addOptional(item);
                            } else if (item.getDescriptionId().contains("tuff")) {
                                tag(ModItemTags.ORES_IN_GROUND_TUFF).addOptional(item);
                            } else if (item.getDescriptionId().contains("granite")) {
                                tag(ModItemTags.ORES_IN_GROUND_GRANITE).addOptional(item);
                            } else if (item.getDescriptionId().contains("diorite")) {
                                tag(ModItemTags.ORES_IN_GROUND_DIORITE).addOptional(item);
                            } else if (item.getDescriptionId().contains("andesite")) {
                                tag(ModItemTags.ORES_IN_GROUND_ANDESITE).addOptional(item);
                            } else if (item.getDescriptionId().contains("dripstone")) {
                                tag(ModItemTags.ORES_IN_GROUND_DRIPSTONE).addOptional(item);
                            } else if (item.getDescriptionId().contains("calcite")) {
                                tag(ModItemTags.ORES_IN_GROUND_CALCITE).addOptional(item);
                            } else if (item.getDescriptionId().contains("basalt")) {
                                tag(ModItemTags.ORES_IN_GROUND_BASALT).addOptional(item);
                            } else {
                                tag(Tags.Items.ORES_IN_GROUND_STONE).addOptional(item);
                            }

                        } else if (item.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Items.SANDSTONE_BLOCKS);
                            if (item.getDescriptionId().contains("red_sandstone")) tag(Tags.Items.SANDSTONE_RED_BLOCKS);
                            else if (item.getDescriptionId().contains("soul_sandstone"))
                                tag(ModItemTags.SOULSANDSTONE_BLOCKS);
                            else if (item.getDescriptionId().contains("white_sandstone"));
                            else if (item.getDescriptionId().contains("orange_sandstone"));
                            else if (item.getDescriptionId().contains("black_sandstone"));
                            else tag(Tags.Items.SANDSTONE_UNCOLORED_BLOCKS);
                        } else if (isLamp) tag(ModItemTags.LAMPS).addOptional(item);
                        else if (item.getDescriptionId().contains("mossy_")) {
                            tag(ModItemTags.MOSSY);
                        }
                    }
                }
        );
        // Adds items to tags manually
        tag(ModItemTags.SANDSTONE_WALLS).addOptional(Blocks.SANDSTONE_WALL.asItem()).addOptional(Blocks.RED_SANDSTONE_WALL.asItem());
        tag(ModItemTags.UNCOLORED_SANDSTONE_WALLS).addOptional(Blocks.SANDSTONE_WALL.asItem());
        tag(ModItemTags.RED_SANDSTONE_WALLS).addOptional(Blocks.RED_SANDSTONE_WALL.asItem());
        tag(ModItemTags.MOSSY).addOptional(Blocks.MOSSY_COBBLESTONE.asItem()).addOptional(Blocks.MOSSY_STONE_BRICKS.asItem());
        tag(Tags.Items.DYED).addOptionalTags(Tags.Items.DYED_WHITE, Tags.Items.DYED_LIGHT_GRAY, Tags.Items.DYED_GRAY, Tags.Items.DYED_BLACK,
                Tags.Items.DYED_BROWN, Tags.Items.DYED_RED, Tags.Items.DYED_ORANGE, Tags.Items.DYED_YELLOW,
                Tags.Items.DYED_LIME, Tags.Items.DYED_GREEN, Tags.Items.DYED_CYAN, Tags.Items.DYED_LIGHT_BLUE,
                Tags.Items.DYED_BLUE, Tags.Items.DYED_PURPLE, Tags.Items.DYED_MAGENTA, Tags.Items.DYED_PINK);
        tag(ModItemTags.MALACHITE_BLOCKS)
                .addOptional(ModBlocks.MALACHITE_BLOCK.item().get())
                .addOptional(ModBlocks.MALACHITE_BUTTON.item().get())
                .addOptional(ModBlocks.MALACHITE_DOOR.item().get())
                .addOptional(ModBlocks.MALACHITE_FENCE.item().get())
                .addOptional(ModBlocks.MALACHITE_FENCE_GATE.item().get())
                .addOptional(ModBlocks.MALACHITE_PRESSURE_PLATE.item().get())
                .addOptional(ModBlocks.MALACHITE_SLAB.item().get())
                .addOptional(ModBlocks.MAlACHITE_STAIRS.item().get())
                .addOptional(ModBlocks.MALACHITE_TRAPDOOR.item().get())
                .addOptional(ModBlocks.MALACHITE_WALL.item().get());
        tag(ModItemTags.C_MALACHITE)
                .addOptional(ModItems.MALACHITE.get());
        tag(Tags.Items.GEMS)
                .addOptional(ModItems.MALACHITE.get());
        tag(ModItemTags.LAMPS)
                .addOptional(Blocks.REDSTONE_LAMP.asItem());
    }
}
