package winterstern.tutorialmod;


import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import winterstern.tutorialmod.services.NeoForgeRegistryHelper;

@Mod(Constants.MOD_ID)
public class TutorialModNeoForge {

    public TutorialModNeoForge(IEventBus eventBus) {

        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        Constants.LOG.info("Hello NeoForge world!");
        CommonClass.init();
        eventBus.addListener(TutorialModDatagen::onGatherClientData);
        NeoForgeRegistryHelper.register(eventBus);

    }
}