package winterstern.stonewall.config;

import me.fzzyhmstrs.fzzy_config.annotations.RootConfig;
import me.fzzyhmstrs.fzzy_config.api.SaveType;
import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.util.Translatable;
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedBoolean;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedFloat;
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

    @Name("Biome Staff enabled")
    @Name("If the biome Staff should be functional, does not disable the associated items themself")
    public ValidatedBoolean biomeStaffEnabled = new ValidatedBoolean(true);

    @Name("Biome Staff Range multiplier")
    @Desc("Modifies the radius of Biome Staff items:")
    @ValidatedFloat.Restrict(min = 0.01F, max = 100F, type = ValidatedNumber.WidgetType.SLIDER)
    public float biomeStaffRangeMultiplier = 1F;

    @Name("Overworld only")
    @Desc("Whether the Biome Staff should only be able to work with overworld biomes:")
    public ValidatedBoolean biomeStaffRestrictedToOverworld = new ValidatedBoolean(true);

    @Name("Catalyst required")
    @Desc("Whether the Biome Staff should need the catalyst to work in Survival. If set to false, uses durability instead:")
    public ValidatedBoolean biomeStaffRequiresCatalyst = new ValidatedBoolean(true);

    @Name("More Ore Variants")
    @Desc("Wether other variants of vanilla ores in different stones should generate:")
    public ValidatedBoolean generateMoreOreVariants = new ValidatedBoolean(true);

    @Name("Custom Ore Veins")
    @Desc("Wether any custom ore vein should generate")
    public ValidatedBoolean generateCustomOreVeins = new ValidatedBoolean(true);

    @Name("Disable stone blobs")
    @Desc("If true, removes generation of vanilla blobs of andesite, diorite, granite, tuff")
    public ValidatedBoolean disableVanillaStoneBlobs = new ValidatedBoolean(true);

    @Name("Disable dirt blobs")
    @Desc("If true, removes generation of vanilla blobs of dirt and gravel in the underground")
    public ValidatedBoolean disableVanillaDirtBlobs = new ValidatedBoolean(true);

    @Override
    public @NonNull SaveType saveType() {
        return SaveType.SEPARATE;
    }

}
