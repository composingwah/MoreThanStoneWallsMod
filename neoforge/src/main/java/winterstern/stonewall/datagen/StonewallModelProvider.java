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

        //Gilded Blackstone Set
        blockModels.familyWithExistingFullBlock(Blocks.GILDED_BLACKSTONE)
                .slab(ModBlocks.GILDED_BLACKSTONE_SLAB.block().get())
                .stairs(ModBlocks.GILDED_BLACKSTONE_STAIRS.block().get())
                .wall(ModBlocks.GILDED_BLACKSTONE_WALL.block().get());

        //Tuff Set
        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_TUFF)
                .button(ModBlocks.POLISHED_TUFF_BUTTON.block().get())
                .pressurePlate(ModBlocks.POLISHED_TUFF_PRESSURE_PLATE.block().get());

        //Granite Set
        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_GRANITE)
                .wall(ModBlocks.POlISHED_GRANITE_WALL.block().get())
                .button(ModBlocks.POLISHED_GRANITE_BUTTON.block().get())
                .pressurePlate(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE.block().get());

        //Diorite Set
        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_DIORITE)
                .wall(ModBlocks.POlISHED_DIORITE_WALL.block().get())
                .button(ModBlocks.POLISHED_DIORITE_BUTTON.block().get())
                .pressurePlate(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE.block().get());

        //Andesite Set
        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_ANDESITE)
                .wall(ModBlocks.POlISHED_ANDESITE_WALL.block().get())
                .button(ModBlocks.POLISHED_ANDESITE_BUTTON.block().get())
                .pressurePlate(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.block().get());

        //Dripstone Set
        blockModels.familyWithExistingFullBlock(Blocks.DRIPSTONE_BLOCK)
                .slab(ModBlocks.DRIPSTONE_SLAB.block().get())
                .stairs(ModBlocks.DRIPSTONE_STAIRS.block().get())
                .wall(ModBlocks.DRIPSTONE_WALL.block().get());

        //Calcite Set
        blockModels.familyWithExistingFullBlock(Blocks.CALCITE)
                .slab(ModBlocks.CALCITE_SLAB.block().get())
                .stairs(ModBlocks.CALCITE_STAIRS.block().get())
                .wall(ModBlocks.CALCITE_WALL.block().get());

        //End Stone Set
        blockModels.familyWithExistingFullBlock(Blocks.END_STONE)
                .slab(ModBlocks.END_STONE_SLAB.block().get())
                .stairs(ModBlocks.END_STONE_STAIRS.block().get())
                .wall(ModBlocks.END_STONE_WALL.block().get());

        //Netherrack Set
        blockModels.familyWithExistingFullBlock(Blocks.NETHERRACK)
                .slab(ModBlocks.NETHERRACK_SLAB.block().get())
                .stairs(ModBlocks.NETHERRACK_STAIRS.block().get())
                .wall(ModBlocks.NETHERRACK_WALL.block().get());

        //Packed Mud Set
        blockModels.familyWithExistingFullBlock(Blocks.PACKED_MUD)
                .slab(ModBlocks.PACKED_MUD_SLAB.block().get())
                .stairs(ModBlocks.PACKED_MUD_STAIRS.block().get())
                .wall(ModBlocks.PACKED_MUD_WALL.block().get());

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