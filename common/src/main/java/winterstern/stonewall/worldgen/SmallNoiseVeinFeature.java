package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import winterstern.stonewall.Constants;
import winterstern.stonewall.config.ConfigAccess;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SmallNoiseVeinFeature extends Feature<SmallNoiseVeinConfig> {
    // A highly customizable Feature capable of placing Veins in the ground somewhat inbetween the vanilla large Ore Veins and the default small Ore blobs

    public SmallNoiseVeinFeature(Codec<SmallNoiseVeinConfig> codec) {
        super(codec);
    }

    private static final Map<Long, PerlinNoise> NOISE_CACHE = new ConcurrentHashMap<>();

    @Override
    public boolean place(FeaturePlaceContext<SmallNoiseVeinConfig> context) {
        SmallNoiseVeinConfig config = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = RandomSource.create(level.getSeed());
        HolderSet<Biome> correctBiomes = config.biomes();

        if (!ConfigAccess.generateCustomOreVeins()
                || !correctBiomes.contains(level.getBiome(origin))) return false; // does not place feature if feature disabled or origin at wrong biome

        boolean placed = false;
        int radius = Math.clamp(config.radius(), 1, 16);
        int verticalStretch = Math.max(config.verticalStretch(), 1);
        int minY = Math.max(Math.max(config.minY(), level.getMinY()), origin.getY() - verticalStretch);
        int maxY = Math.min(Math.min(config.maxY(), level.getMaxY()), origin.getY() + verticalStretch);
        BlockState fillerBlock = OreGenUtils.withCustomOresFiltered(config.fillerBlock());
        BlockState oreBlock = OreGenUtils.withCustomOresFiltered(config.oreBlock());
        BlockState rawOreBlock = OreGenUtils.withCustomOresFiltered(config.rawOreBlock());

        // Seeded noise from world seed and chunk position for cross-chunk-consistency
        long seed = level.getSeed();
        PerlinNoise noise = NOISE_CACHE.computeIfAbsent(seed, s ->
                PerlinNoise.create(new WorldgenRandom(new LegacyRandomSource(s)), List.of(-2, -1, 0)));

        float stretchFactorXZ = Math.clamp(config.stretchFactorXZ(), 0.00001F, 10000);
        float stretchFactorY = Math.clamp(config.stretchFactorY(), 0.00001F, 10000);

        double threshold = Math.clamp(config.threshold(), 0, 1);

        double[] xScalingFactors = new double[radius * 2 + 1];
        double[] zScalingFactors = new double[radius * 2 + 1];

        for (int i = -radius; i <= radius; i++) {
            double factor;
            if (Math.abs(i) == radius) factor = 1.4;
            else if (Math.abs(i) +1 == radius) factor = 1.1;
            else factor = 1;
            xScalingFactors[i + radius] = factor;
            zScalingFactors[i + radius] = factor;
        }

        for (int dy = minY; dy <= maxY; dy++) { // For every block position in the region
            double yScalingFactor;
            if (dy == minY || dy == maxY) yScalingFactor = 1.2;
            else if (dy == minY + 1 || dy == maxY -1) yScalingFactor = 1.05;
            else yScalingFactor = 1;
            for (int dx = -radius; dx <= radius; dx++) {
                double xScalingFactor = xScalingFactors[dx + radius];
                for (int dz = -radius; dz <= radius; dz++) {
                    double zScalingFactor = zScalingFactors[dz + radius];

                    double scalingFactor = xScalingFactor * yScalingFactor * zScalingFactor;

                    BlockPos pos = new BlockPos(origin.getX() + dx, dy, origin.getZ() + dz);
                    BlockState current = level.getBlockState(pos);

                    // If the block at the current position should not be replaced continue to the next position
                    if (!config.replaceable().contains(current.typeHolder())
                            || current == rawOreBlock
                            || current == oreBlock
                            || current == fillerBlock) continue;

                    double noiseX = pos.getCenter().x() / stretchFactorXZ;
                    double noiseY = pos.getCenter().y() / stretchFactorY;
                    double noiseZ = pos.getCenter().z() / stretchFactorXZ;

                    // Sampling not chunk-relative noiseValue at world coordinates
                    double noiseValue = noise.getValue(noiseX, noiseY, noiseZ);

                    // Approximately linearizes the noiseValue, so that each number between 0 and 1 is equally likely
                    double linearNoise = uniformNoiseValue(noiseValue) + random.triangle(0, 0.05);

                    // Scaling factor scales noise down so that values near the edge region do generate fewer blocks
                    double scaledNoiseValue = Math.pow(linearNoise, scalingFactor);

                    if (scaledNoiseValue <= threshold) { // If the scaledNoiseValue is bigger than the threshold
                        double richness = Mth.clampedMap(scaledNoiseValue, threshold, 1, config.minRichness(), config.maxRichness());
                        if (random.nextFloat() < richness) {
                            // Place ore or raw ore block
                            BlockState toPlace = random.nextFloat() < config.rawOreChance()
                                    ? rawOreBlock : oreBlock;
                            level.setBlock(pos, toPlace, 2);
                        } else {
                            // Place filler block in the shell of the vein
                            level.setBlock(pos, fillerBlock, 2);
                        }
                        placed = true;
                    }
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
}