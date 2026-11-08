package winterstern.stonewall.worldgen;

import com.google.common.collect.ImmutableList;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.regions_unexplored.registry.RUBlocks;
import org.jspecify.annotations.Nullable;
import winterstern.stonewall.config.ConfigAccess;
import winterstern.stonewall.init.registry.ModBlockTags;
import winterstern.stonewall.init.registry.ModBlocks;
import winterstern.stonewall.init.registry.compat.RU.ModRUBlocks;

import java.util.List;

public class OreGenUtils { // Basically a class of helper methods used in mixins and the custom NoiseVeinFeature


    @Nullable
    public static ImmutableList<OreConfiguration.TargetBlockState> getNewTargets(List<OreConfiguration.TargetBlockState> targets) {
        // Used in OreConfigurationMixin, gets new Targets for Vanilla Ore generation and appends them before the default targets,
        // so that the new targets are checked first, and only if they do not apply the vanilla targets are checked.
        List<OreConfiguration.TargetBlockState> newTargets = null;

        for (var target : targets) {
            newTargets = getNewTargetsByBlock(target.state.getBlock());
            if (newTargets != null) {
                break;
            }
        }
        if (newTargets == null) {
            return null;
        }

        if (ConfigAccess.generateRUOreVariants() && ConfigAccess.ruCompat()) {
            List<OreConfiguration.TargetBlockState> ruTargets = null;

            for (var target : targets) {
                ruTargets = getRUTargetsByBlock(target.state.getBlock());
                if (ruTargets != null) {
                    break;
                }
            }
            if (ruTargets != null) {
                var list = ImmutableList.<OreConfiguration.TargetBlockState>builder()
                        .addAll(newTargets)
                        .addAll(ruTargets)
                        .addAll(targets);
                return list.build();
            }
        }

        var list = ImmutableList.<OreConfiguration.TargetBlockState>builder()
                .addAll(newTargets)
                .addAll(targets);
        return list.build();
    }

    public static final RuleTest TUFF_ORE_GENERATE = new TagMatchTest(ModBlockTags.TUFF_ORE_REPLACEABLE);
    public static final RuleTest GRANITE_ORE_GENERATE = new TagMatchTest(ModBlockTags.GRANITE_ORE_REPLACEABLE);
    public static final RuleTest DIORITE_ORE_GENERATE = new TagMatchTest(ModBlockTags.DIORITE_ORE_REPLACEABLE);
    public static final RuleTest ANDESITE_ORE_GENERATE = new TagMatchTest(ModBlockTags.ANDESITE_ORE_REPLACEABLE);
    public static final RuleTest DRIPSTONE_ORE_GENERATE = new TagMatchTest(ModBlockTags.DRIPSTONE_ORE_REPLACEABLE);
    public static final RuleTest CALCITE_ORE_GENERATE = new TagMatchTest(ModBlockTags.CALCITE_ORE_REPLACEABLE);
    public static final RuleTest BASALT_ORE_GENERATE = new TagMatchTest(ModBlockTags.BASALT_ORE_REPLACEABLE);

    private static List<OreConfiguration.TargetBlockState> getNewTargetsByBlock(Block block) {
        // Expands Ore Configuration rules for each supported ore separately
        if (block == Blocks.COAL_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_COAL_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.IRON_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_IRON_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.GOLD_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_GOLD_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.COPPER_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_COPPER_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.REDSTONE_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_REDSTONE_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.LAPIS_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_LAPIS_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.DIAMOND_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_DIAMOND_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.EMERALD_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_EMERALD_ORE.defaultBlockState())
            );
        }
        if (block == ModBlocks.MALACHITE_ORE.block().get()) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, ModBlocks.TUFF_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, ModBlocks.GRANITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, ModBlocks.DIORITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, ModBlocks.ANDESITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, ModBlocks.DRIPSTONE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, ModBlocks.CALCITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, ModBlocks.BASALT_MALACHITE_ORE.defaultBlockState())
            );
        }
        return null;
    }

    private static List<OreConfiguration.TargetBlockState> getRUTargetsByBlock(Block block) {
        // Extra list for when Chalk and Argilite from Regions Unexplored also should generate Ore inside them

        if (!ConfigAccess.ruCompat()) return null;

        final RuleTest CHALK_ORE_GENERATE = new TagMatchTest(ModBlockTags.CHALK_ORE_REPLACEABLE);
        final RuleTest ARGILLITE_ORE_GENERATE = new TagMatchTest(ModBlockTags.ARGILLITE_ORE_REPLACEABLE);

        if (block == Blocks.COAL_ORE && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_COAL_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.IRON_ORE && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_IRON_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.GOLD_ORE && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_GOLD_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.COPPER_ORE && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_COPPER_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.REDSTONE_ORE && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_REDSTONE_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.LAPIS_ORE && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_LAPIS_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.DIAMOND_ORE && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_DIAMOND_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.EMERALD_ORE && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_EMERALD_ORE.defaultBlockState())
            );
        }
        if (block == ModBlocks.MALACHITE_ORE.block().get() && ConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, ModRUBlocks.CHALK_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, ModRUBlocks.ARGILLITE_MALACHITE_ORE.defaultBlockState())
            );
        }
        return null;
    }

    public static BlockState withCustomOresFiltered(BlockState ore) {
        // Used in SmallNoiseVeinFeature to replace custom Ores with their vanilla counterparts, if More Ore Variants are disabled
        if (ConfigAccess.generateMoreOreVariants()) {
            if (!ConfigAccess.ruCompat()) return ore;
            if (ConfigAccess.generateRUOreVariants()) return ore;
            if (ore.is(ModBlockTags.ORES_IN_GROUND_CHALK)) return RUBlocks.CHALK.get().defaultBlockState();
            if (ore.is(ModBlockTags.ORES_IN_GROUND_ARGILLITE)) return RUBlocks.ARGILLITE.get().defaultBlockState();
            return ore;
        }
        if (ore.is(ModBlockTags.ORES_IN_GROUND_DRIPSTONE)) return Blocks.DRIPSTONE_BLOCK.defaultBlockState();
        if (ore.is(ModBlockTags.ORES_IN_GROUND_CALCITE)) return Blocks.CALCITE.defaultBlockState();
        if (ore.is(ModBlockTags.ORES_IN_GROUND_BASALT)) return Blocks.SMOOTH_BASALT.defaultBlockState();
        if (ore.is(ModBlockTags.ORES_IN_GROUND_ANDESITE) || ore.is(ModBlockTags.ORES_IN_GROUND_DIORITE) || ore.is(ModBlockTags.ORES_IN_GROUND_GRANITE)) {
            if (ore.is(BlockTags.COAL_ORES)) return Blocks.COAL_ORE.defaultBlockState();
            if (ore.is(BlockTags.IRON_ORES)) return Blocks.IRON_ORE.defaultBlockState();
            if (ore.is(BlockTags.COPPER_ORES)) return Blocks.COPPER_ORE.defaultBlockState();
            if (ore.is(BlockTags.GOLD_ORES)) return Blocks.GOLD_ORE.defaultBlockState();
            if (ore.is(BlockTags.REDSTONE_ORES)) return Blocks.REDSTONE_ORE.defaultBlockState();
            if (ore.is(BlockTags.EMERALD_ORES)) return Blocks.EMERALD_ORE.defaultBlockState();
            if (ore.is(BlockTags.LAPIS_ORES)) return Blocks.LAPIS_ORE.defaultBlockState();
            if (ore.is(BlockTags.DIAMOND_ORES)) return Blocks.DIAMOND_ORE.defaultBlockState();
            if (ore.is(ModBlockTags.MALACHITE_ORES)) return ModBlocks.MALACHITE_ORE.defaultBlockState();
        }
        if (ore.is(ModBlockTags.ORES_IN_GROUND_TUFF)) {
            if (ore.is(BlockTags.COAL_ORES)) return Blocks.DEEPSLATE_COAL_ORE.defaultBlockState();
            if (ore.is(BlockTags.IRON_ORES)) return Blocks.DEEPSLATE_IRON_ORE.defaultBlockState();
            if (ore.is(BlockTags.COPPER_ORES)) return Blocks.DEEPSLATE_COPPER_ORE.defaultBlockState();
            if (ore.is(BlockTags.GOLD_ORES)) return Blocks.DEEPSLATE_GOLD_ORE.defaultBlockState();
            if (ore.is(BlockTags.REDSTONE_ORES)) return Blocks.DEEPSLATE_REDSTONE_ORE.defaultBlockState();
            if (ore.is(BlockTags.EMERALD_ORES)) return Blocks.DEEPSLATE_EMERALD_ORE.defaultBlockState();
            if (ore.is(BlockTags.LAPIS_ORES)) return Blocks.DEEPSLATE_LAPIS_ORE.defaultBlockState();
            if (ore.is(BlockTags.DIAMOND_ORES)) return Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState();
            if (ore.is(ModBlockTags.MALACHITE_ORES)) return ModBlocks.DEEPSLATE_MALACHITE_ORE.defaultBlockState();
        }
        return ore;
    }
}
