package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.material.PushReaction;

public class SWLadderBlock extends LadderBlock {
    public SWLadderBlock(Properties properties) {
        super(properties
                .pushReaction(PushReaction.DESTROY)
                .noOcclusion()
        );
    }
}
