package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.regions_unexplored.registry.RUBlocks;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.config.ConfigAccess;
import winterstern.stonewall.init.registry.ModBlockTags;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.compat.RU.ModRUBlocks;

public class MossyStoneGenerationFeature extends Feature<MossyStoneGenerationConfig> {
    // A feature replacing stones with their mossy variants given a few details

    public MossyStoneGenerationFeature(Codec<MossyStoneGenerationConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NonNull FeaturePlaceContext<MossyStoneGenerationConfig> context) {

        if (!ConfigAccess.mossyStoneGeneration()) return false; // does not place feature if feature disabled

        MossyStoneGenerationConfig config = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        BlockPos newOrigin = origin;
        RandomSource random = context.random();
        int radius = Math.clamp(config.radius(), 1, 16);
        float density = Math.clamp(config.density(), 0.05F, 1.0F);

        boolean placed = false;
        boolean originFound = false;

        for (int dy = 0; origin.getY() + dy < level.getMaxY() || origin.getY() - dy > level.getMinY(); dy++) {
            if (checkForNonSolid(origin.below(dy), level) && level.getBlockState(origin.below(dy)).is(ModBlockTags.STONES_OVERWORLD)) {
                newOrigin = origin.below(dy);
                originFound = true;
                break;
            } else if (checkForNonSolid(origin.above(dy), level) && level.getBlockState(origin.above(dy)).is(ModBlockTags.STONES_OVERWORLD)) {
                newOrigin = origin.above(dy);
                originFound = true;
                break;
            }
        }

        if (!originFound) return false;

        BlockPos corner1 = newOrigin.offset(-radius, -radius, -radius);
        BlockPos corner2 = newOrigin.offset(radius, radius, radius);

        Iterable<BlockPos> positions = BlockPos.betweenClosed(corner1, corner2);
        for (BlockPos position : positions) {

            if (!level.ensureCanWrite(position)) continue;
            if (level.isOutsideBuildHeight(position)) continue;

            double distanceRelative = position.distToCenterSqr(newOrigin.getCenter())/radius;
            if (distanceRelative >= 1) continue;

            double densityRelative = density * Math.sqrt(1 - distanceRelative);
            if (densityRelative < random.nextDouble()) continue;

            if (!checkForNonSolid(position, level)) continue;

            BlockState current = level.getBlockState(position);

            if (current.is(Blocks.STONE)) {
                level.setBlock(position, ModBlocks.MOSSY_STONE.defaultBlockState(), 2);
                placed = true;
            } else if (current.is(Blocks.DEEPSLATE)) {
                level.setBlock(position, ModBlocks.MOSSY_DEEPSLATE.defaultBlockState(), 2);
                placed = true;
            } else if (current.is(Blocks.TUFF)) {
                level.setBlock(position, ModBlocks.MOSSY_TUFF.defaultBlockState(), 2);
                placed = true;
            } else if (current.is(Blocks.GRANITE)) {
                level.setBlock(position, ModBlocks.MOSSY_GRANITE.defaultBlockState(), 2);
                placed = true;
            } else if (current.is(Blocks.DIORITE)) {
                level.setBlock(position, ModBlocks.MOSSY_DIORITE.defaultBlockState(), 2);
                placed = true;
            } else if (current.is(Blocks.ANDESITE)) {
                level.setBlock(position, ModBlocks.MOSSY_ANDESITE.defaultBlockState(), 2);
                placed = true;
            } else if (current.is(Blocks.DRIPSTONE_BLOCK)) {
                level.setBlock(position, ModBlocks.MOSSY_DRIPSTONE_BLOCK.defaultBlockState(), 2);
                placed = true;
            } else if (current.is(Blocks.CALCITE)) {
                level.setBlock(position, ModBlocks.MOSSY_CALCITE.defaultBlockState(), 2);
                placed = true;
            } else if (ConfigAccess.ruCompat()) {
                if (current.is(RUBlocks.ARGILLITE.get())) {
                    level.setBlock(position, ModRUBlocks.MOSSY_ARGILLITE.defaultBlockState(), 2);
                    placed = true;
                } else if (current.is(RUBlocks.CHALK.get())) {
                    level.setBlock(position, ModRUBlocks.MOSSY_CHALK.defaultBlockState(), 2);
                    placed = true;
                }
            }
        }

        return placed;
    }

    public static boolean checkForNonSolid(BlockPos pos, WorldGenLevel level) {
        if (level.getBlockState(pos).is(ModBlockTags.STONES_OVERWORLD)) {
            if (level.canSeeSkyFromBelowWater(pos)) return true;
            BlockPos neighborPos;
            for(Direction direction : Direction.values()) {
                neighborPos = pos.relative(direction, 1);
                BlockState neighborBlockState = level.getBlockState(neighborPos);
                if (neighborBlockState.isAir()) return true;
            }
        }
        return false;


    }
}