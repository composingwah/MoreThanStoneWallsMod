package stonewall.config;

import stonewall.CommonClass;
import stonewall.registry.SWConfigs;

public class SWConfigAccess {
    public static boolean biomeStaffDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !SWConfigs.stonewallConfig.biomeStaffEnabled.get();
        else return false;
    }

    public static boolean biomeStaffRestrictedToOverworld() {
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.biomeStaffSection.biomeStaffRestrictedToOverworld.get();
        return true;
    }

    public static boolean biomeStaffRequiresCatalyst() {
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.biomeStaffSection.biomeStaffRequiresCatalyst.get();
        return true;
    }

    public static float biomeStaffRange() {
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.biomeStaffSection.biomeStaffRangeMultiplier.get();
        return 1;
    }

    public static boolean extraCobblestoneDrops() {
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.extraCobblestoneDrops.get();
        return true;
    }

    public static boolean modifyCreativeModeTabs() {
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.modifyExistingTabs.get();
        return true;
    }

    public static boolean worldgenChangesDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !SWConfigs.stonewallConfig.worldGenFeaturesEnabled.get();
        return false;
    }

    public static boolean generateMoreOreVariants() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.generateMoreOreVariants.get();
        return true;
    }

    public static boolean generateRUOreVariants() {
        if (!generateMoreOreVariants() || !ruCompat()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.generateRegionsUnexploredOreVariants.get();
        return true;
    }

    public static boolean generateNSOreVariants() {
        if (!generateMoreOreVariants() || !naturesSpiritCompat()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.generateNaturesSpiritOreVariants.get();
        return true;
    }

    public static boolean generateCustomOreVeins() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.generateCustomOreVeins.get();
        return true;
    }

    public static boolean disableVanillaStoneBlobs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.disableVanillaStoneBlobs.get();
        return true;
    }

    public static boolean customStoneGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.customStoneGeneration.get();
        return true;
    }

    public static boolean disableVanillaDirtBlobs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.disableVanillaDirtBlobs.get();
        return true;
    }

    public static Boolean customCaveFloorGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.customCaveFloorGeneration.get();
        return true;
    }

    public static boolean mossyStoneGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.mossyExposedStones.get();
        return true;
    }

    public static boolean stonyCliffs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.stonyCliffs.get();
        return true;
    }

    public static boolean packedSnowGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.packedSnowGeneration.get();
        return true;
    }

    public static boolean citrineGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.citrineGeodes.get();
        return true;
    }

    public static boolean emeraldGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.emeraldGeodes.get();
        return true;
    }

    public static boolean prismarineGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.worldgenSection.prismarineGeodes.get();
        return true;
    }

    public static boolean bopCompat() {
        if (!CommonClass.bopLoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.compatibilitySection.bopCompatibility.get();
        return true;
    }
    public static boolean ruCompat() {
        if (!CommonClass.regionsUELoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.compatibilitySection.ruCompatibility.get();
        return true;
    }
    public static boolean dbpCompat() {
        if (!CommonClass.dropsBackportLoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.compatibilitySection.dbpCompatibility.get();
        return true;
    }
    public static boolean naturesSpiritCompat() {
        if (!CommonClass.naturesSpiritLoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return SWConfigs.stonewallConfig.compatibilitySection.naturesSpiritCompatibility.get();
        return true;
    }
}
