package winterstern.stonewall.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import winterstern.stonewall.Constants;

public class StonewallModelProvider extends ModelProvider{

    public StonewallModelProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        itemModels = new StonewallItemModelGenerators(itemModels.itemModelOutput, itemModels.modelOutput);
        blockModels = new StonewallBlockModelGenerators(blockModels.blockStateOutput, blockModels.itemModelOutput, itemModels.modelOutput);
        super.registerModels(blockModels, itemModels);
    }
}