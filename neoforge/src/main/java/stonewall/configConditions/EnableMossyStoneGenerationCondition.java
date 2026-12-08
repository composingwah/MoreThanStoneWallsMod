package stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import stonewall.config.SWConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnableMossyStoneGenerationCondition() implements ICondition {
    public static final MapCodec<EnableMossyStoneGenerationCondition> CODEC = MapCodec.unit(new EnableMossyStoneGenerationCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.mossyStoneGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
