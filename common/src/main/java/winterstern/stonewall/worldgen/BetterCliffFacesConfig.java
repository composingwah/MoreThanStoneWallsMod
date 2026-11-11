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

public record BetterCliffFacesConfig(
        BlockState topMaterial,
        BlockState lowerMaterial,
        HolderSet<Block> replaceable,
        HolderSet<Biome> biomeWhitelist,
        HolderSet<Biome> biomeBlacklist
) implements FeatureConfiguration {
    public static Codec<BetterCliffFacesConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("topMaterial").forGetter(BetterCliffFacesConfig::topMaterial),
            BlockState.CODEC.fieldOf("lowerMaterial").forGetter(BetterCliffFacesConfig::lowerMaterial),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(BetterCliffFacesConfig::replaceable),
            RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomeWhitelist").forGetter(BetterCliffFacesConfig::biomeWhitelist),
            RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomeBlacklist").forGetter(BetterCliffFacesConfig::biomeBlacklist)
    ).apply(inst, BetterCliffFacesConfig::new));
}
