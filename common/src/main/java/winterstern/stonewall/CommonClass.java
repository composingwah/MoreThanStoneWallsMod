package winterstern.stonewall;

import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.data.SWDataComponents;
import winterstern.stonewall.init.registry.*;
import winterstern.stonewall.init.registry.compat.BiomesOPlenty.SWCompatBOPBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.SWCompatDBBlocks;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlocks;
import winterstern.stonewall.services.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;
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

        Constants.LOG.info("Hello from Common init on {}! we are currently in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
        Constants.LOG.info("The ID for diamonds is {}", BuiltInRegistries.ITEM.getKey(Items.DIAMOND));

        if (Services.PLATFORM.isModLoaded(Constants.MOD_ID)) {

            Constants.LOG.info("Hello to stonewall");
        }
        if (fzzyConfigLoaded()) {
            SWConfigs.load();

            Constants.LOG.info("Fzzy Config found, generating config");
        } else Constants.LOG.warn("Fzzy Config not found, defaulting to standard behavior, not using config may cause crashes in certain circumstances");
        SWSoundEvents.load();
        SWBlocks.load();
        if (bopLoaded() && SWConfigAccess.bopCompat()) {
            SWCompatBOPBlocks.load();

            Constants.LOG.info("Biomes O'Plenty found, loading compatibility blocks");
        }
        if (regionsUELoaded() && SWConfigAccess.ruCompat()) {
            SWCompatRUBlocks.load();

            Constants.LOG.info("Regions Unexplored found, loading compatibility blocks");
        }
        if (dropsBackportLoaded() && SWConfigAccess.dbpCompat()) {
            SWCompatDBBlocks.load();

            Constants.LOG.info("Drops Backport found, loading compatibility blocks");
        }
        if (naturesSpiritLoaded() && SWConfigAccess.naturesSpiritCompat()) {
            SWCompatNSBlocks.load();

            Constants.LOG.info("Nature's Spirit found, loading compatibility blocks");
        }
        SWItems.load();
        SWTabs.load();
        SWFeatureTypes.load();
        StonewallFeatureWorldGen.load();
        SWDataComponents.load();
    }
}