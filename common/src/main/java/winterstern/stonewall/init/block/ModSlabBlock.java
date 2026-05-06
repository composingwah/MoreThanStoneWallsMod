package winterstern.stonewall.init.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import winterstern.stonewall.services.util.BlockWithItemRegistryHandle;

public class ModSlabBlock extends SlabBlock {
    public ModSlabBlock(BlockWithItemRegistryHandle<Block> block) {
        super(block.block().get().properties());
    }
    public ModSlabBlock(Block block) {
        super(block.properties());
    }
    public ModSlabBlock(Properties properties) {
        super((properties));
    }
}
