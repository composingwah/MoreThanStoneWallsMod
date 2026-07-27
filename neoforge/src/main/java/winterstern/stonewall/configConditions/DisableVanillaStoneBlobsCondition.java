package winterstern.stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import winterstern.stonewall.worldgen.OreGenUtils;

public record DisableVanillaStoneBlobsCondition() implements ICondition {
    public static final MapCodec<DisableVanillaStoneBlobsCondition> CODEC = MapCodec.unit(new DisableVanillaStoneBlobsCondition());

    @Override
    public boolean test(IContext context) {
        return OreGenUtils.disableVanillaStoneBlobs();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
