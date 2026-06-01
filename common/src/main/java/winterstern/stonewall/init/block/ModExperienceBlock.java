package winterstern.stonewall.init.block;

import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.block.DropExperienceBlock;

public class ModExperienceBlock extends DropExperienceBlock {
    public ModExperienceBlock(IntProvider xpRange, Properties properties) {
        super(xpRange, properties);
    }
}
