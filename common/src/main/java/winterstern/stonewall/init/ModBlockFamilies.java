package winterstern.stonewall.init;

import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import winterstern.stonewall.init.registry.ModBlocks;

import java.util.Map;
import java.util.stream.Stream;

public class ModBlockFamilies {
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

    public static final BlockFamily STONE = familyBuilder(Blocks.STONE)
            .wall(ModBlocks.STONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_STONE = familyBuilder(Blocks.SMOOTH_STONE)
            .stairs(ModBlocks.SMOOTH_STONE_STAIRS.block().get())
            .wall(ModBlocks.SMOOTH_STONE_WALL.block().get())
            .button(ModBlocks.SMOOTH_STONE_BUTTON.block().get())
            .pressurePlate(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DEEPSLATE = familyBuilder(Blocks.DEEPSLATE)
            .slab(ModBlocks.DEEPSLATE_SLAB.block().get())
            .stairs(ModBlocks.DEEPSLATE_STAIRS.block().get())
            .wall(ModBlocks.DEEPSLATE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_DEEPSLATE = familyBuilder(Blocks.POLISHED_DEEPSLATE)
            .button(ModBlocks.POLISHED_DEEPSLATE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily GILDED_BLACKSTONE = familyBuilder(Blocks.GILDED_BLACKSTONE)
            .slab(ModBlocks.GILDED_BLACKSTONE_SLAB.block().get())
            .stairs(ModBlocks.GILDED_BLACKSTONE_STAIRS.block().get())
            .wall(ModBlocks.GILDED_BLACKSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_TUFF = familyBuilder(Blocks.POLISHED_TUFF)
            .button(ModBlocks.POLISHED_TUFF_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_TUFF_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_GRANITE = familyBuilder(Blocks.POLISHED_GRANITE)
            .wall(ModBlocks.POlISHED_GRANITE_WALL.block().get())
            .button(ModBlocks.POLISHED_GRANITE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_DIORITE = familyBuilder(Blocks.POLISHED_DIORITE)
            .wall(ModBlocks.POlISHED_DIORITE_WALL.block().get())
            .button(ModBlocks.POLISHED_DIORITE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ANDESITE = familyBuilder(Blocks.POLISHED_ANDESITE)
            .wall(ModBlocks.POlISHED_ANDESITE_WALL.block().get())
            .button(ModBlocks.POLISHED_ANDESITE_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily DRIPSTONE = familyBuilder(Blocks.DRIPSTONE_BLOCK)
            .slab(ModBlocks.DRIPSTONE_SLAB.block().get())
            .stairs(ModBlocks.DRIPSTONE_STAIRS.block().get())
            .wall(ModBlocks.DRIPSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CALCITE = familyBuilder(Blocks.CALCITE)
            .slab(ModBlocks.CALCITE_SLAB.block().get())
            .stairs(ModBlocks.CALCITE_STAIRS.block().get())
            .wall(ModBlocks.CALCITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily END_STONE = familyBuilder(Blocks.END_STONE)
            .slab(ModBlocks.END_STONE_SLAB.block().get())
            .stairs(ModBlocks.END_STONE_STAIRS.block().get())
            .wall(ModBlocks.END_STONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily NETHERRACK = familyBuilder(Blocks.NETHERRACK)
            .slab(ModBlocks.NETHERRACK_SLAB.block().get())
            .stairs(ModBlocks.NETHERRACK_STAIRS.block().get())
            .wall(ModBlocks.NETHERRACK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily PACKED_MUD = familyBuilder(Blocks.PACKED_MUD)
            .slab(ModBlocks.PACKED_MUD_SLAB.block().get())
            .stairs(ModBlocks.PACKED_MUD_STAIRS.block().get())
            .wall(ModBlocks.PACKED_MUD_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_BASALT = familyBuilder(Blocks.SMOOTH_BASALT)
            .slab(ModBlocks.SMOOTH_BASALT_SLAB.block().get())
            .stairs(ModBlocks.SMOOTH_BASALT_STAIRS.block().get())
            .wall(ModBlocks.SMOOTH_BASALT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BASALT = familyBuilder(Blocks.BASALT)
            .slab(ModBlocks.BASALT_SLAB.block().get())
            .stairs(ModBlocks.BASALT_STAIRS.block().get())
            .wall(ModBlocks.BASALT_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_BASALT = familyBuilder(Blocks.POLISHED_BASALT)
            .slab(ModBlocks.POLISHED_BASALT_SLAB.block().get())
            .stairs(ModBlocks.POLISHED_BASALT_STAIRS.block().get())
            .wall(ModBlocks.POLISHED_BASALT_WALL.block().get())
            .button(ModBlocks.POLISHED_BASALT_BUTTON.block().get())
            .pressurePlate(ModBlocks.POLISHED_BASALT_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily MALACHITE = familyBuilder(ModBlocks.MALACHITE_BLOCK.block().get())
            .slab(ModBlocks.MALACHITE_SLAB.block().get())
            .stairs(ModBlocks.MAlACHITE_STAIRS.block().get())
            .wall(ModBlocks.MALACHITE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
}