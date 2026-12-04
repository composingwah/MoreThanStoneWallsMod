package winterstern.stonewall;

import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.data.SWDataComponents;
import winterstern.stonewall.init.registry.*;
import winterstern.stonewall.init.registry.compat.BiomesOPlenty.SWCompatBOPBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWCompatDBBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWReplacedBlocks;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlocks;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.worldgen.StonewallFeatureWorldGen;

public class CommonClass {

    public static boolean fzzyConfigLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.FZZY_CONFIG_ID);
    }
    public static boolean bopLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.BOP_ID);
    }
    public static boolean regionsUELoaded() {
        return Services.PLATFORM.isModLoaded(Constants.REGIONS_UE_ID);
    }
    public static boolean dropsBackportLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.DROPS_BP_ID);
    }
    public static boolean naturesSpiritLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.NATURES_SPIRIT_ID);
    }


    public static void init() {

        Constants.LOG.info("Currently on {} in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());

        if (Services.PLATFORM.isModLoaded(Constants.MOD_ID)) {

            Constants.LOG.info("Hello to stonewall");
        }
        if (fzzyConfigLoaded()) {
            SWConfigs.load();

            Constants.LOG.info("Fzzy Config found, generating config");
        } else Constants.LOG.warn("Fzzy Config not found, defaulting to standard behavior, not using config may cause crashes in certain circumstances");

        SWBlocks.load();

        if (dropsBackportLoaded() && SWConfigAccess.dbpCompat()) {
            SWCompatDBBlocks.load();
            SWCompatDBBlocks.aliasForEachType();

            Constants.LOG.info("Drops Backport found, loading compatibility blocks");
        } else {
            // Only registers Concrete and Wool stairs and slabs if drops Backport is not loaded, since that also adds those Blocks
            // SWCompatDBBlocks contains aliases for each of the SWReplacedBlocks, so that the Concrete/Wool slabs/stairs from stonewall get replaced with the
            // Concrete/Wool slabs/stairs from Drops Backport if that is added in an existing world, and vice versa
            SWReplacedBlocks.load();
            if (!dropsBackportLoaded()) {
                SWReplacedBlocks.aliasForEachType();
            }
        }

        if (bopLoaded() && SWConfigAccess.bopCompat()) {
            SWCompatBOPBlocks.load();

            Constants.LOG.info("Biomes O'Plenty found, loading compatibility blocks");
        }
        if (regionsUELoaded() && SWConfigAccess.ruCompat()) {
            SWCompatRUBlocks.load();

            Constants.LOG.info("Regions Unexplored found, loading compatibility blocks");
        }
        if (naturesSpiritLoaded() && SWConfigAccess.naturesSpiritCompat()) {
            SWCompatNSBlocks.load();

            Constants.LOG.info("Nature's Spirit found, loading compatibility blocks");
        }
        SWItems.load();
        SWCreativeTabs.load();
        SWFeatureTypes.load();
        StonewallFeatureWorldGen.load();
        SWDataComponents.load();
        if (SWConfigAccess.modifyCreativeModeTabs()) {
            SWCreativeTabContents.modifyTabs();

            Constants.LOG.info("Added Blocks to Creative Mode Tabs");
        }
    }
}