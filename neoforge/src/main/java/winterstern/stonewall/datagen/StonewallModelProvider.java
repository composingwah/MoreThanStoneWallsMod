package winterstern.stonewall.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Blocks;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItems;

public class StonewallModelProvider extends ModelProvider{

    public StonewallModelProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        //Stone Set

        blockModels.familyWithExistingFullBlock(Blocks.STONE)
                .wall(ModBlocks.STONE_WALL.block().get());
        blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_STONE)
                .stairs(ModBlocks.SMOOTH_STONE_STAIRS.block().get())
                .wall(ModBlocks.SMOOTH_STONE_WALL.block().get())
                .button(ModBlocks.SMOOTH_STONE_BUTTON.block().get())
                .pressurePlate(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE.block().get());

        //Deepslate Set

        blockModels.familyWithExistingFullBlock(Blocks.DEEPSLATE)
                .slab(ModBlocks.DEEPSLATE_SLAB.block().get())
                .stairs(ModBlocks.DEEPSLATE_STAIRS.block().get())
                .wall(ModBlocks.DEEPSLATE_WALL.block().get());
        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_DEEPSLATE)
                .button(ModBlocks.POLISHED_DEEPSLATE_BUTTON.block().get())
                .pressurePlate(ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.block().get());

        //Malachite Set

        itemModels.generateFlatItem(ModItems.MALACHITE.get(), ModelTemplates.FLAT_ITEM);

        blockModels.createTrivialCube(ModBlocks.MALACHITE_ORE.block().get());
        blockModels.createTrivialCube(ModBlocks.MALACHITE_DEEPSLATE_ORE.block().get());

        blockModels.family(ModBlocks.MALACHITE_BLOCK.block().get())
                .slab(ModBlocks.MALACHITE_SLAB.block().get())
                .stairs(ModBlocks.MAlACHITE_STAIRS.block().get())
                .pressurePlate(ModBlocks.MALACHITE_PRESSURE_PLATE.block().get())
                .button(ModBlocks.MALACHITE_BUTTON.block().get())
                .fence(ModBlocks.MALACHITE_FENCE.block().get())
                .fenceGate(ModBlocks.MALACHITE_FENCE_GATE.block().get())
                .wall(ModBlocks.MALACHITE_WALL.block().get())
                .door(ModBlocks.MALACHITE_DOOR.block().get())
                .trapdoor(ModBlocks.MALACHITE_TRAPDOOR.block().get());
    }
}