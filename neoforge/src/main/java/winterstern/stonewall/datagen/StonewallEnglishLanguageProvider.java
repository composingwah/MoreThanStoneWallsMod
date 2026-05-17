package winterstern.stonewall.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.neoforged.neoforge.common.data.LanguageProvider;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItems;
import winterstern.stonewall.init.registry.ModTabs;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public class StonewallEnglishLanguageProvider extends LanguageProvider {
    public StonewallEnglishLanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "en_us");
    }

    protected void add (BlockWithItemRegistryHandle<?> blockWithItemRegistryHandle, String name) {
        add(blockWithItemRegistryHandle.block().get(), name);
        add(blockWithItemRegistryHandle.item().get(), name);
    }

    @Override
    protected void addTranslations() {

        //Stone Set:

        add(ModBlocks.STONE_WALL, "Stone Wall");
        add(ModBlocks.SMOOTH_STONE_STAIRS, "Smooth Stone Stairs");
        add(ModBlocks.SMOOTH_STONE_WALL, "Smooth Stone Wall");
        add(ModBlocks.SMOOTH_STONE_BUTTON, "Smooth Stone Button");
        add(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE, "Smooth Stone Pressure Plate");

        //Deepslate Set:

        add(ModBlocks.DEEPSLATE_SLAB, "Deepslate Slab");
        add(ModBlocks.DEEPSLATE_STAIRS, "Deepslate Stairs");
        add(ModBlocks.DEEPSLATE_WALL, "Deepslate Wall");
        add(ModBlocks.POLISHED_DEEPSLATE_BUTTON, "Polished Deepslate Button");
        add(ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE, "Polished Deepslate Pressure Plate");

        //Blackstone Set:

        add(ModBlocks.GILDED_BLACKSTONE_SLAB, "Gilded Blackstone Slab");
        add(ModBlocks.GILDED_BLACKSTONE_STAIRS, "Gilded Blackstone Stairs");
        add(ModBlocks.GILDED_BLACKSTONE_WALL, "Gilded Blackstone Wall");

        //Tuff Set:

        add(ModBlocks.POLISHED_TUFF_BUTTON, "Polished Tuff Button");
        add(ModBlocks.POLISHED_TUFF_PRESSURE_PLATE, "Polished Tuff Pressure Plate");

        //Granite Set:

        add(ModBlocks.POlISHED_GRANITE_WALL, "Polished Granite Wall");
        add(ModBlocks.POLISHED_GRANITE_BUTTON, "Polished Granite Button");
        add(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE, "Polished Granite Pressure Plate");

        //Diorite Set:

        add(ModBlocks.POlISHED_DIORITE_WALL, "Polished Diorite Wall");
        add(ModBlocks.POLISHED_DIORITE_BUTTON, "Polished Diorite Button");
        add(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE, "Polished Diorite Pressure Plate");

        //Andesite Set:

        add(ModBlocks.POlISHED_ANDESITE_WALL, "Polished Andesite Wall");
        add(ModBlocks.POLISHED_ANDESITE_BUTTON, "Polished Andesite Button");
        add(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE, "Polished Andesite Pressure Plate");

        //Dripstone Set:

        add(ModBlocks.DRIPSTONE_SLAB, "Dripstone Slab");
        add(ModBlocks.DRIPSTONE_STAIRS, "Dripstone Stairs");
        add(ModBlocks.DRIPSTONE_WALL, "Dripstone Wall");

        //Calcite Set:

        add(ModBlocks.CALCITE_SLAB, "Calcite Slab");
        add(ModBlocks.CALCITE_STAIRS, "Calcite Stairs");
        add(ModBlocks.CALCITE_WALL, "Calcite Wall");

        //End stone Set:

        add(ModBlocks.END_STONE_SLAB, "End Stone Slab");
        add(ModBlocks.END_STONE_STAIRS, "End Stone Stairs");
        add(ModBlocks.END_STONE_WALL, "End Stone Wall");



        add(ModBlocks.NETHERRACK_SLAB, "Netherrack Slab");
        add(ModBlocks.NETHERRACK_STAIRS, "Netherrack Stairs");
        add(ModBlocks.NETHERRACK_WALL, "Netherrack Wall");



        add(ModBlocks.PACKED_MUD_SLAB, "Packed Mud Slab");
        add(ModBlocks.PACKED_MUD_STAIRS, "Packed Mud Stairs");
        add(ModBlocks.PACKED_MUD_WALL, "Packed Mud Wall");

        //Malachite Set:

        add(ModItems.MALACHITE.get(), "Malachite");

        add(ModBlocks.MALACHITE_ORE, "Malachite Ore");
        add(ModBlocks.MALACHITE_DEEPSLATE_ORE, "Malachite Deepslate Ore");
        add(ModBlocks.MALACHITE_BLOCK, "Malachite Block");
        add(ModBlocks.MALACHITE_BUTTON, "Malachite Button");
        add(ModBlocks.MALACHITE_DOOR, "Malachite Door");
        add(ModBlocks.MALACHITE_FENCE, "Malachite Fence");
        add(ModBlocks.MALACHITE_FENCE_GATE, "Malachite Fence Gate");
        add(ModBlocks.MALACHITE_PRESSURE_PLATE, "Malachite Pressure Plate");
        add(ModBlocks.MALACHITE_SLAB, "Malachite Slab");
        add(ModBlocks.MAlACHITE_STAIRS, "Malachite Stairs");
        add(ModBlocks.MALACHITE_TRAPDOOR, "Malachite Trapdoor");
        add(ModBlocks.MALACHITE_WALL, "Malachite Wall");

        add(ModTabs.STONEWALL_TAB.get().getDisplayName(), "Stonewall");
    }

    private void add (Component component, String value) {
        if (component.getContents() instanceof TranslatableContents translatableContents) {
            add(translatableContents.getKey(), value);
        }
    }
}
