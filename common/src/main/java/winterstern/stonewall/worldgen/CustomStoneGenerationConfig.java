package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record CustomStoneGenerationConfig(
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
    public static final Codec<CustomStoneGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("rock").forGetter(CustomStoneGenerationConfig::rock),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(CustomStoneGenerationConfig::replaceable),
            Codec.INT.optionalFieldOf("offset", 1000).forGetter(CustomStoneGenerationConfig::offset),
            Codec.INT.optionalFieldOf("minY", -63).forGetter(CustomStoneGenerationConfig::minY),
            Codec.INT.optionalFieldOf("maxY", 319).forGetter(CustomStoneGenerationConfig::maxY),
            Codec.FLOAT.optionalFieldOf("rarity", 0.2F).forGetter(CustomStoneGenerationConfig::rarity),
            Codec.FLOAT.optionalFieldOf("density", 0.8F).forGetter(CustomStoneGenerationConfig::density),
            Codec.FLOAT.optionalFieldOf("rockSizeModifier", 10F).forGetter(CustomStoneGenerationConfig::rockSizeModifier),
            Codec.FLOAT.optionalFieldOf("stretchFactorXZ", 1.0F).forGetter(CustomStoneGenerationConfig::stretchFactorXZ),
            Codec.FLOAT.optionalFieldOf("stretchFactorY", 1.0F).forGetter(CustomStoneGenerationConfig::stretchFactorY)
    ).apply(inst, CustomStoneGenerationConfig::new));
}
