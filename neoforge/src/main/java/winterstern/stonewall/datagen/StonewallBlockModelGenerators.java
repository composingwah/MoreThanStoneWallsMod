package winterstern.stonewall.datagen;

import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.init.block.HorizontalPane;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.compat.BOP.ModBOPBlockFamilies;
import winterstern.stonewall.init.registry.compat.BOP.ModBOPBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.ModDBBlockFamilies;
import winterstern.stonewall.init.registry.compat.DropsBackport.ModDBBlocks;
import winterstern.stonewall.init.registry.compat.RU.ModRUBlockFamilies;
import winterstern.stonewall.init.registry.compat.RU.ModRUBlocks;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class StonewallBlockModelGenerators extends BlockModelGenerators {

    public StonewallBlockModelGenerators(Consumer<BlockModelDefinitionGenerator> blockStateOutput, ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
        super(blockStateOutput, itemModelOutput, modelOutput);
    }

    public static Material magma() {
        Identifier id = BuiltInRegistries.BLOCK.getKey(Blocks.MAGMA_BLOCK);
        return new Material(id.withPath("block/magma"));
    }

    private static final Map<Block, String> TEXTURE_FOLDERS = Map.of(
            ModBlocks.MALACHITE_ORE.block().get(), "",
            ModBlocks.DEEPSLATE_MALACHITE_ORE.block().get(), "",
            Blocks.REDSTONE_LAMP, ""
    );

    private static final Set<Block> BOP_COMPAT_BLOCKS = collectBlocks(ModBOPBlocks.class);
    private static final Set<Block> RU_COMPAT_BLOCKS = collectBlocks(ModRUBlocks.class);
    private static final Set<Block> DB_COMPAT_BLOCKS = collectBlocks(ModDBBlocks.class);

    private static Set<Block> collectBlocks(Class<?> registryClass) {
        Set<Block> blocks = new HashSet<>();
        for (Field field : registryClass.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers())
                    && BlockWithItemRegistryHandle.class.isAssignableFrom(field.getType())) {
                try {
                    BlockWithItemRegistryHandle<?> handle = (BlockWithItemRegistryHandle<?>) field.get(null);
                    blocks.add(handle.block().get());
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return blocks;
    }

    private static String folder (Block block) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        String path = id.getPath();
        String correctFolder = BOP_COMPAT_BLOCKS.contains(block) ? "bop_compat/"
                : RU_COMPAT_BLOCKS.contains(block) ? "ru_compat/"
                  : DB_COMPAT_BLOCKS.contains(block) ? "drop_backport_compat/"
                    : path.endsWith("_lamp") ? "colored_lamps/"
                      : path.endsWith("_ore") ? "extra_ores/"
                        : "";
        return TEXTURE_FOLDERS.getOrDefault(block, correctFolder);
    }

    private static Material texture(Block block, String suffix) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        String folder = folder(block);
        return new Material(id.withPath(
                p ->
                        folder == null
                                ? "block/" + p + suffix
                                : "block/" + folder + p + suffix
        ));
    }
    private static Material texture(Block block) {
        return texture(block, "");
    }

    private static final Set<BlockFamily.Variant> OWN_TEXTURE_VARIANTS = Set.of(
            BlockFamily.Variant.BRICKS, BlockFamily.Variant.CHISELED, BlockFamily.Variant.COBBLED,
            BlockFamily.Variant.CRACKED, BlockFamily.Variant.CUT, BlockFamily.Variant.MOSAIC,
            BlockFamily.Variant.POLISHED, BlockFamily.Variant.TILES
    );

    public void folderedCubeModel(Block block) {
        Material texture = texture(block);
        Identifier model = ModelTemplates.CUBE_ALL.create(
                block,
                TextureMapping.cube(texture),
                modelOutput
        );
        blockStateOutput.accept(
                createSimpleBlock(block, plainVariant(model))
        );
        registerSimpleItemModel(block, model);
    }

    public void folderedPillarModel(Block pillar, String suffixSide, String suffixTop) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.SIDE, texture(pillar, suffixSide))
                .put(TextureSlot.END, texture(pillar, suffixTop));
        Identifier model = ModelTemplates.CUBE_COLUMN.create(
                pillar, textures, modelOutput
        );
        blockStateOutput.accept(
                createAxisAlignedPillarBlock(pillar, plainVariant(model))
        );
    }
    public void folderedPillarModel(Block pillar, String suffixTop) {
        folderedPillarModel(pillar, "", suffixTop);
    }
    public void folderedPillarModel(Block pillar) {
        folderedPillarModel(pillar,  "_top");
    }

    @Override
    public @NonNull BlockFamilyProvider familyWithExistingFullBlock(@NonNull Block fullBlock) {
        // Provides the TextureMappings for BlockFamilies, derived from the full block
        TextureMapping mapping;
        if (fullBlock == Blocks.BASALT || fullBlock == Blocks.POLISHED_BASALT || fullBlock == Blocks.BONE_BLOCK) {
            mapping = TexturedModel.COLUMN_WITH_WALL.get(fullBlock).getMapping();
            mapping.put(TextureSlot.SIDE, texture(fullBlock, "_side"));
        } else if (fullBlock == Blocks.SMOOTH_STONE) {
            mapping = TexturedModel.COLUMN.get(Blocks.SMOOTH_STONE_SLAB).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.SMOOTH_STONE_SLAB, "_side"));
            mapping.put(TextureSlot.TOP, texture(Blocks.SMOOTH_STONE, ""));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.SMOOTH_STONE, ""));
        } else if (fullBlock == ModBlocks.MOSSY_SMOOTH_STONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(ModBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(ModBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get(), "_side"));
            mapping.put(TextureSlot.TOP, texture(ModBlocks.MOSSY_SMOOTH_STONE.block().get(), ""));
            mapping.put(TextureSlot.BOTTOM, texture(ModBlocks.MOSSY_SMOOTH_STONE.block().get(), ""));
        } else if (fullBlock == ModBlocks.SMOOTH_END_STONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(ModBlocks.SMOOTH_END_STONE_SLAB.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(ModBlocks.SMOOTH_END_STONE_SLAB.block().get(), "_side"));
            mapping.put(TextureSlot.TOP, texture(ModBlocks.SMOOTH_END_STONE.block().get(), ""));
            mapping.put(TextureSlot.BOTTOM, texture(ModBlocks.SMOOTH_END_STONE.block().get(), ""));
        } else if (fullBlock == Blocks.SNOW_BLOCK) {
            mapping = TexturedModel.CUBE.get(Blocks.SNOW).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.TOP, texture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.SNOW, ""));
        } else if (fullBlock == ModBlocks.SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.CUBE_TOP_BOTTOM.get(ModBlocks.SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(ModBlocks.SOUL_SANDSTONE.block().get(), ""));
            mapping.put(TextureSlot.TOP, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_bottom"));
        } else if (fullBlock == ModBlocks.CUT_SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(ModBlocks.CUT_SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(ModBlocks.CUT_SOUL_SANDSTONE.block().get(), ""));
            mapping.put(TextureSlot.TOP, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.CUBE.get(ModBlocks.CUT_SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.TOP, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == Blocks.REDSTONE_LAMP) {
            mapping = TexturedModel.CUBE.get(Blocks.REDSTONE_LAMP).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.TOP, texture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.REDSTONE_LAMP, "_on"));
        } else if (fullBlock == ModBlocks.MOSSY_DEEPSLATE.block().get()) {
            mapping = TexturedModel.COLUMN_WITH_WALL.get(ModBlocks.MOSSY_DEEPSLATE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(fullBlock));
            mapping.put(TextureSlot.TOP, texture(fullBlock, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(fullBlock, "_top"));
        } else if (fullBlock == Blocks.MAGMA_BLOCK) {
            mapping = TexturedModel.CUBE.get(Blocks.MAGMA_BLOCK).getMapping();
            mapping.put(TextureSlot.SIDE, magma());
            mapping.put(TextureSlot.TOP, magma());
            mapping.put(TextureSlot.BOTTOM, magma());

            //BOPCompat

        } else if (fullBlock == BOPBlocks.CUT_WHITE_SANDSTONE) {
            mapping = TexturedModel.CUBE.get(BOPBlocks.CUT_WHITE_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(BOPBlocks.CUT_WHITE_SANDSTONE));
            mapping.put(TextureSlot.TOP, texture(BOPBlocks.WHITE_SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(BOPBlocks.WHITE_SANDSTONE, "_top"));
        } else if (fullBlock == BOPBlocks.CUT_ORANGE_SANDSTONE) {
            mapping = TexturedModel.CUBE.get(BOPBlocks.CUT_ORANGE_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(BOPBlocks.CUT_ORANGE_SANDSTONE));
            mapping.put(TextureSlot.TOP, texture(BOPBlocks.ORANGE_SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(BOPBlocks.ORANGE_SANDSTONE, "_top"));
        } else if (fullBlock == BOPBlocks.CUT_BLACK_SANDSTONE) {
            mapping = TexturedModel.CUBE.get(BOPBlocks.CUT_BLACK_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(BOPBlocks.CUT_BLACK_SANDSTONE));
            mapping.put(TextureSlot.TOP, texture(BOPBlocks.BLACK_SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(BOPBlocks.BLACK_SANDSTONE, "_top"));

        } else {
            TexturedModel texturedModel = BlockModelGenerators.TEXTURED_MODELS.getOrDefault(fullBlock, TexturedModel.CUBE.get(fullBlock));
            mapping = texturedModel.getMapping()
                    .put(TextureSlot.SIDE, texture(fullBlock))
                    .put(TextureSlot.TOP, texture(fullBlock))
                    .put(TextureSlot.BOTTOM, texture(fullBlock));
        }
        if (fullBlock == Blocks.BASALT || fullBlock == Blocks.POLISHED_BASALT || fullBlock == Blocks.QUARTZ_BLOCK || fullBlock == Blocks.BONE_BLOCK) {
            mapping.put(TextureSlot.WALL, texture(fullBlock, "_side"));
            mapping.put(TextureSlot.TEXTURE, texture(fullBlock, "_side"));
        } else if (fullBlock == Blocks.SMOOTH_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(Blocks.SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.SANDSTONE, "_top"));
        } else if (fullBlock == Blocks.SMOOTH_RED_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(Blocks.RED_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.RED_SANDSTONE, "_top"));
        } else if (fullBlock == ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get()) {
            mapping.put(TextureSlot.WALL, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == Blocks.SMOOTH_QUARTZ) {
            mapping.put(TextureSlot.WALL, texture(Blocks.QUARTZ_BLOCK, "_bottom"));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.QUARTZ_BLOCK, "_bottom"));
        } else if (fullBlock == Blocks.SNOW_BLOCK) {
            mapping.put(TextureSlot.WALL, texture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.SNOW, ""));
        } else if (fullBlock == Blocks.REDSTONE_LAMP) {
            mapping.put(TextureSlot.WALL, texture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.REDSTONE_LAMP, "_on"));
        } else if (fullBlock == Blocks.MAGMA_BLOCK){
            mapping.put(TextureSlot.WALL, magma());
            mapping.put(TextureSlot.TEXTURE, magma());

            //BOP Compat

        } else if (fullBlock == BOPBlocks.SMOOTH_WHITE_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(BOPBlocks.WHITE_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(BOPBlocks.WHITE_SANDSTONE, "_top"));
        } else if (fullBlock == BOPBlocks.SMOOTH_ORANGE_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(BOPBlocks.ORANGE_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(BOPBlocks.ORANGE_SANDSTONE, "_top"));
        } else if (fullBlock == BOPBlocks.SMOOTH_BLACK_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(BOPBlocks.BLACK_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(BOPBlocks.BLACK_SANDSTONE, "_top"));

        } else {
            mapping.put(TextureSlot.WALL, texture(fullBlock, ""));
            mapping.put(TextureSlot.TEXTURE, texture(fullBlock, ""));
        }

        var provider = new BlockFamilyProvider(mapping);

        try {
            Field field = BlockFamilyProvider.class.getDeclaredField("fullBlock");
            field.setAccessible(true);
            field.set(provider, plainModel(ModelLocationUtils.getModelLocation(fullBlock)));
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return provider;
    }

    public void createSmoothSlab(Block base, Block slab) { // Creates a Slab similar to the vanilla smooth stone slab
        TextureMapping textureMappingBase = TextureMapping.cube(base);
        TextureMapping textureMappingSlab = TextureMapping.column(texture(slab, "_side"), textureMappingBase.get(TextureSlot.TOP));
        MultiVariant multiVariantBottom = plainVariant(ModelTemplates.SLAB_BOTTOM.create(slab, textureMappingSlab, this.modelOutput));
        MultiVariant multiVariantTop = plainVariant(ModelTemplates.SLAB_TOP.create(slab, textureMappingSlab, this.modelOutput));
        MultiVariant multiVariantDouble = plainVariant(ModelTemplates.CUBE_COLUMN.createWithOverride(slab, "_double", textureMappingSlab, this.modelOutput));
        this.blockStateOutput.accept(createSlab(slab, multiVariantBottom, multiVariantTop, multiVariantDouble));
    }

    public static final ModelTemplate HORIZONTAL_GLASS_PANE = new ModelTemplate(
            Optional.of(ModelLocationUtils.decorateBlockModelLocation("stonewall:horizontal_glass_pane_template")),
            Optional.of(""),
            TextureSlot.EDGE,
            TextureSlot.PANE
    );

    public void createHorizontalGlassPane(HorizontalPane pane, Block base) { // Creates the Model of Horizontal Glass Panes

        this.blockStateOutput.accept(
                createSimpleBlock(
                pane,
                        plainVariant(
                                HORIZONTAL_GLASS_PANE.create(
                                        pane,
                                        new TextureMapping().forceAllTranslucent()
                                                .put(TextureSlot.PANE, texture(base))
                                                .put(TextureSlot.EDGE, texture(base, "_pane_top")),
                                        modelOutput
                                )
                        )
                )
        );
    }

    @Override
    public void run() {
        // Creating Models of single blocks:

        this.folderedCubeModel(ModBlocks.STONE_TILES.block().get());

        this.folderedCubeModel(ModBlocks.MOSSY_STONE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_SMOOTH_STONE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_STONE_TILES.block().get());

        this.folderedPillarModel(ModBlocks.MOSSY_DEEPSLATE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());

        this.folderedCubeModel(ModBlocks.BLACKSTONE_TILES.block().get());

        this.folderedCubeModel(ModBlocks.POLISHED_GILDED_BLACKSTONE.block().get());

        this.folderedCubeModel(ModBlocks.COBBLED_TUFF.block().get());
        this.folderedCubeModel(ModBlocks.TUFF_TILES.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_TUFF.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_COBBLED_TUFF.block().get());

        this.folderedCubeModel(ModBlocks.COBBLED_GRANITE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_GRANITE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_COBBLED_GRANITE.block().get());

        this.folderedCubeModel(ModBlocks.COBBLED_DIORITE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_DIORITE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_COBBLED_DIORITE.block().get());

        this.folderedCubeModel(ModBlocks.COBBLED_ANDESITE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_ANDESITE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_COBBLED_ANDESITE.block().get());

        this.folderedCubeModel(ModBlocks.COBBLED_DRIPSTONE.block().get());
        this.folderedCubeModel(ModBlocks.POLISHED_DRIPSTONE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());

        this.folderedCubeModel(ModBlocks.COBBLED_CALCITE.block().get());
        this.folderedCubeModel(ModBlocks.POLISHED_CALCITE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_CALCITE.block().get());
        this.folderedCubeModel(ModBlocks.MOSSY_COBBLED_CALCITE.block().get());

        this.folderedCubeModel(ModBlocks.SMOOTH_END_STONE.block().get());
        this.folderedCubeModel(ModBlocks.END_STONE_TILES.block().get());

        this.folderedCubeModel(ModBlocks.POLISHED_NETHERRACK.block().get());

        this.folderedCubeModel(ModBlocks.FIRED_MUD_BLOCK.block().get());
        this.folderedCubeModel(ModBlocks.MUD_TILES.block().get());

        this.createTrivialBlock(ModBlocks.SOUL_SANDSTONE.block().get(), TexturedModel.CUBE_TOP_BOTTOM.updateTexture(
                (mapping) -> mapping.put(TextureSlot.SIDE, texture(ModBlocks.SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_bottom"))
        ));
        this.createTrivialBlock(ModBlocks.CUT_SOUL_SANDSTONE.block().get(), TexturedModel.COLUMN.updateTexture(
                (mapping) -> mapping.put(TextureSlot.END, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(ModBlocks.CUT_SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));
        this.createTrivialBlock(ModBlocks.CHISELED_SOUL_SANDSTONE.block().get(), TexturedModel.COLUMN.updateTexture(
                (mapping) -> mapping.put(TextureSlot.END, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(ModBlocks.CHISELED_SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));
        this.createTrivialBlock(ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get(), TexturedModel.CUBE.updateTexture(
                (mapping) -> mapping.put(TextureSlot.ALL, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.TOP, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));

        this.folderedCubeModel(ModBlocks.POLISHED_PRISMARINE.block().get());
        this.folderedCubeModel(ModBlocks.PRISMARINE_TILES.block().get());

        this.folderedCubeModel(ModBlocks.POLISHED_GLOWSTONE.block().get());

        this.folderedCubeModel(ModBlocks.POLISHED_OBSIDIAN.block().get());
        this.folderedCubeModel(ModBlocks.POLISHED_CRYING_OBSIDIAN.block().get());

        this.folderedCubeModel(ModBlocks.PRIDE_BRICKS.block().get());

        this.folderedCubeModel(ModBlocks.QUARTZ_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(ModBlocks.LAPIS_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(ModBlocks.POLISHED_COAL_BLOCK.block().get());
        this.folderedCubeModel(ModBlocks.COAL_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(ModBlocks.POLISHED_REDSTONE_BLOCK.block().get());
        this.folderedCubeModel(ModBlocks.REDSTONE_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(ModBlocks.BONE_BRICKS.block().get());

        this.folderedCubeModel(ModBlocks.CUT_PACKED_ICE.block().get());
        this.folderedCubeModel(ModBlocks.CUT_BLUE_ICE.block().get());
        this.folderedCubeModel(ModBlocks.PACKED_SNOW.block().get());
        this.folderedCubeModel(ModBlocks.CUT_PACKED_SNOW.block().get());

        this.folderedCubeModel(ModBlocks.MALACHITE_BLOCK.block().get());
        this.folderedCubeModel(ModBlocks.MALACHITE_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(ModBlocks.POLISHED_AMETHYST_BLOCK.block().get());
        this.folderedCubeModel(ModBlocks.AMETHYST_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(ModBlocks.HARDENED_RESIN_BLOCK.block().get());

        this.folderedCubeModel(ModBlocks.TUFF_COAL_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_COAL_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_COAL_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_COAL_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_COAL_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_COAL_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_COAL_ORE.block().get());

        this.folderedCubeModel(ModBlocks.TUFF_IRON_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_IRON_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_IRON_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_IRON_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_IRON_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_IRON_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_IRON_ORE.block().get());

        this.folderedCubeModel(ModBlocks.TUFF_COPPER_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_COPPER_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_COPPER_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_COPPER_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_COPPER_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_COPPER_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_COPPER_ORE.block().get());

        this.folderedCubeModel(ModBlocks.TUFF_GOLD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_GOLD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_GOLD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_GOLD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_GOLD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_GOLD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_GOLD_ORE.block().get());

        this.folderedCubeModel(ModBlocks.TUFF_REDSTONE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_REDSTONE_ORE.block().get());

        this.folderedCubeModel(ModBlocks.TUFF_EMERALD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_EMERALD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_EMERALD_ORE.block().get());

        this.folderedCubeModel(ModBlocks.TUFF_LAPIS_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_LAPIS_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_LAPIS_ORE.block().get());

        this.folderedCubeModel(ModBlocks.TUFF_DIAMOND_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_DIAMOND_ORE.block().get());

        this.folderedCubeModel(ModBlocks.MALACHITE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DEEPSLATE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.TUFF_MALACHITE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.GRANITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DIORITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.ANDESITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.DRIPSTONE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.CALCITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(ModBlocks.BASALT_MALACHITE_ORE.block().get());

        this.createHorizontalGlassPane(ModBlocks.HORIZONTAL_GLASS_PANE.block().get(), Blocks.GLASS);
        this.createHorizontalGlassPane(ModBlocks.WHITE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.WHITE_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.LIGHT_GRAY_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIGHT_GRAY_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.GRAY_HORIZONTAL_GLASS_PANE.block().get(), Blocks.GRAY_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.BLACK_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BLACK_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.BROWN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BROWN_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.RED_HORIZONTAL_GLASS_PANE.block().get(), Blocks.RED_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.ORANGE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.ORANGE_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.YELLOW_HORIZONTAL_GLASS_PANE.block().get(), Blocks.YELLOW_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.LIME_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIME_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.GREEN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.GREEN_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.CYAN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.CYAN_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.LIGHT_BLUE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIGHT_BLUE_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.BLUE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BLUE_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.PURPLE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.PURPLE_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.MAGENTA_HORIZONTAL_GLASS_PANE.block().get(), Blocks.MAGENTA_STAINED_GLASS);
        this.createHorizontalGlassPane(ModBlocks.PINK_HORIZONTAL_GLASS_PANE.block().get(), Blocks.PINK_STAINED_GLASS);

        this.folderedCubeModel(ModBlocks.WHITE_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.LIGHT_GRAY_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.GRAY_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.BLACK_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.BROWN_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.RED_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.ORANGE_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.YELLOW_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.LIME_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.GREEN_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.CYAN_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.LIGHT_BLUE_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.BLUE_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.PURPLE_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.MAGENTA_LAMP.block().get());
        this.folderedCubeModel(ModBlocks.PINK_LAMP.block().get());

        //Compat
        //BOP

        this.folderedCubeModel(ModBOPBlocks.SMOOTH_BRIMSTONE.block().get());
        this.folderedCubeModel(ModBOPBlocks.BRIMSTONE_TILES.block().get());

        this.folderedCubeModel(ModBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
        this.folderedCubeModel(ModBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());

        //RU

        this.folderedCubeModel(ModRUBlocks.COBBLED_CHALK.block().get());
        this.folderedCubeModel(ModRUBlocks.MOSSY_CHALK.block().get());
        this.folderedCubeModel(ModRUBlocks.MOSSY_COBBLED_CHALK.block().get());
        this.folderedPillarModel(ModRUBlocks.MOSSY_CHALK_PILLAR.block().get());

        this.folderedCubeModel(ModRUBlocks.COBBLED_ARGILLITE.block().get());
        this.folderedCubeModel(ModRUBlocks.MOSSY_ARGILLITE.block().get());
        this.folderedCubeModel(ModRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());

        this.folderedCubeModel(ModRUBlocks.CHALK_COAL_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.CHALK_IRON_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.CHALK_COPPER_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.CHALK_GOLD_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.CHALK_REDSTONE_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.CHALK_EMERALD_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.CHALK_LAPIS_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.CHALK_DIAMOND_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.CHALK_MALACHITE_ORE.block().get());

        this.folderedCubeModel(ModRUBlocks.ARGILLITE_COAL_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.ARGILLITE_IRON_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.ARGILLITE_COPPER_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.ARGILLITE_GOLD_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.ARGILLITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.ARGILLITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.ARGILLITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.ARGILLITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(ModRUBlocks.ARGILLITE_MALACHITE_ORE.block().get());

        //DropsBackport

        this.folderedCubeModel(ModDBBlocks.SULFUR_TILES.block().get());
        this.folderedCubeModel(ModDBBlocks.CINNABAR_TILES.block().get());

        // Creates Models for each Block in every BlockFamily
        winterstern.stonewall.init.ModBlockFamilies.getAllFamilies()
                .filter(BlockFamily::shouldGenerateModel)
                .forEach(
                        family -> {
                            var provider = familyWithExistingFullBlock(family.getBaseBlock());
                            family.getVariants().forEach(
                                    (variant, block) -> {
                                        if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                            provider.skipGeneratingModelsFor.add(block);
                                            folderedCubeModel(block);
                                        }
                                        if (block == ModBlocks.CHISELED_SOUL_SANDSTONE.block().get())
                                            provider.skipGeneratingModelsFor.add(block);
                                        else if (block == ModBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get()
                                                || block == ModBlocks.CUT_PACKED_SNOW_SLAB.block().get()
                                                || block == ModBlocks.SMOOTH_END_STONE_SLAB.block().get()) {
                                            provider.skipGeneratingModelsFor.add(block);
                                            createSmoothSlab(family.getBaseBlock(), block);
                                        }
                                    }
                            );
                            provider.generateFor(family);
                            System.out.println(family);
                        }
                );
        ModBOPBlockFamilies.getAllFamilies()
                .filter(BlockFamily::shouldGenerateModel)
                .forEach(family -> {
                            var provider = familyWithExistingFullBlock(family.getBaseBlock());
                            family.getVariants().forEach(
                                    (variant, block) -> {
                                        if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                            provider.skipGeneratingModelsFor.add(block);
                                            folderedCubeModel(block);
                                        }
                                    }
                            );
                            provider.generateFor(family);
                            System.out.println(family);
                        }
                );
        ModRUBlockFamilies.getAllFamilies()
                .filter(BlockFamily::shouldGenerateModel)
                .forEach(family -> {
                            var provider = familyWithExistingFullBlock(family.getBaseBlock());
                            family.getVariants().forEach(
                                    (variant, block) -> {
                                        if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                            provider.skipGeneratingModelsFor.add(block);
                                            folderedCubeModel(block);
                                        }
                                    }
                            );
                            provider.generateFor(family);
                            System.out.println(family);
                        }
                );
        ModDBBlockFamilies.getAllFamilies()
                .filter(BlockFamily::shouldGenerateModel)
                .forEach(family -> {
                            var provider = familyWithExistingFullBlock(family.getBaseBlock());
                            family.getVariants().forEach(
                                    (variant, block) -> {
                                        if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                            provider.skipGeneratingModelsFor.add(block);
                                            folderedCubeModel(block);
                                        }
                                    }
                            );
                            provider.generateFor(family);
                            System.out.println(family);
                        }
                );
    }
}
