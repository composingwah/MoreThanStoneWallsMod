package masons_dream.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import masons_dream.Constants;

public class MDModelProvider extends ModelProvider{

    public MDModelProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @SuppressWarnings("NullableProblems")
    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        itemModels = new MDItemModelGenerators(itemModels.itemModelOutput, itemModels.modelOutput);
        blockModels = new MDBlockModelGenerators(blockModels.blockStateOutput, blockModels.itemModelOutput, itemModels.modelOutput);
        super.registerModels(blockModels, itemModels);
    }
}