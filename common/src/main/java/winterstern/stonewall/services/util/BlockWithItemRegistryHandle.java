package winterstern.stonewall.services.util;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public record BlockWithItemRegistryHandle<T extends Block>(
        RegistryHandle<T> block,
        RegistryHandle<? extends BlockItem> item
    ) {
    public BlockState defaultBlockState() {
        return block.get().defaultBlockState();
    }
}
