package stonewall;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import stonewall.data.SWCobbledVariantDrops;
import stonewall.lootModifiers.CobbledVariantsModifier;
import stonewall.worldgen.SWFabricBiomeModifiers;

@SuppressWarnings("unused")
public class StonewallFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        
        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
        SWFabricBiomeModifiers.load();

        ServerLifecycleEvents.SERVER_STARTING.register(server -> SWCobbledVariantDrops.init());
        CobbledVariantsModifier.apply();

        if (CommonClass.bopLoaded()) {
            FabricLoader.getInstance().getModContainer(Constants.MOD_ID).ifPresent(container ->
                    ResourceLoader.registerBuiltinPack(
                            Identifier.fromNamespaceAndPath(Constants.MOD_ID, "bop_fixes"),
                            container,
                            PackActivationType.ALWAYS_ENABLED
                    )
            );
        }
    }
}
