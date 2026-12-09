package stonewall;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import stonewall.datagen.*;
import stonewall.datagen.worldgen.SWBiomeTagProvider;
import stonewall.datagen.worldgen.SWFeatureProvider;
import stonewall.datagen.worldgen.SWNeoForgeBiomeModifiers;
import stonewall.registry.SWArmorTrimMaterials;
import stonewall.registry.SWVillagerTrades;

public final class StonewallDatagen {
    private StonewallDatagen() {
    }

    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(SWEnUSLanguageProvider::new);
        event.createProvider(SWDeDELanguageProvider::new);
        event.createProvider(SWBlockTagProvider::new);
        event.createProvider(SWItemTagProvider::new);
        event.createProvider(SWBiomeTagProvider::new);
        event.createProvider(SWRecipeProvider.Runner::new);
        event.createProvider(SWModelProvider::new);
        event.createProvider(SWLootTableProvider::new);
        event.createProvider(SWLootModifierProvider::new);
        event.createDatapackRegistryObjects(
                new RegistrySetBuilder()
                        .add(Registries.CONFIGURED_FEATURE, SWFeatureProvider::bootstrapConfiguredFeatures)
                        .add(Registries.PLACED_FEATURE, SWFeatureProvider::bootstrapPlacedFeatures)
                        .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, SWNeoForgeBiomeModifiers::bootstrapBiomeModifiers)
                        .add(Registries.TRIM_MATERIAL, SWArmorTrimMaterials::bootstrap)
                        .add(Registries.VILLAGER_TRADE, SWVillagerTrades::bootstrap)
        );
        event.createProvider(SWVillagerTradeTagsProvider::new);
    }

    @SuppressWarnings("unused")
    public static void onGatherServerData(GatherDataEvent.Server event) {
    }
}
