package masons_dream.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record MDBetterCliffFacesConfig(
        BlockState topMaterial,
        BlockState lowerMaterial,
        HolderSet<Block> replaceable,
        HolderSet<Biome> biomeWhitelist,
        HolderSet<Biome> biomeBlacklist
) implements FeatureConfiguration {
    public static Codec<MDBetterCliffFacesConfig> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            BlockState.CODEC.fieldOf("topMaterial").forGetter(MDBetterCliffFacesConfig::topMaterial),
            BlockState.CODEC.fieldOf("lowerMaterial").forGetter(MDBetterCliffFacesConfig::lowerMaterial),
            RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("replaceable").forGetter(MDBetterCliffFacesConfig::replaceable),
            RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomeWhitelist").forGetter(MDBetterCliffFacesConfig::biomeWhitelist),
            RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomeBlacklist").forGetter(MDBetterCliffFacesConfig::biomeBlacklist)
    ).apply(inst, MDBetterCliffFacesConfig::new));
}
