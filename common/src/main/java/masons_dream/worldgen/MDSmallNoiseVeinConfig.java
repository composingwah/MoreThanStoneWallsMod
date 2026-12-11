package masons_dream.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record MDSmallNoiseVeinConfig(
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
    public static final Codec<MDSmallNoiseVeinConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("ore_block").forGetter(MDSmallNoiseVeinConfig::oreBlock),
            BlockState.CODEC.fieldOf("raw_ore_block").forGetter(MDSmallNoiseVeinConfig::rawOreBlock),
            BlockState.CODEC.fieldOf("filler_block").forGetter(MDSmallNoiseVeinConfig::fillerBlock),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(MDSmallNoiseVeinConfig::replaceable),
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(MDSmallNoiseVeinConfig::biomes),
            Codec.INT.optionalFieldOf("radius", 16).forGetter(MDSmallNoiseVeinConfig::radius),
            Codec.INT.optionalFieldOf("verticalStretch", 16).forGetter(MDSmallNoiseVeinConfig::verticalStretch),
            Codec.INT.optionalFieldOf("min_y", -63).forGetter(MDSmallNoiseVeinConfig::minY),
            Codec.INT.optionalFieldOf("max_y", 320).forGetter(MDSmallNoiseVeinConfig::maxY),
            Codec.FLOAT.optionalFieldOf("stretchFactorXZ", 1.0F).forGetter(MDSmallNoiseVeinConfig::stretchFactorXZ),
            Codec.FLOAT.optionalFieldOf("stretchFactorY", 1.0F).forGetter(MDSmallNoiseVeinConfig::stretchFactorY),
            Codec.FLOAT.optionalFieldOf("minRichness", 0.1F).forGetter(MDSmallNoiseVeinConfig::minRichness),
            Codec.FLOAT.optionalFieldOf("maxRichness", 0.3F).forGetter(MDSmallNoiseVeinConfig::maxRichness),
            Codec.FLOAT.optionalFieldOf("threshold", 0.4F).forGetter(MDSmallNoiseVeinConfig::threshold),
            Codec.FLOAT.optionalFieldOf("raw_ore_chance", 0.02F).forGetter(MDSmallNoiseVeinConfig::rawOreChance)
    ).apply(inst, MDSmallNoiseVeinConfig::new));
}
