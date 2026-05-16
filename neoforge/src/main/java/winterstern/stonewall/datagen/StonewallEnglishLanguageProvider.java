package winterstern.stonewall.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.neoforged.neoforge.common.data.LanguageProvider;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.ModItems;
import winterstern.stonewall.init.registry.ModTabs;

public class StonewallEnglishLanguageProvider extends LanguageProvider {
    public StonewallEnglishLanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add(ModItems.MALACHITE.get(), "Malachite");

        add(ModBlocks.MALACHITE_ORE.block().get(), "Malachite Ore");
        add(ModBlocks.MALACHITE_ORE.item().get(), "Malachite Ore");
        add(ModBlocks.MALACHITE_DEEPSLATE_ORE.block().get(), "Malachite Deepslate Ore");
        add(ModBlocks.MALACHITE_DEEPSLATE_ORE.item().get(), "Malachite Deepslate Ore");
        add(ModBlocks.MALACHITE_BLOCK.block().get(), "Malachite Block");
        add(ModBlocks.MALACHITE_BLOCK.item().get(), "Malachite Block");
        add(ModBlocks.MALACHITE_BUTTON.block().get(), "Malachite Button");
        add(ModBlocks.MALACHITE_BUTTON.item().get(), "Malachite Button");
        add(ModBlocks.MALACHITE_DOOR.block().get(), "Malachite Door");
        add(ModBlocks.MALACHITE_DOOR.item().get(), "Malachite Door");
        add(ModBlocks.MALACHITE_FENCE.block().get(), "Malachite Fence");
        add(ModBlocks.MALACHITE_FENCE.item().get(), "Malachite Fence");
        add(ModBlocks.MALACHITE_FENCE_GATE.block().get(), "Malachite Fence Gate");
        add(ModBlocks.MALACHITE_FENCE_GATE.item().get(), "Malachite Fence Gate");
        add(ModBlocks.MALACHITE_PRESSURE_PLATE.block().get(), "Malachite Pressure Plate");
        add(ModBlocks.MALACHITE_PRESSURE_PLATE.item().get(), "Malachite Pressure Plate");
        add(ModBlocks.MALACHITE_SLAB.block().get(), "Malachite Slab");
        add(ModBlocks.MALACHITE_SLAB.item().get(), "Malachite Slab");
        add(ModBlocks.MAlACHITE_STAIRS.block().get(), "Malachite Stairs");
        add(ModBlocks.MAlACHITE_STAIRS.item().get(), "Malachite Stairs");
        add(ModBlocks.MALACHITE_TRAPDOOR.block().get(), "Malachite Trapdoor");
        add(ModBlocks.MALACHITE_TRAPDOOR.item().get(), "Malachite Trapdoor");
        add(ModBlocks.MALACHITE_WALL.block().get(), "Malachite Wall");
        add(ModBlocks.MALACHITE_WALL.item().get(), "Malachite Wall");

        add(ModTabs.STONEWALL_TAB.get().getDisplayName(), "Stonewall");
    }

    private void add (Component component, String value) {
        if (component.getContents() instanceof TranslatableContents translatableContents) {
            add(translatableContents.getKey(), value);
        }
    }
}
