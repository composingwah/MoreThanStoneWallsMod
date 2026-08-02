package winterstern.stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import winterstern.stonewall.config.ConfigAccess;
import winterstern.stonewall.worldgen.OreGenUtils;

public record EnableCustomOreVeinsCondition() implements ICondition {
    public static final MapCodec<EnableCustomOreVeinsCondition> CODEC = MapCodec.unit(new EnableCustomOreVeinsCondition());

    @Override
    public boolean test(IContext context) {
        return ConfigAccess.generateCustomOreVeins();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
