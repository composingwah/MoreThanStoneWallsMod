package stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import stonewall.config.SWConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnablePackedSnowCondition() implements ICondition {
    public static final MapCodec<EnablePackedSnowCondition> CODEC = MapCodec.unit(new EnablePackedSnowCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.packedSnowGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
