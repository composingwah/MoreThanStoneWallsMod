package winterstern.stonewall.init.block;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BeaconBeamBlock;

public class StainedHorizontalPane extends HorizontalPane implements BeaconBeamBlock {
    private final DyeColor color;

    public StainedHorizontalPane(Properties properties, DyeColor color) {
        super(properties);
        this.color = color;
    }

    @Override
    public DyeColor getColor() {
        return this.color;
    }
}
