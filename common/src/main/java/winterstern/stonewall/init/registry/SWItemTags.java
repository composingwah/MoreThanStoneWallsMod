package winterstern.stonewall.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import winterstern.stonewall.Constants;

public class SWItemTags {
    private SWItemTags() {
    }


    public static final TagKey<Item> COBBLESTONES_GRANITE = createCommon("cobblestones/granite");
    public static final TagKey<Item> COBBLESTONES_DIORITE = createCommon("cobblestones/diorite");
    public static final TagKey<Item> COBBLESTONES_ANDESITE = createCommon("cobblestones/andesite");
    public static final TagKey<Item> COBBLESTONES_TUFF = createCommon("cobblestones/tuff");
    public static final TagKey<Item> COBBLESTONES_DRIPSTONE = createCommon("cobblestones/dripstone");
    public static final TagKey<Item> COBBLESTONES_CALCITE = createCommon("cobblestones/calcite");
    public static final TagKey<Item> COBBLESTONES_CHALK = createCommon("cobblestones/chalk");
    public static final TagKey<Item> COBBLESTONES_ARGILLITE = createCommon("cobblestones/argillite");
    public static final TagKey<Item> COBBLESTONES_TRAVERTINE = createCommon("cobblestones/travertine");
    public static final TagKey<Item> COBBLESTONES_CHERT = createCommon("cobblestones/chert");

    public static final TagKey<Item> SANDSTONE_WALLS = createCommon("sanstone/walls");
    public static final TagKey<Item> UNCOLORED_SANDSTONE_WALLS = createCommon("sanstone/uncolored_walls");
    public static final TagKey<Item> RED_SANDSTONE_WALLS = createCommon("sanstone/red_walls");

    public static final TagKey<Item> MOSSY = create("mossy");

    public static final TagKey<Item> SOULSANDSTONE_BLOCKS = createCommon("sandstone/soul_blocks");
    public static final TagKey<Item> SOULSANDSTONE_STAIRS = createCommon("sandstone/soul_stairs");
    public static final TagKey<Item> SOULSANDSTONE_SLABS = createCommon("sandstone/soul_slabs");
    public static final TagKey<Item> SOULSANDSTONE_WALLS = createCommon("sandstone/soul_walls");

    public static final TagKey<Item> ORES_IN_GROUND_TUFF = createCommon("ores_in_ground/tuff");
    public static final TagKey<Item> ORES_IN_GROUND_GRANITE = createCommon("ores_in_ground/granite");
    public static final TagKey<Item> ORES_IN_GROUND_DIORITE = createCommon("ores_in_ground/diorite");
    public static final TagKey<Item> ORES_IN_GROUND_ANDESITE = createCommon("ores_in_ground/andesite");
    public static final TagKey<Item> ORES_IN_GROUND_DRIPSTONE = createCommon("ores_in_ground/dripstone");
    public static final TagKey<Item> ORES_IN_GROUND_CALCITE = createCommon("ores_in_ground/calcite");
    public static final TagKey<Item> ORES_IN_GROUND_BASALT = createCommon("ores_in_ground/basalt");
    public static final TagKey<Item> ORES_IN_GROUND_CHALK = createCommon("ores_in_ground/chalk");
    public static final TagKey<Item> ORES_IN_GROUND_ARGILLITE = createCommon("ores_in_ground/argillite");
    public static final TagKey<Item> ORES_IN_GROUND_TRAVERTINE = createCommon("ores_in_ground/travertine");
    public static final TagKey<Item> ORES_IN_GROUND_CHERT = createCommon("ores_in_ground/chert");

    public static final TagKey<Item> MALACHITE_ORES = create("malachite_ores");
    public static final TagKey<Item> C_MALACHITE_ORES = createCommon("ores/malachite");
    public static final TagKey<Item> MALACHITE_BLOCKS = create("malachite_blocks");
    public static final TagKey<Item> C_MALACHITE = createCommon("gems/malachite");

    public static final TagKey<Item> WOOL_STAIRS = create("wool_stairs");
    public static final TagKey<Item> WOOL_SLABS = create("wool_slabs");

    public static final TagKey<Item> LAMPS = create("lamps");
    public static final TagKey<Item> LAMP_STAIRS = create("lamp_stairs");
    public static final TagKey<Item> LAMP_SLABS = create("lamp_slabs");

    public static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, Constants.id(name));
    }
    public static TagKey<Item> createCommon(String name) {
        return TagKey.create(Registries.ITEM,  Identifier.fromNamespaceAndPath("c", name));
    }

}
