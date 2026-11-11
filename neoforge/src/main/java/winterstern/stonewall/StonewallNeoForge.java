package winterstern.stonewall;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import winterstern.stonewall.configConditions.ConfigConditionRegistrar;
import winterstern.stonewall.services.NeoForgeRegistryHelper;
import winterstern.stonewall.worldgen.*;

@Mod(Constants.MOD_ID)
public class StonewallNeoForge {

    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(BuiltInRegistries.FEATURE, Constants.MOD_ID);

    public static final DeferredHolder<Feature<?>, SmallNoiseVeinFeature> NOISE_VEIN_FEATURE =
            FEATURES.register("small_noise_vein_feature",
                    () -> new SmallNoiseVeinFeature(SmallNoiseVeinConfig.CODEC));
    public static final DeferredHolder<Feature<?>, CustomStoneGenerationFeature> CUSTOM_STONE_GENERATION_FEATURE =
            FEATURES.register("custom_stone_generation_feature",
                    () -> new CustomStoneGenerationFeature(CustomStoneGenerationConfig.CODEC));
    public static final DeferredHolder<Feature<?>, MossyStoneGenerationFeature> MOSSY_STONES_FEATURE =
            FEATURES.register("mossy_stones_feature",
                    () -> new MossyStoneGenerationFeature(MossyStoneGenerationConfig.CODEC));
    public static final DeferredHolder<Feature<?>, CaveFloorGenerationFeature> CAVE_FLOOR_FEATURE =
            FEATURES.register("cave_floor_feature",
                    () -> new CaveFloorGenerationFeature(CaveFloorGenerationConfig.CODEC));
    public static final DeferredHolder<Feature<?>, BetterCliffFacesFeature> STONY_CLIFFS_FEATURE =
            FEATURES.register("stony_cliffs_feature",
                    () -> new BetterCliffFacesFeature(BetterCliffFacesConfig.CODEC));

    public StonewallNeoForge(IEventBus eventBus) {

        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        Constants.LOG.info("Hello NeoForge world!");
        CommonClass.init();
        eventBus.addListener(StonewallDatagen::onGatherClientData);
        eventBus.addListener(StonewallDatagen::onGatherServerData);
        NeoForgeRegistryHelper.register(eventBus);

        FEATURES.register(eventBus);
        ConfigConditionRegistrar.CONDITION_CODECS.register(eventBus);
    }
}