package stonewall.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import stonewall.Constants;

public class SWModelProvider extends ModelProvider{

    public SWModelProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @SuppressWarnings("NullableProblems")
    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        itemModels = new SWItemModelGenerators(itemModels.itemModelOutput, itemModels.modelOutput);
        blockModels = new SWBlockModelGenerators(blockModels.blockStateOutput, blockModels.itemModelOutput, itemModels.modelOutput);
        super.registerModels(blockModels, itemModels);
    }
}