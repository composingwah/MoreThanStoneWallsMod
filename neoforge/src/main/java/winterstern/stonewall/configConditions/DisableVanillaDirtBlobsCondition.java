package winterstern.stonewall.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import winterstern.stonewall.config.ConfigAccess;
import winterstern.stonewall.worldgen.OreGenUtils;

public record DisableVanillaDirtBlobsCondition() implements ICondition {
    public static final MapCodec<DisableVanillaDirtBlobsCondition> CODEC = MapCodec.unit(new DisableVanillaDirtBlobsCondition());

    @Override
    public boolean test(IContext context) {
        return ConfigAccess.disableVanillaDirtBlobs();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
