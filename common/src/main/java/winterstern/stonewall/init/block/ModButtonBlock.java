package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;

public class ModButtonBlock extends ButtonBlock {
    public ModButtonBlock(BlockSetType type, int ticksToStayPressed, Properties properties) {
        super(type, ticksToStayPressed, properties.pushReaction(PushReaction.DESTROY).noCollision());
    }
    public ModButtonBlock(Properties properties) {
        super(BlockSetType.STONE, 20, properties.pushReaction(PushReaction.DESTROY).noCollision().strength(0.5F));

    }
    public ModButtonBlock(BlockSetType type, Properties properties) {
        super(type, 20, properties.pushReaction(PushReaction.DESTROY).noCollision().strength(0.5F));

    }
}
