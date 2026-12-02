package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.SWBiomeTags;
import winterstern.stonewall.init.registry.SWBlockTags;
import winterstern.stonewall.init.registry.SWBlocks;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SWPackedSnowGenerationFeature extends Feature<NoneFeatureConfiguration> {
    // A feature aiming to replace Snow and Packed Ice with Packed Snow in fitting Environments

    public SWPackedSnowGenerationFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    private static final Map<Long, PerlinNoise> NOISE_CACHE = new ConcurrentHashMap<>();

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        ChunkPos chunk = level.getChunk(origin).getPos();

        if (!SWConfigAccess.packedSnowGeneration()) return false; // does not place feature if disabled

        boolean placed = false;

        // Seeded noise from world seed for cross-chunk-consistency
        long seed = level.getSeed();
        PerlinNoise noise = NOISE_CACHE.computeIfAbsent(seed, s ->
                PerlinNoise.create(new WorldgenRandom(new LegacyRandomSource(s)), List.of(-2, -1, 0)));

        int minX = chunk.getMinBlockX();
        int minZ = chunk.getMinBlockZ();
        int seaLevel = level.getSeaLevel();
        int minY = level.getMinY();

        int[][] heights = new int[18][18];
        for (int x = 0; x < 18; x++) {
            for (int z = 0; z < 18; z++) {
                int worldX = minX + x - 1;
                int worldZ = minZ + z - 1;

                heights[x][z] = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, worldX, worldZ) - 1;
            }
        }

        byte[] steepCache = new byte[18 * 18];
        Arrays.fill(steepCache, (byte) -1);

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos neighbor = new BlockPos.MutableBlockPos();

        for (int x = 1; x <= 16; x++) {
            for (int z = 1; z <= 16; z++) {

                int dx = minX + x - 1;
                int dz = minZ + z - 1;
                int surfaceY = heights[x][z];

                if (surfaceY < minY) continue;

                pos.set(dx, surfaceY, dz);
                Holder<Biome> currentBiome = level.getBiome(pos);

                boolean hasIcebergs = currentBiome.is(SWBiomeTags.HAS_ICEBERGS);
                boolean generatesPackedSnow = currentBiome.is(SWBiomeTags.GENERATES_PACKED_SNOW);
                boolean sparsePackedSnow = currentBiome.is(SWBiomeTags.SPARSE_PACKED_SNOW);

                if (hasIcebergs) { // Puts packed Ice on Icebergs

                    double noiseValueIceberg = uniformNoiseValue(noise.getValue(dx * 0.15, 1, dz * 0.15));

                    for (int dy = seaLevel; dy <= surfaceY; dy++) {
                        pos.set(dx, dy, dz);

                        BlockState current = level.getBlockState(pos);
                        if (!current.is(Blocks.PACKED_ICE) && !current.is(Blocks.BLUE_ICE) && !current.is(Blocks.SNOW_BLOCK)) continue;

                        neighbor.set(dx, dy + 1, dz);
                        BlockState above = level.getBlockState(neighbor);
                        if (above.is(Blocks.SNOW_BLOCK)) {
                            level.setBlock(pos, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            placed = true;
                            continue;
                        }
                        if (!above.isAir()) continue;
                        if (steepCached(x, z, heights, steepCache)) continue;

                        if (noiseValueIceberg < 0.4) {
                            level.setBlock(pos, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            if (noiseValueIceberg < 0.15) {
                                neighbor.set(dx, dy - 1, dz);
                                BlockState below = level.getBlockState(neighbor);
                                if (below.is(Blocks.PACKED_ICE) || below.is(Blocks.BLUE_ICE)) {
                                    level.setBlock(neighbor, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                                }
                            }
                            placed = true;
                        }
                    }
                }

                if (generatesPackedSnow) { // Puts Packed Snow on Mountaintops

                    if (surfaceY < seaLevel) continue;

                    pos.set(dx, surfaceY, dz);
                    BlockState current = level.getBlockState(pos);
                    if (!current.is(SWBlockTags.PACKED_SNOW_REPLACEABLE)) continue;

                    boolean isSnow = current.is(Blocks.SNOW_BLOCK) || current.is(Blocks.POWDER_SNOW);
                    if (!isSnow && steepCached(x, z, heights, steepCache)) continue;

                    double noiseValueMountains = uniformNoiseValue(noise.getValue((dx + 500) * 0.2, 0, (dz + 500) * 0.2));
                    if (noiseValueMountains < 0.7) continue;

                    int depth = !isSnow ? (int) ((noiseValueMountains - 0.7) / 0.7 * 6) : 6;

                    for (int dy = 0; dy <= depth; dy++) {
                        pos.set(dx, surfaceY - dy, dz);
                        if (!level.getBlockState(pos).is(SWBlockTags.PACKED_SNOW_REPLACEABLE)) continue;
                        level.setBlock(pos, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                    }

                    placePackedSnowColumn(level, pos, neighbor, dx, surfaceY, dz);

                    placed = true;
                }

                if (sparsePackedSnow || generatesPackedSnow) { // Puts Packed Snow in designated Biomes

                    if (surfaceY < seaLevel) continue;

                    pos.set(dx, surfaceY, dz);
                    BlockState current = level.getBlockState(pos);

                    if (!current.is(SWBlockTags.PACKED_SNOW_REPLACEABLE)) continue;
                    boolean isSnow = current.is(Blocks.SNOW_BLOCK) || current.is(Blocks.POWDER_SNOW);
                    if (!isSnow && steepCached(x, z, heights, steepCache)) continue;

                    double noiseValueSnow = uniformNoiseValue(noise.getValue((dx + 1000) * 0.05, 0, (dz + 1000) * 0.05));
                    if (noiseValueSnow < 0.85) continue;

                    if (isSnow) {
                        for (int dy = 1; dy <= 5; dy++) {
                            pos.set(dx, surfaceY - dy, dz);
                            BlockState belowState = level.getBlockState(pos);
                            if (!belowState.is(Blocks.SNOW) && !belowState.is(Blocks.POWDER_SNOW)) break;
                            level.setBlock(pos, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                        }
                    }

                    pos.set(dx, surfaceY, dz);
                    level.setBlock(pos, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);

                    placePackedSnowColumn(level, pos, neighbor, dx, surfaceY, dz);

                    placed = true;
                }
            }
        }

        return placed;
    }

    private void placePackedSnowColumn(WorldGenLevel level, BlockPos.MutableBlockPos pos, BlockPos.MutableBlockPos neighbor,
                                       int x, int surfaceY, int z) {
        for (int dy = 1; dy <= 7; dy++) {
            pos.set(x, surfaceY - dy, z);
            BlockState currentBlock = level.getBlockState(pos);

            if (currentBlock.is(SWBlocks.PACKED_SNOW.block().get())) continue;
            if (currentBlock.is(Blocks.SNOW_BLOCK) || currentBlock.is(Blocks.POWDER_SNOW)) {
                level.setBlock(pos, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                continue;
            }
            if (!currentBlock.is(SWBlockTags.STONY_CLIFFS_REPLACEABLE)) break;

            int y = surfaceY - dy;
            neighbor.set(x, y, z - 1);
            boolean exposed = level.isEmptyBlock(neighbor);
            if (!exposed) {
                neighbor.set(x, y, z + 1);
                exposed = level.isEmptyBlock(neighbor);
            }
            if (!exposed) {
                neighbor.set(x + 1, y, z);
                exposed = level.isEmptyBlock(neighbor);
            }
            if (!exposed) {
                neighbor.set(x - 1, y, z);
                exposed = level.isEmptyBlock(neighbor);
            }
            if (!exposed) continue;

            level.setBlock(pos, Blocks.STONE.defaultBlockState(), 2);
        }
    }

    private boolean steepCached(int x, int z, int[][] heights, byte[] cache) {
        if (x < 1 || x > 16 || z < 1 || z > 16) return false;
        int index = x * 18 + z;
        if (cache[index] == -1) {
            cache[index] = (byte) (steep(x, z, heights) ? 1 : 0);
        }
        return cache[index] == 1;
    }

    private boolean steep(int x, int z, int[][] heights) {
        int height = heights[x][z];
        int heightNorth = heights[x][z - 1];
        int heightSouth = heights[x][z + 1];
        int heightEast = heights[x + 1][z];
        int heightWest = heights[x - 1][z];

        if (Math.abs(heightNorth - heightSouth) >= 4) return true;
        if (Math.abs(heightEast - heightWest) >= 4) return true;
        int maxHeightDifference = Math.max(
                Math.max(height - heightNorth, height - heightSouth),
                Math.max(height - heightEast, height - heightWest));
        return maxHeightDifference >= 3;
    }

    // converts the value of the perlin noise so that the value lies in a nearly uniform distribution between 0 and 1
    // See https://github.com/micycle1/UniformNoise
    // "/**
    //	 * Fifth-degree polynomial approximation of a continuous distribution function
    //	 * for 3D perlin noise.
    //	 * <p>
    //	 * This approximation is derived from a set of 3D noise values having octaves=4
    //	 * and persistence=0.5; the output may be increasingly non-uniform with input
    //	 * noise generated using a different number of octaves or persistence.
    //	 *
    //	 * @param x raw (gaussian-like) 3D perlin noise between [-1...1]
    //	 * @return approximately uniformly distributed noise value between [ 0, 1 ]
    //	 */"
    private static double uniformNoiseValue(double x) {
        if (x < -0.796) {
            return 0;
        }
        if (x > 0.793) {
            return 1;
        }
        /*
         * Approximation on interval [ -0.8, 0.8 ] with a polynomial of degree 5.
         */
        return ((((0.98832232f * x + 0.0021932919f) * x - 1.6058296f) * x - 0.0013540642f) * x + 1.2490637f) * x + 0.50019288f;
    }
}
