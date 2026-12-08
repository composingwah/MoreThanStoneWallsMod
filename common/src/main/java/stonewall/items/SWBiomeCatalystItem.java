package stonewall.items;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import stonewall.config.SWConfigAccess;

import java.util.function.Consumer;

public class SWBiomeCatalystItem extends Item {
    public SWBiomeCatalystItem(Properties properties) {
        super(properties);
    }

    @SuppressWarnings({"NullableProblems", "deprecation"})
    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> builder, TooltipFlag tooltipFlag) {
        String messageTranslationKey = "stone_walls.biomeStaffCatalyst.useless";
        if (!SWConfigAccess.biomeStaffRequiresCatalyst() || SWConfigAccess.biomeStaffDisabled()) {
            builder.accept(Component.translatableWithFallback(messageTranslationKey, "Useless with current mod config").withColor(11184810));
        }
    }
}
