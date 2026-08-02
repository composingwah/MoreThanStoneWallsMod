package winterstern.stonewall.init.registry;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import me.fzzyhmstrs.fzzy_config.api.RegisterType;
import winterstern.stonewall.config.StonewallConfig;

public class ModConfigs {

    public static StonewallConfig stonewallConfig = ConfigApiJava.registerAndLoadConfig(StonewallConfig::new);

    public static void load() {
    }
}
