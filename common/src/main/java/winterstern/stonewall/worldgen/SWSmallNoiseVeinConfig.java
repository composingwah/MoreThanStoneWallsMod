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

public record SWSmallNoiseVeinConfig(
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
    public static final Codec<SWSmallNoiseVeinConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("ore_block").forGetter(SWSmallNoiseVeinConfig::oreBlock),
            BlockState.CODEC.fieldOf("raw_ore_block").forGetter(SWSmallNoiseVeinConfig::rawOreBlock),
            BlockState.CODEC.fieldOf("filler_block").forGetter(SWSmallNoiseVeinConfig::fillerBlock),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(SWSmallNoiseVeinConfig::replaceable),
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(SWSmallNoiseVeinConfig::biomes),
            Codec.INT.optionalFieldOf("radius", 16).forGetter(SWSmallNoiseVeinConfig::radius),
            Codec.INT.optionalFieldOf("verticalStretch", 16).forGetter(SWSmallNoiseVeinConfig::verticalStretch),
            Codec.INT.optionalFieldOf("min_y", -63).forGetter(SWSmallNoiseVeinConfig::minY),
            Codec.INT.optionalFieldOf("max_y", 320).forGetter(SWSmallNoiseVeinConfig::maxY),
            Codec.FLOAT.optionalFieldOf("stretchFactorXZ", 1.0F).forGetter(SWSmallNoiseVeinConfig::stretchFactorXZ),
            Codec.FLOAT.optionalFieldOf("stretchFactorY", 1.0F).forGetter(SWSmallNoiseVeinConfig::stretchFactorY),
            Codec.FLOAT.optionalFieldOf("minRichness", 0.1F).forGetter(SWSmallNoiseVeinConfig::minRichness),
            Codec.FLOAT.optionalFieldOf("maxRichness", 0.3F).forGetter(SWSmallNoiseVeinConfig::maxRichness),
            Codec.FLOAT.optionalFieldOf("threshold", 0.4F).forGetter(SWSmallNoiseVeinConfig::threshold),
            Codec.FLOAT.optionalFieldOf("raw_ore_chance", 0.02F).forGetter(SWSmallNoiseVeinConfig::rawOreChance)
    ).apply(inst, SWSmallNoiseVeinConfig::new));
}
