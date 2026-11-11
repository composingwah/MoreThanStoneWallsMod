package winterstern.stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import winterstern.stonewall.config.ConfigAccess;

public record EnableStonyCliffsCondition() implements ICondition {
    public static final MapCodec<EnableStonyCliffsCondition> CODEC = MapCodec.unit(new EnableStonyCliffsCondition());

    @Override
    public boolean test(IContext context) {
        return ConfigAccess.stonyCliffs();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
