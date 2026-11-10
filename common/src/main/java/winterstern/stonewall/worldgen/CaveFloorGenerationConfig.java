package winterstern.stonewall.worldgen;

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

public record CaveFloorGenerationConfig(
        BlockState material,
        HolderSet<Block> replaceable,
        IntProvider radius,
        int minY,
        int maxY,
        float fuzziness
) implements FeatureConfiguration {
    public static Codec<CaveFloorGenerationConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("material").forGetter(CaveFloorGenerationConfig::material),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(CaveFloorGenerationConfig::replaceable),
            IntProviders.codec(1, 15).fieldOf("radius").forGetter(CaveFloorGenerationConfig::radius),
            Codec.INT.optionalFieldOf("minY", -63).forGetter(CaveFloorGenerationConfig::minY),
            Codec.INT.optionalFieldOf("maxY", 320).forGetter(CaveFloorGenerationConfig::maxY),
            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("fuzziness", 0.5F).forGetter(CaveFloorGenerationConfig::fuzziness)
    ).apply(inst, CaveFloorGenerationConfig::new));
}
