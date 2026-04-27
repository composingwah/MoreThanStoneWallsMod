package winterstern.tutorialmod;

import net.neoforged.neoforge.data.event.GatherDataEvent;
import winterstern.tutorialmod.datagen.TutorialModBlockTagProvider;
import winterstern.tutorialmod.datagen.TutorialModEnglishLanguageProvider;
import winterstern.tutorialmod.datagen.TutorialModLootTableProvider;
import winterstern.tutorialmod.datagen.TutorialModModelProvider;

public final class TutorialModDatagen {
    private TutorialModDatagen() {
    }

    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(TutorialModModelProvider::new);
        event.createProvider(TutorialModEnglishLanguageProvider::new);
        event.createProvider(TutorialModBlockTagProvider::new);
        event.createProvider(TutorialModLootTableProvider::new);

    }
}
