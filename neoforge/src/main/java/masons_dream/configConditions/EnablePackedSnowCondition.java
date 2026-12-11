package masons_dream.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import masons_dream.config.MDConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnablePackedSnowCondition() implements ICondition {
    public static final MapCodec<EnablePackedSnowCondition> CODEC = MapCodec.unit(new EnablePackedSnowCondition());

    @Override
    public boolean test(IContext context) {
        return MDConfigAccess.packedSnowGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
