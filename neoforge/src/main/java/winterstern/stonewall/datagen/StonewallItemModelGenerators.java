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
    public void run() { // Generate simple Item Models
        this.generateFlatItem(ModItems.MALACHITE.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(ModItems.BASIC_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(ModItems.BASIC_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(ModItems.ADVANCED_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(ModItems.ADVANCED_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(ModItems.GREATER_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(ModItems.GREATER_BIOME_STAFF_BASE.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(ModItems.LEGENDARY_BIOME_STAFF.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);
        this.generateFlatItem(ModItems.BIOME_CRYSTAL.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(ModItems.POWDERED_BIOME_CATALYST.get(), ModelTemplates.FLAT_ITEM);
        this.generateFlatItem(ModItems.BIOME_CATALYST.get(), ModelTemplates.FLAT_ITEM);
    }
}
