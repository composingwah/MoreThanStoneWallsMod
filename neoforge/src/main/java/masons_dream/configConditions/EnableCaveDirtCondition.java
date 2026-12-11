package masons_dream.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import masons_dream.config.MDConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnableCaveDirtCondition() implements ICondition {
    public static final MapCodec<EnableCaveDirtCondition> CODEC = MapCodec.unit(new EnableCaveDirtCondition());

    @Override
    public boolean test(IContext context) {
        return MDConfigAccess.customCaveFloorGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
