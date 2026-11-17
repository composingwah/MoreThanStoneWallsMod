package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record SWCustomStoneGenerationConfig(
        BlockState rock,
        HolderSet<Block> replaceable,
        int offset,
        int minY,
        int maxY,
        float rarity,
        float density,
        float rockSizeModifier,
        float stretchFactorXZ,
        float stretchFactorY
) implements FeatureConfiguration {
    public static final Codec<SWCustomStoneGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("rock").forGetter(SWCustomStoneGenerationConfig::rock),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(SWCustomStoneGenerationConfig::replaceable),
            Codec.INT.optionalFieldOf("offset", 1000).forGetter(SWCustomStoneGenerationConfig::offset),
            Codec.INT.optionalFieldOf("minY", -63).forGetter(SWCustomStoneGenerationConfig::minY),
            Codec.INT.optionalFieldOf("maxY", 319).forGetter(SWCustomStoneGenerationConfig::maxY),
            Codec.FLOAT.optionalFieldOf("rarity", 0.2F).forGetter(SWCustomStoneGenerationConfig::rarity),
            Codec.FLOAT.optionalFieldOf("density", 0.8F).forGetter(SWCustomStoneGenerationConfig::density),
            Codec.FLOAT.optionalFieldOf("rockSizeModifier", 10F).forGetter(SWCustomStoneGenerationConfig::rockSizeModifier),
            Codec.FLOAT.optionalFieldOf("stretchFactorXZ", 1.0F).forGetter(SWCustomStoneGenerationConfig::stretchFactorXZ),
            Codec.FLOAT.optionalFieldOf("stretchFactorY", 1.0F).forGetter(SWCustomStoneGenerationConfig::stretchFactorY)
    ).apply(inst, SWCustomStoneGenerationConfig::new));
}
