package stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import stonewall.config.SWConfigAccess;

@SuppressWarnings("NullableProblems")
public record DisableVanillaStoneBlobsCondition() implements ICondition {
    public static final MapCodec<DisableVanillaStoneBlobsCondition> CODEC = MapCodec.unit(new DisableVanillaStoneBlobsCondition());

    @Override
    public boolean test(IContext context) {
        return SWConfigAccess.disableVanillaStoneBlobs();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
