package winterstern.stonewall.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record SWBetterCliffFacesConfig(
        BlockState topMaterial,
        BlockState lowerMaterial,
        HolderSet<Block> replaceable,
        HolderSet<Biome> biomeWhitelist,
        HolderSet<Biome> biomeBlacklist
) implements FeatureConfiguration {
    public static Codec<SWBetterCliffFacesConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("topMaterial").forGetter(SWBetterCliffFacesConfig::topMaterial),
            BlockState.CODEC.fieldOf("lowerMaterial").forGetter(SWBetterCliffFacesConfig::lowerMaterial),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(SWBetterCliffFacesConfig::replaceable),
            RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomeWhitelist").forGetter(SWBetterCliffFacesConfig::biomeWhitelist),
            RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomeBlacklist").forGetter(SWBetterCliffFacesConfig::biomeBlacklist)
    ).apply(inst, SWBetterCliffFacesConfig::new));
}
