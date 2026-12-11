package masons_dream.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record MDCaveFloorGenerationConfig(
        BlockState material,
        HolderSet<Block> replaceable,
        IntProvider radius,
        int minY,
        int maxY,
        float fuzziness
) implements FeatureConfiguration {
    @SuppressWarnings("SpellCheckingInspection")
    public static Codec<MDCaveFloorGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("material").forGetter(MDCaveFloorGenerationConfig::material),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(MDCaveFloorGenerationConfig::replaceable),
            IntProviders.codec(1, 15).fieldOf("radius").forGetter(MDCaveFloorGenerationConfig::radius),
            Codec.INT.optionalFieldOf("minY", -63).forGetter(MDCaveFloorGenerationConfig::minY),
            Codec.INT.optionalFieldOf("maxY", 320).forGetter(MDCaveFloorGenerationConfig::maxY),
            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("fuzziness", 0.5F).forGetter(MDCaveFloorGenerationConfig::fuzziness)
    ).apply(inst, MDCaveFloorGenerationConfig::new));
}
