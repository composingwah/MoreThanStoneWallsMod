package masons_dream.blocks;

import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.block.DropExperienceBlock;

public class MDExperienceBlock extends DropExperienceBlock {
    public MDExperienceBlock(IntProvider xpRange, Properties properties) {
        super(xpRange, properties);
    }
}
