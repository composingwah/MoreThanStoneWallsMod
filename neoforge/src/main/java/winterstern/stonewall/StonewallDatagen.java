package winterstern.stonewall;

import net.neoforged.neoforge.data.event.GatherDataEvent;
import winterstern.stonewall.datagen.*;
import winterstern.stonewall.datagen.worldgen.StonewallBiomeTagProvider;
import winterstern.stonewall.datagen.worldgen.StonewallNeoForgeBiomeModifiers;

public final class StonewallDatagen {
    private StonewallDatagen() {
    }

    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(StonewallEnUSLanguageProvider::new);
        event.createProvider(StonewallDeDELanguageProvider::new);
        event.createProvider(StonewallBlockTagProvider::new);
        event.createProvider(StonewallItemTagProvider::new);
        event.createProvider(StonewallBiomeTagProvider::new);
        event.createProvider(StonewallRecipeProvider.Runner::new);
        event.createProvider(StonewallModelProvider::new);
        event.createProvider(StonewallLootTableProvider::new);
        event.createProvider(StonewallSoundDefinitionsProvider::new);
        event.createProvider(StonewallNeoForgeBiomeModifiers::new);
    }

    public static void onGatherServerData(GatherDataEvent.Server event) {
    }
}
