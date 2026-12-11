package masons_dream.registry.compat.DropsBackport;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import masons_dream.Constants;
import masons_dream.blocks.MDSlabBlock;
import masons_dream.blocks.MDStairBlock;
import masons_dream.services.Services;
import masons_dream.services.util.BlockWithItemRegistryHandle;

import java.util.function.Supplier;

public class MDReplacedBlocks {
    private MDReplacedBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    static BlockWithItemRegistryHandle<MDStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDSlabBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    //Colored Blocks:
    //Wool:

    public static BlockWithItemRegistryHandle<MDStairBlock> WHITE_WOOL_STAIRS =
            stairs("white_wool_stairs", () -> Blocks.WHITE_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIGHT_GRAY_WOOL_STAIRS =
            stairs("light_gray_wool_stairs", () -> Blocks.LIGHT_GRAY_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> GRAY_WOOL_STAIRS =
            stairs("gray_wool_stairs", () -> Blocks.GRAY_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> BLACK_WOOL_STAIRS =
            stairs("black_wool_stairs", () -> Blocks.BLACK_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> BROWN_WOOL_STAIRS =
            stairs("brown_wool_stairs", () -> Blocks.BROWN_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> RED_WOOL_STAIRS =
            stairs("red_wool_stairs", () -> Blocks.RED_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> ORANGE_WOOL_STAIRS =
            stairs("orange_wool_stairs", () -> Blocks.ORANGE_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> YELLOW_WOOL_STAIRS =
            stairs("yellow_wool_stairs", () -> Blocks.YELLOW_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIME_WOOL_STAIRS =
            stairs("lime_wool_stairs", () -> Blocks.LIME_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> GREEN_WOOL_STAIRS =
            stairs("green_wool_stairs", () -> Blocks.GREEN_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> CYAN_WOOL_STAIRS =
            stairs("cyan_wool_stairs", () -> Blocks.CYAN_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIGHT_BLUE_WOOL_STAIRS =
            stairs("light_blue_wool_stairs", () -> Blocks.LIGHT_BLUE_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> BLUE_WOOL_STAIRS =
            stairs("blue_wool_stairs", () -> Blocks.BLUE_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> PURPLE_WOOL_STAIRS =
            stairs("purple_wool_stairs", () -> Blocks.PURPLE_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> MAGENTA_WOOL_STAIRS =
            stairs("magenta_wool_stairs", () -> Blocks.MAGENTA_WOOL);
    public static BlockWithItemRegistryHandle<MDStairBlock> PINK_WOOL_STAIRS =
            stairs("pink_wool_stairs", () -> Blocks.PINK_WOOL);

    public static BlockWithItemRegistryHandle<MDSlabBlock> WHITE_WOOL_SLAB =
            slab("white_wool_slab", () -> Blocks.WHITE_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIGHT_GRAY_WOOL_SLAB =
            slab("light_gray_wool_slab", () -> Blocks.LIGHT_GRAY_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> GRAY_WOOL_SLAB =
            slab("gray_wool_slab", () -> Blocks.GRAY_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BLACK_WOOL_SLAB =
            slab("black_wool_slab", () -> Blocks.BLACK_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BROWN_WOOL_SLAB =
            slab("brown_wool_slab", () -> Blocks.BROWN_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> RED_WOOL_SLAB =
            slab("red_wool_slab", () -> Blocks.RED_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> ORANGE_WOOL_SLAB =
            slab("orange_wool_slab", () -> Blocks.ORANGE_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> YELLOW_WOOL_SLAB =
            slab("yellow_wool_slab", () -> Blocks.YELLOW_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIME_WOOL_SLAB =
            slab("lime_wool_slab", () -> Blocks.LIME_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> GREEN_WOOL_SLAB =
            slab("green_wool_slab", () -> Blocks.GREEN_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> CYAN_WOOL_SLAB =
            slab("cyan_wool_slab", () -> Blocks.CYAN_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIGHT_BLUE_WOOL_SLAB =
            slab("light_blue_wool_slab", () -> Blocks.LIGHT_BLUE_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BLUE_WOOL_SLAB =
            slab("blue_wool_slab", () -> Blocks.BLUE_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> PURPLE_WOOL_SLAB =
            slab("purple_wool_slab", () -> Blocks.PURPLE_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> MAGENTA_WOOL_SLAB =
            slab("magenta_wool_slab", () -> Blocks.MAGENTA_WOOL);
    public static BlockWithItemRegistryHandle<MDSlabBlock> PINK_WOOL_SLAB =
            slab("pink_wool_slab", () -> Blocks.PINK_WOOL);

    //Concrete:

    public static BlockWithItemRegistryHandle<MDStairBlock> WHITE_CONCRETE_STAIRS =
            stairs("white_concrete_stairs", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIGHT_GRAY_CONCRETE_STAIRS =
            stairs("light_gray_concrete_stairs", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> GRAY_CONCRETE_STAIRS =
            stairs("gray_concrete_stairs", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> BLACK_CONCRETE_STAIRS =
            stairs("black_concrete_stairs", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> BROWN_CONCRETE_STAIRS =
            stairs("brown_concrete_stairs", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> RED_CONCRETE_STAIRS =
            stairs("red_concrete_stairs", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> ORANGE_CONCRETE_STAIRS =
            stairs("orange_concrete_stairs", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> YELLOW_CONCRETE_STAIRS =
            stairs("yellow_concrete_stairs", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIME_CONCRETE_STAIRS =
            stairs("lime_concrete_stairs", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> GREEN_CONCRETE_STAIRS =
            stairs("green_concrete_stairs", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> CYAN_CONCRETE_STAIRS =
            stairs("cyan_concrete_stairs", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIGHT_BLUE_CONCRETE_STAIRS =
            stairs("light_blue_concrete_stairs", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> BLUE_CONCRETE_STAIRS =
            stairs("blue_concrete_stairs", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> PURPLE_CONCRETE_STAIRS =
            stairs("purple_concrete_stairs", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> MAGENTA_CONCRETE_STAIRS =
            stairs("magenta_concrete_stairs", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<MDStairBlock> PINK_CONCRETE_STAIRS =
            stairs("pink_concrete_stairs", () -> Blocks.PINK_CONCRETE);

    public static BlockWithItemRegistryHandle<MDSlabBlock> WHITE_CONCRETE_SLAB =
            slab("white_concrete_slab", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIGHT_GRAY_CONCRETE_SLAB =
            slab("light_gray_concrete_slab", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> GRAY_CONCRETE_SLAB =
            slab("gray_concrete_slab", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BLACK_CONCRETE_SLAB =
            slab("black_concrete_slab", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BROWN_CONCRETE_SLAB =
            slab("brown_concrete_slab", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> RED_CONCRETE_SLAB =
            slab("red_concrete_slab", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> ORANGE_CONCRETE_SLAB =
            slab("orange_concrete_slab", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> YELLOW_CONCRETE_SLAB =
            slab("yellow_concrete_slab", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIME_CONCRETE_SLAB =
            slab("lime_concrete_slab", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> GREEN_CONCRETE_SLAB =
            slab("green_concrete_slab", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> CYAN_CONCRETE_SLAB =
            slab("cyan_concrete_slab", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIGHT_BLUE_CONCRETE_SLAB =
            slab("light_blue_concrete_slab", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BLUE_CONCRETE_SLAB =
            slab("blue_concrete_slab", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> PURPLE_CONCRETE_SLAB =
            slab("purple_concrete_slab", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> MAGENTA_CONCRETE_SLAB =
            slab("magenta_concrete_slab", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<MDSlabBlock> PINK_CONCRETE_SLAB =
            slab("pink_concrete_slab", () -> Blocks.PINK_CONCRETE);

    static void addAlias(String name) {
        Services.REGISTRY.addBlockAlias(Identifier.withDefaultNamespace(name), Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
        Services.REGISTRY.addItemAlias(Identifier.withDefaultNamespace(name), Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
    }

    static void aliasForEachColor(String blocktype) {
        addAlias("white_" + blocktype);
        addAlias("light_gray_" + blocktype);
        addAlias("gray_" + blocktype);
        addAlias("black_" + blocktype);
        addAlias("brown_" + blocktype);
        addAlias("red_" + blocktype);
        addAlias("orange_" + blocktype);
        addAlias("yellow_" + blocktype);
        addAlias("lime_" + blocktype);
        addAlias("green_" + blocktype);
        addAlias("cyan_" + blocktype);
        addAlias("light_blue_" + blocktype);
        addAlias("blue_" + blocktype);
        addAlias("purple_" + blocktype);
        addAlias("magenta_" + blocktype);
        addAlias("pink_" + blocktype);
    }

    public static void aliasForEachType() {
        aliasForEachColor("wool_stairs");
        aliasForEachColor("wool_slab");
        aliasForEachColor("concrete_stairs");
        aliasForEachColor("concrete_slab");
    }
}
