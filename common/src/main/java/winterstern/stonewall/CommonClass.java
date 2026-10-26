package winterstern.stonewall;

import winterstern.stonewall.config.ConfigAccess;
import winterstern.stonewall.init.data.ModDataComponents;
import winterstern.stonewall.init.registry.*;
import winterstern.stonewall.init.registry.compat.BOP.ModBOPBlocks;
import winterstern.stonewall.init.registry.compat.DropsBackport.ModDBBlocks;
import winterstern.stonewall.init.registry.compat.RU.ModRUBlocks;
import winterstern.stonewall.services.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;
import winterstern.stonewall.worldgen.ModFeatureWorldGen;

public class CommonClass {

    public static boolean fzzyConfigLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.FZZY_CONFIG_ID);
    }
    public static boolean bopLoaded() {
        if (ConfigAccess.bopCompat()) return Services.PLATFORM.isModLoaded(Constants.BOP_ID);
        return false;
    }
    public static boolean regionsUELoaded() {
        if (ConfigAccess.ruCompat()) return Services.PLATFORM.isModLoaded(Constants.REGIONS_UE_ID);
        return false;
    }
    public static boolean dropsBackportLoaded() {
        if (ConfigAccess.dbpCompat()) return Services.PLATFORM.isModLoaded(Constants.DROPS_BP);
        return false;
    }


    public static void init() {

        Constants.LOG.info("Hello from Common init on {}! we are currently in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
        Constants.LOG.info("The ID for diamonds is {}", BuiltInRegistries.ITEM.getKey(Items.DIAMOND));

        if (Services.PLATFORM.isModLoaded(Constants.MOD_ID)) {

            Constants.LOG.info("Hello to stonewall");
        }
        if (fzzyConfigLoaded()) {
            ModConfigs.load();

            Constants.LOG.info("Fzzy Config found, generating config");
        } else Constants.LOG.info("Fzzy Config not found, not using config may cause crashes in certain circumstances");
        ModSoundEvents.load();
        ModBlocks.load();
        if (bopLoaded()) {
            ModBOPBlocks.load();

            Constants.LOG.info("Biomes O'Plenty found, loading compatibility blocks");
        }
        if (regionsUELoaded()) {
            ModRUBlocks.load();

            Constants.LOG.info("Regions Unexplored found, loading compatibility blocks");
        }
        if (dropsBackportLoaded()) {
            ModDBBlocks.load();

            Constants.LOG.info("Drops Backport found, loading compativility blocks");
        }
        ModItems.load();
        ModTabs.load();
        ModFeatureWorldGen.load();
        ModDataComponents.load();
    }
}