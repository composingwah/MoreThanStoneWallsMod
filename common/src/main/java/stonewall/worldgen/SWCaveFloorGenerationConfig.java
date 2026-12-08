package stonewall.worldgen;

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

public record SWCaveFloorGenerationConfig(
        BlockState material,
        HolderSet<Block> replaceable,
        IntProvider radius,
        int minY,
        int maxY,
        float fuzziness
) implements FeatureConfiguration {
    @SuppressWarnings("SpellCheckingInspection")
    public static Codec<SWCaveFloorGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("material").forGetter(SWCaveFloorGenerationConfig::material),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(SWCaveFloorGenerationConfig::replaceable),
            IntProviders.codec(1, 15).fieldOf("radius").forGetter(SWCaveFloorGenerationConfig::radius),
            Codec.INT.optionalFieldOf("minY", -63).forGetter(SWCaveFloorGenerationConfig::minY),
            Codec.INT.optionalFieldOf("maxY", 320).forGetter(SWCaveFloorGenerationConfig::maxY),
            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("fuzziness", 0.5F).forGetter(SWCaveFloorGenerationConfig::fuzziness)
    ).apply(inst, SWCaveFloorGenerationConfig::new));
}
