package winterstern.stonewall.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.OreVeinifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.SWBlocks;

@Mixin(OreVeinifier.class)
public class OreVeinifierMixin {

    @ModifyReturnValue(
            method = "lambda$create$0",  // the synthetic lambda method in which the mixin will be applied
            at = @At("RETURN")
    )
    private static BlockState modifyVeinBlock(BlockState original, @Local(name = "veinType") OreVeinifier.VeinType veinType) {
        if (original == null) return null; // defaultState

        if (SWConfigAccess.generateMoreOreVariants()) { // if vanilla Ore generation should be touched
            return switch (veinType) {
                case COPPER -> {
                    if (original.is(Blocks.COPPER_ORE)) yield SWBlocks.GRANITE_COPPER_ORE.defaultBlockState();
                    yield original; // GRANITE filler and RAW_COPPER
                }
                case IRON -> {
                    if (original.is(Blocks.DEEPSLATE_IRON_ORE)) yield SWBlocks.TUFF_IRON_ORE.defaultBlockState();
                    yield original; // TUFF filler and RAW_IRON
                }
            };
        } else return original;
    }
}