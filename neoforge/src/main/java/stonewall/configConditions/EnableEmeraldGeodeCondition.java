package stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import stonewall.config.SWConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnableEmeraldGeodeCondition() implements ICondition {
    public static final MapCodec<EnableEmeraldGeodeCondition> CODEC = MapCodec.unit(new EnableEmeraldGeodeCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.emeraldGeodeGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
