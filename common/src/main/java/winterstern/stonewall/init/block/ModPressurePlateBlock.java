package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;

public class ModPressurePlateBlock extends PressurePlateBlock {
    public ModPressurePlateBlock(BlockSetType type, Properties properties) {
        super(type, properties.noCollision().pushReaction(PushReaction.DESTROY));
    }
    public ModPressurePlateBlock(Properties properties) {
        super(BlockSetType.STONE, properties.noCollision().pushReaction(PushReaction.DESTROY));
    }
}
