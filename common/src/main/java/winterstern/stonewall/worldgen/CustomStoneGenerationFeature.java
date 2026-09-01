package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import winterstern.stonewall.config.ConfigAccess;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CustomStoneGenerationFeature extends Feature<CustomStoneGenerationConfig> {
    // A feature aiming to replace the vanilla blobs of stones like andesite, diorite, granite, tuff

    public CustomStoneGenerationFeature(Codec<CustomStoneGenerationConfig> codec) {
        super(codec);
    }

    private static final Map<Long, PerlinNoise> NOISE_CACHE = new ConcurrentHashMap<>();

    @Override
    public boolean place(FeaturePlaceContext<CustomStoneGenerationConfig> context) {
        CustomStoneGenerationConfig config = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        ChunkPos chunk = level.getChunk(origin).getPos();
        BlockState rock = config.rock();
        int offset = config.offset() * 10000;

        if (!ConfigAccess.customStoneGeneration()) return false; // does not place feature if feature disabled

        boolean placed = false;

        // Seeded noise from world seed and chunk position for cross-chunk-consistency
        long seed = level.getSeed();
        PerlinNoise noise = NOISE_CACHE.computeIfAbsent(seed, s ->
                PerlinNoise.create(new WorldgenRandom(new LegacyRandomSource(s)), List.of(-2, -1, 0)));

        float rarity = Math.clamp(config.rarity(), 0, 1);
        float density = Math.clamp(config.density(), 0, 1);
        float rockSizeModifier = Math.max(config.rockSizeModifier(), 0.01F);
        float stretchFactorXZ = Math.max(config.stretchFactorXZ(), 0.01F);
        float stretchFactorY = Math.max(config.stretchFactorY(), 0.01F);
        int minY = Math.clamp(config.minY() + level.getMinY() + 64, level.getMinY(), level.getMaxY() - 1);
        int maxY = Math.clamp(config.maxY() + level.getMaxY() - 319, minY + 1, level.getMaxY());
        int minX = chunk.getMinBlockX();
        int maxX = chunk.getMaxBlockX();
        int minZ = chunk.getMinBlockZ();
        int maxZ = chunk.getMaxBlockZ();
        float taperFactor;
        float taperedDensity;

        for (int dy = minY; dy <= maxY; dy++) { // For every block position in the region
            if (dy - minY < 7) taperFactor = (dy - minY + 1F) / 8F;
            else if (maxY - dy < 7) taperFactor = (maxY - dy + 1F) / 8F;
            else taperFactor = 1;
            taperedDensity = density * taperFactor;
            for (int dx = minX; dx <= maxX; dx++) {
                for (int dz = minZ; dz <= maxZ; dz++) {

                    BlockPos pos = new BlockPos(dx, dy, dz);
                    BlockState current = level.getBlockState(pos);

                    // If the block at the current position should not be replaced continue to the next position
                    if (!config.replaceable().contains(current.typeHolder())) continue;

                    double noiseX = (pos.getCenter().x() + offset) / stretchFactorXZ;
                    double noiseY = (pos.getCenter().y() + offset) / stretchFactorY;
                    double noiseZ = (pos.getCenter().z() + offset) / stretchFactorXZ;

                    // Sampling not chunk-relative noiseValue at world coordinates
                    double smallNoiseValue = noise.getValue(noiseX, noiseY, noiseZ);
                    double largeNoiseValue = noise.getValue((noiseX + offset) / rockSizeModifier, (noiseY + offset) / rockSizeModifier, (noiseZ + offset) / rockSizeModifier);

                    // Approximately linearizes the noiseValue, so that each number between 0 and 1 is equally likely
                    double smallLinearNoise = Math.clamp(uniformNoiseValue(smallNoiseValue), 0, 1);
                    double largeLinearNoise = Math.clamp(uniformNoiseValue(largeNoiseValue), 0, 1);

                    if (largeLinearNoise > rarity) continue; // If the linearNoise values are bigger than the threshold, continue
                    if (smallLinearNoise > taperedDensity) continue;
                    level.setBlock(pos, rock, 2);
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
}