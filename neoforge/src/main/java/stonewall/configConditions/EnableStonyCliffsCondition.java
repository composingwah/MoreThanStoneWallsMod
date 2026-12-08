package stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import stonewall.config.SWConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnableStonyCliffsCondition() implements ICondition {
    public static final MapCodec<EnableStonyCliffsCondition> CODEC = MapCodec.unit(new EnableStonyCliffsCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.stonyCliffs();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
