package winterstern.stonewall.init.registry;

import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.RegistryHandle;
import winterstern.stonewall.worldgen.*;

public class SWFeatureTypes {
    private SWFeatureTypes() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    public static final RegistryHandle<SWSmallNoiseVeinFeature> SMALL_NOISE_VEIN_FEATURE =
            Services.REGISTRY.registerFeature(
                    "small_noise_vein_feature",
                    () -> new SWSmallNoiseVeinFeature(SWSmallNoiseVeinConfig.CODEC)
                    );
    public static final RegistryHandle<SWCustomStoneGenerationFeature> CUSTOM_STONE_GENERATION_FEATURE =
            Services.REGISTRY.registerFeature(
                    "custom_stone_generation_feature",
                    () -> new SWCustomStoneGenerationFeature(SWCustomStoneGenerationConfig.CODEC)
            );
    public static final RegistryHandle<SWMossyStoneGenerationFeature> MOSSY_STONE_FEATURE =
            Services.REGISTRY.registerFeature(
                    "mossy_stones_feature",
                    () -> new SWMossyStoneGenerationFeature(SWMossyStoneGenerationConfig.CODEC)
            );
    public static final RegistryHandle<SWCaveFloorGenerationFeature> CAVE_FLOOR_FEATURE =
            Services.REGISTRY.registerFeature(
                    "cave_floor_feature",
                    () -> new SWCaveFloorGenerationFeature(SWCaveFloorGenerationConfig.CODEC)
            );
    public static final RegistryHandle<SWBetterCliffFacesFeature> STONY_CLIFFS_FEATURE =
            Services.REGISTRY.registerFeature(
                    "stony_cliffs_feature",
                    () -> new SWBetterCliffFacesFeature(SWBetterCliffFacesConfig.CODEC)
            );
    public static final RegistryHandle<SWPackedSnowGenerationFeature> PACKED_SNOW_FEATURE =
            Services.REGISTRY.registerFeature(
                    "packed_snow_feature",
                    () -> new SWPackedSnowGenerationFeature(NoneFeatureConfiguration.CODEC)
            );
}
