package winterstern.stonewall.datagen;

import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.resources.Identifier;
import winterstern.stonewall.init.registry.SWItems;

import java.util.function.BiConsumer;

public class StonewallItemModelGenerators extends ItemModelGenerators {
    public StonewallItemModelGenerators(ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
        super(itemModelOutput, modelOutput);
    }

    @Override
    public void run() { // Generate simple Item Models
        this.generateFlatItem(SWItems.MALACHITE.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(SWItems.CITRINE_SHARD.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(SWItems.BASIC_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(SWItems.BASIC_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(SWItems.ADVANCED_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(SWItems.ADVANCED_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(SWItems.GREATER_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(SWItems.GREATER_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(SWItems.LEGENDARY_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(SWItems.BIOME_CRYSTAL.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(SWItems.POWDERED_BIOME_CATALYST.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(SWItems.BIOME_CATALYST.get(), ModelTemplates.FLAT_ITEM);
    }
}
