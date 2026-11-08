package winterstern.stonewall.services;

import winterstern.stonewall.services.types.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {
        if (FabricLoader.getInstance() != null) {
            return FabricLoader.getInstance().isModLoaded(modId);
        } else {
            return false;
        }
    }

    @Override
    public boolean isInitialized() {
        return (FabricLoader.getInstance() != null);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public boolean isDatagenEnvironment() {
        return System.getProperty("fabric-api.datagen") != null;
    }
}
