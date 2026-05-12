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
        add(ModItems.EXAMPLE_ITEM.get(), "Example Item");
        add(ModItems.EXAMPLE_ITEM2.get(), "Example Item 2");

        add(ModBlocks.EXAMPLE_BLOCK.block().get(), "Example Block");
        add(ModBlocks.EXAMPLE_BLOCK.item().get(), "Example Block");
        add(ModBlocks.EXAMPLE_BUTTON.block().get(), "Example Button");
        add(ModBlocks.EXAMPLE_BUTTON.item().get(), "Example Button");
        add(ModBlocks.EXAMPLE_CHAIN.block().get(), "Example Chain");
        add(ModBlocks.EXAMPLE_CHAIN.item().get(), "Example Chain");
        add(ModBlocks.EXAMPLE_DOOR.block().get(), "Example Door");
        add(ModBlocks.EXAMPLE_DOOR.item().get(), "Example Door");
        add(ModBlocks.EXAMPLE_FENCE.block().get(), "Example Fence");
        add(ModBlocks.EXAMPLE_FENCE.item().get(), "Example Fence");
        add(ModBlocks.EXAMPLE_FENCE_GATE.block().get(), "Example Fence Gate");
        add(ModBlocks.EXAMPLE_FENCE_GATE.item().get(), "Example Fence Gate");
        add(ModBlocks.EXAMPLE_LADDER.block().get(), "Example Ladder");
        add(ModBlocks.EXAMPLE_LADDER.item().get(), "Example Ladder");
        add(ModBlocks.EXAMPLE_PILLAR_BLOCK.block().get(), "Example Pillar");
        add(ModBlocks.EXAMPLE_PILLAR_BLOCK.item().get(), "Example Pillar");
        add(ModBlocks.EXAMPlE_PRESSURE_PLATE.block().get(), "Example Pressure Plate");
        add(ModBlocks.EXAMPlE_PRESSURE_PLATE.item().get(), "Example Pressure Plate");
        add(ModBlocks.EXAMPLE_SLAB.block().get(), "Example Slab");
        add(ModBlocks.EXAMPLE_SLAB.item().get(), "Example Slab");
        add(ModBlocks.EXAMPLE_STAIRS.block().get(), "Example Stairs");
        add(ModBlocks.EXAMPLE_STAIRS.item().get(), "Example Stairs");
        add(ModBlocks.EXAMPLE_TRAPDOOR.block().get(), "Example Trapdoor");
        add(ModBlocks.EXAMPLE_TRAPDOOR.item().get(), "Example Trapdoor");
        add(ModBlocks.EXAMPLE_WALL.block().get(), "Example Wall");
        add(ModBlocks.EXAMPLE_WALL.item().get(), "Example Wall");

        add(ModTabs.EXAMPLE_TAB.get().getDisplayName(), "Example Tab");
    }

    private void add (Component component, String value) {
        if (component.getContents() instanceof TranslatableContents translatableContents) {
            add(translatableContents.getKey(), value);
        }
    }
}
