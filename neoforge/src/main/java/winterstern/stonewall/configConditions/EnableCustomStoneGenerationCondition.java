package winterstern.stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import winterstern.stonewall.config.SWConfigAccess;

public record EnableCustomStoneGenerationCondition() implements ICondition {
    public static final MapCodec<EnableCustomStoneGenerationCondition> CODEC = MapCodec.unit(new EnableCustomStoneGenerationCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.customStoneGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
