package masons_dream.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import masons_dream.Constants;
import masons_dream.data.MDCobbledVariantDrops;
import masons_dream.lootModifiers.MDCobbledVariantsModifier;

import java.util.concurrent.CompletableFuture;

public class MDLootModifierProvider extends GlobalLootModifierProvider {
    public MDLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, Constants.MOD_ID);
    }

    @Override
    protected void start() {
        MDCobbledVariantDrops.init();

        var terms = MDCobbledVariantDrops.MAPPINGS.keySet().stream()
                .map(block -> LootTableIdCondition.builder(block.getLootTable().orElseThrow().identifier()))
                .toArray(LootTableIdCondition.Builder[]::new);

        add("cobbled_variants", new MDCobbledVariantsModifier(
                new LootItemCondition[] {
                        AnyOfCondition.anyOf(terms).build()
                },
                IGlobalLootModifier.DEFAULT_PRIORITY
        ));
    }
}
