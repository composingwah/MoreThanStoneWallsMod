package winterstern.stonewall.init.various;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.Map;
import java.util.stream.Stream;

public record SWWoodTypes() {
    private static final Map<String, WoodType> TYPES = new Object2ObjectArrayMap<>();

    private static WoodType register(WoodType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static Stream<WoodType> values() {
        return TYPES.values().stream();
    }

    public static final WoodType NETHER_BRICKS = SWWoodTypes.register(new WoodType(
            "nether_bricks", SWBlockSetTypes.NETHER_BRICKS, SoundType.NETHER_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType DEEPSLATE = SWWoodTypes.register(new WoodType(
                    "deepslate", SWBlockSetTypes.DEEPSLATE, SoundType.DEEPSLATE_TILES, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType GILDED_BLACKSTONE = SWWoodTypes.register(new WoodType(
                    "gilded_blackstone", SWBlockSetTypes.GILDED_BLACKSTONE, SoundType.GILDED_BLACKSTONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType TUFF = SWWoodTypes.register(new WoodType(
                    "tuff", SWBlockSetTypes.TUFF, SoundType.TUFF_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType DRIPSTONE = SWWoodTypes.register(new WoodType(
                    "dripstone", SWBlockSetTypes.DRIPSTONE, SoundType.DRIPSTONE_BLOCK, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType CALCITE = SWWoodTypes.register(new WoodType(
                    "calcite", SWBlockSetTypes.CALCITE, SoundType.CALCITE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType STONE = SWWoodTypes.register(new WoodType(
                    "stone", SWBlockSetTypes.STONES, SoundType.STONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType NETHERRACK = SWWoodTypes.register(new WoodType(
                    "netherrack", SWBlockSetTypes.NETHERRACK, SoundType.NETHERRACK, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType MUD_BRICKS = SWWoodTypes.register(new WoodType(
                    "mud_bricks", SWBlockSetTypes.MUD_BRICKS, SoundType.MUD_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType BASALT = SWWoodTypes.register(new WoodType(
                    "basalt", SWBlockSetTypes.BASALT, SoundType.BASALT, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType RESIN = SWWoodTypes.register(new WoodType(
                    "resin", SWBlockSetTypes.RESIN, SoundType.RESIN_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType REDSTONE = SWWoodTypes.register(new WoodType(
                    "redstone", SWBlockSetTypes.REDSTONE, SoundType.METAL, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType OBSIDIAN = SWWoodTypes.register(new WoodType(
                    "obsidian", SWBlockSetTypes.OBSIDIAN, SoundType.STONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType AMETHYST = SWWoodTypes.register(new WoodType(
            "amethyst", SWBlockSetTypes.AMETHYST, SoundType.AMETHYST, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType GLASS = SWWoodTypes.register(new WoodType(
                    "glass", SWBlockSetTypes.GLASS, SoundType.GLASS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType BONE = SWWoodTypes.register(new WoodType(
            "bone", SWBlockSetTypes.BONE, SoundType.BONE_BLOCK, SoundType.BAMBOO_WOOD_HANGING_SIGN, SoundEvents.BAMBOO_WOOD_FENCE_GATE_CLOSE, SoundEvents.BAMBOO_WOOD_FENCE_GATE_OPEN
    ));
}
