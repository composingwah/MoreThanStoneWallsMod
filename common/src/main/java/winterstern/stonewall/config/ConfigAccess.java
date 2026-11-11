package winterstern.stonewall.config;

import winterstern.stonewall.CommonClass;
import winterstern.stonewall.init.registry.ModConfigs;

public class ConfigAccess {
    public static boolean biomeStaffDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !ModConfigs.stonewallConfig.biomeStaffEnabled.get();
        else return false;
    }

    public static boolean biomeStaffRestrictedToOverworld() {
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.biomeStaffSection.biomeStaffRestrictedToOverworld.get();
        return true;
    }

    public static boolean biomeStaffRequiresCatalyst() {
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.biomeStaffSection.biomeStaffRequiresCatalyst.get();
        return true;
    }

    public static float biomeStaffRange() {
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.biomeStaffSection.biomeStaffRangeMultiplier.get();
        return 1;
    }

    public static boolean worldgenChangesDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !ModConfigs.stonewallConfig.worldGenFeaturesEnabled.get();
        return false;
    }

    public static boolean generateMoreOreVariants() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.generateMoreOreVariants.get();
        return true;
    }

    public static boolean generateRUOreVariants() {
        if (!generateMoreOreVariants() || !ruCompat()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.generateRegionsUnexploredOreVariants.get();
        return true;
    }

    public static boolean generateCustomOreVeins() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.generateCustomOreVeins.get();
        return true;
    }

    public static boolean disableVanillaStoneBlobs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.disableVanillaStoneBlobs.get();
        return true;
    }

    public static boolean customStoneGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.customStoneGeneration.get();
        return true;
    }

    public static boolean disableVanillaDirtBlobs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.disableVanillaDirtBlobs.get();
        return true;
    }

    public static Boolean customCaveFloorGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.customCaveFloorGeneration.get();
        return true;
    }

    public static boolean mossyStoneGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.mossyExposedStones.get();
        return true;
    }

    public static boolean stonyCliffs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.worldgenSection.stonyCliffs.get();
        return true;
    }

    public static boolean bopCompat() {
        if (!CommonClass.bopLoaded()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.compatibilitySection.bopCompatibility.get();
        return true;
    }
    public static boolean ruCompat() {
        if (!CommonClass.regionsUELoaded()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.compatibilitySection.ruCompatibility.get();
        return true;
    }
    public static boolean dbpCompat() {
        if (!CommonClass.dropsBackportLoaded()) return false;
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.stonewallConfig.compatibilitySection.dbpCompatibility.get();
        return true;
    }
}
