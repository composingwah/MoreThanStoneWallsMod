package masons_dream.registry;

import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import masons_dream.services.Services;
import masons_dream.services.util.RegistryHandle;
import masons_dream.worldgen.*;

public class MDFeatureTypes {
    private MDFeatureTypes() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    public static final RegistryHandle<MDSmallNoiseVeinFeature> SMALL_NOISE_VEIN_FEATURE =
            Services.REGISTRY.registerFeature(
                    "small_noise_vein_feature",
                    () -> new MDSmallNoiseVeinFeature(MDSmallNoiseVeinConfig.CODEC)
                    );
    public static final RegistryHandle<MDCustomStoneGenerationFeature> CUSTOM_STONE_GENERATION_FEATURE =
            Services.REGISTRY.registerFeature(
                    "custom_stone_generation_feature",
                    () -> new MDCustomStoneGenerationFeature(MDCustomStoneGenerationConfig.CODEC)
            );
    public static final RegistryHandle<MDMossyStoneGenerationFeature> MOSSY_STONE_FEATURE =
            Services.REGISTRY.registerFeature(
                    "mossy_stones_feature",
                    () -> new MDMossyStoneGenerationFeature(MDMossyStoneGenerationConfig.CODEC)
            );
    public static final RegistryHandle<MDCaveFloorGenerationFeature> CAVE_FLOOR_FEATURE =
            Services.REGISTRY.registerFeature(
                    "cave_floor_feature",
                    () -> new MDCaveFloorGenerationFeature(MDCaveFloorGenerationConfig.CODEC)
            );
    public static final RegistryHandle<MDBetterCliffFacesFeature> STONY_CLIFFS_FEATURE =
            Services.REGISTRY.registerFeature(
                    "stony_cliffs_feature",
                    () -> new MDBetterCliffFacesFeature(MDBetterCliffFacesConfig.CODEC)
            );
    public static final RegistryHandle<MDPackedSnowGenerationFeature> PACKED_SNOW_FEATURE =
            Services.REGISTRY.registerFeature(
                    "packed_snow_feature",
                    () -> new MDPackedSnowGenerationFeature(NoneFeatureConfiguration.CODEC)
            );
}
