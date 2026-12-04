package winterstern.stonewall.init.registry.compat.DropsBackport;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.block.SWSlabBlock;
import winterstern.stonewall.init.block.SWStairBlock;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.util.function.Supplier;

public class SWReplacedBlocks {
    private SWReplacedBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    static BlockWithItemRegistryHandle<SWStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<SWSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new SWSlabBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    //Colored Blocks:
    //Wool:

    public static BlockWithItemRegistryHandle<SWStairBlock> WHITE_WOOL_STAIRS =
            stairs("white_wool_stairs", () -> Blocks.WHITE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_GRAY_WOOL_STAIRS =
            stairs("light_gray_wool_stairs", () -> Blocks.LIGHT_GRAY_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> GRAY_WOOL_STAIRS =
            stairs("gray_wool_stairs", () -> Blocks.GRAY_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLACK_WOOL_STAIRS =
            stairs("black_wool_stairs", () -> Blocks.BLACK_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> BROWN_WOOL_STAIRS =
            stairs("brown_wool_stairs", () -> Blocks.BROWN_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> RED_WOOL_STAIRS =
            stairs("red_wool_stairs", () -> Blocks.RED_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> ORANGE_WOOL_STAIRS =
            stairs("orange_wool_stairs", () -> Blocks.ORANGE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> YELLOW_WOOL_STAIRS =
            stairs("yellow_wool_stairs", () -> Blocks.YELLOW_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIME_WOOL_STAIRS =
            stairs("lime_wool_stairs", () -> Blocks.LIME_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> GREEN_WOOL_STAIRS =
            stairs("green_wool_stairs", () -> Blocks.GREEN_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> CYAN_WOOL_STAIRS =
            stairs("cyan_wool_stairs", () -> Blocks.CYAN_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_BLUE_WOOL_STAIRS =
            stairs("light_blue_wool_stairs", () -> Blocks.LIGHT_BLUE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLUE_WOOL_STAIRS =
            stairs("blue_wool_stairs", () -> Blocks.BLUE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> PURPLE_WOOL_STAIRS =
            stairs("purple_wool_stairs", () -> Blocks.PURPLE_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> MAGENTA_WOOL_STAIRS =
            stairs("magenta_wool_stairs", () -> Blocks.MAGENTA_WOOL);
    public static BlockWithItemRegistryHandle<SWStairBlock> PINK_WOOL_STAIRS =
            stairs("pink_wool_stairs", () -> Blocks.PINK_WOOL);

    public static BlockWithItemRegistryHandle<SWSlabBlock> WHITE_WOOL_SLAB =
            slab("white_wool_slab", () -> Blocks.WHITE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_GRAY_WOOL_SLAB =
            slab("light_gray_wool_slab", () -> Blocks.LIGHT_GRAY_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GRAY_WOOL_SLAB =
            slab("gray_wool_slab", () -> Blocks.GRAY_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLACK_WOOL_SLAB =
            slab("black_wool_slab", () -> Blocks.BLACK_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BROWN_WOOL_SLAB =
            slab("brown_wool_slab", () -> Blocks.BROWN_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> RED_WOOL_SLAB =
            slab("red_wool_slab", () -> Blocks.RED_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> ORANGE_WOOL_SLAB =
            slab("orange_wool_slab", () -> Blocks.ORANGE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> YELLOW_WOOL_SLAB =
            slab("yellow_wool_slab", () -> Blocks.YELLOW_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIME_WOOL_SLAB =
            slab("lime_wool_slab", () -> Blocks.LIME_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GREEN_WOOL_SLAB =
            slab("green_wool_slab", () -> Blocks.GREEN_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> CYAN_WOOL_SLAB =
            slab("cyan_wool_slab", () -> Blocks.CYAN_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_BLUE_WOOL_SLAB =
            slab("light_blue_wool_slab", () -> Blocks.LIGHT_BLUE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLUE_WOOL_SLAB =
            slab("blue_wool_slab", () -> Blocks.BLUE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PURPLE_WOOL_SLAB =
            slab("purple_wool_slab", () -> Blocks.PURPLE_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> MAGENTA_WOOL_SLAB =
            slab("magenta_wool_slab", () -> Blocks.MAGENTA_WOOL);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PINK_WOOL_SLAB =
            slab("pink_wool_slab", () -> Blocks.PINK_WOOL);

    //Concrete:

    public static BlockWithItemRegistryHandle<SWStairBlock> WHITE_CONCRETE_STAIRS =
            stairs("white_concrete_stairs", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_GRAY_CONCRETE_STAIRS =
            stairs("light_gray_concrete_stairs", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> GRAY_CONCRETE_STAIRS =
            stairs("gray_concrete_stairs", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLACK_CONCRETE_STAIRS =
            stairs("black_concrete_stairs", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> BROWN_CONCRETE_STAIRS =
            stairs("brown_concrete_stairs", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> RED_CONCRETE_STAIRS =
            stairs("red_concrete_stairs", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> ORANGE_CONCRETE_STAIRS =
            stairs("orange_concrete_stairs", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> YELLOW_CONCRETE_STAIRS =
            stairs("yellow_concrete_stairs", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIME_CONCRETE_STAIRS =
            stairs("lime_concrete_stairs", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> GREEN_CONCRETE_STAIRS =
            stairs("green_concrete_stairs", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> CYAN_CONCRETE_STAIRS =
            stairs("cyan_concrete_stairs", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> LIGHT_BLUE_CONCRETE_STAIRS =
            stairs("light_blue_concrete_stairs", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> BLUE_CONCRETE_STAIRS =
            stairs("blue_concrete_stairs", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> PURPLE_CONCRETE_STAIRS =
            stairs("purple_concrete_stairs", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> MAGENTA_CONCRETE_STAIRS =
            stairs("magenta_concrete_stairs", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<SWStairBlock> PINK_CONCRETE_STAIRS =
            stairs("pink_concrete_stairs", () -> Blocks.PINK_CONCRETE);

    public static BlockWithItemRegistryHandle<SWSlabBlock> WHITE_CONCRETE_SLAB =
            slab("white_concrete_slab", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_GRAY_CONCRETE_SLAB =
            slab("light_gray_concrete_slab", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GRAY_CONCRETE_SLAB =
            slab("gray_concrete_slab", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLACK_CONCRETE_SLAB =
            slab("black_concrete_slab", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BROWN_CONCRETE_SLAB =
            slab("brown_concrete_slab", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> RED_CONCRETE_SLAB =
            slab("red_concrete_slab", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> ORANGE_CONCRETE_SLAB =
            slab("orange_concrete_slab", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> YELLOW_CONCRETE_SLAB =
            slab("yellow_concrete_slab", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIME_CONCRETE_SLAB =
            slab("lime_concrete_slab", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> GREEN_CONCRETE_SLAB =
            slab("green_concrete_slab", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> CYAN_CONCRETE_SLAB =
            slab("cyan_concrete_slab", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> LIGHT_BLUE_CONCRETE_SLAB =
            slab("light_blue_concrete_slab", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> BLUE_CONCRETE_SLAB =
            slab("blue_concrete_slab", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PURPLE_CONCRETE_SLAB =
            slab("purple_concrete_slab", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> MAGENTA_CONCRETE_SLAB =
            slab("magenta_concrete_slab", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<SWSlabBlock> PINK_CONCRETE_SLAB =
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
