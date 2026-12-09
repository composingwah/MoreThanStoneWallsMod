package stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.KeyTagProvider;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.trading.VillagerTrade;
import stonewall.Constants;
import stonewall.registry.SWVillagerTrades;

import java.util.concurrent.CompletableFuture;

public class SWVillagerTradeTagsProvider extends KeyTagProvider<VillagerTrade> {
    public SWVillagerTradeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.VILLAGER_TRADE, lookupProvider, Constants.MOD_ID);
    }

    @SuppressWarnings({"unchecked", "NullableProblems"})
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        this.tag(VillagerTradeTags.WANDERING_TRADER_UNCOMMON)
                .add(
                        SWVillagerTrades.WANDERING_TRADER_EMERALD_AMETHYST_CLUSTER,
                        SWVillagerTrades.WANDERING_TRADER_EMERALD_CITRINE_CLUSTER,
                        SWVillagerTrades.WANDERING_TRADER_EMERALD_EMERALD_CLUSTER,
                        SWVillagerTrades.WANDERING_TRADER_EMERALD_PRISMARINE_CRYSTAL_CLUSTER,
                        SWVillagerTrades.WANDERING_TRADER_EMERALD_BASIC_BIOME_STAFF
                );
        this.tag(VillagerTradeTags.CLERIC_LEVEL_2)
                .add(
                        SWVillagerTrades.CLERIC_2_MALACHITE_EMERALD
                );
        this.tag(VillagerTradeTags.CLERIC_LEVEL_4)
                .add(
                        SWVillagerTrades.CLERIC_4_EMERALD_AMETHYST,
                        SWVillagerTrades.CLERIC_4_EMERALD_CITRINE
                );
        this.tag(VillagerTradeTags.CLERIC_LEVEL_5)
                .add(
                        SWVillagerTrades.CLERIC_5_EMERALD_BIOME_CATALYST
                );
        this.tag(VillagerTradeTags.MASON_LEVEL_1)
                .add(
                        SWVillagerTrades.MASON_1_EMERALD_CLUSTER_EMERALD
                );
        this.tag(VillagerTradeTags.MASON_LEVEL_3)
                .add(
                        SWVillagerTrades.MASON_3_EMERALD_POLISHED_CALCITE,
                        SWVillagerTrades.MASON_3_EMERALD_POLISHED_BASALT,
                        SWVillagerTrades.MASON_3_EMERALD_HARDENED_MUD,
                        SWVillagerTrades.MASON_3_EMERALD_POLISHED_TUFF
                );
        this.tag(VillagerTradeTags.MASON_LEVEL_4)
                .add(
                        SWVillagerTrades.MASON_4_EMERALD_PRIDE_BRICKS
                );
        this.tag(VillagerTradeTags.MASON_LEVEL_5)
                .add(
                        SWVillagerTrades.MASON_5_EMERALD_COAL_ADORNED_BRICKS,
                        SWVillagerTrades.MASON_5_EMERALD_LAPIS_ADORNED_BRICKS,
                        SWVillagerTrades.MASON_5_EMERALD_MALACHITE_ADORNED_BRICKS,
                        SWVillagerTrades.MASON_5_EMERALD_REDSTONE_ADORNED_BRICKS
                );
    }
}
