package masons_dream.lootModifiers;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import masons_dream.data.MDCobbledVariantDrops;

import java.util.List;

@SuppressWarnings("NullableProblems")
public class MDCobbledVariantsModifier extends LootModifier {
    public static final MapCodec<MDCobbledVariantsModifier> CODEC = RecordCodecBuilder.mapCodec(
            instance -> codecStart(instance).apply(instance, MDCobbledVariantsModifier::new)
    );

    public MDCobbledVariantsModifier(LootItemCondition[] conditions, int priority) {
        super(conditions, priority);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        ItemInstance tool = context.getOptionalParameter(LootContextParams.TOOL);
        BlockState state = context.getOptionalParameter(LootContextParams.BLOCK_STATE);
        if (state == null) return loot;

        List<ItemStack> newDrops = MDCobbledVariantDrops.apply(loot, state, tool,
                () -> context.getLevel().registryAccess()
                        .lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH));
        if (newDrops == null) return loot;
        return new ObjectArrayList<>(newDrops);
    }


    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
