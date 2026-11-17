package winterstern.stonewall.worldgen;

import com.google.common.collect.ImmutableList;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.regions_unexplored.registry.RUBlocks;
import org.jspecify.annotations.Nullable;
import winterstern.stonewall.config.SWConfigAccess;
import winterstern.stonewall.init.registry.SWBlockTags;
import winterstern.stonewall.init.registry.SWBlocks;
import winterstern.stonewall.init.registry.compat.NaturesSpirit.SWCompatNSBlocks;
import winterstern.stonewall.init.registry.compat.RegionsUnexplored.SWCompatRUBlocks;

import java.util.List;

public class StonewallOreGenUtils { // Basically a class of helper methods used in mixins and the custom NoiseVeinFeature


    @Nullable
    public static ImmutableList<OreConfiguration.TargetBlockState> getNewTargets(List<OreConfiguration.TargetBlockState> targets) {
        // Used in OreConfigurationMixin, gets new Targets for Vanilla Ore generation and appends them before the default targets,
        // so that the new targets are checked first, and only if they do not apply the vanilla targets are checked.
        List<OreConfiguration.TargetBlockState> newTargets = null;
        List<OreConfiguration.TargetBlockState> ruTargets = null;
        List<OreConfiguration.TargetBlockState> nsTargets = null;

        for (var target : targets) {
            newTargets = getNewTargetsByBlock(target.state.getBlock());
            if (newTargets != null) {
                break;
            }
        }

        if (SWConfigAccess.generateRUOreVariants() && SWConfigAccess.ruCompat()) {
            for (var target : targets) {
                ruTargets = getRUTargetsByBlock(target.state.getBlock());
                if (ruTargets != null) {
                    break;
                }
            }
        }

        if (SWConfigAccess.generateNSOreVariants() && SWConfigAccess.naturesSpiritCompat()) {
            for (var target : targets) {
                nsTargets = getNSTargetsByBlock(target.state.getBlock());
                if (nsTargets != null) {
                    break;
                }
            }
        }

        var list = ImmutableList.<OreConfiguration.TargetBlockState>builder();
        if (newTargets != null) list.addAll(newTargets);
        if (ruTargets != null) list.addAll(ruTargets);
        if (nsTargets != null) list.addAll(nsTargets);
        return list.addAll(targets).build();
    }

    public static final RuleTest TUFF_ORE_GENERATE = new TagMatchTest(SWBlockTags.TUFF_ORE_REPLACEABLE);
    public static final RuleTest GRANITE_ORE_GENERATE = new TagMatchTest(SWBlockTags.GRANITE_ORE_REPLACEABLE);
    public static final RuleTest DIORITE_ORE_GENERATE = new TagMatchTest(SWBlockTags.DIORITE_ORE_REPLACEABLE);
    public static final RuleTest ANDESITE_ORE_GENERATE = new TagMatchTest(SWBlockTags.ANDESITE_ORE_REPLACEABLE);
    public static final RuleTest DRIPSTONE_ORE_GENERATE = new TagMatchTest(SWBlockTags.DRIPSTONE_ORE_REPLACEABLE);
    public static final RuleTest CALCITE_ORE_GENERATE = new TagMatchTest(SWBlockTags.CALCITE_ORE_REPLACEABLE);
    public static final RuleTest BASALT_ORE_GENERATE = new TagMatchTest(SWBlockTags.BASALT_ORE_REPLACEABLE);

    private static List<OreConfiguration.TargetBlockState> getNewTargetsByBlock(Block block) {
        // Expands Ore Configuration rules for each supported ore separately
        if (block == Blocks.COAL_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_COAL_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.IRON_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_IRON_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.GOLD_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_GOLD_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.COPPER_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_COPPER_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.REDSTONE_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_REDSTONE_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.LAPIS_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_LAPIS_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.DIAMOND_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_DIAMOND_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.EMERALD_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_EMERALD_ORE.defaultBlockState())
            );
        }
        if (block == SWBlocks.MALACHITE_ORE.block().get()) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, SWBlocks.TUFF_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, SWBlocks.GRANITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, SWBlocks.DIORITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, SWBlocks.ANDESITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, SWBlocks.DRIPSTONE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, SWBlocks.CALCITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, SWBlocks.BASALT_MALACHITE_ORE.defaultBlockState())
            );
        }
        return null;
    }

    private static List<OreConfiguration.TargetBlockState> getRUTargetsByBlock(Block block) {
        // Extra list for when Chalk and Argilite from Regions Unexplored also should generate Ore inside them

        if (!SWConfigAccess.ruCompat()) return null;

        final RuleTest CHALK_ORE_GENERATE = new TagMatchTest(SWBlockTags.CHALK_ORE_REPLACEABLE);
        final RuleTest ARGILLITE_ORE_GENERATE = new TagMatchTest(SWBlockTags.ARGILLITE_ORE_REPLACEABLE);

        if (block == Blocks.COAL_ORE && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_COAL_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.IRON_ORE && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_IRON_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.GOLD_ORE && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_GOLD_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.COPPER_ORE && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_COPPER_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.REDSTONE_ORE && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_REDSTONE_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.LAPIS_ORE && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_LAPIS_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.DIAMOND_ORE && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_DIAMOND_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.EMERALD_ORE && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_EMERALD_ORE.defaultBlockState())
            );
        }
        if (block == SWBlocks.MALACHITE_ORE.block().get() && SWConfigAccess.ruCompat()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, SWCompatRUBlocks.CHALK_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, SWCompatRUBlocks.ARGILLITE_MALACHITE_ORE.defaultBlockState())
            );
        }
        return null;
    }

    private static List<OreConfiguration.TargetBlockState> getNSTargetsByBlock(Block block) {
        // Extra list for when Travertine (and Chert) from Natures Spirit also should generate Ore inside them

        if (!SWConfigAccess.naturesSpiritCompat()) return null;

        final RuleTest TRAVERTINE_ORE_GENERATE = new TagMatchTest(SWBlockTags.TRAVERTINE_ORE_REPLACEABLE);
        final RuleTest CHERT_ORE_GENERATE = new TagMatchTest(SWBlockTags.CHERT_ORE_REPLACEABLE);

        if (block == Blocks.COAL_ORE && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_COAL_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.IRON_ORE && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_IRON_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.GOLD_ORE && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_GOLD_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.COPPER_ORE && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_COPPER_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.REDSTONE_ORE && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.LAPIS_ORE && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_LAPIS_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.DIAMOND_ORE && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.EMERALD_ORE && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_EMERALD_ORE.defaultBlockState())
            );
        }
        if (block == SWBlocks.MALACHITE_ORE.block().get() && SWConfigAccess.naturesSpiritCompat()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, SWCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(CHERT_ORE_GENERATE, SWCompatNSBlocks.CHERT_MALACHITE_ORE.defaultBlockState())
            );
        }
        return null;
    }

    public static BlockState withCustomOresFiltered(BlockState ore) {
        // Used in SWSmallNoiseVeinFeature to replace custom Ores with their vanilla counterparts, if More Ore Variants are disabled
        if (SWConfigAccess.generateMoreOreVariants()) {
            if (SWConfigAccess.generateNSOreVariants() && SWConfigAccess.generateRUOreVariants()) return ore;
            if (SWConfigAccess.ruCompat() && !SWConfigAccess.generateRUOreVariants()) {
                if (ore.is(SWBlockTags.ORES_IN_GROUND_CHALK)) return RUBlocks.CHALK.get().defaultBlockState();
                if (ore.is(SWBlockTags.ORES_IN_GROUND_ARGILLITE)) return RUBlocks.ARGILLITE.get().defaultBlockState();
            }
            if (SWConfigAccess.naturesSpiritCompat() && !SWConfigAccess.generateNSOreVariants()) {
                if (ore.is(SWBlockTags.ORES_IN_GROUND_TRAVERTINE)) return NSBlocks.TRAVERTINE.getBase().get().defaultBlockState();
                if (ore.is(SWBlockTags.ORES_IN_GROUND_CHERT)) return NSBlocks.CHERT.getBase().get().defaultBlockState();
            }
            return ore;
        }
        if (ore.is(SWBlockTags.ORES_IN_GROUND_DRIPSTONE)) return Blocks.DRIPSTONE_BLOCK.defaultBlockState();
        if (ore.is(SWBlockTags.ORES_IN_GROUND_CALCITE)) return Blocks.CALCITE.defaultBlockState();
        if (ore.is(SWBlockTags.ORES_IN_GROUND_BASALT)) return Blocks.SMOOTH_BASALT.defaultBlockState();
        if (ore.is(SWBlockTags.ORES_IN_GROUND_ANDESITE) || ore.is(SWBlockTags.ORES_IN_GROUND_DIORITE) || ore.is(SWBlockTags.ORES_IN_GROUND_GRANITE)) {
            if (ore.is(BlockTags.COAL_ORES)) return Blocks.COAL_ORE.defaultBlockState();
            if (ore.is(BlockTags.IRON_ORES)) return Blocks.IRON_ORE.defaultBlockState();
            if (ore.is(BlockTags.COPPER_ORES)) return Blocks.COPPER_ORE.defaultBlockState();
            if (ore.is(BlockTags.GOLD_ORES)) return Blocks.GOLD_ORE.defaultBlockState();
            if (ore.is(BlockTags.REDSTONE_ORES)) return Blocks.REDSTONE_ORE.defaultBlockState();
            if (ore.is(BlockTags.EMERALD_ORES)) return Blocks.EMERALD_ORE.defaultBlockState();
            if (ore.is(BlockTags.LAPIS_ORES)) return Blocks.LAPIS_ORE.defaultBlockState();
            if (ore.is(BlockTags.DIAMOND_ORES)) return Blocks.DIAMOND_ORE.defaultBlockState();
            if (ore.is(SWBlockTags.MALACHITE_ORES)) return SWBlocks.MALACHITE_ORE.defaultBlockState();
        }
        if (ore.is(SWBlockTags.ORES_IN_GROUND_TUFF)) {
            if (ore.is(BlockTags.COAL_ORES)) return Blocks.DEEPSLATE_COAL_ORE.defaultBlockState();
            if (ore.is(BlockTags.IRON_ORES)) return Blocks.DEEPSLATE_IRON_ORE.defaultBlockState();
            if (ore.is(BlockTags.COPPER_ORES)) return Blocks.DEEPSLATE_COPPER_ORE.defaultBlockState();
            if (ore.is(BlockTags.GOLD_ORES)) return Blocks.DEEPSLATE_GOLD_ORE.defaultBlockState();
            if (ore.is(BlockTags.REDSTONE_ORES)) return Blocks.DEEPSLATE_REDSTONE_ORE.defaultBlockState();
            if (ore.is(BlockTags.EMERALD_ORES)) return Blocks.DEEPSLATE_EMERALD_ORE.defaultBlockState();
            if (ore.is(BlockTags.LAPIS_ORES)) return Blocks.DEEPSLATE_LAPIS_ORE.defaultBlockState();
            if (ore.is(BlockTags.DIAMOND_ORES)) return Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState();
            if (ore.is(SWBlockTags.MALACHITE_ORES)) return SWBlocks.DEEPSLATE_MALACHITE_ORE.defaultBlockState();
        }
        if (SWConfigAccess.ruCompat()) {
            if (ore.is(SWBlockTags.ORES_IN_GROUND_CHALK)) return RUBlocks.CHALK.get().defaultBlockState();
            if (ore.is(SWBlockTags.ORES_IN_GROUND_ARGILLITE)) return RUBlocks.ARGILLITE.get().defaultBlockState();
        }
        if (SWConfigAccess.naturesSpiritCompat()) {
            if (ore.is(SWBlockTags.ORES_IN_GROUND_TRAVERTINE)) return NSBlocks.TRAVERTINE.getBase().get().defaultBlockState();
            if (ore.is(SWBlockTags.ORES_IN_GROUND_CHERT)) return NSBlocks.CHERT.getBase().get().defaultBlockState();
        }
        return ore;
    }
}
