package winterstern.stonewall.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import winterstern.stonewall.Constants;

public class ModItemTags {
    private ModItemTags() {
    }

    public static final TagKey<Item> MALACHITE_ORES = create("malachite_ores");
    public static final TagKey<Item> C_MALACHITE_ORES = createCommon("ores/malachite");
    public static final TagKey<Item> MALACHITE_BLOCKS = create("malachite_blocks");
    public static final TagKey<Item> C_MALACHITE = createCommon("gems/malachite");

    public static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, Constants.id(name));
    }
    public static TagKey<Item> createCommon(String name) {
        return TagKey.create(Registries.ITEM,  Identifier.fromNamespaceAndPath("c", name));
    }

}
