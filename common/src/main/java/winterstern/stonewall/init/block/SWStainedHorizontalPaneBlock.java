package winterstern.stonewall.init.block;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BeaconBeamBlock;
import org.jspecify.annotations.NonNull;

public class SWStainedHorizontalPaneBlock extends SWHorizontalPaneBlock implements BeaconBeamBlock {
    private final DyeColor color;

    public SWStainedHorizontalPaneBlock(Properties properties, DyeColor color) {
        super(properties);
        this.color = color;
    }

    @Override
    public @NonNull DyeColor getColor() {
        return this.color;
    }
}
