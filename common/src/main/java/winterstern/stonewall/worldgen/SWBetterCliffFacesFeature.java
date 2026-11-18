package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.config.SWConfigAccess;

public class SWBetterCliffFacesFeature extends Feature<SWBetterCliffFacesConfig> {
    // A feature aiming to replace dirtlike blocks on cliff faces with stone

    public SWBetterCliffFacesFeature(Codec<SWBetterCliffFacesConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NonNull FeaturePlaceContext<SWBetterCliffFacesConfig> context) {

        if (!SWConfigAccess.stonyCliffs()) return false; // does not place feature if feature disabled

        SWBetterCliffFacesConfig config = context.config();
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        ChunkAccess chunk = level.getChunk(context.origin());
        BlockState topMaterial = config.topMaterial();
        BlockState lowerMaterial = config.lowerMaterial();
        HolderSet<Block> replaceable = config.replaceable();
        HolderSet<Biome> biomeWhitelist = config.biomeWhitelist();
        HolderSet<Biome> biomeBlacklist = config.biomeBlacklist();

        int minX = chunk.getPos().getMinBlockX();
        int maxX = chunk.getPos().getMaxBlockX();
        int minZ = chunk.getPos().getMinBlockZ();
        int maxZ = chunk.getPos().getMaxBlockZ();


        boolean placed = false;

        for (int dx = minX; dx <= maxX; dx++) {
            for (int dz = minZ; dz <= maxZ; dz++) {
                int height = chunk.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, dx & 15, dz & 15);
                BlockPos testPos = new BlockPos(dx, height, dz);

                Holder<Biome> currentBiome = level.getBiome(testPos);
                if (biomeBlacklist.contains(currentBiome) && !biomeWhitelist.contains(currentBiome)) continue;

                if (!steep(testPos, level, random)) {
                    if (random.nextIntBetweenInclusive(1, 4) > steepNeighbors(testPos, level, random)) continue;
                    for (int dy = 0; dy <= 8; dy++) {
                        BlockPos placePos = testPos.offset(0, -dy, 0);
                        BlockState currentBlock = level.getBlockState(placePos);
                        if (currentBlock.is(Blocks.SNOW_BLOCK) || currentBlock.is(Blocks.POWDER_SNOW)) continue;
                        if (!currentBlock.is(replaceable)) break;
                        boolean placeNormal = true;
                        if (SWConfigAccess.naturesSpiritCompat()) {
                            if (level.getBlockState(placePos.below()).is(NSBlocks.CHERT.getBase().get())) {
                                placeNormal = false;
                                level.setBlock(placePos, NSBlocks.CHERT.getBase().get().defaultBlockState(), 2);
                            }
                            if (level.getBlockState(placePos.below()).is(NSBlocks.TRAVERTINE.getBase().get())) {
                                placeNormal = false;
                                level.setBlock(placePos, NSBlocks.TRAVERTINE.getBase().get().defaultBlockState(), 2);
                            }
                        }
                        if (dy == 0 && placeNormal) level.setBlock(placePos, topMaterial, 2);
                        else if (placeNormal) level.setBlock(placePos, lowerMaterial, 2);
                        placed = true;
                    }
                    continue;
                }

                for (int dy = 0; dy <= 8; dy++) {
                    BlockPos placePos = testPos.offset(0, -dy, 0);
                    BlockState currentBlock = level.getBlockState(placePos);
                    if (currentBlock.is(Blocks.SNOW_BLOCK) || currentBlock.is(Blocks.POWDER_SNOW)) continue;
                    if (!currentBlock.is(replaceable)) break;
                    if (dy == 0 && !verySteep(testPos, level)) level.setBlock(placePos, topMaterial, 2);
                    else level.setBlock(placePos, lowerMaterial, 2);
                    placed = true;
                }
            }
        }

        return placed;
    }

    private boolean steep(BlockPos pos, WorldGenLevel level, RandomSource random) {
        int height = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, pos);

        BlockPos north = pos.north();
        BlockPos south = pos.south();
        BlockPos east = pos.east();
        BlockPos west = pos.west();

        int heightNorth = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, north);
        int heightSouth = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, south);
        int heightEast = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, east);
        int heightWest = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, west);
        int differenceNorth = heightNorth - height;
        int differenceSouth = heightSouth - height;
        int differenceEast = heightEast - height;
        int differenceWest = heightWest - height;

        if (Math.abs(heightNorth - heightSouth) >= 4) {
            if (differenceNorth <= 0) {
                return noOverhanging(south, level, differenceSouth);
            } else {
                if (differenceSouth <= 0) {
                    return noOverhanging(north, level, differenceNorth);
                } else {
                    return noOverhanging(north, level, differenceNorth) && noOverhanging(south, level, differenceSouth);
                }
            }
        }
        if (Math.abs(heightEast - heightWest) >= 4) {
            if (differenceEast <= 0) {
                return noOverhanging(west, level, differenceWest);
            } else {
                if (differenceWest <= 0) {
                    return noOverhanging(east, level, differenceEast);
                } else {
                    return noOverhanging(east, level, differenceEast) && noOverhanging(west, level, differenceWest);
                }
            }
        }
        int maxHeightDifference = Math.max(Math.max(-differenceNorth, -differenceSouth), Math.max(-differenceEast, -differenceWest));
        if (maxHeightDifference >= 3) return true;
        if (maxHeightDifference == 2) return random.nextBoolean();

        return false;
    }

    private boolean noOverhanging(BlockPos pos, WorldGenLevel level, int heightDifference) {
        int yPos = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, pos);
        BlockPos testPos = pos.atY(yPos);

        for (int dy = 1; dy <= heightDifference; dy++) {
            if (level.isEmptyBlock(testPos.below(dy)) || level.isWaterAt(testPos.below(dy))) return false;
        }
        return true;
    }

    private int steepNeighbors(BlockPos pos, WorldGenLevel level, RandomSource random) {
        int count = 0;
        if (steep(pos.north(), level, random)) count++;
        if (steep(pos.south(), level, random)) count++;
        if (steep(pos.east(), level, random)) count++;
        if (steep(pos.west(), level, random)) count++;
        return count;
    }

    private boolean verySteep(BlockPos pos, WorldGenLevel level) {

        int height = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, pos);

        BlockPos north = pos.north();
        BlockPos south = pos.south();
        BlockPos east = pos.east();
        BlockPos west = pos.west();

        int heightNorth = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, north);
        int heightSouth = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, south);
        int heightEast = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, east);
        int heightWest = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, west);

        if (Math.abs(heightNorth - heightSouth) >= 8) return true;
        if (Math.abs(heightEast - heightWest) >= 8) return true;

        if (height - heightNorth >= 5) return true;
        if (height - heightSouth >= 5) return true;
        if (height - heightEast >= 5) return true;
        if (height - heightWest >= 5) return true;

        return false;
    }
}