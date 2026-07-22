package winterstern.stonewall.config;

import me.fzzyhmstrs.fzzy_config.annotations.RootConfig;
import me.fzzyhmstrs.fzzy_config.api.SaveType;
import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.config.ConfigSection;
import me.fzzyhmstrs.fzzy_config.util.Translatable;
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedBoolean;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedInt;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedNumber;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.Constants;

@Translatable.Name("Stonewall Configuration")
@RootConfig
public class StonewallConfig extends Config {

    public StonewallConfig() {
        super(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "stonewall_config"));
    }

    @Name("Biome Staff Range")
    @Desc("Defines the radius of the Biome Staff:")
    @ValidatedInt.Restrict(min = 3, max = 128, type = ValidatedNumber.WidgetType.SLIDER)
    public int biomeStaffRange = 10;

    @Name("Complete Column")
    @Desc("Whether the Biome Staff should affect the world from the minimum to the maximum build height:")
    public ValidatedBoolean biomeStaffTopToBottom = new ValidatedBoolean(true);

    @Name("Overworld only")
    @Desc("Whether the Biome Staff should only be able to work with overworld biomes:")
    public ValidatedBoolean biomeStaffRestrictedToOverworld = new ValidatedBoolean(true);

    @Name("Catalyst required")
    @Desc("Whether the Biome Staff should need the catalyst to work in Survival:")
    public ValidatedBoolean biomeStaffRequiresCatalyst = new ValidatedBoolean(true);

    @Name("More Ore Variants")
    @Desc("Wether other variants of vanilla ores in different stones should generate:")
    public ValidatedBoolean generateMoreOreVariants = new ValidatedBoolean(true);

    @Name("Custom Ore Veins")
    @Desc("Wether any custom ore vein should generate")
    public ValidatedBoolean generateCustomOreVeins = new ValidatedBoolean(true);

    @Override
    public @NonNull SaveType saveType() {
        return SaveType.SEPARATE;
    }

}
