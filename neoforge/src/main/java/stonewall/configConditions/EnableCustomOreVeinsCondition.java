package stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import stonewall.config.SWConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnableCustomOreVeinsCondition() implements ICondition {
    public static final MapCodec<EnableCustomOreVeinsCondition> CODEC = MapCodec.unit(new EnableCustomOreVeinsCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.generateCustomOreVeins();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
