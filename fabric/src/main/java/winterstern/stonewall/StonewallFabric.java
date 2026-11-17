package winterstern.stonewall;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import winterstern.stonewall.worldgen.*;

public class StonewallFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        
        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
        Registry.register(BuiltInRegistries.FEATURE,
                Constants.id("small_noise_vein_feature"),
                new SWSmallNoiseVeinFeature(SWSmallNoiseVeinConfig.CODEC)
        );
        Registry.register(BuiltInRegistries.FEATURE,
                Constants.id("custom_stone_generation_feature"),
                new SWCustomStoneGenerationFeature(SWCustomStoneGenerationConfig.CODEC)
        );
        Registry.register(BuiltInRegistries.FEATURE,
                Constants.id("cave_floor_feature"),
                new SWCaveFloorGenerationFeature(SWCaveFloorGenerationConfig.CODEC)
        );
        Registry.register(BuiltInRegistries.FEATURE,
                Constants.id("mossy_stones_feature"),
                new SWMossyStoneGenerationFeature(SWMossyStoneGenerationConfig.CODEC)
        );
        Registry.register(BuiltInRegistries.FEATURE,
                Constants.id("stony_cliffs_feature"),
                new SWBetterCliffFacesFeature(SWBetterCliffFacesConfig.CODEC)
        );
        StonewallFabricBiomeModifiers.load();
    }
}
