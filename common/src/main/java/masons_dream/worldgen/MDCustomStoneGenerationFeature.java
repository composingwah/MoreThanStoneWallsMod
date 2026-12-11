package masons_dream.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import masons_dream.Constants;
import masons_dream.config.MDConfigAccess;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class MDCustomStoneGenerationFeature extends Feature<MDCustomStoneGenerationConfig> {
    // A feature aiming to replace the vanilla blobs of stones like andesite, diorite, granite, tuff

    public MDCustomStoneGenerationFeature(Codec<MDCustomStoneGenerationConfig> codec) {
        super(codec);
    }

    private static final Map<Long, PerlinNoise> NOISE_CACHE = new ConcurrentHashMap<>();

    @Override
    public boolean place(FeaturePlaceContext<MDCustomStoneGenerationConfig> context) {
        MDCustomStoneGenerationConfig config = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        ChunkPos chunk = level.getChunk(origin).getPos();

        if (!MDConfigAccess.customStoneGeneration()) return false; // does not place feature if feature disabled

        // Seeded noise from world seed and chunk position for cross-chunk-consistency
        long seed = level.getSeed();
        PerlinNoise noise = NOISE_CACHE.computeIfAbsent(seed, s ->
                PerlinNoise.create(new WorldgenRandom(new LegacyRandomSource(s)), List.of(-2, -1, 0)));

        int minX = chunk.getMinBlockX();
        int minZ = chunk.getMinBlockZ();
        int levelMinY = level.getMinY();
        int levelMaxY = level.getMaxY();

        record Prepared(MDCustomStoneGenerationConfig.StoneTarget target,
                        int offset, int minY, int maxY, float rarity, float density,
                        float sizeMod, float stretchXZ, float stretchY) {
        }

        List<Prepared> preparedList = new ArrayList<>();
        int globalMinY = levelMaxY;
        int globalMaxY = levelMinY;
        int offsetMinY = levelMinY + 64;
        int offsetMaxY = levelMaxY - 319;

        for (MDCustomStoneGenerationConfig.StoneTarget target : config.targets()) {
            int targetMinY = Math.clamp(target.minY() + offsetMinY, levelMinY, levelMaxY - 1);
            int targetMaxY = Math.clamp(target.maxY() + offsetMaxY, targetMinY, levelMaxY);
            if (targetMaxY - targetMinY < 14) {
                Constants.LOG.warn("Stone target {} has a Y range thinner than the taper ({}..{}), it will barely generate",
                        target.rock().getBlock().getDescriptionId(), targetMinY, targetMaxY);
            }
            preparedList.add(new Prepared(
                    target, target.offset(), targetMinY, targetMaxY,
                    Math.clamp(target.rarity(), 0, 1),
                    Math.clamp(target.density(), 0, 1),
                    Math.max(target.rockSizeModifier(), 0.01F),
                    Math.max(target.stretchFactorXZ(), 0.01F),
                    Math.max(target.stretchFactorY(), 0.01F)
                    )

            );
            globalMinY = Math.min(globalMinY, targetMinY);
            globalMaxY = Math.max(globalMaxY, targetMaxY);
        }

        if (preparedList.isEmpty() || globalMinY > globalMaxY) {
            Constants.LOG.info("prepared List is Empty or globalMinY > globalMaxY!");
            return false;
        }

        Set<Block> replaceable = new HashSet<>();
        config.replaceable().forEach(holder -> replaceable.add(holder.value()));

        if (replaceable.isEmpty()) {
            Constants.LOG.info("replaceable is empty!");
            return false;
        }

        boolean placed = false;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int dy = globalMinY; dy <= globalMaxY; dy++) {
            for (int dx = 0; dx < 16; dx++) {
                for (int dz = 0; dz < 16; dz++) {

                    pos.set(minX + dx, dy, minZ + dz);
                    BlockState current = level.getBlockState(pos);

                    if (!replaceable.contains(current.getBlock())) continue;

                    for (Prepared p : preparedList) {
                        // If outside range or not replaceable block, try next set in List
                        if (dy < p.minY() || dy > p.maxY()) continue;
                        if (p.maxY() <= p.minY()) continue;

                        float taperFactor;
                        if (dy - p.minY() < 7) taperFactor = (dy - p.minY() + 1F) / 8F;
                        else if (p.maxY() - dy < 7) taperFactor = (p.maxY() - dy + 1F) / 8F;
                        else taperFactor = 1F;
                        float taperedDensity = p.density() * taperFactor;

                        double noiseX = (minX + dx + 0.5 + p.offset() * 1000) / p.stretchXZ();
                        double noiseY = (dy + 0.5 + p.offset() * 1000) / p.stretchY();
                        double noiseZ = (minZ + dz + 0.5 + p.offset() * 1000) / p.stretchXZ();

                        double largeNoise = noise.getValue(
                                (noiseX + p.offset() * 1000) / p.sizeMod(),
                                (noiseY + p.offset() * 1000) / p.sizeMod(),
                                (noiseZ + p.offset() * 1000) / p.sizeMod()
                        );
                        if (Math.clamp(uniformNoiseValue(largeNoise), 0, 1) > p.rarity()) continue;

                        double smallNoise = noise.getValue(noiseX, noiseY, noiseZ);

                        if (Math.clamp(uniformNoiseValue(smallNoise), 0, 1) > taperedDensity) continue;

                        level.setBlock(pos, p.target().rock(), 2);

                        placed = true;
                        break;
                    }
                }
            }
        }


        return placed;
    }

    // converts the value of the Perlin noise so that the value lies in a nearly uniform distribution between 0 and 1
    // See https://github.com/micycle1/UniformNoise
    // "/**
    //	 * Fifth-degree polynomial approximation of a continuous distribution function
    //	 * for 3D Perlin noise.
    //	 * <p>
    //	 * This approximation is derived from a set of 3D noise values having octaves=4
    //	 * and persistence=0.5; the output may be increasingly non-uniform with input
    //	 * noise generated using a different number of octaves or persistence.
    //	 *
    //	 * @param x raw (gaussian-like) 3D Perlin noise between [-1...1]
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