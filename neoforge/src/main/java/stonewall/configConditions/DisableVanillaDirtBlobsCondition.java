package stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import stonewall.config.SWConfigAccess;

@SuppressWarnings("NullableProblems")
public record DisableVanillaDirtBlobsCondition() implements ICondition {
    public static final MapCodec<DisableVanillaDirtBlobsCondition> CODEC = MapCodec.unit(new DisableVanillaDirtBlobsCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.disableVanillaDirtBlobs();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
