package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.regions_unexplored.registry.RUBlocks;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.SWBlockTags;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlocks;

import java.util.HashMap;
import java.util.Map;

public class SWMossyStoneGenerationFeature extends Feature<SWMossyStoneGenerationConfig> {
    // A feature replacing stones with their mossy variants given a few details

    private static final Map<Block, BlockState> MOSSY_VARIANTS = new HashMap<>();

    static {
        MOSSY_VARIANTS.put(Blocks.STONE, SWBlocks.MOSSY_STONE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.DEEPSLATE, SWBlocks.MOSSY_DEEPSLATE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.TUFF, SWBlocks.MOSSY_TUFF.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.GRANITE, SWBlocks.MOSSY_GRANITE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.DIORITE, SWBlocks.MOSSY_DIORITE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.ANDESITE, SWBlocks.MOSSY_ANDESITE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.DRIPSTONE_BLOCK, SWBlocks.MOSSY_DRIPSTONE_BLOCK.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.CALCITE, SWBlocks.MOSSY_CALCITE.defaultBlockState());
    }

    public SWMossyStoneGenerationFeature(Codec<SWMossyStoneGenerationConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NonNull FeaturePlaceContext<SWMossyStoneGenerationConfig> context) {

        if (!SWConfigAccess.mossyStoneGeneration()) return false; // does not place feature if feature disabled

        SWMossyStoneGenerationConfig config = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        int radius = Math.clamp(config.radius(), 1, 16);
        float density = Math.clamp(config.density(), 0.05F, 1.0F);

        Map<Block, BlockState> variants = new HashMap<>(MOSSY_VARIANTS);
        if (SWConfigAccess.ruCompat()) {
            variants.put(RUBlocks.ARGILLITE.get(), SWCompatRUBlocks.MOSSY_ARGILLITE.defaultBlockState());
            variants.put(RUBlocks.CHALK.get(), SWCompatRUBlocks.MOSSY_CHALK.defaultBlockState());
        }
        if (SWConfigAccess.naturesSpiritCompat()) {
            variants.put(NSBlocks.CHERT.getBase().get(), SWCompatNSBlocks.MOSSY_CHERT.defaultBlockState());
            variants.put(NSBlocks.TRAVERTINE.getBase().get(), SWCompatNSBlocks.MOSSY_TRAVERTINE.defaultBlockState());
        }

        int minY = level.getMinY();
        int maxY = level.getMaxY();
        int ox = origin.getX();
        int oy = origin.getY();
        int oz = origin.getZ();

        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos neighbor = new BlockPos.MutableBlockPos();
        int newOriginY = Integer.MIN_VALUE;
        boolean originFound = false;

        for (int dy = 0; oy + dy < maxY || oy - dy > minY; dy++) {
            int yBelow = oy - dy;
            if (yBelow > minY) {
                cursor.set(ox, yBelow, oz);
                BlockState state = level.getBlockState(cursor);
                if (state.is(SWBlockTags.STONES_OVERWORLD) && isExposed(cursor, state, level, neighbor)) {
                    newOriginY = yBelow;
                    originFound = true;
                    break;
                }
            }
            int yAbove = oy + dy;
            if (yAbove < maxY) {
                cursor.set(ox, yAbove, oz);
                BlockState state = level.getBlockState(cursor);
                if (state.is(SWBlockTags.STONES_OVERWORLD) && isExposed(cursor, state, level, neighbor)) {
                    newOriginY = yAbove;
                    originFound = true;
                    break;
                }
            }
        }

        if (!originFound) return false;

        boolean placed = false;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        int loopMinY = Math.max(newOriginY - radius, minY);
        int loopMaxY = Math.min(newOriginY + radius, maxY - 1);
        int radiusSqr = radius * radius;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = loopMinY - newOriginY; dy <= loopMaxY - newOriginY; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    int distSqr = dx * dx + dy * dy + dz * dz;
                    if (distSqr >= radiusSqr) continue;

                    double distanceRelative = (double) distSqr / radiusSqr;
                    double densityRelative = density * Math.sqrt(1 - distanceRelative);
                    if (densityRelative < random.nextDouble()) continue;

                    pos.set(ox + dx, newOriginY + dy, oz + dz);
                    if (!level.ensureCanWrite(pos)) continue;

                    BlockState current = level.getBlockState(pos);
                    BlockState toPlace = variants.get(current.getBlock());
                    if (toPlace == null) continue;

                    if (!isExposed(pos, current, level, neighbor)) continue;

                    level.setBlock(pos, toPlace, 2);
                    placed = true;
                }
            }
        }

        return placed;
    }

    private static boolean isExposed(BlockPos pos, BlockState state, WorldGenLevel level, BlockPos.MutableBlockPos neighbor) {
        if (!state.is(SWBlockTags.STONES_OVERWORLD)) return false;
        if (level.canSeeSkyFromBelowWater(pos)) return true;
        int x = pos.getX(), y = pos.getY(), z = pos.getZ();

        for (Direction direction : Direction.values()) {
            neighbor.set(x + direction.getStepX(), y + direction.getStepY(), z + direction.getStepZ());
            BlockState neighborState = level.getBlockState(neighbor);
            if (neighborState.isAir() || neighborState.getFluidState().is(FluidTags.WATER)) return true;
        }
        return false;
    }
}