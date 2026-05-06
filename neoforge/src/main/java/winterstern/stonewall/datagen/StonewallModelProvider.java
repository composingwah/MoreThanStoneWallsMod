package winterstern.stonewall.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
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

        blockModels.createTrivialCube(ModBlocks.EXAMPLE_BLOCK.block().get());
        blockModels.createTrivialCube(ModBlocks.EXAMPLE_FENCE.block().get());
        blockModels.createTrivialCube(ModBlocks.EXAMPLE_FENCE_GATE.block().get());
        blockModels.createTrivialCube(ModBlocks.EXAMPLE_SLAB.block().get());
        blockModels.createTrivialCube(ModBlocks.EXAMPLE_STAIR.block().get());
        blockModels.createTrivialCube(ModBlocks.EXAMPLE_WALL.block().get());
    }
}