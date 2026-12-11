package masons_dream.registry.compat.DropsBackport;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;
import java.util.stream.Stream;

@SuppressWarnings("unused")
public class MDReplacedBlockFamilies {
    public static final Map<Block, BlockFamily> BLOCK_BLOCK_FAMILY_MAP = Maps.newHashMap();

    private static BlockFamily.Builder familyBuilder(Block baseBlock) {
        BlockFamily.Builder blockFamily$Builder = new BlockFamily.Builder(baseBlock);
        BlockFamily blockFamily = BLOCK_BLOCK_FAMILY_MAP.put(baseBlock, blockFamily$Builder.getFamily());
        if (blockFamily != null) {
            throw new IllegalStateException("Duplicate family definition for " + BuiltInRegistries.BLOCK.getKey(baseBlock));
        } else {
            return blockFamily$Builder;
        }
    }

    public static Stream<BlockFamily> getAllFamilies() {
        return BLOCK_BLOCK_FAMILY_MAP.values().stream();
    }



    public static final BlockFamily WHITE_WOOL = familyBuilder(Blocks.WHITE_WOOL)
            .slab(MDReplacedBlocks.WHITE_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.WHITE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIGHT_GRAY_WOOL = familyBuilder(Blocks.LIGHT_GRAY_WOOL)
            .slab(MDReplacedBlocks.LIGHT_GRAY_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.LIGHT_GRAY_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily GRAY_WOOL = familyBuilder(Blocks.GRAY_WOOL)
            .slab(MDReplacedBlocks.GRAY_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.GRAY_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BLACK_WOOL = familyBuilder(Blocks.BLACK_WOOL)
            .slab(MDReplacedBlocks.BLACK_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.BLACK_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BROWN_WOOL = familyBuilder(Blocks.BROWN_WOOL)
            .slab(MDReplacedBlocks.BROWN_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.BROWN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily RED_WOOL = familyBuilder(Blocks.RED_WOOL)
            .slab(MDReplacedBlocks.RED_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.RED_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily ORANGE_WOOL = familyBuilder(Blocks.ORANGE_WOOL)
            .slab(MDReplacedBlocks.ORANGE_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.ORANGE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily YELLOW_WOOL = familyBuilder(Blocks.YELLOW_WOOL)
            .slab(MDReplacedBlocks.YELLOW_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.YELLOW_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIME_WOOL = familyBuilder(Blocks.LIME_WOOL)
            .slab(MDReplacedBlocks.LIME_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.LIME_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily GREEN_WOOL = familyBuilder(Blocks.GREEN_WOOL)
            .slab(MDReplacedBlocks.GREEN_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.GREEN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily CYAN_WOOL = familyBuilder(Blocks.CYAN_WOOL)
            .slab(MDReplacedBlocks.CYAN_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.CYAN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIGHT_BLUE_WOOL = familyBuilder(Blocks.LIGHT_BLUE_WOOL)
            .slab(MDReplacedBlocks.LIGHT_BLUE_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.LIGHT_BLUE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BLUE_WOOL = familyBuilder(Blocks.BLUE_WOOL)
            .slab(MDReplacedBlocks.BLUE_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.BLUE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily PURPLE_WOOL = familyBuilder(Blocks.PURPLE_WOOL)
            .slab(MDReplacedBlocks.PURPLE_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.PURPLE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily MAGENTA_WOOL = familyBuilder(Blocks.MAGENTA_WOOL)
            .slab(MDReplacedBlocks.MAGENTA_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.MAGENTA_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily PINK_WOOL = familyBuilder(Blocks.PINK_WOOL)
            .slab(MDReplacedBlocks.PINK_WOOL_SLAB.block().get())
            .stairs(MDReplacedBlocks.PINK_WOOL_STAIRS.block().get())
            .getFamily();


    public static final BlockFamily WHITE_CONCRETE = familyBuilder(Blocks.WHITE_CONCRETE)
            .slab(MDReplacedBlocks.WHITE_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.WHITE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIGHT_GRAY_CONCRETE = familyBuilder(Blocks.LIGHT_GRAY_CONCRETE)
            .slab(MDReplacedBlocks.LIGHT_GRAY_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.LIGHT_GRAY_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GRAY_CONCRETE = familyBuilder(Blocks.GRAY_CONCRETE)
            .slab(MDReplacedBlocks.GRAY_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.GRAY_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_CONCRETE = familyBuilder(Blocks.BLACK_CONCRETE)
            .slab(MDReplacedBlocks.BLACK_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.BLACK_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BROWN_CONCRETE = familyBuilder(Blocks.BROWN_CONCRETE)
            .slab(MDReplacedBlocks.BROWN_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.BROWN_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RED_CONCRETE = familyBuilder(Blocks.RED_CONCRETE)
            .slab(MDReplacedBlocks.RED_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.RED_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_CONCRETE = familyBuilder(Blocks.ORANGE_CONCRETE)
            .slab(MDReplacedBlocks.ORANGE_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.ORANGE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily YELLOW_CONCRETE = familyBuilder(Blocks.YELLOW_CONCRETE)
            .slab(MDReplacedBlocks.YELLOW_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.YELLOW_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIME_CONCRETE = familyBuilder(Blocks.LIME_CONCRETE)
            .slab(MDReplacedBlocks.LIME_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.LIME_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GREEN_CONCRETE = familyBuilder(Blocks.GREEN_CONCRETE)
            .slab(MDReplacedBlocks.GREEN_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.GREEN_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CYAN_CONCRETE = familyBuilder(Blocks.CYAN_CONCRETE)
            .slab(MDReplacedBlocks.CYAN_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.CYAN_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIGHT_BLUE_CONCRETE = familyBuilder(Blocks.LIGHT_BLUE_CONCRETE)
            .slab(MDReplacedBlocks.LIGHT_BLUE_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.LIGHT_BLUE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLUE_CONCRETE = familyBuilder(Blocks.BLUE_CONCRETE)
            .slab(MDReplacedBlocks.BLUE_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.BLUE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PURPLE_CONCRETE = familyBuilder(Blocks.PURPLE_CONCRETE)
            .slab(MDReplacedBlocks.PURPLE_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.PURPLE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MAGENTA_CONCRETE = familyBuilder(Blocks.MAGENTA_CONCRETE)
            .slab(MDReplacedBlocks.MAGENTA_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.MAGENTA_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PINK_CONCRETE = familyBuilder(Blocks.PINK_CONCRETE)
            .slab(MDReplacedBlocks.PINK_CONCRETE_SLAB.block().get())
            .stairs(MDReplacedBlocks.PINK_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
}
