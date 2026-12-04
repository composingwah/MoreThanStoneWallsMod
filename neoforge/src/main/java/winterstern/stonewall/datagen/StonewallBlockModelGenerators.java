package winterstern.stonewall.datagen;

import biomesoplenty.api.block.BOPBlocks;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.SWBlockFamilies;
import winterstern.stonewall.init.block.SWHorizontalPaneBlock;
import winterstern.stonewall.init.block.gem.SWGemClusterBlock;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.registry.compat.BiomesOPlenty.SWCompatBOPBlockFamilies;
import winterstern.stonewall.init.registry.compat.BiomesOPlenty.SWCompatBOPBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWCompatDBBlockFamilies;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWCompatDBBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWReplacedBlockFamilies;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlockFamilies;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlockFamilies;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlocks;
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
            SWBlocks.MALACHITE_ORE.block().get(), "",
            SWBlocks.DEEPSLATE_MALACHITE_ORE.block().get(), "",
            Blocks.REDSTONE_LAMP, ""
    );

    private static final Set<Block> BOP_COMPAT_BLOCKS = collectBlocks(SWCompatBOPBlocks.class);
    private static final Set<Block> DB_COMPAT_BLOCKS = collectBlocks(SWCompatDBBlocks.class);
    private static final Set<Block> NS_COMPAT_BLOCKS = collectBlocks(SWCompatNSBlocks.class);
    private static final Set<Block> RU_COMPAT_BLOCKS = collectBlocks(SWCompatRUBlocks.class);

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
                : DB_COMPAT_BLOCKS.contains(block) ? "drop_backport_compat/"
                  : NS_COMPAT_BLOCKS.contains(block) ? "natures_spirit_compat/"
                    : RU_COMPAT_BLOCKS.contains(block) ? "ru_compat/"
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

    public void createGemCluster(SWGemClusterBlock clusterBlock) {
        Material texture = texture(clusterBlock);
        MultiVariant model = plainVariant(
                ModelTemplates.CROSS.create(
                        clusterBlock,
                        TextureMapping.cross(texture),
                        this.modelOutput));
        this.blockStateOutput.accept(
                MultiVariantGenerator
                        .dispatch(clusterBlock, model)
                        .with(ROTATIONS_COLUMN_WITH_FACING));
        Identifier itemModel = ModelTemplates.FLAT_ITEM.create(
                clusterBlock.asItem(),
                TextureMapping.layer0(texture),
                modelOutput);
        registerSimpleItemModel(clusterBlock, itemModel);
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
        } else if (fullBlock == SWBlocks.MOSSY_SMOOTH_STONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(SWBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(SWBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get(), "_side"));
            mapping.put(TextureSlot.TOP, texture(SWBlocks.MOSSY_SMOOTH_STONE.block().get(), ""));
            mapping.put(TextureSlot.BOTTOM, texture(SWBlocks.MOSSY_SMOOTH_STONE.block().get(), ""));
        } else if (fullBlock == SWBlocks.SMOOTH_END_STONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(SWBlocks.SMOOTH_END_STONE_SLAB.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(SWBlocks.SMOOTH_END_STONE_SLAB.block().get(), "_side"));
            mapping.put(TextureSlot.TOP, texture(SWBlocks.SMOOTH_END_STONE.block().get(), ""));
            mapping.put(TextureSlot.BOTTOM, texture(SWBlocks.SMOOTH_END_STONE.block().get(), ""));
        } else if (fullBlock == Blocks.SNOW_BLOCK) {
            mapping = TexturedModel.CUBE.get(Blocks.SNOW).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.TOP, texture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.SNOW, ""));
        } else if (fullBlock == Blocks.CUT_SANDSTONE) {
            mapping = TexturedModel.COLUMN.get(Blocks.CUT_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.CUT_SANDSTONE, ""));
            mapping.put(TextureSlot.TOP, texture(Blocks.SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.SANDSTONE, "_top"));
        } else if (fullBlock == Blocks.CUT_RED_SANDSTONE) {
            mapping = TexturedModel.COLUMN.get(Blocks.CUT_RED_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.CUT_RED_SANDSTONE, ""));
            mapping.put(TextureSlot.TOP, texture(Blocks.RED_SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.RED_SANDSTONE, "_top"));
        } else if (fullBlock == SWBlocks.SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.CUBE_TOP_BOTTOM.get(SWBlocks.SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(SWBlocks.SOUL_SANDSTONE.block().get(), ""));
            mapping.put(TextureSlot.TOP, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_bottom"));
        } else if (fullBlock == SWBlocks.CUT_SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(SWBlocks.CUT_SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(SWBlocks.CUT_SOUL_SANDSTONE.block().get(), ""));
            mapping.put(TextureSlot.TOP, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == SWBlocks.SMOOTH_SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.CUBE.get(SWBlocks.CUT_SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.TOP, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == Blocks.REDSTONE_LAMP) {
            mapping = TexturedModel.CUBE.get(Blocks.REDSTONE_LAMP).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.TOP, texture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.REDSTONE_LAMP, "_on"));
        } else if (fullBlock == SWBlocks.MOSSY_DEEPSLATE.block().get()) {
            mapping = TexturedModel.COLUMN_WITH_WALL.get(SWBlocks.MOSSY_DEEPSLATE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(fullBlock));
            mapping.put(TextureSlot.TOP, texture(fullBlock, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(fullBlock, "_top"));
        } else if (fullBlock == Blocks.MAGMA_BLOCK) {
            mapping = TexturedModel.CUBE.get(Blocks.MAGMA_BLOCK).getMapping();
            mapping.put(TextureSlot.SIDE, magma());
            mapping.put(TextureSlot.TOP, magma());
            mapping.put(TextureSlot.BOTTOM, magma());

            //BOP Compat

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

            //NS Compat

        } else if (fullBlock == NSBlocks.CUT_PINK_SANDSTONE.get()) {
            mapping = TexturedModel.CUBE.get(NSBlocks.CUT_PINK_SANDSTONE.get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(NSBlocks.CUT_PINK_SANDSTONE.get()));
            mapping.put(TextureSlot.TOP, texture(NSBlocks.PINK_SANDSTONE.get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(NSBlocks.PINK_SANDSTONE.get(), "_top"));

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
        } else if (fullBlock == SWBlocks.SMOOTH_SOUL_SANDSTONE.block().get()) {
            mapping.put(TextureSlot.WALL, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"));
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

            //NS Compat

        } else if (fullBlock == NSBlocks.SMOOTH_PINK_SANDSTONE.get()) {
            mapping.put(TextureSlot.WALL, texture(NSBlocks.PINK_SANDSTONE.get(), "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(NSBlocks.PINK_SANDSTONE.get(), "_top"));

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

    public void createHorizontalGlassPane(SWHorizontalPaneBlock pane, Block base) { // Creates the Model of Horizontal Glass Panes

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

        this.folderedCubeModel(SWBlocks.STONE_TILES.block().get());

        this.folderedCubeModel(SWBlocks.MOSSY_STONE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_SMOOTH_STONE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_STONE_TILES.block().get());

        this.folderedPillarModel(SWBlocks.MOSSY_DEEPSLATE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());

        this.folderedCubeModel(SWBlocks.BLACKSTONE_TILES.block().get());

        this.folderedCubeModel(SWBlocks.POLISHED_GILDED_BLACKSTONE.block().get());

        this.folderedCubeModel(SWBlocks.COBBLED_TUFF.block().get());
        this.folderedCubeModel(SWBlocks.TUFF_TILES.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_TUFF.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_COBBLED_TUFF.block().get());

        this.folderedCubeModel(SWBlocks.COBBLED_GRANITE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_GRANITE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_COBBLED_GRANITE.block().get());

        this.folderedCubeModel(SWBlocks.COBBLED_DIORITE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_DIORITE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_COBBLED_DIORITE.block().get());

        this.folderedCubeModel(SWBlocks.COBBLED_ANDESITE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_ANDESITE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_COBBLED_ANDESITE.block().get());

        this.folderedCubeModel(SWBlocks.COBBLED_DRIPSTONE.block().get());
        this.folderedCubeModel(SWBlocks.POLISHED_DRIPSTONE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());

        this.folderedCubeModel(SWBlocks.COBBLED_CALCITE.block().get());
        this.folderedCubeModel(SWBlocks.POLISHED_CALCITE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_CALCITE.block().get());
        this.folderedCubeModel(SWBlocks.MOSSY_COBBLED_CALCITE.block().get());

        this.folderedCubeModel(SWBlocks.SMOOTH_END_STONE.block().get());
        this.folderedCubeModel(SWBlocks.END_STONE_TILES.block().get());

        this.folderedCubeModel(SWBlocks.POLISHED_NETHERRACK.block().get());

        this.folderedCubeModel(SWBlocks.FIRED_MUD_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.MUD_TILES.block().get());

        this.createTrivialBlock(SWBlocks.SOUL_SANDSTONE.block().get(), TexturedModel.CUBE_TOP_BOTTOM.updateTexture(
                (mapping) -> mapping.put(TextureSlot.SIDE, texture(SWBlocks.SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_bottom"))
        ));
        this.createTrivialBlock(SWBlocks.CUT_SOUL_SANDSTONE.block().get(), TexturedModel.COLUMN.updateTexture(
                (mapping) -> mapping.put(TextureSlot.END, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(SWBlocks.CUT_SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));
        this.createTrivialBlock(SWBlocks.CHISELED_SOUL_SANDSTONE.block().get(), TexturedModel.COLUMN.updateTexture(
                (mapping) -> mapping.put(TextureSlot.END, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(SWBlocks.CHISELED_SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));
        this.createTrivialBlock(SWBlocks.SMOOTH_SOUL_SANDSTONE.block().get(), TexturedModel.CUBE.updateTexture(
                (mapping) -> mapping.put(TextureSlot.ALL, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.TOP, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(SWBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));

        this.folderedCubeModel(SWBlocks.POLISHED_PRISMARINE.block().get());
        this.folderedCubeModel(SWBlocks.PRISMARINE_TILES.block().get());

        this.folderedCubeModel(SWBlocks.POLISHED_GLOWSTONE.block().get());

        this.folderedCubeModel(SWBlocks.POLISHED_OBSIDIAN.block().get());
        this.folderedCubeModel(SWBlocks.POLISHED_CRYING_OBSIDIAN.block().get());

        this.folderedCubeModel(SWBlocks.PRIDE_BRICKS.block().get());

        this.folderedCubeModel(SWBlocks.QUARTZ_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(SWBlocks.LAPIS_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(SWBlocks.POLISHED_COAL_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.COAL_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(SWBlocks.POLISHED_REDSTONE_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.REDSTONE_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(SWBlocks.BONE_BRICKS.block().get());

        this.folderedCubeModel(SWBlocks.CUT_PACKED_ICE.block().get());
        this.folderedCubeModel(SWBlocks.CUT_BLUE_ICE.block().get());
        this.folderedCubeModel(SWBlocks.PACKED_SNOW.block().get());
        this.folderedCubeModel(SWBlocks.CUT_PACKED_SNOW.block().get());

        this.folderedCubeModel(SWBlocks.MALACHITE_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.MALACHITE_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(SWBlocks.POLISHED_AMETHYST_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.AMETHYST_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(SWBlocks.CITRINE_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.BUDDING_CITRINE.block().get());
        this.folderedCubeModel(SWBlocks.POLISHED_CITRINE_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.CITRINE_ADORNED_BRICKS.block().get());

        createGemCluster(SWBlocks.SMALL_CITRINE_BUD.block().get());
        createGemCluster(SWBlocks.MEDIUM_CITRINE_BUD.block().get());
        createGemCluster(SWBlocks.LARGE_CITRINE_BUD.block().get());
        createGemCluster(SWBlocks.CITRINE_CLUSTER.block().get());

        this.folderedCubeModel(SWBlocks.RAW_EMERALD.block().get());
        this.folderedCubeModel(SWBlocks.BUDDING_EMERALD.block().get());
        this.folderedCubeModel(SWBlocks.POLISHED_EMERALD.block().get());
        this.folderedCubeModel(SWBlocks.EMERALD_ADORNED_BRICKS.block().get());

        createGemCluster(SWBlocks.SMALL_EMERALD_BUD.block().get());
        createGemCluster(SWBlocks.MEDIUM_EMERALD_BUD.block().get());
        createGemCluster(SWBlocks.LARGE_EMERALD_BUD.block().get());
        createGemCluster(SWBlocks.EMERALD_CLUSTER.block().get());

        this.folderedCubeModel(SWBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.BUDDING_PRISMARINE_CRYSTAL.block().get());
        this.folderedCubeModel(SWBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
        this.folderedCubeModel(SWBlocks.PRISMARINE_ADORNED_BRICKS.block().get());

        createGemCluster(SWBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.block().get());
        createGemCluster(SWBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.block().get());
        createGemCluster(SWBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.block().get());
        createGemCluster(SWBlocks.PRISMARINE_CRYSTAL_CLUSTER.block().get());

        this.folderedCubeModel(SWBlocks.HARDENED_RESIN_BLOCK.block().get());

        this.folderedCubeModel(SWBlocks.TUFF_COAL_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_COAL_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_COAL_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_COAL_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_COAL_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_COAL_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_COAL_ORE.block().get());

        this.folderedCubeModel(SWBlocks.TUFF_IRON_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_IRON_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_IRON_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_IRON_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_IRON_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_IRON_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_IRON_ORE.block().get());

        this.folderedCubeModel(SWBlocks.TUFF_COPPER_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_COPPER_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_COPPER_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_COPPER_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_COPPER_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_COPPER_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_COPPER_ORE.block().get());

        this.folderedCubeModel(SWBlocks.TUFF_GOLD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_GOLD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_GOLD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_GOLD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_GOLD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_GOLD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_GOLD_ORE.block().get());

        this.folderedCubeModel(SWBlocks.TUFF_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_REDSTONE_ORE.block().get());

        this.folderedCubeModel(SWBlocks.TUFF_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_EMERALD_ORE.block().get());

        this.folderedCubeModel(SWBlocks.TUFF_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_LAPIS_ORE.block().get());

        this.folderedCubeModel(SWBlocks.TUFF_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_DIAMOND_ORE.block().get());

        this.folderedCubeModel(SWBlocks.MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DEEPSLATE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.TUFF_MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.GRANITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DIORITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.ANDESITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.DRIPSTONE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.CALCITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWBlocks.BASALT_MALACHITE_ORE.block().get());

        this.createHorizontalGlassPane(SWBlocks.HORIZONTAL_GLASS_PANE.block().get(), Blocks.GLASS);
        this.createHorizontalGlassPane(SWBlocks.WHITE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.WHITE_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.LIGHT_GRAY_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIGHT_GRAY_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.GRAY_HORIZONTAL_GLASS_PANE.block().get(), Blocks.GRAY_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.BLACK_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BLACK_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.BROWN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BROWN_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.RED_HORIZONTAL_GLASS_PANE.block().get(), Blocks.RED_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.ORANGE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.ORANGE_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.YELLOW_HORIZONTAL_GLASS_PANE.block().get(), Blocks.YELLOW_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.LIME_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIME_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.GREEN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.GREEN_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.CYAN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.CYAN_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.LIGHT_BLUE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIGHT_BLUE_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.BLUE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BLUE_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.PURPLE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.PURPLE_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.MAGENTA_HORIZONTAL_GLASS_PANE.block().get(), Blocks.MAGENTA_STAINED_GLASS);
        this.createHorizontalGlassPane(SWBlocks.PINK_HORIZONTAL_GLASS_PANE.block().get(), Blocks.PINK_STAINED_GLASS);

        this.folderedCubeModel(SWBlocks.WHITE_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.LIGHT_GRAY_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.GRAY_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.BLACK_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.BROWN_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.RED_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.ORANGE_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.YELLOW_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.LIME_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.GREEN_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.CYAN_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.LIGHT_BLUE_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.BLUE_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.PURPLE_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.MAGENTA_LAMP.block().get());
        this.folderedCubeModel(SWBlocks.PINK_LAMP.block().get());

        //Compat
        //BOP

        this.folderedCubeModel(SWCompatBOPBlocks.SMOOTH_BRIMSTONE.block().get());
        this.folderedCubeModel(SWCompatBOPBlocks.BRIMSTONE_TILES.block().get());

        this.folderedCubeModel(SWCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
        this.folderedCubeModel(SWCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());

        //RU

        this.folderedCubeModel(SWCompatRUBlocks.COBBLED_CHALK.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.MOSSY_CHALK.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get());
        this.folderedPillarModel(SWCompatRUBlocks.MOSSY_CHALK_PILLAR.block().get());

        this.folderedCubeModel(SWCompatRUBlocks.COBBLED_ARGILLITE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.MOSSY_ARGILLITE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());

        this.folderedCubeModel(SWCompatRUBlocks.CHALK_COAL_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.CHALK_IRON_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.CHALK_COPPER_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.CHALK_GOLD_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.CHALK_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.CHALK_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.CHALK_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.CHALK_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.CHALK_MALACHITE_ORE.block().get());

        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_COAL_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_IRON_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_COPPER_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_GOLD_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWCompatRUBlocks.ARGILLITE_MALACHITE_ORE.block().get());

        //DropsBackport

        this.folderedCubeModel(SWCompatDBBlocks.SULFUR_TILES.block().get());
        this.folderedCubeModel(SWCompatDBBlocks.CINNABAR_TILES.block().get());

        //Natures Spirit

        this.folderedCubeModel(SWCompatNSBlocks.MOSSY_TRAVERTINE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.MOSSY_TRAVERTINE_TILES.block().get());

        this.folderedCubeModel(SWCompatNSBlocks.COBBLED_CHERT.block().get());

        this.folderedPillarModel(SWCompatNSBlocks.MOSSY_CHERT.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.MOSSY_COBBLED_CHERT.block().get());

        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_COAL_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_IRON_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_COPPER_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_GOLD_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_EMERALD_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_LAPIS_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(SWCompatNSBlocks.CHERT_MALACHITE_ORE.block().get());

        // Creates Models for each Block in every BlockFamily
        SWBlockFamilies.getAllFamilies()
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
                                        if (block == SWBlocks.CHISELED_SOUL_SANDSTONE.block().get())
                                            provider.skipGeneratingModelsFor.add(block);
                                        else if (block == SWBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get()
                                                || block == SWBlocks.CUT_PACKED_SNOW_SLAB.block().get()
                                                || block == SWBlocks.SMOOTH_END_STONE_SLAB.block().get()) {
                                            provider.skipGeneratingModelsFor.add(block);
                                            createSmoothSlab(family.getBaseBlock(), block);
                                        }
                                    }
                            );
                            provider.generateFor(family);
                            System.out.println(family);
                        }
                );
        if (SWConfigAccess.dbpCompat()) {
            SWCompatDBBlockFamilies.getAllFamilies()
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
        } else {
            SWReplacedBlockFamilies.getAllFamilies()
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
        if (SWConfigAccess.bopCompat()) {
            SWCompatBOPBlockFamilies.getAllFamilies()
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
        if (SWConfigAccess.naturesSpiritCompat()) {
            SWCompatNSBlockFamilies.getAllFamilies()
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
        if (SWConfigAccess.ruCompat()) {
            SWCompatRUBlockFamilies.getAllFamilies()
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
}
