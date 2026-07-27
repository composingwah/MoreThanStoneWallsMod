package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record SmallNoiseVeinConfig(
        BlockState oreBlock,
        BlockState rawOreBlock,
        BlockState fillerBlock,
        HolderSet<Block> replaceable,
        HolderSet<Biome> biomes,
        int radius,
        int verticalStretch,
        int minY,
        int maxY,
        float stretchFactorXZ,
        float stretchFactorY,
        float minRichness,
        float maxRichness,
        float threshold,
        float rawOreChance
) implements FeatureConfiguration {
    public static final Codec<SmallNoiseVeinConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("ore_block").forGetter(SmallNoiseVeinConfig::oreBlock),
            BlockState.CODEC.fieldOf("raw_ore_block").forGetter(SmallNoiseVeinConfig::rawOreBlock),
            BlockState.CODEC.fieldOf("filler_block").forGetter(SmallNoiseVeinConfig::fillerBlock),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(SmallNoiseVeinConfig::replaceable),
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(SmallNoiseVeinConfig::biomes),
            Codec.INT.optionalFieldOf("radius", 16).forGetter(SmallNoiseVeinConfig::radius),
            Codec.INT.optionalFieldOf("verticalStretch", 16).forGetter(SmallNoiseVeinConfig::verticalStretch),
            Codec.INT.optionalFieldOf("min_y", -63).forGetter(SmallNoiseVeinConfig::minY),
            Codec.INT.optionalFieldOf("max_y", 320).forGetter(SmallNoiseVeinConfig::maxY),
            Codec.FLOAT.optionalFieldOf("stretchFactorXZ", 1.0F).forGetter(SmallNoiseVeinConfig::stretchFactorXZ),
            Codec.FLOAT.optionalFieldOf("stretchFactorY", 1.0F).forGetter(SmallNoiseVeinConfig::stretchFactorY),
            Codec.FLOAT.optionalFieldOf("minRichness", 0.1F).forGetter(SmallNoiseVeinConfig::minRichness),
            Codec.FLOAT.optionalFieldOf("maxRichness", 0.3F).forGetter(SmallNoiseVeinConfig::maxRichness),
            Codec.FLOAT.optionalFieldOf("threshold", 0.4F).forGetter(SmallNoiseVeinConfig::threshold),
            Codec.FLOAT.optionalFieldOf("raw_ore_chance", 0.02F).forGetter(SmallNoiseVeinConfig::rawOreChance)
    ).apply(inst, SmallNoiseVeinConfig::new));
}
