package winterstern.tutorialmod.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.neoforged.neoforge.common.data.LanguageProvider;
import winterstern.tutorialmod.Constants;
import winterstern.tutorialmod.init.ModBlocks;
import winterstern.tutorialmod.init.ModItems;

public class TutorialModEnglishLanguageProvider extends LanguageProvider {
    public TutorialModEnglishLanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add(ModItems.EXAMPLE_ITEM.get(), "Example item");
        add(ModItems.EXAMPLE_ITEM2.get(), "Example item 2");
        add(ModBlocks.EXAMPLE_BLOCK.block().get(), "Example Block");
        add(ModBlocks.EXAMPLE_BLOCK.item().get(), "Example Block");
    }

    private void
    add (Component component, String value) {
        if (component.getContents() instanceof TranslatableContents translatableContents) {
            add(translatableContents.getKey(), value);
        }
    }
}
