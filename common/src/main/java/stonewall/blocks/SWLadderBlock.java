package stonewall.blocks;

import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.material.PushReaction;

@SuppressWarnings("unused")
public class SWLadderBlock extends LadderBlock {
    public SWLadderBlock(Properties properties) {
        super(properties
                .pushReaction(PushReaction.DESTROY)
                .noOcclusion()
        );
    }
}
