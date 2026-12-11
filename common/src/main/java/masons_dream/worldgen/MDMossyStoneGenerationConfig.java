package masons_dream.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record MDMossyStoneGenerationConfig(
        int radius,
        float density
) implements FeatureConfiguration {
    public static Codec<MDMossyStoneGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.INT.optionalFieldOf("radius", 1000).forGetter(MDMossyStoneGenerationConfig::radius),
            Codec.FLOAT.optionalFieldOf("density", 0.8F).forGetter(MDMossyStoneGenerationConfig::density)
    ).apply(inst, MDMossyStoneGenerationConfig::new));
}
