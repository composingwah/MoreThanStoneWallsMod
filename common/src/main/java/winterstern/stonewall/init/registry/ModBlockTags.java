package winterstern.stonewall.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import winterstern.stonewall.Constants;

public class ModBlockTags {
    private ModBlockTags() {
    }

    public static final TagKey<Block> SANDSTONE_WALLS = createCommon("sanstone/walls");
    public static final TagKey<Block> UNCOLORED_SANDSTONE_WALLS = createCommon("sanstone/uncolored_walls");
    public static final TagKey<Block> RED_SANDSTONE_WALLS = createCommon("sanstone/red_walls");


    public static final TagKey<Block> SOULSANDSTONE_BLOCKS = createCommon("sandstone/soul_blocks");
    public static final TagKey<Block> SOULSANDSTONE_STAIRS = createCommon("sandstone/soul_stairs");
    public static final TagKey<Block> SOULSANDSTONE_SLABS = createCommon("sandstone/soul_slabs");
    public static final TagKey<Block> SOULSANDSTONE_WALLS = createCommon("sandstone/soul_walls");

    public static final TagKey<Block> MALACHITE_ORES = create("malachite_ores");
    public static final TagKey<Block> C_MALACHITE_ORES = createCommon("ores/malachite");
    public static final TagKey<Block> MALACHITE_BLOCKS = create("malachite_blocks");

    public static final TagKey<Block> ORES_IN_GROUND_DRIPSTONE = createCommon("ores_in_ground/dripstone");
    public static final TagKey<Block> DRIPSTONE_ORE_REPLACEABLE = createCommon("dripstone_ore_replaceable");

    public static final TagKey<Block> LAMPS = create("lamps");

    public static TagKey<Block> create(String name) {
        return TagKey.create(Registries.BLOCK, Constants.id(name));
    }
    public static TagKey<Block> createCommon(String name) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", name));
    }
}
