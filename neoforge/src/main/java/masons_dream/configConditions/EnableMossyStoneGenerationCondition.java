package masons_dream.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import masons_dream.config.MDConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnableMossyStoneGenerationCondition() implements ICondition {
    public static final MapCodec<EnableMossyStoneGenerationCondition> CODEC = MapCodec.unit(new EnableMossyStoneGenerationCondition());

    @Override
    public boolean test(IContext context) {
        return MDConfigAccess.mossyStoneGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
