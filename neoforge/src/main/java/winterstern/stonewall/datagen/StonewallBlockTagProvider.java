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
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                        switch (block) {
                            case ModButtonBlock modButtonBlock -> tag(BlockTags.STONE_BUTTONS).addOptional(block);
                            case ModPressurePlateBlock modPressurePlateBlock ->
                                    tag(BlockTags.STONE_PRESSURE_PLATES).addOptional(block);
                            case ModBlock modBlock when block.getDescriptionId().contains("cobbled") -> {
                                tag(Tags.Blocks.COBBLESTONES).addOptional(block);
                                if (block.getDescriptionId().contains("granite"))
                                    tag(ModBlockTags.COBBLESTONES_GRANITE).addOptional(block);
                                else if (block.getDescriptionId().contains("diorite"))
                                    tag(ModBlockTags.COBBLESTONES_DIORITE).addOptional(block);
                                else if (block.getDescriptionId().contains("andesite"))
                                    tag(ModBlockTags.COBBLESTONES_ANDESITE).addOptional(block);
                                else if (block.getDescriptionId().contains("tuff"))
                                    tag(ModBlockTags.COBBLESTONES_TUFF).addOptional(block);
                                else if (block.getDescriptionId().contains("dripstone"))
                                    tag(ModBlockTags.COBBLESTONES_DRIPSTONE).addOptional(block);
                                else if (block.getDescriptionId().contains("calcite"))
                                    tag(ModBlockTags.COBBLESTONES_CALCITE).addOptional(block);
                                else if (block.getDescriptionId().contains("chalk"))
                                    tag(ModBlockTags.COBBLESTONES_CHALK).addOptional(block);
                                else if (block.getDescriptionId().contains("argillite"))
                                    tag(ModBlockTags.COBBLESTONES_ARGILLITE).addOptional(block);
                            }
                            default -> {
                            }
                        }
                        if (block.getDescriptionId().contains("obsidian")) {
                            tag(BlockTags.NEEDS_DIAMOND_TOOL).addOptional(block);
                            tag(BlockTags.DRAGON_IMMUNE).addOptional(block);
                        } else if (block.getDescriptionId().contains("diamond")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                        } else if (block.getDescriptionId().contains("malachite")
                                || block.getDescriptionId().contains("lapis")
                                || block.getDescriptionId().contains("copper")
                                || block.getDescriptionId().contains("iron")) {
                            if (!block.getDescriptionId().contains("_ore")) {
                                tag(BlockTags.NEEDS_STONE_TOOL).addOptional(block);
                            }
                        } else if (block.getDescriptionId().contains("end")
                                || block.getDescriptionId().contains("purpur")) {
                            tag(BlockTags.DRAGON_IMMUNE).addOptional(block);
                        } else if (block.getDescriptionId().contains("netherrack") && (block instanceof ModBlock || block instanceof ModStairBlock || block instanceof ModSlabBlock)) {
                            tag(BlockTags.INFINIBURN_OVERWORLD).addOptional(block);
                            tag(BlockTags.INFINIBURN_NETHER).addOptional(block);
                            tag(BlockTags.INFINIBURN_END).addOptional(block);
                        } else if (block.getDescriptionId().contains("soul_sandstone")) {
                            if (block instanceof ModBlock || block instanceof ModStairBlock || block instanceof ModSlabBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).addOptional(block);
                                tag(BlockTags.SOUL_SPEED_BLOCKS).addOptional(block);
                            } else if (block instanceof ModWallBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).addOptional(block);
                            }

                        } else if (block.getDescriptionId().contains("amethyst") && !block.getDescriptionId().contains("adorned")) {
                            tag(BlockTags.CRYSTAL_SOUND_BLOCKS).addOptional(block);
                            if (!(block instanceof ModButtonBlock || block instanceof ModPressurePlateBlock)) {
                                tag(BlockTags.VIBRATION_RESONATORS).addOptional(block);
                            }
                        } else if (block.getDescriptionId().contains("rose_quartz") && !block.getDescriptionId().contains("adorned")) {
                            tag(BlockTags.CRYSTAL_SOUND_BLOCKS).addOptional(block);
                            if (!(block instanceof ModButtonBlock || block instanceof ModPressurePlateBlock)) {
                                tag(BlockTags.VIBRATION_RESONATORS).addOptional(block);
                            }
                        }
                    } else if (block.getDescriptionId().contains("snow")) {
                        tag(BlockTags.MINEABLE_WITH_SHOVEL).addOptional(block);
                        if (block.getDescriptionId().contains("packed_snow")) {
                            tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                        }
                    } else if (block.getDescriptionId().contains("bone")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                    }

                    if (block.getDescriptionId().contains("wool")
                    || block.getDescriptionId().contains("concrete")
                    || block.getDescriptionId().contains("terracotta")
                    || block.getDescriptionId().contains("glass")
                    || block.getDescriptionId().contains("lamp")) {
                        if (block.getDescriptionId().contains("wool")) {
                            tag(BlockTags.DAMPENS_VIBRATIONS).addOptional(block);
                            tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS).addOptional(block);
                        }
                        if (block.getDescriptionId().contains("lamp")) {
                            tag(ModBlockTags.LAMPS).addOptional(block);
                        }
                        if (block.getDescriptionId().contains("white")) tag(Tags.Blocks.DYED_WHITE).addOptional(block);
                        else if (block.getDescriptionId().contains("light_gray")) tag(Tags.Blocks.DYED_LIGHT_GRAY).addOptional(block);
                        else if (block.getDescriptionId().contains("gray")) tag(Tags.Blocks.DYED_GRAY).addOptional(block);
                        else if (block.getDescriptionId().contains("black")) tag(Tags.Blocks.DYED_BLACK).addOptional(block);
                        else if (block.getDescriptionId().contains("brown")) tag(Tags.Blocks.DYED_BROWN).addOptional(block);
                        else if (block.getDescriptionId().contains("red")) tag(Tags.Blocks.DYED_RED).addOptional(block);
                        else if (block.getDescriptionId().contains("orange")) tag(Tags.Blocks.DYED_ORANGE).addOptional(block);
                        else if (block.getDescriptionId().contains("yellow")) tag(Tags.Blocks.DYED_YELLOW).addOptional(block);
                        else if (block.getDescriptionId().contains("lime")) tag(Tags.Blocks.DYED_LIME).addOptional(block);
                        else if (block.getDescriptionId().contains("green")) tag(Tags.Blocks.DYED_GREEN).addOptional(block);
                        else if (block.getDescriptionId().contains("cyan")) tag(Tags.Blocks.DYED_CYAN).addOptional(block);
                        else if (block.getDescriptionId().contains("light_blue")) tag(Tags.Blocks.DYED_LIGHT_BLUE).addOptional(block);
                        else if (block.getDescriptionId().contains("blue")) tag(Tags.Blocks.DYED_BLUE).addOptional(block);
                        else if (block.getDescriptionId().contains("purple")) tag(Tags.Blocks.DYED_PURPLE).addOptional(block);
                        else if (block.getDescriptionId().contains("magenta")) tag(Tags.Blocks.DYED_MAGENTA).addOptional(block);
                        else if (block.getDescriptionId().contains("pink")) tag(Tags.Blocks.DYED_PINK).addOptional(block);
                    }

                    if (block instanceof ModSlabBlock) {
                        tag(BlockTags.SLABS).addOptional(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_SLABS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_SLABS).addOptional(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(ModBlockTags.SOULSANDSTONE_SLABS).addOptional(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_SLABS).addOptional(block);
                        }
                    } else if (block instanceof ModStairBlock) {
                        tag(BlockTags.STAIRS).addOptional(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_STAIRS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_STAIRS).addOptional(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(ModBlockTags.SOULSANDSTONE_STAIRS).addOptional(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_STAIRS).addOptional(block);
                        }
                    } else if (block instanceof ModWallBlock) {
                        tag(BlockTags.WALLS).addOptional(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(ModBlockTags.SANDSTONE_WALLS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(ModBlockTags.RED_SANDSTONE_WALLS).addOptional(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(ModBlockTags.SOULSANDSTONE_WALLS).addOptional(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else tag(ModBlockTags.UNCOLORED_SANDSTONE_WALLS).addOptional(block);
                        }
                    } else if (block instanceof ModFenceBlock) {
                        tag(BlockTags.FENCES).addOptional(block);
                    } else if (block instanceof ModFenceGateBlock) {
                        tag(BlockTags.FENCE_GATES).addOptional(block);
                    } else if (block instanceof ModDoorBlock) {
                        tag(BlockTags.DOORS).addOptional(block);
                    } else if (block instanceof ModTrapdoorBlock) {
                        tag(BlockTags.TRAPDOORS).addOptional(block);
                    } else if (block instanceof ModButtonBlock) {
                        tag(BlockTags.BUTTONS).addOptional(block);
                    } else if (block instanceof ModPressurePlateBlock) {
                        tag(BlockTags.PRESSURE_PLATES).addOptional(block);
                    } else if (block.getDescriptionId().contains("ore")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                        tag(Tags.Blocks.ORES).addOptional(block);
                        if (block.getDescriptionId().contains("deepslate")) {
                            tag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE).addOptional(block);
                        } else if (block.getDescriptionId().contains("tuff")){
                            tag(ModBlockTags.ORES_IN_GROUND_TUFF).addOptional(block);
                        } else if (block.getDescriptionId().contains("granite")){
                            tag(ModBlockTags.ORES_IN_GROUND_GRANITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("diorite")){
                            tag(ModBlockTags.ORES_IN_GROUND_DIORITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("andesite")){
                            tag(ModBlockTags.ORES_IN_GROUND_ANDESITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("dripstone")){
                            tag(ModBlockTags.ORES_IN_GROUND_DRIPSTONE).addOptional(block);
                        } else if (block.getDescriptionId().contains("calcite")){
                            tag(ModBlockTags.ORES_IN_GROUND_CALCITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("basalt")){
                            tag(ModBlockTags.ORES_IN_GROUND_BASALT).addOptional(block);
                        } else if (block.getDescriptionId().contains("chalk")){
                            tag(ModBlockTags.ORES_IN_GROUND_CHALK).addOptional(block);
                        } else if (block.getDescriptionId().contains("argillite")){
                            tag(ModBlockTags.ORES_IN_GROUND_ARGILLITE).addOptional(block);
                        } else {
                            tag(Tags.Blocks.ORES_IN_GROUND_STONE).addOptional(block);
                        }
                        if (block.getDescriptionId().contains("coal")) {
                            tag(BlockTags.COAL_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_COAL).addOptional(block);
                        } else if (block.getDescriptionId().contains("iron")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(block);
                            tag(BlockTags.IRON_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_IRON).addOptional(block);
                        } else if (block.getDescriptionId().contains("copper")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(block);
                            tag(BlockTags.COPPER_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                            tag(Tags.Blocks.ORES_COPPER).addOptional(block);
                        } else if (block.getDescriptionId().contains("gold")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.GOLD_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_GOLD).addOptional(block);
                            tag(BlockTags.GUARDED_BY_PIGLINS).addOptional(block);
                        } else if (block.getDescriptionId().contains("redstone")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.REDSTONE_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                            tag(Tags.Blocks.ORES_REDSTONE).addOptional(block);
                        } else if (block.getDescriptionId().contains("emerald")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.EMERALD_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_EMERALD).addOptional(block);
                        } else if (block.getDescriptionId().contains("lapis")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.LAPIS_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                            tag(Tags.Blocks.ORES_LAPIS).addOptional(block);
                        } else if (block.getDescriptionId().contains("diamond")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.DIAMOND_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_DIAMOND).addOptional(block);
                        } else if (block.getDescriptionId().contains("malachite")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(block);
                            tag(ModBlockTags.C_MALACHITE_ORES).addOptional(block);
                            tag(ModBlockTags.MALACHITE_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                        }
                    } else if (block instanceof ModBlock){
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_BLOCKS).addOptional(block);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_BLOCKS).addOptional(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(ModBlockTags.SOULSANDSTONE_BLOCKS).addOptional(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_BLOCKS).addOptional(block);
                        }
                        if (block.getDescriptionId().contains("mossy_")) {
                            tag(ModBlockTags.MOSSY).addOptional(block);
                        }
                    }
                }
        );

        // Adds blocks to tags manually
        tag(ModBlockTags.SANDSTONE_WALLS).addOptional(Blocks.SANDSTONE_WALL).addOptional(Blocks.RED_SANDSTONE_WALL);
        tag(ModBlockTags.UNCOLORED_SANDSTONE_WALLS).addOptional(Blocks.SANDSTONE_WALL);
        tag(ModBlockTags.RED_SANDSTONE_WALLS).addOptional(Blocks.RED_SANDSTONE_WALL);
        tag(BlockTags.DRAGON_IMMUNE).addOptional(Blocks.END_STONE_BRICKS)
                .addOptional(Blocks.END_STONE_BRICK_SLAB)
                .addOptional(Blocks.END_STONE_BRICK_STAIRS)
                .addOptional(Blocks.END_STONE_BRICK_WALL)
                .addOptional(Blocks.PURPUR_BLOCK)
                .addOptional(Blocks.PURPUR_PILLAR)
                .addOptional(Blocks.PURPUR_SLAB)
                .addOptional(Blocks.PURPUR_STAIRS);
        tag(Tags.Blocks.DYED).addOptionalTags(Tags.Blocks.DYED_WHITE, Tags.Blocks.DYED_LIGHT_GRAY, Tags.Blocks.DYED_GRAY, Tags.Blocks.DYED_BLACK,
                Tags.Blocks.DYED_BROWN, Tags.Blocks.DYED_RED, Tags.Blocks.DYED_ORANGE, Tags.Blocks.DYED_YELLOW,
                Tags.Blocks.DYED_LIME, Tags.Blocks.DYED_GREEN, Tags.Blocks.DYED_CYAN, Tags.Blocks.DYED_LIGHT_BLUE,
                Tags.Blocks.DYED_BLUE, Tags.Blocks.DYED_PURPLE, Tags.Blocks.DYED_MAGENTA, Tags.Blocks.DYED_PINK);
        tag(ModBlockTags.LAMPS).addOptional(Blocks.REDSTONE_LAMP);
        tag(ModBlockTags.MOSSY).addOptional(Blocks.MOSSY_COBBLESTONE)
                .addOptional(Blocks.MOSSY_STONE_BRICKS)
                .addOptional(RUBlocks.MOSSY_STONE.get());

        tag(BlockTags.STONE_ORE_REPLACEABLES).addOptional(ModBlocks.MOSSY_STONE.block().get());
        tag(BlockTags.DEEPSLATE_ORE_REPLACEABLES).addOptional(ModBlocks.MOSSY_DEEPSLATE.block().get());
        tag(ModBlockTags.TUFF_ORE_REPLACEABLE).addOptional(Blocks.TUFF).addOptional(ModBlocks.MOSSY_TUFF.block().get());
        tag(ModBlockTags.GRANITE_ORE_REPLACEABLE).addOptional(Blocks.GRANITE).addOptional(ModBlocks.MOSSY_GRANITE.block().get());
        tag(ModBlockTags.DIORITE_ORE_REPLACEABLE).addOptional(Blocks.DIORITE).addOptional(ModBlocks.MOSSY_DIORITE.block().get());
        tag(ModBlockTags.ANDESITE_ORE_REPLACEABLE).addOptional(Blocks.ANDESITE).addOptional(ModBlocks.MOSSY_ANDESITE.block().get());
        tag(ModBlockTags.DRIPSTONE_ORE_REPLACEABLE).addOptional(Blocks.DRIPSTONE_BLOCK).addOptional(ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
        tag(ModBlockTags.CALCITE_ORE_REPLACEABLE).addOptional(Blocks.CALCITE).addOptional(ModBlocks.MOSSY_CALCITE.block().get());
        tag(ModBlockTags.BASALT_ORE_REPLACEABLE).addOptional(Blocks.SMOOTH_BASALT);
        tag(ModBlockTags.CHALK_ORE_REPLACEABLE)
                .addOptional(RUBlocks.CHALK.get())
                .addOptional(ModRUBlocks.MOSSY_CHALK.block().get());
        tag(ModBlockTags.ARGILLITE_ORE_REPLACEABLE)
                .addOptional(RUBlocks.ARGILLITE.get())
                .addOptional(ModRUBlocks.MOSSY_ARGILLITE.block().get());
        tag(ModBlockTags.MOSSY_STONES)
                .addOptional(ModBlocks.MOSSY_STONE.block().get())
                .addOptional(ModBlocks.MOSSY_DEEPSLATE.block().get())
                .addOptional(ModBlocks.MOSSY_TUFF.block().get())
                .addOptional(ModBlocks.MOSSY_GRANITE.block().get())
                .addOptional(ModBlocks.MOSSY_DIORITE.block().get())
                .addOptional(ModBlocks.MOSSY_ANDESITE.block().get())
                .addOptional(ModBlocks.MOSSY_CALCITE.block().get())
                .addOptional(ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get())
                .addOptional(ModRUBlocks.MOSSY_CHALK.block().get())
                .addOptional(ModRUBlocks.MOSSY_ARGILLITE.block().get());
        tag(BlockTags.DRIPSTONE_REPLACEABLE).addOptional(Blocks.CALCITE).addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(ModBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addOptionalTag(ModBlockTags.ORES_IN_GROUND_CALCITE)
                .addOptionalTag(ModBlockTags.MOSSY_STONES);
        tag(BlockTags.LUSH_GROUND_REPLACEABLE).addOptional(Blocks.CALCITE).addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(ModBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addOptionalTag(ModBlockTags.ORES_IN_GROUND_CALCITE)
                .addOptionalTag(ModBlockTags.MOSSY_STONES);
        tag(BlockTags.BATS_SPAWNABLE_ON).addOptional(Blocks.CALCITE).addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(ModBlockTags.MOSSY_STONES);
        tag(ModBlockTags.STONES_OVERWORLD).addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .addOptional(Blocks.TUFF)
                .addOptional(Blocks.GRANITE)
                .addOptional(Blocks.DIORITE)
                .addOptional(Blocks.ANDESITE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptional(Blocks.CALCITE)
                .addOptional(RUBlocks.ARGILLITE.get())
                .addOptional(RUBlocks.CHALK.get());
    }
}
