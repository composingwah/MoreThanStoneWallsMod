package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record SWMossyStoneGenerationConfig(
        int radius,
        float density
) implements FeatureConfiguration {
    public static Codec<SWMossyStoneGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.INT.optionalFieldOf("radius", 1000).forGetter(SWMossyStoneGenerationConfig::radius),
            Codec.FLOAT.optionalFieldOf("density", 0.8F).forGetter(SWMossyStoneGenerationConfig::density)
    ).apply(inst, SWMossyStoneGenerationConfig::new));
}
