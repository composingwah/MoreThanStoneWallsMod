package winterstern.stonewall.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.neoforged.neoforge.common.data.LanguageProvider;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.ModBlocks;
import winterstern.stonewall.init.ModItems;

public class StonewallEnglishLanguageProvider extends LanguageProvider {
    public StonewallEnglishLanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add(ModItems.EXAMPLE_ITEM.get(), "Example items");
        add(ModItems.EXAMPLE_ITEM2.get(), "Example items 2");
        add(ModBlocks.EXAMPLE_BLOCK.block().get(), "Example Block");
        add(ModBlocks.EXAMPLE_BLOCK.item().get(), "Example Block");
        add(ModBlocks.EXAMPLE_SLAB.block().get(), "Example Slab");
        add(ModBlocks.EXAMPLE_SLAB.item().get(),"Example Slab");
        add(ModBlocks.EXAMPLE_WALL.block().get(), "Example Wall");
        add(ModBlocks.EXAMPLE_WALL.item().get(), "Example Wall");
    }

    private void
    add (Component component, String value) {
        if (component.getContents() instanceof TranslatableContents translatableContents) {
            add(translatableContents.getKey(), value);
        }
    }
}
