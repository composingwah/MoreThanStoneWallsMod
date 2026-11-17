package winterstern.stonewall.init.registry;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import winterstern.stonewall.config.StonewallConfig;

public class SWConfigs {

    public static StonewallConfig stonewallConfig = ConfigApiJava.registerAndLoadConfig(StonewallConfig::new);

    public static void load() {
    }
}
