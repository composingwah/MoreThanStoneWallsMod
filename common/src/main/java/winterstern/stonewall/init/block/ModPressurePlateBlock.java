package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;

public class ModPressurePlateBlock extends PressurePlateBlock {
    private int pressedTime = 20;

    public ModPressurePlateBlock(BlockSetType type, Properties properties) {
        super(type, properties
                .instrument(Blocks.AIR.defaultBlockState().instrument())
                .jumpFactor(Blocks.AIR.getJumpFactor())
                .speedFactor(Blocks.AIR.getSpeedFactor())
                .friction(Blocks.AIR.getFriction())
                .pushReaction(PushReaction.DESTROY)
                .noCollision()
                .pushReaction(PushReaction.DESTROY));
    }
    public ModPressurePlateBlock(Properties properties) {
        super(BlockSetType.STONE, properties
                .instrument(Blocks.AIR.defaultBlockState().instrument())
                .jumpFactor(Blocks.AIR.getJumpFactor())
                .speedFactor(Blocks.AIR.getSpeedFactor())
                .friction(Blocks.AIR.getFriction())
                .pushReaction(PushReaction.DESTROY)
                .noCollision()
                .pushReaction(PushReaction.DESTROY));
    }
    public ModPressurePlateBlock(BlockSetType type, Properties properties, int time) {
        super(type, properties
                .instrument(Blocks.AIR.defaultBlockState().instrument())
                .jumpFactor(Blocks.AIR.getJumpFactor())
                .speedFactor(Blocks.AIR.getSpeedFactor())
                .friction(Blocks.AIR.getFriction())
                .pushReaction(PushReaction.DESTROY)
                .noCollision()
                .pushReaction(PushReaction.DESTROY));
        pressedTime = time;
    }
    public ModPressurePlateBlock(Properties properties, int time) {
        super(BlockSetType.STONE, properties
                .instrument(Blocks.AIR.defaultBlockState().instrument())
                .jumpFactor(Blocks.AIR.getJumpFactor())
                .speedFactor(Blocks.AIR.getSpeedFactor())
                .friction(Blocks.AIR.getFriction())
                .pushReaction(PushReaction.DESTROY)
                .noCollision()
                .pushReaction(PushReaction.DESTROY));
        pressedTime = time;
    }

    protected int getPressedTime() {
        return pressedTime;
    }
}
