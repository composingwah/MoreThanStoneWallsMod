package winterstern.stonewall.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.RotatedPillarBlock;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItems;

public class StonewallModelProvider extends ModelProvider{

    public StonewallModelProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.EXAMPLE_ITEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.EXAMPLE_ITEM2.get(), ModelTemplates.FLAT_ITEM);

                blockModels.createTrivialCube(ModBlocks.EXAMPLE_PILLAR_BLOCK.block().get());
        blockModels.createTrivialCube(ModBlocks.EXAMPLE_CHAIN.block().get());
        blockModels.createTrivialCube(ModBlocks.EXAMPLE_LADDER.block().get());

        blockModels.family(ModBlocks.EXAMPLE_BLOCK.block().get())
                .slab(ModBlocks.EXAMPLE_SLAB.block().get())
                .stairs(ModBlocks.EXAMPLE_STAIRS.block().get())
                .pressurePlate(ModBlocks.EXAMPlE_PRESSURE_PLATE.block().get())
                .button(ModBlocks.EXAMPLE_BUTTON.block().get())
                .fence(ModBlocks.EXAMPLE_FENCE.block().get())
                .fenceGate(ModBlocks.EXAMPLE_FENCE_GATE.block().get())
                .wall(ModBlocks.EXAMPLE_WALL.block().get())
                .door(ModBlocks.EXAMPLE_DOOR.block().get())
                .trapdoor(ModBlocks.EXAMPLE_TRAPDOOR.block().get());
    }
}