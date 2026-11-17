package winterstern.stonewall.init.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import winterstern.stonewall.config.SWConfigAccess;

import java.util.function.Consumer;

public class SWBiomeCatalystItem extends Item {
    public SWBiomeCatalystItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> builder, TooltipFlag tooltipFlag) {
        String messageTranslationKey = "stonewall.biomeStaffCatalyst.useless";
        if (!SWConfigAccess.biomeStaffRequiresCatalyst() || SWConfigAccess.biomeStaffDisabled()) {
            builder.accept(Component.translatableWithFallback(messageTranslationKey, "Useless with current mod config").withColor(11184810));
        }
    }
}
