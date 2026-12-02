package winterstern.stonewall.datagen;

import biomesoplenty.api.block.BOPBlocks;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.naturespirit.registration.NSTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.rebel459.drops_backport.registry.DBBlocks;
import net.regions_unexplored.registry.RUBlocks;
import net.regions_unexplored.registry.tag.RUBlockTags;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.block.*;
import winterstern.stonewall.init.block.gem.SWBuddingGemBlock;
import winterstern.stonewall.init.block.gem.SWGemClusterBlock;
import winterstern.stonewall.init.registry.SWBlockTags;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlocks;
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
                || block.getDescriptionId().contains("emerald")
                || block.getDescriptionId().contains("diamond")
                || block.getDescriptionId().contains("citrine")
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
                || block.getDescriptionId().contains("argillite")
                || block.getDescriptionId().contains("travertine")
                || block.getDescriptionId().contains("chert")
        ) {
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
                    if (block instanceof SWBuddingGemBlock) tag(Tags.Blocks.BUDDING_BLOCKS);
                    if (block instanceof SWGemClusterBlock) {
                        if (block.getDescriptionId().contains("cluster")) tag(Tags.Blocks.CLUSTERS);
                        else tag(Tags.Blocks.BUDS);
                    }
                    if (isStone(block)) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                        switch (block) {
                            case SWButtonBlock modButtonBlock -> tag(BlockTags.STONE_BUTTONS).addOptional(block);
                            case SWPressurePlateBlock modPressurePlateBlock ->
                                    tag(BlockTags.STONE_PRESSURE_PLATES).addOptional(block);
                            case SWBlock modBlock when block.getDescriptionId().contains("cobbled") -> {
                                tag(Tags.Blocks.COBBLESTONES).addOptional(block);
                                if (block.getDescriptionId().contains("granite"))
                                    tag(SWBlockTags.COBBLESTONES_GRANITE).addOptional(block);
                                else if (block.getDescriptionId().contains("diorite"))
                                    tag(SWBlockTags.COBBLESTONES_DIORITE).addOptional(block);
                                else if (block.getDescriptionId().contains("andesite"))
                                    tag(SWBlockTags.COBBLESTONES_ANDESITE).addOptional(block);
                                else if (block.getDescriptionId().contains("tuff"))
                                    tag(SWBlockTags.COBBLESTONES_TUFF).addOptional(block);
                                else if (block.getDescriptionId().contains("dripstone"))
                                    tag(SWBlockTags.COBBLESTONES_DRIPSTONE).addOptional(block);
                                else if (block.getDescriptionId().contains("calcite"))
                                    tag(SWBlockTags.COBBLESTONES_CALCITE).addOptional(block);
                                else if (block.getDescriptionId().contains("chalk"))
                                    tag(SWBlockTags.COBBLESTONES_CHALK).addOptional(block);
                                else if (block.getDescriptionId().contains("argillite"))
                                    tag(SWBlockTags.COBBLESTONES_ARGILLITE).addOptional(block);
                                else if (block.getDescriptionId().contains("travertine"))
                                    tag(SWBlockTags.COBBLESTONES_TRAVERTINE).addOptional(block);
                                else if (block.getDescriptionId().contains("chert"))
                                    tag(SWBlockTags.COBBLESTONES_CHERT).addOptional(block);
                            }
                            default -> {
                            }
                        }
                        if (block.getDescriptionId().contains("obsidian")) {
                            tag(BlockTags.NEEDS_DIAMOND_TOOL).addOptional(block);
                            tag(BlockTags.DRAGON_IMMUNE).addOptional(block);
                        } else if (block.getDescriptionId().contains("diamond")
                                || block.getDescriptionId().contains("emerald")
                                || block.getDescriptionId().contains("gold")) {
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
                        } else if (block.getDescriptionId().contains("netherrack") && (block instanceof SWBlock || block instanceof SWStairBlock || block instanceof SWSlabBlock)) {
                            tag(BlockTags.INFINIBURN_OVERWORLD).addOptional(block);
                            tag(BlockTags.INFINIBURN_NETHER).addOptional(block);
                            tag(BlockTags.INFINIBURN_END).addOptional(block);
                        } else if (block.getDescriptionId().contains("soul_sandstone")) {
                            if (block instanceof SWBlock || block instanceof SWStairBlock || block instanceof SWSlabBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).addOptional(block);
                                tag(BlockTags.SOUL_SPEED_BLOCKS).addOptional(block);
                            } else if (block instanceof SWWallBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).addOptional(block);
                            }

                        } else if ((block.getDescriptionId().contains("amethyst")
                                || block.getDescriptionId().contains("citrine")
                                || block.getDescriptionId().contains("rose_quartz"))
                                && !block.getDescriptionId().contains("adorned")) {
                            tag(BlockTags.CRYSTAL_SOUND_BLOCKS).addOptional(block);
                            if (!(block instanceof SWButtonBlock || block instanceof SWPressurePlateBlock)) {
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
                            tag(SWBlockTags.LAMPS).addOptional(block);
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

                    if (block instanceof SWSlabBlock) {
                        tag(BlockTags.SLABS).addOptional(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_SLABS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_SLABS).addOptional(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(SWBlockTags.SOULSANDSTONE_SLABS).addOptional(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else if (block.getDescriptionId().contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_SLABS).addOptional(block);
                        }
                    } else if (block instanceof SWStairBlock) {
                        tag(BlockTags.STAIRS).addOptional(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_STAIRS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_STAIRS).addOptional(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(SWBlockTags.SOULSANDSTONE_STAIRS).addOptional(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else if (block.getDescriptionId().contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_STAIRS).addOptional(block);
                        }
                    } else if (block instanceof SWWallBlock) {
                        tag(BlockTags.WALLS).addOptional(block);
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(SWBlockTags.SANDSTONE_WALLS);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(SWBlockTags.RED_SANDSTONE_WALLS).addOptional(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(SWBlockTags.SOULSANDSTONE_WALLS).addOptional(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else if (block.getDescriptionId().contains("pink_sandstone"));
                            else tag(SWBlockTags.UNCOLORED_SANDSTONE_WALLS).addOptional(block);
                        }
                    } else if (block instanceof SWFenceBlock) {
                        tag(BlockTags.FENCES).addOptional(block);
                    } else if (block instanceof SWFenceGateBlock) {
                        tag(BlockTags.FENCE_GATES).addOptional(block);
                    } else if (block instanceof SWDoorBlock) {
                        tag(BlockTags.DOORS).addOptional(block);
                    } else if (block instanceof SWTrapdoorBlock) {
                        tag(BlockTags.TRAPDOORS).addOptional(block);
                    } else if (block instanceof SWButtonBlock) {
                        tag(BlockTags.BUTTONS).addOptional(block);
                    } else if (block instanceof SWPressurePlateBlock) {
                        tag(BlockTags.PRESSURE_PLATES).addOptional(block);
                    } else if (block.getDescriptionId().contains("ore")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                        tag(Tags.Blocks.ORES).addOptional(block);
                        if (block.getDescriptionId().contains("deepslate")) {
                            tag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE).addOptional(block);
                        } else if (block.getDescriptionId().contains("tuff")){
                            tag(SWBlockTags.ORES_IN_GROUND_TUFF).addOptional(block);
                        } else if (block.getDescriptionId().contains("granite")){
                            tag(SWBlockTags.ORES_IN_GROUND_GRANITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("diorite")){
                            tag(SWBlockTags.ORES_IN_GROUND_DIORITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("andesite")){
                            tag(SWBlockTags.ORES_IN_GROUND_ANDESITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("dripstone")){
                            tag(SWBlockTags.ORES_IN_GROUND_DRIPSTONE).addOptional(block);
                        } else if (block.getDescriptionId().contains("calcite")){
                            tag(SWBlockTags.ORES_IN_GROUND_CALCITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("basalt")){
                            tag(SWBlockTags.ORES_IN_GROUND_BASALT).addOptional(block);
                        } else if (block.getDescriptionId().contains("chalk")){
                            tag(SWBlockTags.ORES_IN_GROUND_CHALK).addOptional(block);
                        } else if (block.getDescriptionId().contains("argillite")){
                            tag(SWBlockTags.ORES_IN_GROUND_ARGILLITE).addOptional(block);
                        } else if (block.getDescriptionId().contains("travertine")){
                            tag(SWBlockTags.ORES_IN_GROUND_TRAVERTINE).addOptional(block);
                        } else if (block.getDescriptionId().contains("chert")){
                            tag(SWBlockTags.ORES_IN_GROUND_CHERT).addOptional(block);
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
                            tag(SWBlockTags.C_MALACHITE_ORES).addOptional(block);
                            tag(SWBlockTags.MALACHITE_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                        }
                    } else if (block instanceof SWBlock){
                        if (block.getDescriptionId().contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_BLOCKS).addOptional(block);
                            if (block.getDescriptionId().contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_BLOCKS).addOptional(block);
                            else if (block.getDescriptionId().contains("soul_sandstone")) tag(SWBlockTags.SOULSANDSTONE_BLOCKS).addOptional(block);
                            else if (block.getDescriptionId().contains("white_sandstone"));
                            else if (block.getDescriptionId().contains("orange_sandstone"));
                            else if (block.getDescriptionId().contains("black_sandstone"));
                            else if (block.getDescriptionId().contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_BLOCKS).addOptional(block);
                        }
                        if (block.getDescriptionId().contains("mossy_")) {
                            tag(SWBlockTags.MOSSY).addOptional(block);
                        }
                    }
                }
        );

        // Adds blocks to tags manually
        tag(BlockTags.FOXES_SPAWNABLE_ON)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.GOATS_SPAWNABLE_ON)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.RABBITS_SPAWNABLE_ON)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.WOLVES_SPAWNABLE_ON)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.GEODE_INVALID_BLOCKS)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.AZALEA_ROOT_REPLACEABLE)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.ICE_SPIKE_REPLACEABLE)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.AZALEA_GROWS_ON)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(SWBlockTags.SANDSTONE_WALLS)
                .addOptional(Blocks.SANDSTONE_WALL)
                .addOptional(Blocks.RED_SANDSTONE_WALL);
        tag(SWBlockTags.UNCOLORED_SANDSTONE_WALLS)
                .addOptional(Blocks.SANDSTONE_WALL);
        tag(SWBlockTags.RED_SANDSTONE_WALLS)
                .addOptional(Blocks.RED_SANDSTONE_WALL);
        tag(BlockTags.DRAGON_IMMUNE)
                .addOptional(Blocks.END_STONE_BRICKS)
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
        tag(SWBlockTags.LAMPS).addOptional(Blocks.REDSTONE_LAMP);
        tag(SWBlockTags.MOSSY).addOptional(Blocks.MOSSY_COBBLESTONE)
                .addOptional(Blocks.MOSSY_STONE_BRICKS)
                .addOptional(RUBlocks.MOSSY_STONE.get())
                .addOptional(NSBlocks.TRAVERTINE.getMossyCobbled().get())
                .addOptional(NSBlocks.TRAVERTINE.getMossyBricks().get());
        tag(BlockTags.STONE_ORE_REPLACEABLES)
                .addOptional(SWBlocks.MOSSY_STONE.block().get());
        tag(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
                .addOptional(SWBlocks.MOSSY_DEEPSLATE.block().get());
        tag(SWBlockTags.TUFF_ORE_REPLACEABLE)
                .addOptional(Blocks.TUFF)
                .addOptional(SWBlocks.MOSSY_TUFF.block().get());
        tag(SWBlockTags.GRANITE_ORE_REPLACEABLE)
                .addOptional(Blocks.GRANITE)
                .addOptional(SWBlocks.MOSSY_GRANITE.block().get());
        tag(SWBlockTags.DIORITE_ORE_REPLACEABLE)
                .addOptional(Blocks.DIORITE)
                .addOptional(SWBlocks.MOSSY_DIORITE.block().get());
        tag(SWBlockTags.ANDESITE_ORE_REPLACEABLE)
                .addOptional(Blocks.ANDESITE)
                .addOptional(SWBlocks.MOSSY_ANDESITE.block().get());
        tag(SWBlockTags.DRIPSTONE_ORE_REPLACEABLE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptional(SWBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
        tag(SWBlockTags.CALCITE_ORE_REPLACEABLE)
                .addOptional(Blocks.CALCITE)
                .addOptional(SWBlocks.MOSSY_CALCITE.block().get());
        tag(SWBlockTags.BASALT_ORE_REPLACEABLE
        ).addOptional(Blocks.SMOOTH_BASALT);
        tag(SWBlockTags.CHALK_ORE_REPLACEABLE)
                .addOptional(RUBlocks.CHALK.get())
                .addOptional(SWCompatRUBlocks.MOSSY_CHALK.block().get());
        tag(SWBlockTags.ARGILLITE_ORE_REPLACEABLE)
                .addOptional(RUBlocks.ARGILLITE.get())
                .addOptional(SWCompatRUBlocks.MOSSY_ARGILLITE.block().get());
        tag(SWBlockTags.TRAVERTINE_ORE_REPLACEABLE)
                .addOptional(NSBlocks.TRAVERTINE.getBase().get())
                .addOptional(SWCompatNSBlocks.MOSSY_TRAVERTINE.block().get());
        tag(SWBlockTags.CHERT_ORE_REPLACEABLE)
                .addOptional(NSBlocks.CHERT.getBase().get())
                .addOptional(NSBlocks.KAOLIN.get())
                .addOptional(NSBlocks.YELLOW_KAOLIN.get())
                .addOptional(SWCompatNSBlocks.MOSSY_CHERT.block().get());
        tag(SWBlockTags.NS_MIRROR_CHERT_ORE_REPLACEABLE)
                .addOptionalTag(SWBlockTags.CHERT_ORE_REPLACEABLE);
        tag(SWBlockTags.ORES_IN_GROUND_CHERT)
                .addOptional(NSBlocks.CHERT_COAL_ORE.get())
                .addOptional(NSBlocks.CHERT_COPPER_ORE.get())
                .addOptional(NSBlocks.CHERT_IRON_ORE.get())
                .addOptional(NSBlocks.CHERT_GOLD_ORE.get())
                .addOptional(NSBlocks.CHERT_REDSTONE_ORE.get())
                .addOptional(NSBlocks.CHERT_LAPIS_ORE.get())
                .addOptional(NSBlocks.CHERT_EMERALD_ORE.get())
                .addOptional(NSBlocks.CHERT_DIAMOND_ORE.get());
        tag(SWBlockTags.MOSSY_STONES)
                .addOptional(SWBlocks.MOSSY_STONE.block().get())
                .addOptional(SWBlocks.MOSSY_DEEPSLATE.block().get())
                .addOptional(SWBlocks.MOSSY_TUFF.block().get())
                .addOptional(SWBlocks.MOSSY_GRANITE.block().get())
                .addOptional(SWBlocks.MOSSY_DIORITE.block().get())
                .addOptional(SWBlocks.MOSSY_ANDESITE.block().get())
                .addOptional(SWBlocks.MOSSY_CALCITE.block().get())
                .addOptional(SWBlocks.MOSSY_DRIPSTONE_BLOCK.block().get())
                .addOptional(SWCompatRUBlocks.MOSSY_CHALK.block().get())
                .addOptional(SWCompatRUBlocks.MOSSY_ARGILLITE.block().get());
        tag(BlockTags.DRIPSTONE_REPLACEABLE)
                .addOptional(Blocks.CALCITE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(SWBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addOptionalTag(SWBlockTags.ORES_IN_GROUND_CALCITE)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(BlockTags.LUSH_GROUND_REPLACEABLE)
                .addOptional(Blocks.CALCITE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(SWBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addOptionalTag(SWBlockTags.ORES_IN_GROUND_CALCITE)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(BlockTags.BATS_SPAWNABLE_ON).addOptional(Blocks.CALCITE).addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(SWBlockTags.STONES_OVERWORLD)
                .addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .addOptionalTag(SWBlockTags.MOSSY_STONES)
                .addOptionalTag(Tags.Blocks.STONES)
                .addOptional(Blocks.TUFF)
                .addOptional(Blocks.GRANITE)
                .addOptional(Blocks.DIORITE)
                .addOptional(Blocks.ANDESITE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptional(Blocks.CALCITE)
                .addOptional(Blocks.SMOOTH_BASALT)
                .addOptional(RUBlocks.ARGILLITE.get())
                .addOptional(RUBlocks.CHALK.get())
                .addOptional(NSBlocks.CHERT.getBase().get())
                .addOptional(NSBlocks.TRAVERTINE.getBase().get())
                .addOptionalTag(NSTags.Blocks.KAOLIN)
                .addOptionalTag(NSTags.Blocks.CHALK);
        tag(SWBlockTags.NATURAL_UNDERGROUND_BLOCKS)
                .addOptionalTag(SWBlockTags.STONES_OVERWORLD)
                .addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .addOptionalTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .addOptionalTag(BlockTags.DRIPSTONE_REPLACEABLE)
                .addOptionalTag(BlockTags.COAL_ORES)
                .addOptionalTag(BlockTags.COPPER_ORES)
                .addOptionalTag(BlockTags.IRON_ORES)
                .addOptionalTag(BlockTags.GOLD_ORES)
                .addOptionalTag(BlockTags.LAPIS_ORES)
                .addOptionalTag(BlockTags.EMERALD_ORES)
                .addOptionalTag(BlockTags.DIAMOND_ORES)
                .addOptionalTag(BlockTags.REDSTONE_ORES)
                .addOptionalTag(SWBlockTags.MALACHITE_ORES)
                .addOptionalTag(BlockTags.TERRACOTTA)
                .addOptionalTag(BlockTags.DIRT)
                .addOptionalTag(BlockTags.SAND)
                .addOptionalTag(BlockTags.BASE_STONE_NETHER)
                .addOptionalTag(BlockTags.NETHER_CARVER_REPLACEABLES)
                .addOptionalTag(BlockTags.MOSS_REPLACEABLE)
                .addOptionalTag(BlockTags.MOSS_BLOCKS)
                .addOptionalTag(Tags.Blocks.ORES)
                .addOptionalTag(Tags.Blocks.STONES)
                .addOptionalTag(Tags.Blocks.GRAVELS)
                .addOptionalTag(Tags.Blocks.SANDS)
                .addOptionalTag(Tags.Blocks.SANDSTONE_BLOCKS)
                .addOptionalTag(Tags.Blocks.NETHERRACKS)
                .addOptionalTag(Tags.Blocks.OBSIDIANS)
                .addOptionalTag(Tags.Blocks.END_STONES)
                .addOptionalTag(Tags.Blocks.COBBLESTONES)
                .addOptionalTag(RUBlockTags.PEAT_ALL)
                .addOptionalTag(RUBlockTags.SILT_ALL)
                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(Blocks.SANDSTONE)
                .addOptional(Blocks.RED_SANDSTONE)
                .addOptional(Blocks.DIRT)
                .addOptional(Blocks.GRAVEL)
                .addOptional(Blocks.COARSE_DIRT)
                .addOptional(Blocks.MUD)
                .addOptional(Blocks.PODZOL)
                .addOptional(Blocks.GRASS_BLOCK)
                .addOptional(Blocks.MYCELIUM)
                .addOptional(Blocks.CLAY)
                .addOptional(Blocks.SNOW_BLOCK)
                .addOptional(Blocks.PACKED_ICE)
                .addOptional(Blocks.BLUE_ICE)
                .addOptional(Blocks.BASALT)
                .addOptional(Blocks.BLACKSTONE)
                .addOptional(Blocks.GILDED_BLACKSTONE)
                .addOptional(Blocks.MAGMA_BLOCK)
                .addOptional(Blocks.CRIMSON_NYLIUM)
                .addOptional(Blocks.WARPED_NYLIUM)
                .addOptional(Blocks.BONE_BLOCK)
                .addOptional(DBBlocks.SULFUR.getBase().asBlock())
                .addOptional(DBBlocks.POTENT_SULFUR.asBlock())
                .addOptional(DBBlocks.CINNABAR.getBase().asBlock())
                .addOptional(RUBlocks.MOSSY_STONE.get())
                .addOptional(RUBlocks.STONE_GRASS_BLOCK.get())
                .addOptional(RUBlocks.ARGILLITE_GRASS_BLOCK.get())
                .addOptional(RUBlocks.CHALK_GRASS_BLOCK.get())
                .addOptional(RUBlocks.DEEPSLATE_GRASS_BLOCK.get())
                .addOptional(RUBlocks.PRISMOSS.get())
                .addOptional(RUBlocks.DEEPSLATE_PRISMOSS.get())
                .addOptional(RUBlocks.BRIMSPROUT_NYLIUM.get())
                .addOptional(RUBlocks.MYCOTOXIC_NYLIUM.get())
                .addOptional(RUBlocks.DEEPSLATE_VIRIDESCENT_NYLIUM.get())
                .addOptional(RUBlocks.VIRIDESCENT_NYLIUM.get())
                .addOptional(RUBlocks.GLISTERING_NYLIUM.get())
                .addOptional(RUBlocks.COBALT_NYLIUM.get())
                .addOptional(RUBlocks.ALPHA_GRASS_BLOCK.get())
                .addOptional(RUBlocks.OVERGROWN_BONE_BLOCK.get())
                .addOptional(BOPBlocks.GLOWING_MOSS_BLOCK)
                .addOptional(BOPBlocks.BRIMSTONE)
                .addOptional(BOPBlocks.MOSSY_BLACK_SAND)
                .addOptional(NSBlocks.CHERT.getBase().get())
                .addOptional(NSBlocks.TRAVERTINE.getBase().get())
                .addOptionalTag(NSTags.Blocks.KAOLIN)
                .addOptionalTag(NSTags.Blocks.CHALK);
        tag(SWBlockTags.STONY_CLIFFS_REPLACEABLE)
                .addOptionalTag(RUBlockTags.SILT_ALL)
                .addOptionalTag(RUBlockTags.PEAT_ALL)
                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(Blocks.DIRT)
                .addOptional(Blocks.COARSE_DIRT)
                .addOptional(Blocks.GRASS_BLOCK)
                .addOptional(Blocks.GRAVEL)
                .addOptional(Blocks.SAND)
                .addOptional(Blocks.MUD)
                .addOptional(Blocks.PODZOL)
                .addOptional(Blocks.MYCELIUM)
                .addOptional(Blocks.CLAY)
                .addOptional(BOPBlocks.MOSSY_BLACK_SAND)
                .addOptional(BOPBlocks.BLACK_SAND)
                .addOptional(BOPBlocks.ORANGE_SAND)
                .addOptional(BOPBlocks.WHITE_SAND)
                .addOptional(RUBlocks.ASHEN_DIRT.get())
                .addOptional(RUBlocks.ASHEN_GRASS.get());
        tag(SWBlockTags.PACKED_SNOW_REPLACEABLE)
                .addOptional(Blocks.SNOW_BLOCK)
                .addOptional(Blocks.PACKED_ICE)
                .addOptional(Blocks.BLUE_ICE)
                .addOptional(Blocks.POWDER_SNOW)
                .addOptional(Blocks.GRAVEL)
                .addOptional(Blocks.MOSS_BLOCK)
                .addOptionalTag(RUBlockTags.SILT_ALL)
                .addOptionalTag(RUBlockTags.PEAT_ALL)
                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(Blocks.DIRT)
                .addOptional(Blocks.COARSE_DIRT)
                .addOptional(Blocks.GRASS_BLOCK)
                .addOptional(Blocks.GRAVEL)
                .addOptional(Blocks.SAND)
                .addOptional(Blocks.MUD)
                .addOptional(Blocks.PODZOL)
                .addOptional(Blocks.MYCELIUM)
                .addOptional(Blocks.STONE)
                .addOptional(NSBlocks.RED_MOSS_BLOCK.get());
        tag(BlockTags.GEODE_INVALID_BLOCKS)
                .addOptional(SWBlocks.PACKED_SNOW.block().get());
        tag(SWBlockTags.EXPOSED_PRISMARINE_GEODE_CANNOT_REPLACE)
                .addOptional(Blocks.WATER)
                .addOptional(Blocks.BUBBLE_COLUMN)
                .addOptional(Blocks.SEA_PICKLE)
                .addOptional(Blocks.SEAGRASS)
                .addOptional(Blocks.TALL_SEAGRASS)
                .addOptional(Blocks.KELP)
                .addOptional(Blocks.KELP_PLANT)
                .addOptionalTag(BlockTags.CORAL_BLOCKS)
                .addOptionalTag(BlockTags.CORALS)
                .addOptionalTag(BlockTags.WALL_CORALS)
                .addOptionalTag(BlockTags.CORAL_PLANTS)
                .addOptionalTag(BlockTags.FEATURES_CANNOT_REPLACE)
                .addOptionalTag(BlockTags.AIR)
                .addOptionalTag(BlockTags.GEODE_INVALID_BLOCKS);
        tag(BlockTags.MOSS_REPLACEABLE)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(BlockTags.BATS_SPAWNABLE_ON)
                .addOptional(Blocks.AMETHYST_BLOCK)
                .addOptional(SWBlocks.CITRINE_BLOCK.block().get())
                .addOptional(SWBlocks.RAW_EMERALD.block().get())
                .addOptional(SWBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get())
                .addOptionalTag(SWBlockTags.MOSSY_STONES)
                .addOptionalTag(Tags.Blocks.ORES)
                .addOptionalTag(Tags.Blocks.BUDDING_BLOCKS)
                .addOptionalTag(Tags.Blocks.BUDS)
                .addOptionalTag(Tags.Blocks.CLUSTERS);
        tag(BlockTags.SUPPORTS_AZALEA)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_BIG_DRIPLEAF)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_DRY_VEGETATION)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_SMALL_DRIPLEAF)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_STEM_FRUIT)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(RUBlockTags.CATTAIL_CAN_SURVIVE_ON)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
        tag(RUBlockTags.SUPPORTS_GRASS_SPROUTS)
                .addOptionalTag(SWBlockTags.MOSSY_STONES);
    }
}
