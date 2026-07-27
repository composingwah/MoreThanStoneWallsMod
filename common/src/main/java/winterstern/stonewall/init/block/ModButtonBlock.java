package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class ModButtonBlock extends ButtonBlock {
    public ModButtonBlock(BlockSetType type, int ticksToStayPressed, Properties properties) {
        super(type,
                ticksToStayPressed,
                properties
                        .pushReaction(PushReaction.DESTROY)
                        .noCollision()
        );
    }
}
