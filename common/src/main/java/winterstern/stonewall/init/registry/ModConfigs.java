package winterstern.stonewall.init.registry;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import me.fzzyhmstrs.fzzy_config.api.RegisterType;
import winterstern.stonewall.config.StonewallConfig;

public class ModConfigs {

    public static StonewallConfig STONEWALL_CONFIG = ConfigApiJava.registerAndLoadConfig(StonewallConfig::new, RegisterType.BOTH);

    public static void load() {
    }
}
