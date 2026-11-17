package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.regions_unexplored.registry.RUBlocks;
import net.regions_unexplored.registry.data.RUBiomes;
import net.regions_unexplored.registry.tag.RUBiomeTags;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.SWBiomeTags;
import winterstern.stonewall.init.registry.SWBlockTags;

import java.util.List;

public class SWCaveFloorGenerationFeature extends Feature<SWCaveFloorGenerationConfig> {
    // A feature replacing stones on the cave floor

    public SWCaveFloorGenerationFeature(Codec<SWCaveFloorGenerationConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NonNull FeaturePlaceContext<SWCaveFloorGenerationConfig> context) {

        if (!SWConfigAccess.customCaveFloorGeneration()) return false; // does not place feature if feature disabled

        SWCaveFloorGenerationConfig config = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        int radius = Math.clamp(config.radius().sample(random), 0, 14);
        int minY = Math.clamp(config.minY(), level.getMinY(), level.getMaxY());
        int maxY = Math.clamp(config.maxY(), level.getMinY(), level.getMaxY());
        int topY = Math.min(origin.getY(), maxY);
        float fuzziness = config.fuzziness();
        HolderSet<Block> replaceable = config.replaceable();
        BlockState material = config.material();
        if (topY < minY) return false;
        if (topY > minY) {
            int newY = random.nextInt(minY - level.getMinY(), topY - level.getMinY()) + level.getMinY();
            origin = origin.atY(newY);
        }

        if (!level.hasChunkAt(origin)) return false;

        int distanceToUpperBound = maxY - origin.getY();
        int distanceToLowerBound = origin.getY() - minY;

        if (level.getBlockState(origin).is(replaceable)) {
            if (!isNonsolid(origin.above(), level)) { // if both are true, origin stays the same
                for (int yAbove = 1; yAbove <= distanceToUpperBound; yAbove++) {
                    BlockPos nextTestPos = origin.above(yAbove);
                    if (level.getBlockState(nextTestPos).is(replaceable) && isNonsolid(nextTestPos.above(), level)) {
                        origin = nextTestPos;
                        break;
                    }
                }
            }
        } else {
            for (int yBelow = 1; yBelow <= distanceToLowerBound; yBelow++) {
                BlockPos nextTestPos = origin.below(yBelow);
                if (level.getBlockState(nextTestPos).is(replaceable) && isNonsolid(nextTestPos.above(), level)) {
                    origin = nextTestPos;
                    break;
                }
            }
        }

        boolean placed = false;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                double distanceRelative = (Math.sqrt(dx * dx + dz * dz)/radius);
                if (distanceRelative > 1) continue;
                if (distanceRelative * fuzziness > random.nextDouble()) continue;
                int depth = Math.clamp(Math.round(radius/2.0 * (1 - distanceRelative)), 0, 3);

                BlockPos testPos = origin.offset(dx, 0, dz);

                if (!level.hasChunkAt(testPos)) continue;

                for (int yAbove = 0; yAbove <= radius; yAbove++) {
                    BlockPos nextTestPos = testPos.above(yAbove);
                    if (nextTestPos.getY() > maxY) break;
                    if (level.getBiome(nextTestPos).is(SWBiomeTags.NO_CUSTOM_CAVE_FLOOR)) continue;
                    if (!isNonsolid(nextTestPos, level) && isNonsolid(nextTestPos.above(), level)) {
                        for (int dy = 0; dy <= depth; dy++) {
                            BlockPos placeAt = nextTestPos.below(dy);
                            if (!level.ensureCanWrite(placeAt)) continue;
                            if (positonValidBelow(placeAt, level)) {
                                if (!level.getBlockState(placeAt).is(replaceable)) continue;
                                BlockState toPlace = changeMaterial(material, nextTestPos, level, dy);
                                level.setBlock(placeAt, toPlace, 2);
                                placed = true;
                            } else break;
                        }
                    }
                }
                for (int yBelow = 1; yBelow <= radius; yBelow++) {
                    BlockPos nextTestPos = testPos.below(yBelow);
                    if (nextTestPos.getY() < minY) break;
                    if (level.getBiome(nextTestPos).is(SWBiomeTags.NO_CUSTOM_CAVE_FLOOR)) continue;
                    if (!isNonsolid(nextTestPos, level) && isNonsolid(nextTestPos.above(), level)) {
                        for (int dy = 0; dy <= depth; dy++) {
                            BlockPos placeAt = nextTestPos.below(dy);
                            if (!level.ensureCanWrite(placeAt)) continue;
                            if (positonValidBelow(placeAt, level)) {
                                if (!level.getBlockState(placeAt).is(replaceable)) continue;
                                BlockState toPlace = changeMaterial(material, nextTestPos, level, dy);
                                level.setBlock(placeAt, toPlace, 2);
                                placed = true;
                            } else break;
                        }
                    }
                }
            }
        }
        return placed;
    }

    boolean positonValidBelow(BlockPos pos, WorldGenLevel level) {
        BlockPos below1 = pos.offset(-1, -1, 0);
        BlockPos below2 = pos.offset(1, -1, 0);
        BlockPos below3 = pos.offset(0, -1, -1);
        BlockPos below4 = pos.offset(0, -1, 1);
        if (!(level.hasChunkAt(below1) && level.hasChunkAt(below2) && level.hasChunkAt(below3) && level.hasChunkAt(below4))) return false;
        return !(isNonsolid(below1, level) || isNonsolid(below2, level) || isNonsolid(below3, level) || isNonsolid(below4, level));
    }

    boolean isNonsolid(BlockPos pos, WorldGenLevel level) {
        if (!level.hasChunkAt(pos)) return false;
        if (level.isEmptyBlock(pos) || level.isWaterAt(pos)) return true;
        if (level.getBlockState(pos).is(SWBlockTags.NATURAL_UNDERGROUND_BLOCKS)) return false;
        return !level.getBlockState(pos).isSolidRender();
    }

    BlockState changeMaterial(BlockState material, BlockPos pos, WorldGenLevel level, int depth) {
        if (!level.hasChunkAt(pos)) return material;
        BlockState toPlace = material;
        List<Block> replaceBeneathWater = List.of(
                Blocks.DIRT, Blocks.COARSE_DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL, Blocks.MYCELIUM
        );
        List<Block> replaceBeneathTopLayer = List.of(
                Blocks.GRASS_BLOCK, Blocks.PODZOL, Blocks.MYCELIUM
        );
        if (level.getFluidState(pos.above()).is(FluidTags.WATER)) {
            if (replaceBeneathWater.contains(toPlace.getBlock())) toPlace = Blocks.MUD.defaultBlockState();
        }
        if (depth > 0 && replaceBeneathTopLayer.contains(toPlace.getBlock())) toPlace = Blocks.DIRT.defaultBlockState();
        if (toPlace.is(Blocks.GRASS_BLOCK)) {
            int brightness = level.getMaxLocalRawBrightness(pos);
            if (4 <= brightness && brightness < 9) toPlace = Blocks.PODZOL.defaultBlockState();
            else if (4 > brightness) toPlace = Blocks.DIRT.defaultBlockState();
        }
        if (SWConfigAccess.ruCompat()) { // If Regions Unexplored Compatability is enabled, replaces dirtlike blocks with appropriate equivalents in RU-Biomes
            if (level.getBiome(pos).is(RUBiomeTags.SURFACE_PEAT)) {
                if (toPlace.is(Blocks.DIRT)) toPlace = RUBlocks.PEAT_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.COARSE_DIRT)) toPlace = RUBlocks.PEAT_COARSE_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.MUD)) toPlace = RUBlocks.PEAT_MUD.get().defaultBlockState();
                else if (toPlace.is(Blocks.PODZOL)) toPlace = RUBlocks.PEAT_PODZOL.get().defaultBlockState();
                else if (toPlace.is(Blocks.GRASS_BLOCK)) toPlace = RUBlocks.PEAT_GRASS_BLOCK.get().defaultBlockState();
            } else if (level.getBiome(pos).is(RUBiomeTags.SURFACE_SILT)) {
                if (toPlace.is(Blocks.DIRT)) toPlace = RUBlocks.SILT_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.COARSE_DIRT)) toPlace = RUBlocks.SILT_COARSE_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.MUD)) toPlace = RUBlocks.SILT_MUD.get().defaultBlockState();
                else if (toPlace.is(Blocks.PODZOL)) toPlace = RUBlocks.SILT_PODZOL.get().defaultBlockState();
                else if (toPlace.is(Blocks.GRASS_BLOCK)) toPlace = RUBlocks.SILT_GRASS_BLOCK.get().defaultBlockState();
            } else if (level.getBiome(pos).is(RUBiomes.ASHEN_WOODLAND)) {
                if (toPlace.is(Blocks.DIRT)) toPlace = RUBlocks.ASHEN_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.COARSE_DIRT)) toPlace = RUBlocks.ASHEN_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.PODZOL)) toPlace = RUBlocks.ASHEN_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.GRASS_BLOCK)) toPlace = RUBlocks.ASHEN_GRASS.get().defaultBlockState();
            }
        }
        return toPlace;
    }
}