package masons_dream.registry;

import masons_dream.config.MasonsDreamConfig;
import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;

public class MDConfigs {

    public static MasonsDreamConfig masonsDreamConfig = ConfigApiJava.registerAndLoadConfig(MasonsDreamConfig::new);

    public static void load() {
    }
}
