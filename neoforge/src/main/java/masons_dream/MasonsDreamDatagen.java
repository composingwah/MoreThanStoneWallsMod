package masons_dream;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import masons_dream.datagen.*;
import masons_dream.datagen.worldgen.MDBiomeTagProvider;
import masons_dream.datagen.worldgen.MDFeatureProvider;
import masons_dream.datagen.worldgen.MDNeoForgeBiomeModifiers;
import masons_dream.registry.MDArmorTrimMaterials;
import masons_dream.registry.MDVillagerTrades;

public final class MasonsDreamDatagen {
    private MasonsDreamDatagen() {
    }

    @SuppressWarnings("NullableProblems")
    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(MDEnUSLanguageProvider::new);
        event.createProvider(MDDeDELanguageProvider::new);
        event.createProvider(MDBlockTagProvider::new);
        event.createProvider(MDItemTagProvider::new);
        event.createProvider(MDBiomeTagProvider::new);
        event.createProvider(MDRecipeProvider.Runner::new);
        event.createProvider(MDModelProvider::new);
        event.createProvider(MDLootTableProvider::new);
        event.createProvider(MDLootModifierProvider::new);
        event.createDatapackRegistryObjects(
                new RegistrySetBuilder()
                        .add(Registries.CONFIGURED_FEATURE, MDFeatureProvider::bootstrapConfiguredFeatures)
                        .add(Registries.PLACED_FEATURE, MDFeatureProvider::bootstrapPlacedFeatures)
                        .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, MDNeoForgeBiomeModifiers::bootstrapBiomeModifiers)
                        .add(Registries.TRIM_MATERIAL, MDArmorTrimMaterials::bootstrap)
                        .add(Registries.VILLAGER_TRADE, MDVillagerTrades::bootstrap)
        );
        event.createProvider(MDVillagerTradeTagsProvider::new);
    }

    @SuppressWarnings("unused")
    public static void onGatherServerData(GatherDataEvent.Server event) {
    }
}
