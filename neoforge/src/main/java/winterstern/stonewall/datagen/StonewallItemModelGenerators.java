package winterstern.stonewall.datagen;

import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.resources.Identifier;
import winterstern.stonewall.init.registry.ModItems;

import java.util.function.BiConsumer;

public class StonewallItemModelGenerators extends ItemModelGenerators {
    public StonewallItemModelGenerators(ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
        super(itemModelOutput, modelOutput);
    }

    @Override
    public void run() {
        this.generateFlatItem(ModItems.MALACHITE.get(), ModelTemplates.FLAT_ITEM);
    }
}
