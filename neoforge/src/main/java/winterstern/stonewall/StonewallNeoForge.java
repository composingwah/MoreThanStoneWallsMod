package winterstern.stonewall;


import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import winterstern.stonewall.configConditions.ConfigConditionRegistrar;
import winterstern.stonewall.services.NeoForgeRegistryHelper;
import winterstern.stonewall.worldgen.*;

@Mod(Constants.MOD_ID)
public class StonewallNeoForge {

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
        ConfigConditionRegistrar.CONDITION_CODECS.register(eventBus);
    }
}