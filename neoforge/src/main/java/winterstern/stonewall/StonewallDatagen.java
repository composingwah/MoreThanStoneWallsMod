package winterstern.stonewall;

import net.neoforged.neoforge.data.event.GatherDataEvent;
import winterstern.stonewall.datagen.StonewallBlockTagProvider;
import winterstern.stonewall.datagen.StonewallEnglishLanguageProvider;
import winterstern.stonewall.datagen.StonewallLootTableProvider;
import winterstern.stonewall.datagen.StonewallModelProvider;

public final class StonewallDatagen {
    private StonewallDatagen() {
    }

    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(StonewallModelProvider::new);
        event.createProvider(StonewallEnglishLanguageProvider::new);
        event.createProvider(StonewallBlockTagProvider::new);
        event.createProvider(StonewallLootTableProvider::new);

    }
}
