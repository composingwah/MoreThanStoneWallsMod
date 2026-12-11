package masons_dream.blocks;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BeaconBeamBlock;
import org.jspecify.annotations.NonNull;

public class MDStainedHorizontalPaneBlock extends MDHorizontalPaneBlock implements BeaconBeamBlock {
    private final DyeColor color;

    public MDStainedHorizontalPaneBlock(Properties properties, DyeColor color) {
        super(properties);
        this.color = color;
    }

    @Override
    public @NonNull DyeColor getColor() {
        return this.color;
    }
}
