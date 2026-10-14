package winterstern.stonewall.datagen;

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
import net.minecraft.world.level.block.RotatedPillarBlock;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.init.ModBlockFamilies;
import winterstern.stonewall.init.block.HorizontalPane;
import winterstern.stonewall.init.block.ModBlock;
import winterstern.stonewall.init.registry.ModBlocks;

import java.lang.reflect.Field;
import java.util.Optional;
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

    @Override
    public @NonNull BlockFamilyProvider familyWithExistingFullBlock(@NonNull Block fullBlock) {
        // Provides the TextureMappings for BlockFamilies, derived from the full block
        TextureMapping mapping;
        if (fullBlock == Blocks.BASALT || fullBlock == Blocks.POLISHED_BASALT || fullBlock == Blocks.BONE_BLOCK) {
            mapping = TexturedModel.COLUMN_WITH_WALL.get(fullBlock).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(fullBlock, "_side"));
        } else if (fullBlock == Blocks.SMOOTH_STONE) {
            mapping = TexturedModel.COLUMN.get(Blocks.SMOOTH_STONE_SLAB).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(Blocks.SMOOTH_STONE_SLAB, "_side"));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(Blocks.SMOOTH_STONE, ""));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(Blocks.SMOOTH_STONE, ""));
        } else if (fullBlock == ModBlocks.MOSSY_SMOOTH_STONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(ModBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get(), "_side"));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.MOSSY_SMOOTH_STONE.block().get(), ""));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.MOSSY_SMOOTH_STONE.block().get(), ""));
        } else if (fullBlock == ModBlocks.SMOOTH_END_STONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(ModBlocks.SMOOTH_END_STONE_SLAB.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.SMOOTH_END_STONE_SLAB.block().get(), "_side"));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.SMOOTH_END_STONE.block().get(), ""));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.SMOOTH_END_STONE.block().get(), ""));
        } else if (fullBlock == Blocks.SNOW_BLOCK) {
            mapping = TexturedModel.CUBE.get(Blocks.SNOW).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(Blocks.SNOW, ""));
        } else if (fullBlock == ModBlocks.SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.CUBE_TOP_BOTTOM.get(ModBlocks.SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), ""));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_bottom"));
        } else if (fullBlock == ModBlocks.CUT_SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(ModBlocks.CUT_SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.CUT_SOUL_SANDSTONE.block().get(), ""));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.CUBE.get(ModBlocks.CUT_SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == Blocks.REDSTONE_LAMP) {
            mapping = TexturedModel.CUBE.get(Blocks.REDSTONE_LAMP).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(Blocks.REDSTONE_LAMP, "_on"));
        } else if (fullBlock == ModBlocks.MOSSY_DEEPSLATE.block().get()) {
            mapping = TexturedModel.COLUMN_WITH_WALL.get(ModBlocks.MOSSY_DEEPSLATE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(fullBlock));
            mapping.put(TextureSlot.TOP, TextureMapping.getBlockTexture(fullBlock, "_top"));
            mapping.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(fullBlock, "_top"));
        } else if (fullBlock == Blocks.MAGMA_BLOCK) {
            mapping = TexturedModel.CUBE.get(Blocks.MAGMA_BLOCK).getMapping();
            mapping.put(TextureSlot.SIDE, magma());
            mapping.put(TextureSlot.TOP, magma());
            mapping.put(TextureSlot.BOTTOM, magma());
        } else {
            TexturedModel texturedModel = BlockModelGenerators.TEXTURED_MODELS.getOrDefault(fullBlock, TexturedModel.CUBE.get(fullBlock));
            mapping = texturedModel.getMapping()
                    .put(TextureSlot.WALL, TextureMapping.getBlockTexture(fullBlock))
                    .put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(fullBlock));
        }
        if (fullBlock == Blocks.BASALT || fullBlock == Blocks.POLISHED_BASALT || fullBlock == Blocks.QUARTZ_BLOCK || fullBlock == Blocks.BONE_BLOCK) {
            mapping.put(TextureSlot.WALL, TextureMapping.getBlockTexture(fullBlock, "_side"));
            mapping.put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(fullBlock, "_side"));
        } else if (fullBlock == Blocks.SMOOTH_SANDSTONE) {
            mapping.put(TextureSlot.WALL, TextureMapping.getBlockTexture(Blocks.SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(Blocks.SANDSTONE, "_top"));
        } else if (fullBlock == Blocks.SMOOTH_RED_SANDSTONE) {
            mapping.put(TextureSlot.WALL, TextureMapping.getBlockTexture(Blocks.RED_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(Blocks.RED_SANDSTONE, "_top"));
        } else if (fullBlock == ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get()) {
            mapping.put(TextureSlot.WALL, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == Blocks.SMOOTH_QUARTZ) {
            mapping.put(TextureSlot.WALL, TextureMapping.getBlockTexture(Blocks.QUARTZ_BLOCK, "_bottom"));
            mapping.put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(Blocks.QUARTZ_BLOCK, "_bottom"));
        } else if (fullBlock == Blocks.SNOW_BLOCK) {
            mapping.put(TextureSlot.WALL, TextureMapping.getBlockTexture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(Blocks.SNOW, ""));
        } else if (fullBlock == Blocks.REDSTONE_LAMP) {
            mapping.put(TextureSlot.WALL, TextureMapping.getBlockTexture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(Blocks.REDSTONE_LAMP, "_on"));
        } else if (fullBlock == Blocks.MAGMA_BLOCK){
            mapping.put(TextureSlot.WALL, magma());
            mapping.put(TextureSlot.TEXTURE, magma());
        } else {
            mapping.put(TextureSlot.WALL, TextureMapping.getBlockTexture(fullBlock, ""));
            mapping.put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(fullBlock, ""));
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
        TextureMapping textureMappingSlab = TextureMapping.column(TextureMapping.getBlockTexture(slab, "_side"), textureMappingBase.get(TextureSlot.TOP));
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
                                                .put(TextureSlot.PANE, TextureMapping.getBlockTexture(base))
                                                .put(TextureSlot.EDGE, TextureMapping.getBlockTexture(pane, "_edge")),
                                        modelOutput
                                )
                        )
                )
        );
    }

    public void createRotatedPillarBlock(RotatedPillarBlock pillarBlock) {
        this.createAxisAlignedPillarBlock(pillarBlock, TexturedModel.COLUMN_WITH_WALL);
    }

    @Override
    public void run() {
        // Creating Models of single blocks:

        this.createTrivialCube(ModBlocks.STONE_TILES.block().get());

        this.createTrivialCube(ModBlocks.MOSSY_STONE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_SMOOTH_STONE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_STONE_TILES.block().get());

        this.createRotatedPillarBlock(ModBlocks.MOSSY_DEEPSLATE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());

        this.createTrivialCube(ModBlocks.BLACKSTONE_TILES.block().get());

        this.createTrivialCube(ModBlocks.POLISHED_GILDED_BLACKSTONE.block().get());

        this.createTrivialCube(ModBlocks.COBBLED_TUFF.block().get());
        this.createTrivialCube(ModBlocks.TUFF_TILES.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_TUFF.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_COBBLED_TUFF.block().get());

        this.createTrivialCube(ModBlocks.COBBLED_GRANITE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_GRANITE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_COBBLED_GRANITE.block().get());

        this.createTrivialCube(ModBlocks.COBBLED_DIORITE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_DIORITE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_COBBLED_DIORITE.block().get());

        this.createTrivialCube(ModBlocks.COBBLED_ANDESITE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_ANDESITE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_COBBLED_ANDESITE.block().get());

        this.createTrivialCube(ModBlocks.COBBLED_DRIPSTONE.block().get());
        this.createTrivialCube(ModBlocks.POLISHED_DRIPSTONE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());

        this.createTrivialCube(ModBlocks.COBBLED_CALCITE.block().get());
        this.createTrivialCube(ModBlocks.POLISHED_CALCITE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_CALCITE.block().get());
        this.createTrivialCube(ModBlocks.MOSSY_COBBLED_CALCITE.block().get());

        this.createTrivialCube(ModBlocks.SMOOTH_END_STONE.block().get());
        this.createTrivialCube(ModBlocks.END_STONE_TILES.block().get());

        this.createTrivialCube(ModBlocks.POLISHED_NETHERRACK.block().get());

        this.createTrivialCube(ModBlocks.FIRED_MUD_BLOCK.block().get());
        this.createTrivialCube(ModBlocks.MUD_TILES.block().get());

        this.createTrivialBlock(ModBlocks.SOUL_SANDSTONE.block().get(), TexturedModel.CUBE_TOP_BOTTOM.updateTexture(
                (mapping) -> mapping.put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_bottom"))
        ));
        this.createTrivialBlock(ModBlocks.CUT_SOUL_SANDSTONE.block().get(), TexturedModel.COLUMN.updateTexture(
                (mapping) -> mapping.put(TextureSlot.END, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.CUT_SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));
        this.createTrivialBlock(ModBlocks.CHISELED_SOUL_SANDSTONE.block().get(), TexturedModel.COLUMN.updateTexture(
                (mapping) -> mapping.put(TextureSlot.END, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.CHISELED_SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));
        this.createTrivialBlock(ModBlocks.SMOOTH_SOUL_SANDSTONE.block().get(), TexturedModel.CUBE.updateTexture(
                (mapping) -> mapping.put(TextureSlot.ALL, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));

        this.createTrivialCube(ModBlocks.POLISHED_PRISMARINE.block().get());
        this.createTrivialCube(ModBlocks.PRISMARINE_TILES.block().get());

        this.createTrivialCube(ModBlocks.POLISHED_GLOWSTONE.block().get());

        this.createTrivialCube(ModBlocks.POLISHED_OBSIDIAN.block().get());
        this.createTrivialCube(ModBlocks.POLISHED_CRYING_OBSIDIAN.block().get());

        this.createTrivialCube(ModBlocks.PRIDE_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.QUARTZ_ADORNED_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.LAPIS_ADORNED_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.POLISHED_COAL_BLOCK.block().get());
        this.createTrivialCube(ModBlocks.COAL_ADORNED_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.POLISHED_REDSTONE_BLOCK.block().get());
        this.createTrivialCube(ModBlocks.REDSTONE_ADORNED_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.BONE_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.CUT_PACKED_ICE.block().get());
        this.createTrivialCube(ModBlocks.CUT_BLUE_ICE.block().get());
        this.createTrivialCube(ModBlocks.PACKED_SNOW.block().get());
        this.createTrivialCube(ModBlocks.CUT_PACKED_SNOW.block().get());
        this.createTrivialCube(ModBlocks.PACKED_SNOW_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.MALACHITE_BLOCK.block().get());
        this.createTrivialCube(ModBlocks.MALACHITE_ADORNED_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.POLISHED_AMETHYST_BLOCK.block().get());
        this.createTrivialCube(ModBlocks.AMETHYST_ADORNED_BRICKS.block().get());

        this.createTrivialCube(ModBlocks.HARDENED_RESIN_BLOCK.block().get());

        this.createTrivialCube(ModBlocks.TUFF_COAL_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_COAL_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_COAL_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_COAL_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_COAL_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_COAL_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_COAL_ORE.block().get());

        this.createTrivialCube(ModBlocks.TUFF_IRON_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_IRON_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_IRON_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_IRON_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_IRON_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_IRON_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_IRON_ORE.block().get());

        this.createTrivialCube(ModBlocks.TUFF_COPPER_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_COPPER_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_COPPER_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_COPPER_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_COPPER_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_COPPER_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_COPPER_ORE.block().get());

        this.createTrivialCube(ModBlocks.TUFF_GOLD_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_GOLD_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_GOLD_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_GOLD_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_GOLD_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_GOLD_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_GOLD_ORE.block().get());

        this.createTrivialCube(ModBlocks.TUFF_REDSTONE_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_REDSTONE_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_REDSTONE_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_REDSTONE_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_REDSTONE_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_REDSTONE_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_REDSTONE_ORE.block().get());

        this.createTrivialCube(ModBlocks.TUFF_EMERALD_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_EMERALD_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_EMERALD_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_EMERALD_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_EMERALD_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_EMERALD_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_EMERALD_ORE.block().get());

        this.createTrivialCube(ModBlocks.TUFF_LAPIS_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_LAPIS_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_LAPIS_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_LAPIS_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_LAPIS_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_LAPIS_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_LAPIS_ORE.block().get());

        this.createTrivialCube(ModBlocks.TUFF_DIAMOND_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_DIAMOND_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_DIAMOND_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_DIAMOND_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_DIAMOND_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_DIAMOND_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_DIAMOND_ORE.block().get());

        this.createTrivialCube(ModBlocks.MALACHITE_ORE.block().get());
        this.createTrivialCube(ModBlocks.DEEPSLATE_MALACHITE_ORE.block().get());
        this.createTrivialCube(ModBlocks.TUFF_MALACHITE_ORE.block().get());
        this.createTrivialCube(ModBlocks.GRANITE_MALACHITE_ORE.block().get());
        this.createTrivialCube(ModBlocks.DIORITE_MALACHITE_ORE.block().get());
        this.createTrivialCube(ModBlocks.ANDESITE_MALACHITE_ORE.block().get());
        this.createTrivialCube(ModBlocks.DRIPSTONE_MALACHITE_ORE.block().get());
        this.createTrivialCube(ModBlocks.CALCITE_MALACHITE_ORE.block().get());
        this.createTrivialCube(ModBlocks.BASALT_MALACHITE_ORE.block().get());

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

        this.createTrivialCube(ModBlocks.WHITE_LAMP.block().get());
        this.createTrivialCube(ModBlocks.LIGHT_GRAY_LAMP.block().get());
        this.createTrivialCube(ModBlocks.GRAY_LAMP.block().get());
        this.createTrivialCube(ModBlocks.BLACK_LAMP.block().get());
        this.createTrivialCube(ModBlocks.BROWN_LAMP.block().get());
        this.createTrivialCube(ModBlocks.RED_LAMP.block().get());
        this.createTrivialCube(ModBlocks.ORANGE_LAMP.block().get());
        this.createTrivialCube(ModBlocks.YELLOW_LAMP.block().get());
        this.createTrivialCube(ModBlocks.LIME_LAMP.block().get());
        this.createTrivialCube(ModBlocks.GREEN_LAMP.block().get());
        this.createTrivialCube(ModBlocks.CYAN_LAMP.block().get());
        this.createTrivialCube(ModBlocks.LIGHT_BLUE_LAMP.block().get());
        this.createTrivialCube(ModBlocks.BLUE_LAMP.block().get());
        this.createTrivialCube(ModBlocks.PURPLE_LAMP.block().get());
        this.createTrivialCube(ModBlocks.MAGENTA_LAMP.block().get());
        this.createTrivialCube(ModBlocks.PINK_LAMP.block().get());

        // Creates Models for each Block in every BlockFamily
        winterstern.stonewall.init.ModBlockFamilies.getAllFamilies()
                .filter(BlockFamily::shouldGenerateModel)
                .forEach(
                        family -> {
                            if (family.get(BlockFamily.Variant.CHISELED) == ModBlocks.CHISELED_SOUL_SANDSTONE.block().get()) {
                                familyWithExistingFullBlock(family.getBaseBlock())
                                        .stairs(family.get(BlockFamily.Variant.STAIRS))
                                        .slab(family.get(BlockFamily.Variant.SLAB))
                                        .wall(family.get(BlockFamily.Variant.WALL));
                            } else if (family == ModBlockFamilies.MOSSY_SMOOTH_STONE || family == ModBlockFamilies.CUT_PACKED_SNOW) {
                                createSmoothSlab(family.getBaseBlock(), family.get(BlockFamily.Variant.SLAB));
                                familyWithExistingFullBlock(family.getBaseBlock())
                                        .stairs(family.get(BlockFamily.Variant.STAIRS))
                                        .wall(family.get(BlockFamily.Variant.WALL));
                            } else if (family == ModBlockFamilies.SMOOTH_END_STONE) {
                                createSmoothSlab(family.getBaseBlock(), family.get(BlockFamily.Variant.SLAB));
                                familyWithExistingFullBlock(family.getBaseBlock())
                                        .stairs(family.get(BlockFamily.Variant.STAIRS))
                                        .wall(family.get(BlockFamily.Variant.WALL))
                                        .button(family.get(BlockFamily.Variant.BUTTON))
                                        .pressurePlate(family.get(BlockFamily.Variant.PRESSURE_PLATE));
                            } else {
                                familyWithExistingFullBlock(family.getBaseBlock()).generateFor(family);
                            }
                            System.out.println(family);
                        }
                );
    }
}
