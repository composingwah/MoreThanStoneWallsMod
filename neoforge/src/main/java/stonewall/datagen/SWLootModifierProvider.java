package stonewall.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import stonewall.Constants;
import stonewall.data.SWCobbledVariantDrops;
import stonewall.lootModifiers.SWCobbledVariantsModifier;

import java.util.concurrent.CompletableFuture;

public class SWLootModifierProvider extends GlobalLootModifierProvider {
    public SWLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, Constants.MOD_ID);
    }

    @Override
    protected void start() {
        SWCobbledVariantDrops.init();

        var terms = SWCobbledVariantDrops.MAPPINGS.keySet().stream()
                .map(block -> LootTableIdCondition.builder(block.getLootTable().orElseThrow().identifier()))
                .toArray(LootTableIdCondition.Builder[]::new);

        add("cobbled_variants", new SWCobbledVariantsModifier(
                new LootItemCondition[] {
                        AnyOfCondition.anyOf(terms).build()
                },
                IGlobalLootModifier.DEFAULT_PRIORITY
        ));
    }
}
