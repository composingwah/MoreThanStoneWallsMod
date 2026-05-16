package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.properties.WoodType;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public class ModFenceGateBlock extends FenceGateBlock {
    public ModFenceGateBlock(BlockWithItemRegistryHandle<Block> block) {
        super(WoodType.BAMBOO, block.block().get().properties().forceSolidOn());
    }
    public ModFenceGateBlock(Block block) {
        super(WoodType.BAMBOO, block.properties().forceSolidOn());
    }
    public ModFenceGateBlock( Properties properties) {
        super(WoodType.BAMBOO, properties.forceSolidOn());
    }
}
