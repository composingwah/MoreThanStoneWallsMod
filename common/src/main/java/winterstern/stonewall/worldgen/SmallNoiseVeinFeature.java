package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModConfigs;
import winterstern.stonewall.services.Services;

import java.util.List;

public class SmallNoiseVeinFeature extends Feature<SmallNoiseVeinConfig> {
    public SmallNoiseVeinFeature(Codec<SmallNoiseVeinConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<SmallNoiseVeinConfig> context) {
        SmallNoiseVeinConfig config = context.config();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        // Seeded noise from world seed and chunk position for cross-chunk-consistency
        long seed = level.getSeed()
                ^ ((long) origin.getX() * 341873128712L)
                ^ ((long) origin.getZ() * 132897987541L);
        PerlinNoise noise = PerlinNoise.create(new WorldgenRandom(new LegacyRandomSource(seed)), List.of(-2, -1, 0));

        boolean placed = false;
        boolean couldPlaceBlock = false;
        int radius = Math.min(config.radius(), 15);
        int verticalStretch = config.verticalStretch();
        int minY = Math.max(Math.max(config.minY(), level.getMinY()), origin.getY() - verticalStretch);
        int maxY = Math.min(Math.min(config.maxY(), level.getMaxY()), origin.getY() + verticalStretch);

        if (ModConfigs.STONEWALL_CONFIG.generateCustomOreVeins.get() && config.biomes().contains(level.getBiome(origin))) {
            BlockState fillerBlock = OreGenUtils.withCustomOresFiltered(config.fillerBlock());
            BlockState oreBlock = OreGenUtils.withCustomOresFiltered(config.oreBlock());
            BlockState rawOreBlock = OreGenUtils.withCustomOresFiltered(config.rawOreBlock());

            float squishFactorXZ = Math.abs(config.squishFactorXZ()) + 0.00001F;
            float squishFactorY = Math.abs(config.squishFactorY()) + 0.00001F;


            for (int dy = minY; dy <= maxY; dy++) {
                if (!config.biomes().contains(level.getBiome(origin.atY(dy)))) continue;
                for (int dx = -radius; dx <= radius; dx++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        BlockPos pos = new BlockPos(origin.getX() + dx, dy, origin.getZ() + dz);

                        // Sampling not chunk-relative noiseValue at world coordinates
                        double noiseValue = noise.getValue(pos.getX() * squishFactorXZ, pos.getY() * squishFactorY, pos.getZ() * squishFactorXZ);

                        double maxYdistance = (pos.getY() - (maxY + minY) / 2.0);
                        double betterdistance = pos.distToCenterSqr(origin.getX(), (maxY + minY) / 2.0, origin.getZ())
                                / Math.sqrt(radius * radius * 2 + maxYdistance * maxYdistance);

                        double ridged = Math.sqrt(Math.abs(noiseValue));
                        if (ridged < config.threshold()) {
                            couldPlaceBlock = true;
                            BlockState current = level.getBlockState(pos);
                            if (config.replaceable().contains(current.typeHolder())) {
                                double richness = Mth.clampedMap(ridged, config.threshold(), config.threshold() + 0.2, config.minRichness(), config.maxRichness());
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
            }

            if (placed) Constants.LOG.info("Placed a small noise vein feature");
            else if (couldPlaceBlock) Constants.LOG.info("Failed attempting to place a small noise vein feature, while being able to place a block");
            else Constants.LOG.info("Failed attempting to place a feature, ridge value was always to small!");
        }
        return placed;
    }
}