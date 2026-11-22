package winterstern.stonewall;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import winterstern.stonewall.datagen.*;
import winterstern.stonewall.datagen.worldgen.StonewallBiomeTagProvider;
import winterstern.stonewall.datagen.worldgen.StonewallFeatureProvider;
import winterstern.stonewall.datagen.worldgen.StonewallNeoForgeBiomeModifiers;
import winterstern.stonewall.init.registry.SWArmorTrimMaterials;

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
        event.createDatapackRegistryObjects(
                new RegistrySetBuilder()
                        .add(Registries.CONFIGURED_FEATURE, StonewallFeatureProvider::bootstrapConfiguredFeatures)
                        .add(Registries.PLACED_FEATURE, StonewallFeatureProvider::bootstrapPlacedFeatures)
                        .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, StonewallNeoForgeBiomeModifiers::bootstrapBiomeModifiers)
                        .add(Registries.TRIM_MATERIAL, SWArmorTrimMaterials::bootstrap)
        );
    }

    public static void onGatherServerData(GatherDataEvent.Server event) {
    }
}
