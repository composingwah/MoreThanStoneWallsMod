package masons_dream.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.List;

public record MDCustomStoneGenerationConfig(
        HolderSet<Block> replaceable,
        List<StoneTarget> targets
) implements FeatureConfiguration {

    public record StoneTarget(
            BlockState rock,
            int offset,
            int minY,
            int maxY,
            float rarity,
            float density,
            float rockSizeModifier,
            float stretchFactorXZ,
            float stretchFactorY
    ) {
        @SuppressWarnings("SpellCheckingInspection")
        public static final Codec<StoneTarget> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockState.CODEC.fieldOf("rock").forGetter(StoneTarget::rock),
                Codec.INT.optionalFieldOf("offset", 320).forGetter(StoneTarget::offset),
                Codec.INT.fieldOf("minY").forGetter(StoneTarget::minY),
                Codec.INT.fieldOf("maxY").forGetter(StoneTarget::maxY),
                Codec.FLOAT.optionalFieldOf("rarity", 0.2F).forGetter(StoneTarget::rarity),
                Codec.FLOAT.optionalFieldOf("density", 0.8F).forGetter(StoneTarget::density),
                Codec.FLOAT.optionalFieldOf("rockSizeModifier", 10F).forGetter(StoneTarget::rockSizeModifier),
                Codec.FLOAT.optionalFieldOf("stretchFactorXZ", 1.0F).forGetter(StoneTarget::stretchFactorXZ),
                Codec.FLOAT.optionalFieldOf("stretchFactorY", 1.0F).forGetter(StoneTarget::stretchFactorY)
                ).apply(instance, StoneTarget::new)
        );
    }
    public static final Codec<MDCustomStoneGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(MDCustomStoneGenerationConfig::replaceable),
            StoneTarget.CODEC.listOf().fieldOf("targets").forGetter(MDCustomStoneGenerationConfig::targets)
    ).apply(inst, MDCustomStoneGenerationConfig::new));
}
