package winterstern.stonewall;

import net.neoforged.neoforge.data.event.GatherDataEvent;
import winterstern.stonewall.datagen.*;

public final class StonewallDatagen {
    private StonewallDatagen() {
    }

    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(StonewallEnglishLanguageProvider::new);
        event.createProvider(StonewallModelProvider::new);
        event.createProvider(StonewallLootTableProvider::new);
        event.createProvider(StonewallBlockTagProvider::new);
        event.createProvider(StonewallIItemTagProvider::new);
        event.createProvider(StonewallRecipeProvider.Runner::new);
    }

    public static void onGatherServerData(GatherDataEvent.Server event) {
    }
}
