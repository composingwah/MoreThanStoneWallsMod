package winterstern.stonewall.init.block;

import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.block.DropExperienceBlock;

public class SWExperienceBlock extends DropExperienceBlock {
    public SWExperienceBlock(IntProvider xpRange, Properties properties) {
        super(xpRange, properties);
    }
}
