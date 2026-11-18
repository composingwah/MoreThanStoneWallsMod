package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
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
import winterstern.stonewall.Constants;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.SWBiomeTags;
import winterstern.stonewall.init.registry.SWBlockTags;
import winterstern.stonewall.init.registry.SWBlocks;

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
        RandomSource random = context.random();

        if (!SWConfigAccess.packedSnowGeneration()) return false; // does not place feature if disabled

        boolean placed = false;

        // Seeded noise from world seed for cross-chunk-consistency
        long seed = level.getSeed();
        PerlinNoise noise = NOISE_CACHE.computeIfAbsent(seed, s ->
                PerlinNoise.create(new WorldgenRandom(new LegacyRandomSource(s)), List.of(-2, -1, 0)));

        int minX = chunk.getMinBlockX();
        int maxX = chunk.getMaxBlockX();
        int minZ = chunk.getMinBlockZ();
        int maxZ = chunk.getMaxBlockZ();

        for (int dx = minX; dx <= maxX; dx++) {
            for (int dz = minZ; dz <= maxZ; dz++) {
                BlockPos heightMapSurface = level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, new BlockPos(dx, origin.getY(), dz));
                BlockPos surface = heightMapSurface.atY(getHeight(heightMapSurface, level));
                Holder<Biome> currentBiome = level.getBiome(surface);

                if (currentBiome.is(SWBiomeTags.HAS_ICEBERGS)) { // Puts packed Ice on Icebergs

                    for (int dy = level.getSeaLevel(); dy <= surface.getY(); dy++) {
                        BlockPos pos = new BlockPos(dx, dy, dz);
                        BlockState current = level.getBlockState(pos);
                        BlockState above = level.getBlockState(pos.above());
                        BlockState below = level.getBlockState(pos.below());
                        if (!current.is(Blocks.PACKED_ICE) && !current.is(Blocks.BLUE_ICE) && !current.is(Blocks.SNOW_BLOCK)) continue;
                        if (above.is(Blocks.SNOW_BLOCK)) {
                            level.setBlock(pos, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            placed = true;
                            continue;
                        }
                        if (!above.isAir()) continue;
                        if (steep(pos, level, random)) continue;

                        double noiseX = dx * 0.15;
                        double noiseZ = dz * 0.15;
                        double noiseValueIceberg = uniformNoiseValue(noise.getValue(noiseX, 0, noiseZ));
                        if (noiseValueIceberg < 0.4) {
                            level.setBlock(pos, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            if (noiseValueIceberg < 0.15 && (below.is(Blocks.PACKED_ICE) || below.is(Blocks.BLUE_ICE))) {
                                level.setBlock(pos.below(), SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            }
                            placed = true;
                        }
                    }
                }

                if (currentBiome.is(SWBiomeTags.GENERATES_PACKED_SNOW)) { // Puts Packed Snow on Mountaintops

                    BlockState current = level.getBlockState(surface);
                    if (!current.is(SWBlockTags.PACKED_SNOW_REPLACEABLE)) continue;

                    if (steep(surface, level, random) && !(current.is(Blocks.SNOW_BLOCK) || current.is(Blocks.POWDER_SNOW))) continue;

                    double noiseX = (dx + 500) * 0.2;
                    double noiseZ = (dz + 500) * 0.2;
                    double noiseValueMountains = uniformNoiseValue(noise.getValue(noiseX, 0, noiseZ));
                    if (noiseValueMountains < 0.7) continue;
                    int depth = !current.is(Blocks.SNOW_BLOCK) ? (int) ((noiseValueMountains - 0.5) * 2 * 6) : 6;

                    for (int dy = 0; dy <= depth; dy++) {
                        if (!level.getBlockState(surface.below(dy)).is(SWBlockTags.PACKED_SNOW_REPLACEABLE)) continue;
                        level.setBlock(surface.below(dy), SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                    }

                    for (int dy = 1; dy <= 7; dy++) {
                        BlockPos belowSurface = surface.below(dy);
                        BlockState currentBlock = level.getBlockState(belowSurface);

                        if (currentBlock.is(SWBlocks.PACKED_SNOW.block().get())) continue;
                        if (currentBlock.is(Blocks.SNOW_BLOCK) || currentBlock.is(Blocks.POWDER_SNOW)) {

                            level.setBlock(belowSurface, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            continue;
                        }
                        if (!currentBlock.is(SWBlockTags.STONY_CLIFFS_REPLACEABLE)) break;
                        BlockPos north = belowSurface.north();
                        BlockPos south = belowSurface.south();
                        BlockPos east = belowSurface.east();
                        BlockPos west = belowSurface.west();

                        if (!(level.isEmptyBlock(north) || level.isEmptyBlock(south) || level.isEmptyBlock(east) || level.isEmptyBlock(west))) continue;

                        level.setBlock(belowSurface, Blocks.STONE.defaultBlockState(), 2);
                    }

                    placed = true;
                }

                if (currentBiome.is(SWBiomeTags.SPARSE_PACKED_SNOW) || currentBiome.is(SWBiomeTags.GENERATES_PACKED_SNOW)) { // Puts Packed Snow in designated Biomes

                    BlockState current = level.getBlockState(surface);

                    if (steep(surface, level, random) && !(current.is(Blocks.SNOW_BLOCK) || current.is(Blocks.POWDER_SNOW))) continue;
                    if (!current.is(SWBlockTags.PACKED_SNOW_REPLACEABLE)) continue;

                    double noiseX = (dx + 1000) * 0.05;
                    double noiseZ = (dz + 1000) * 0.05;
                    double noiseValueSnow = uniformNoiseValue(noise.getValue(noiseX, 0, noiseZ));
                    if (noiseValueSnow < 0.85) continue;
                    if (current.is(Blocks.SNOW_BLOCK ) || current.is(Blocks.POWDER_SNOW)) {
                        for (int dy = 1; dy <= 5; dy++) {
                            BlockPos belowSurface = surface.below(dy);
                            if (!(level.getBlockState(belowSurface).is(Blocks.SNOW_BLOCK)
                                    || level.getBlockState(belowSurface).is(Blocks.POWDER_SNOW))) break;
                            level.setBlock(surface.below(dy), SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                        }
                    }

                    level.setBlock(surface, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);

                    for (int dy = 1; dy <= 7; dy++) {
                        BlockPos belowSurface = surface.below(dy);
                        BlockState currentBlock = level.getBlockState(belowSurface);

                        if (currentBlock.is(SWBlocks.PACKED_SNOW.block().get())) continue;
                        if (currentBlock.is(Blocks.SNOW_BLOCK) || currentBlock.is(Blocks.POWDER_SNOW)) {

                            level.setBlock(belowSurface, SWBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            continue;
                        }
                        if (!currentBlock.is(SWBlockTags.STONY_CLIFFS_REPLACEABLE)) break;
                        BlockPos north = belowSurface.north();
                        BlockPos south = belowSurface.south();
                        BlockPos east = belowSurface.east();
                        BlockPos west = belowSurface.west();

                        if (!(level.isEmptyBlock(north) || level.isEmptyBlock(south) || level.isEmptyBlock(east) || level.isEmptyBlock(west))) continue;

                        level.setBlock(belowSurface, Blocks.STONE.defaultBlockState(), 2);
                    }

                    placed = true;
                }
            }
        }

        return placed;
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

    private boolean steep(BlockPos pos, WorldGenLevel level, RandomSource random) {
        int height = getHeight(pos, level);

        BlockPos north = pos.north();
        BlockPos south = pos.south();
        BlockPos east = pos.east();
        BlockPos west = pos.west();

        int heightNorth = getHeight(north, level);
        int heightSouth = getHeight(south, level);
        int heightEast = getHeight(east, level);
        int heightWest = getHeight(west, level);
        int differenceNorth = heightNorth - height;
        int differenceSouth = heightSouth - height;
        int differenceEast = heightEast - height;
        int differenceWest = heightWest - height;

        if (Math.abs(heightNorth - heightSouth) >= 4) return true;
        if (Math.abs(heightEast - heightWest) >= 4) return true;
        int maxHeightDifference = Math.max(Math.max(-differenceNorth, -differenceSouth), Math.max(-differenceEast, -differenceWest));
        if (maxHeightDifference >= 3) return true;

        return false;
    }

    private int getHeight(BlockPos pos, WorldGenLevel level) {
        for (int dy = 0; dy <= 20; dy++) {
            BlockPos testPos = pos.below(dy);
            BlockState testPosState = level.getBlockState(testPos);
            if (testPosState.is(SWBlockTags.PACKED_SNOW_REPLACEABLE)
                    || testPosState.is(BlockTags.SUPPORTS_VEGETATION)) {
                return testPos.getY();
            }
            if (testPosState.is(BlockTags.AIR)) continue;
            if (testPosState.is(Blocks.SNOW)) continue;
            if (testPosState.is(BlockTags.LEAVES)) continue;
            if (testPosState.is(BlockTags.FLOWERS)) continue;
            if (testPosState.is(BlockTags.CROPS)) continue;
            if (testPosState.is(BlockTags.REPLACEABLE)) continue;
            if (testPosState.is(BlockTags.SWORD_EFFICIENT)) continue;
            if (testPosState.is(BlockTags.MINEABLE_WITH_HOE)) continue;
            return testPos.getY();
        }
        return -1;
    }
}
