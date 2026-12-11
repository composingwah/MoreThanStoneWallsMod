package masons_dream.datagen;

import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.resources.Identifier;
import masons_dream.registry.MDItems;

import java.util.function.BiConsumer;

public class MDItemModelGenerators extends ItemModelGenerators {
    public MDItemModelGenerators(ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
        super(itemModelOutput, modelOutput);
    }

    @Override
    public void run() { // Generate simple Item Models
        this.generateFlatItem(MDItems.MALACHITE.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(MDItems.CITRINE_SHARD.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(MDItems.BASIC_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(MDItems.BASIC_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(MDItems.ADVANCED_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(MDItems.ADVANCED_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(MDItems.GREATER_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(MDItems.GREATER_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(MDItems.LEGENDARY_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(MDItems.BIOME_CRYSTAL.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(MDItems.POWDERED_BIOME_CATALYST.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(MDItems.BIOME_CATALYST.get(), ModelTemplates.FLAT_ITEM);
    }
}
