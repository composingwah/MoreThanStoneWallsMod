package winterstern.stonewall.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.level.block.Block;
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

        //Deepslate Set;

        add(ModBlocks.DEEPSLATE_SLAB, "Deepslate Slab");
        add(ModBlocks.DEEPSLATE_STAIRS, "Deepslate Stairs");
        add(ModBlocks.DEEPSLATE_WALL, "Deepslate Wall");
        add(ModBlocks.POLISHED_DEEPSLATE_BUTTON, "Polished Deepslate Button");
        add(ModBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE, "Polished Deepslate Pressure Plate");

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
