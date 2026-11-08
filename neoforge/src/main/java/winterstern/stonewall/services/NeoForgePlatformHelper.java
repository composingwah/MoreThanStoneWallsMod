package winterstern.stonewall.services;

import net.neoforged.neoforge.data.loading.DatagenModLoader;
import winterstern.stonewall.services.types.IPlatformHelper;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {

        return "NeoForge";
    }

    @Override
    public boolean isModLoaded(String modId) {
        if (ModList.get() != null) {
            return ModList.get().isLoaded(modId);
        } else {
            return false;
        }
    }

    @Override
    public boolean isInitialized() {
        return (ModList.get() != null);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return !FMLLoader.getCurrent().isProduction();
    }

    @Override
    public boolean isDatagenEnvironment() {
        return DatagenModLoader.isRunningDataGen();
    }
}