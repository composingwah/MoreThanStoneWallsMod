package stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import stonewall.config.SWConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnableCitrineGeodeCondition() implements ICondition {
    public static final MapCodec<EnableCitrineGeodeCondition> CODEC = MapCodec.unit(new EnableCitrineGeodeCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.citrineGeodeGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
