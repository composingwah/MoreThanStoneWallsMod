package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.material.PushReaction;

public class ModLadderBlock extends LadderBlock {
    public ModLadderBlock(Properties properties) {
        super(properties
                .pushReaction(PushReaction.DESTROY)
                .noOcclusion()
        );
    }
}
