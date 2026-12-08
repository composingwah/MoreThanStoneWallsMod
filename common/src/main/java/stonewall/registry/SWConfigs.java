package stonewall.registry;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import stonewall.config.StonewallConfig;

public class SWConfigs {

    public static StonewallConfig stonewallConfig = ConfigApiJava.registerAndLoadConfig(StonewallConfig::new);

    public static void load() {
    }
}
