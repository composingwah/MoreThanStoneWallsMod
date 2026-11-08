package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record MossyStoneGenerationConfig(
        int radius,
        float density
) implements FeatureConfiguration {
    public static Codec<MossyStoneGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.INT.optionalFieldOf("radius", 1000).forGetter(MossyStoneGenerationConfig::radius),
            Codec.FLOAT.optionalFieldOf("density", 0.8F).forGetter(MossyStoneGenerationConfig::density)
    ).apply(inst, MossyStoneGenerationConfig::new));
}
