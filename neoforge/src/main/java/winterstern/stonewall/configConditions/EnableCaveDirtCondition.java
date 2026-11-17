package winterstern.stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import winterstern.stonewall.config.SWConfigAccess;

public record EnableCaveDirtCondition() implements ICondition {
    public static final MapCodec<EnableCaveDirtCondition> CODEC = MapCodec.unit(new EnableCaveDirtCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.customCaveFloorGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
