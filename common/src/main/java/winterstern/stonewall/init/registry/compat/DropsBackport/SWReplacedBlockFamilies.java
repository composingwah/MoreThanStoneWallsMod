package winterstern.stonewall.init.registry.compat.DropsBackport;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;
import java.util.stream.Stream;

public class SWReplacedBlockFamilies {
    public static final Map<Block, BlockFamily> BLOCK_BLOCK_FAMILY_MAP = Maps.<Block, BlockFamily>newHashMap();

    private static BlockFamily.Builder familyBuilder(Block baseBlock) {
        BlockFamily.Builder blockFamily$Builder = new BlockFamily.Builder(baseBlock);
        BlockFamily blockFamily = BLOCK_BLOCK_FAMILY_MAP.put(baseBlock, blockFamily$Builder.getFamily());
        if (blockFamily != null) {
            throw new IllegalStateException("Duplicate family definition for " + String.valueOf(BuiltInRegistries.BLOCK.getKey(baseBlock)));
        } else {
            return blockFamily$Builder;
        }
    }

    public static Stream<BlockFamily> getAllFamilies() {
        return BLOCK_BLOCK_FAMILY_MAP.values().stream();
    }



    public static final BlockFamily WHITE_WOOL = familyBuilder(Blocks.WHITE_WOOL)
            .slab(SWReplacedBlocks.WHITE_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.WHITE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIGHT_GRAY_WOOL = familyBuilder(Blocks.LIGHT_GRAY_WOOL)
            .slab(SWReplacedBlocks.LIGHT_GRAY_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.LIGHT_GRAY_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily GRAY_WOOL = familyBuilder(Blocks.GRAY_WOOL)
            .slab(SWReplacedBlocks.GRAY_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.GRAY_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BLACK_WOOL = familyBuilder(Blocks.BLACK_WOOL)
            .slab(SWReplacedBlocks.BLACK_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.BLACK_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BROWN_WOOL = familyBuilder(Blocks.BROWN_WOOL)
            .slab(SWReplacedBlocks.BROWN_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.BROWN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily RED_WOOL = familyBuilder(Blocks.RED_WOOL)
            .slab(SWReplacedBlocks.RED_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.RED_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily ORANGE_WOOL = familyBuilder(Blocks.ORANGE_WOOL)
            .slab(SWReplacedBlocks.ORANGE_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.ORANGE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily YELLOW_WOOL = familyBuilder(Blocks.YELLOW_WOOL)
            .slab(SWReplacedBlocks.YELLOW_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.YELLOW_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIME_WOOL = familyBuilder(Blocks.LIME_WOOL)
            .slab(SWReplacedBlocks.LIME_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.LIME_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily GREEN_WOOL = familyBuilder(Blocks.GREEN_WOOL)
            .slab(SWReplacedBlocks.GREEN_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.GREEN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily CYAN_WOOL = familyBuilder(Blocks.CYAN_WOOL)
            .slab(SWReplacedBlocks.CYAN_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.CYAN_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily LIGHT_BLUE_WOOL = familyBuilder(Blocks.LIGHT_BLUE_WOOL)
            .slab(SWReplacedBlocks.LIGHT_BLUE_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.LIGHT_BLUE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily BLUE_WOOL = familyBuilder(Blocks.BLUE_WOOL)
            .slab(SWReplacedBlocks.BLUE_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.BLUE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily PURPLE_WOOL = familyBuilder(Blocks.PURPLE_WOOL)
            .slab(SWReplacedBlocks.PURPLE_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.PURPLE_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily MAGENTA_WOOL = familyBuilder(Blocks.MAGENTA_WOOL)
            .slab(SWReplacedBlocks.MAGENTA_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.MAGENTA_WOOL_STAIRS.block().get())
            .getFamily();
    public static final BlockFamily PINK_WOOL = familyBuilder(Blocks.PINK_WOOL)
            .slab(SWReplacedBlocks.PINK_WOOL_SLAB.block().get())
            .stairs(SWReplacedBlocks.PINK_WOOL_STAIRS.block().get())
            .getFamily();


    public static final BlockFamily WHITE_CONCRETE = familyBuilder(Blocks.WHITE_CONCRETE)
            .slab(SWReplacedBlocks.WHITE_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.WHITE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIGHT_GRAY_CONCRETE = familyBuilder(Blocks.LIGHT_GRAY_CONCRETE)
            .slab(SWReplacedBlocks.LIGHT_GRAY_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.LIGHT_GRAY_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GRAY_CONCRETE = familyBuilder(Blocks.GRAY_CONCRETE)
            .slab(SWReplacedBlocks.GRAY_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.GRAY_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_CONCRETE = familyBuilder(Blocks.BLACK_CONCRETE)
            .slab(SWReplacedBlocks.BLACK_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.BLACK_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BROWN_CONCRETE = familyBuilder(Blocks.BROWN_CONCRETE)
            .slab(SWReplacedBlocks.BROWN_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.BROWN_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily RED_CONCRETE = familyBuilder(Blocks.RED_CONCRETE)
            .slab(SWReplacedBlocks.RED_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.RED_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_CONCRETE = familyBuilder(Blocks.ORANGE_CONCRETE)
            .slab(SWReplacedBlocks.ORANGE_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.ORANGE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily YELLOW_CONCRETE = familyBuilder(Blocks.YELLOW_CONCRETE)
            .slab(SWReplacedBlocks.YELLOW_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.YELLOW_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIME_CONCRETE = familyBuilder(Blocks.LIME_CONCRETE)
            .slab(SWReplacedBlocks.LIME_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.LIME_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GREEN_CONCRETE = familyBuilder(Blocks.GREEN_CONCRETE)
            .slab(SWReplacedBlocks.GREEN_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.GREEN_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CYAN_CONCRETE = familyBuilder(Blocks.CYAN_CONCRETE)
            .slab(SWReplacedBlocks.CYAN_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.CYAN_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily LIGHT_BLUE_CONCRETE = familyBuilder(Blocks.LIGHT_BLUE_CONCRETE)
            .slab(SWReplacedBlocks.LIGHT_BLUE_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.LIGHT_BLUE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLUE_CONCRETE = familyBuilder(Blocks.BLUE_CONCRETE)
            .slab(SWReplacedBlocks.BLUE_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.BLUE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PURPLE_CONCRETE = familyBuilder(Blocks.PURPLE_CONCRETE)
            .slab(SWReplacedBlocks.PURPLE_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.PURPLE_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MAGENTA_CONCRETE = familyBuilder(Blocks.MAGENTA_CONCRETE)
            .slab(SWReplacedBlocks.MAGENTA_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.MAGENTA_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PINK_CONCRETE = familyBuilder(Blocks.PINK_CONCRETE)
            .slab(SWReplacedBlocks.PINK_CONCRETE_SLAB.block().get())
            .stairs(SWReplacedBlocks.PINK_CONCRETE_STAIRS.block().get())
            .generateStonecutterRecipe().getFamily();
}
