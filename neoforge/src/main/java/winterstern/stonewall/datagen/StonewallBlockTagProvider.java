package winterstern.stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.regions_unexplored.registry.RUBlocks;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.init.registry.ModBlockTags;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.compat.RU.ModRUBlocks;
import winterstern.stonewall.services.NeoForgeRegistryHelper;

import java.util.concurrent.CompletableFuture;

public class StonewallBlockTagProvider extends BlockTagsProvider {
    public StonewallBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    protected @NonNull Iterable<Block> getKnownBlocks() { // gets every new block from Stonewall
        return NeoForgeRegistryHelper.BLOCKS.getEntries()
                .stream()
                .map(entry ->(Block) entry.value())
                .toList();
    }

    protected Boolean isStone(Block block) { // Checks if the block is from a stonelike material
        boolean isStone = false;
        if (block.getDescriptionId().contains("deepslate")
                || block.getDescriptionId().contains("granite")
                || block.getDescriptionId().contains("diorite")
                || block.getDescriptionId().contains("andesite")
                || block.getDescriptionId().contains("calcite")
                || block.getDescriptionId().contains("netherrack")
                || block.getDescriptionId().contains("basalt")
                || block.getDescriptionId().contains("prismarine")
                || block.getDescriptionId().contains("purpur")
                || block.getDescriptionId().contains("quartz")
                || block.getDescriptionId().contains("malachite")
                || block.getDescriptionId().contains("lapis")
                || block.getDescriptionId().contains("ice")
                || block.getDescriptionId().contains("coal")
                || block.getDescriptionId().contains("obsidian")
                || block.getDescriptionId().contains("amethyst")
                || block.getDescriptionId().contains("iron")
                || block.getDescriptionId().contains("copper")
                || block.getDescriptionId().contains("gold")
                || block.getDescriptionId().contains("stone")
                || block.getDescriptionId().contains("brick")
                || block.getDescriptionId().contains("concrete")
                || block.getDescriptionId().contains("terracotta")
                || block.getDescriptionId().contains("glass")
                || block.getDescriptionId().contains("tiles")
                || block.getDescriptionId().contains("lamp")
                || block.getDescriptionId().contains("chalk")
                || block.getDescriptionId().contains("argillite")) {
            if (!block.getDescriptionId().contains("snow")
                    && !block.getDescriptionId().contains("glow")) {
                if (block.getDescriptionId().contains("resin")) {
                    if (block.getDescriptionId().contains("brick") || block.getDescriptionId().contains("tiles")) {
                        isStone = true;
                    }
                } else {
                    isStone = true;
                }
            }
        }
        return isStone;
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        // provides each block with reasonable tags
        getKnownBlocks().forEach(
                block -> {
                    if (isStone(block)) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block);
                        if (block instanceof ModButtonBlock) {
                            tag(BlockTags.STONE_BUTTONS).add(block);
                        } else if (block instanceof ModPressurePlateBlock) {
                            tag(BlockTags.STONE_PRESSURE_PLATES).add(block);
                        } else if (block instanceof ModBlock && block.getDescriptionId().contains("cobbled")) {
                            tag(Tags.Blocks.COBBLESTONES).add(block);
                            if (block.getDescriptionId().contains("granite")) tag(ModBlockTags.COBBLESTONES_GRANITE).add(block);
                            else if (block.getDescriptionId().contains("diorite")) tag(ModBlockTags.COBBLESTONES_DIORITE).add(block);
                            else if (block.getDescriptionId().contains("andesite")) tag(ModBlockTags.COBBLESTONES_ANDESITE).add(block);
                            else if (block.getDescriptionId().contains("tuff")) tag(ModBlockTags.COBBLESTONES_TUFF).add(block);
                            else if (block.getDescriptionId().contains("dripstone")) tag(ModBlockTags.COBBLESTONES_DRIPSTONE).add(block);
                            else if (block.getDescriptionId().contains("calcite")) tag(ModBlockTags.COBBLESTONES_CALCITE).add(block);
                            else if (block.getDescriptionId().contains("chalk")) tag(ModBlockTags.COBBLESTONES_CHALK).add(block);
                            else if (block.getDescriptionId().contains("argillite")) tag(ModBlockTags.COBBLESTONES_ARGILLITE).add(block);
                        }
                        if (block.getDescriptionId().contains("obsidian")) {
                            tag(BlockTags.NEEDS_DIAMOND_TOOL).add(block);
                            tag(BlockTags.DRAGON_IMMUNE).add(block);
                        } else if (block.getDescriptionId().contains("diamond")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).add(block);
                        } else if (block.getDescriptionId().contains("malachite")
                                || block.getDescriptionId().contains("lapis")
                                || block.getDescriptionId().contains("copper")
                                || block.getDescriptionId().contains("iron")) {
                            if (!block.getDescriptionId().contains("_ore")) {
                                tag(BlockTags.NEEDS_STONE_TOOL).add(block);
                            }
                        } else if (block.getDescriptionId().contains("end")
                                || block.getDescriptionId().contains("purpur")) {
                            tag(BlockTags.DRAGON_IMMUNE).add(block);
                        } else if (block.getDescriptionId().contains("netherrack") && (block instanceof ModBlock || block instanceof ModStairBlock || block instanceof ModSlabBlock)) {
                            tag(BlockTags.INFINIBURN_OVERWORLD).add(block);
                            tag(BlockTags.INFINIBURN_NETHER).add(block);
                            tag(BlockTags.INFINIBURN_END).add(block);
                        } else if (block.getDescriptionId().contains("soul_sandstone")) {
                            if (block instanceof ModBlock || block instanceof ModStairBlock || block instanceof ModSlabBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).add(block);
                                tag(BlockTags.SOUL_SPEED_BLOCKS).add(block);
                            } else if (block instanceof ModWallBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).add(block);
                            }

                        } else if (block.getDescriptionId().contains("amethyst") && !block.getDescriptionId().contains("adorned")) {
                            tag(BlockTags.CRYSTAL_SOUND_BLOCKS).add(block);
                            if (!(block instanceof ModButtonBlock || block instanceof ModPressurePlateBlock)) {
                                tag(BlockTags.VIBRATION_RESONATORS).add(block);
                            }
                        } else if (block.getDescriptionId().contains("rose_quartz") && !block.getDescriptionId().contains("adorned")) {
                            tag(BlockTags.CRYSTAL_SOUND_BLOCKS).add(block);
                            if (!(block instanceof ModButtonBlock || block instanceof ModPressurePlateBlock)) {
                                tag(BlockTags.VIBRATION_RESONATORS).add(block);
                            }
                        }
                    } else if (block.getDescriptionId().contains("snow")) {
                        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(block);
                        if (block.getDescriptionId().contains("packed_snow")) {
                            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block);
                        }
                    } else if (block.getDescriptionId().contains("bone")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block);
                    }

                    if (block.getDescriptionId().contains("wool")
                    || block.getDescriptionId().contains("concrete")
                    || block.getDescriptionId().contains("terracotta")
                    || block.getDescriptionId().contains("glass")
                    || block.getDescriptionId().contains("lamp")) {
                        if (block.getDescriptionId().contains("wool")) {
                            tag(BlockTags.DAMPENS_VIBRATIONS).add(block);
                            tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS).add(block);
                        }
                        if (block.getDescriptionId().contains("lamp")) {
                            tag(ModBlockTags.LAMPS).add(block);
                        }
                        if (block.getDescriptionId().contains("white")) tag(Tags.Blocks.DYED_WHITE).add(block);
                        else if (block.getDescriptionId().contains("light_gray")) tag(Tags.Blocks.DYED_LIGHT_GRAY).add(block);
                        else if (block.getDescriptionId().contains("gray")) tag(Tags.Blocks.DYED_GRAY).add(block);
                        else if (block.getDescriptionId().contains("black")) tag(Tags.Blocks.DYED_BLACK).add(block);
                        else if (block.getDescriptionId().contains("brown")) tag(Tags.Blocks.DYED_BROWN).add(block);
                        else if (block.getDescriptionId().contains("red")) tag(Tags.Blocks.DYED_RED).add(block);
                        else if (block.getDescriptionId().contains("orange")) tag(Tags.Blocks.DYED_ORANGE).add(block);
                        else if (block.getDescriptionId().contains("yellow")) tag(Tags.Blocks.DYED_YELLOW).add(block);
                        else if (block.getDescriptionId().contains("lime")) tag(Tags.Blocks.DYED_LIME).add(block);
                        else if (block.getDescriptionId().contains("green")) tag(Tags.Blocks.DYED_GREEN).add(block);
                        else if (block.getDescriptionId().contains("cyan")) tag(Tags.Blocks.DYED_CYAN).add(block);
                        else if (block.getDescriptionId().contains("light_blue")) tag(Tags.Blocks.DYED_LIGHT_BLUE).add(block);
                        else if (block.getDescriptionId().contains("blue")) tag(Tags.Blocks.DYED_BLUE).add(block);
                        else if (block.getDescriptionId().contains("purple")) tag(Tags.Blocks.DYED_PURPLE).add(block);
                        else if (block.getDescriptionId().contains("magenta")) tag(Tags.Blocks.DYED_MAGENTA).add(block);
                        else if (block.getDescriptionId().contains("pink")) tag(Tags.Blocks.DYED_PINK).add(block);
                    }

                    if (block instanceof ModSlabBlock) {
                        tag(BlockTags.SLABS).add(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_SLABS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_SLABS);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(ModBlockTags.SOULSANDSTONE_SLABS);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_SLABS);
                        }
                    } else if (block instanceof ModStairBlock) {
                        tag(BlockTags.STAIRS).add(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_STAIRS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_STAIRS);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(ModBlockTags.SOULSANDSTONE_STAIRS);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_STAIRS);
                        }
                    } else if (block instanceof ModWallBlock) {
                        tag(BlockTags.WALLS).add(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(ModBlockTags.SANDSTONE_WALLS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(ModBlockTags.RED_SANDSTONE_WALLS);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(ModBlockTags.SOULSANDSTONE_WALLS);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else tag(ModBlockTags.UNCOLORED_SANDSTONE_WALLS);
                        }
                    } else if (block instanceof ModFenceBlock) {
                        tag(BlockTags.FENCES).add(block);
                    } else if (block instanceof ModFenceGateBlock) {
                        tag(BlockTags.FENCE_GATES).add(block);
                    } else if (block instanceof ModDoorBlock) {
                        tag(BlockTags.DOORS).add(block);
                    } else if (block instanceof ModTrapdoorBlock) {
                        tag(BlockTags.TRAPDOORS).add(block);
                    } else if (block instanceof ModButtonBlock) {
                        tag(BlockTags.BUTTONS).add(block);
                    } else if (block instanceof ModPressurePlateBlock) {
                        tag(BlockTags.PRESSURE_PLATES).add(block);
                    } else if (block.getDescriptionId().contains("ore")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block);
                        tag(Tags.Blocks.ORES).add(block);
                        if (block.getDescriptionId().contains("deepslate")) {
                            tag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE).add(block);
                        } else if (block.getDescriptionId().contains("tuff")){
                            tag(ModBlockTags.ORES_IN_GROUND_TUFF).add(block);
                        } else if (block.getDescriptionId().contains("granite")){
                            tag(ModBlockTags.ORES_IN_GROUND_GRANITE).add(block);
                        } else if (block.getDescriptionId().contains("diorite")){
                            tag(ModBlockTags.ORES_IN_GROUND_DIORITE).add(block);
                        } else if (block.getDescriptionId().contains("andesite")){
                            tag(ModBlockTags.ORES_IN_GROUND_ANDESITE).add(block);
                        } else if (block.getDescriptionId().contains("dripstone")){
                            tag(ModBlockTags.ORES_IN_GROUND_DRIPSTONE).add(block);
                        } else if (block.getDescriptionId().contains("calcite")){
                            tag(ModBlockTags.ORES_IN_GROUND_CALCITE).add(block);
                        } else if (block.getDescriptionId().contains("basalt")){
                            tag(ModBlockTags.ORES_IN_GROUND_BASALT).add(block);
                        } else if (block.getDescriptionId().contains("chalk")){
                            tag(ModBlockTags.ORES_IN_GROUND_CHALK).add(block);
                        } else if (block.getDescriptionId().contains("argillite")){
                            tag(ModBlockTags.ORES_IN_GROUND_ARGILLITE).add(block);
                        } else {
                            tag(Tags.Blocks.ORES_IN_GROUND_STONE).add(block);
                        }
                        if (block.getDescriptionId().contains("coal")) {
                            tag(BlockTags.COAL_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).add(block);
                            tag(Tags.Blocks.ORES_COAL).add(block);
                        } else if (block.getDescriptionId().contains("iron")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).add(block);
                            tag(BlockTags.IRON_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).add(block);
                            tag(Tags.Blocks.ORES_IRON).add(block);
                        } else if (block.getDescriptionId().contains("copper")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).add(block);
                            tag(BlockTags.COPPER_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).add(block);
                            tag(Tags.Blocks.ORES_COPPER).add(block);
                        } else if (block.getDescriptionId().contains("gold")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).add(block);
                            tag(BlockTags.GOLD_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).add(block);
                            tag(Tags.Blocks.ORES_GOLD).add(block);
                            tag(BlockTags.GUARDED_BY_PIGLINS).add(block);
                        } else if (block.getDescriptionId().contains("redstone")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).add(block);
                            tag(BlockTags.REDSTONE_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).add(block);
                            tag(Tags.Blocks.ORES_REDSTONE).add(block);
                        } else if (block.getDescriptionId().contains("emerald")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).add(block);
                            tag(BlockTags.EMERALD_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).add(block);
                            tag(Tags.Blocks.ORES_EMERALD).add(block);
                        } else if (block.getDescriptionId().contains("lapis")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).add(block);
                            tag(BlockTags.LAPIS_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).add(block);
                            tag(Tags.Blocks.ORES_LAPIS).add(block);
                        } else if (block.getDescriptionId().contains("diamond")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).add(block);
                            tag(BlockTags.DIAMOND_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).add(block);
                            tag(Tags.Blocks.ORES_DIAMOND).add(block);
                        } else if (block.getDescriptionId().contains("malachite")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).add(block);
                            tag(ModBlockTags.C_MALACHITE_ORES).add(block);
                            tag(ModBlockTags.MALACHITE_ORES).add(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).add(block);
                        }
                    } else if (block instanceof ModBlock){
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_BLOCKS).add(block);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_BLOCKS).add(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(ModBlockTags.SOULSANDSTONE_BLOCKS).add(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_BLOCKS).add(block);
                        }
                        if (block.getDescriptionId().contains("mossy_")) {
                            tag(ModBlockTags.MOSSY).add(block);
                        }
                    }
                }
        );

        // Adds blocks to tags manually
        tag(ModBlockTags.SANDSTONE_WALLS).add(Blocks.SANDSTONE_WALL, Blocks.RED_SANDSTONE_WALL);
        tag(ModBlockTags.UNCOLORED_SANDSTONE_WALLS).add(Blocks.SANDSTONE_WALL);
        tag(ModBlockTags.RED_SANDSTONE_WALLS).add(Blocks.RED_SANDSTONE_WALL);
        tag(BlockTags.DRAGON_IMMUNE).add(Blocks.END_STONE_BRICKS, Blocks.END_STONE_BRICK_SLAB, Blocks.END_STONE_BRICK_STAIRS, Blocks.END_STONE_BRICK_WALL,
                Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR, Blocks.PURPUR_SLAB, Blocks.PURPUR_STAIRS);
        tag(Tags.Blocks.DYED).addTags(Tags.Blocks.DYED_WHITE, Tags.Blocks.DYED_LIGHT_GRAY, Tags.Blocks.DYED_GRAY, Tags.Blocks.DYED_BLACK,
                Tags.Blocks.DYED_BROWN, Tags.Blocks.DYED_RED, Tags.Blocks.DYED_ORANGE, Tags.Blocks.DYED_YELLOW,
                Tags.Blocks.DYED_LIME, Tags.Blocks.DYED_GREEN, Tags.Blocks.DYED_CYAN, Tags.Blocks.DYED_LIGHT_BLUE,
                Tags.Blocks.DYED_BLUE, Tags.Blocks.DYED_PURPLE, Tags.Blocks.DYED_MAGENTA, Tags.Blocks.DYED_PINK);
        tag(ModBlockTags.LAMPS).add(Blocks.REDSTONE_LAMP);
        tag(ModBlockTags.MOSSY).add(Blocks.MOSSY_COBBLESTONE, Blocks.MOSSY_STONE_BRICKS);

        tag(BlockTags.STONE_ORE_REPLACEABLES).add(ModBlocks.MOSSY_STONE.block().get());
        tag(BlockTags.DEEPSLATE_ORE_REPLACEABLES).add(ModBlocks.MOSSY_DEEPSLATE.block().get());
        tag(ModBlockTags.TUFF_ORE_REPLACEABLE).add(Blocks.TUFF, ModBlocks.MOSSY_TUFF.block().get());
        tag(ModBlockTags.GRANITE_ORE_REPLACEABLE).add(Blocks.GRANITE, ModBlocks.MOSSY_GRANITE.block().get());
        tag(ModBlockTags.DIORITE_ORE_REPLACEABLE).add(Blocks.DIORITE, ModBlocks.MOSSY_DIORITE.block().get());
        tag(ModBlockTags.ANDESITE_ORE_REPLACEABLE).add(Blocks.ANDESITE, ModBlocks.MOSSY_ANDESITE.block().get());
        tag(ModBlockTags.DRIPSTONE_ORE_REPLACEABLE).add(Blocks.DRIPSTONE_BLOCK, ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
        tag(ModBlockTags.CALCITE_ORE_REPLACEABLE).add(Blocks.CALCITE, ModBlocks.MOSSY_CALCITE.block().get());
        tag(ModBlockTags.BASALT_ORE_REPLACEABLE).add(Blocks.SMOOTH_BASALT);
        tag(ModBlockTags.CHALK_ORE_REPLACEABLE).add(RUBlocks.CHALK.get(), ModRUBlocks.MOSSY_CHALK.block().get());
        tag(ModBlockTags.ARGILLITE_ORE_REPLACEABLE).add(RUBlocks.ARGILLITE.get(), ModRUBlocks.MOSSY_ARGILLITE.block().get());
        tag(ModBlockTags.MOSSY_STONES).add(ModBlocks.MOSSY_STONE.block().get(), ModBlocks.MOSSY_DEEPSLATE.block().get(), ModBlocks.MOSSY_TUFF.block().get(),
                ModBlocks.MOSSY_GRANITE.block().get(), ModBlocks.MOSSY_DIORITE.block().get(), ModBlocks.MOSSY_ANDESITE.block().get(),
                ModBlocks.MOSSY_CALCITE.block().get(), ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get(),
                ModRUBlocks.MOSSY_CHALK.block().get(), ModRUBlocks.MOSSY_ARGILLITE.block().get());
        tag(BlockTags.DRIPSTONE_REPLACEABLE).add(Blocks.CALCITE, Blocks.DRIPSTONE_BLOCK)
                .addTag(ModBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addTag(ModBlockTags.ORES_IN_GROUND_CALCITE)
                .addTag(ModBlockTags.MOSSY_STONES);
        tag(BlockTags.LUSH_GROUND_REPLACEABLE).add(Blocks.CALCITE, Blocks.DRIPSTONE_BLOCK)
                .addTag(ModBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addTag(ModBlockTags.ORES_IN_GROUND_CALCITE)
                .addTag(ModBlockTags.MOSSY_STONES);
        tag(BlockTags.BATS_SPAWNABLE_ON).add(Blocks.CALCITE, Blocks.DRIPSTONE_BLOCK)
                .addTag(ModBlockTags.MOSSY_STONES);
    }
}
