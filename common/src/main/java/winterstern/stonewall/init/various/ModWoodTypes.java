package winterstern.stonewall.init.various;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;
import winterstern.stonewall.init.registry.ModSoundEvents;

import java.util.Map;
import java.util.stream.Stream;

public record ModWoodTypes() {
    private static final Map<String, WoodType> TYPES = new Object2ObjectArrayMap<>();

    private static WoodType register(WoodType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static Stream<WoodType> values() {
        return TYPES.values().stream();
    }

    public static final WoodType NETHER_BRICKS = ModWoodTypes.register(new WoodType(
            "nether_bricks", ModBlockSetTypes.NETHER_BRICKS, SoundType.NETHER_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType DEEPSLATE = ModWoodTypes.register(new WoodType(
                    "deepslate", ModBlockSetTypes.DEEPSLATE, SoundType.DEEPSLATE_TILES, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType GILDED_BLACKSTONE = ModWoodTypes.register(new WoodType(
                    "gilded_blackstone", ModBlockSetTypes.GILDED_BLACKSTONE, SoundType.GILDED_BLACKSTONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType TUFF = ModWoodTypes.register(new WoodType(
                    "tuff", ModBlockSetTypes.TUFF, SoundType.TUFF_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType DRIPSTONE = ModWoodTypes.register(new WoodType(
                    "dripstone", ModBlockSetTypes.DRIPSTONE, SoundType.DRIPSTONE_BLOCK, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType CALCITE = ModWoodTypes.register(new WoodType(
                    "calcite", ModBlockSetTypes.CALCITE, SoundType.CALCITE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType STONE = ModWoodTypes.register(new WoodType(
                    "stone", ModBlockSetTypes.STONES, SoundType.STONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType NETHERRACK = ModWoodTypes.register(new WoodType(
                    "netherrack", ModBlockSetTypes.NETHERRACK, SoundType.NETHERRACK, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType MUD_BRICKS = ModWoodTypes.register(new WoodType(
                    "mud_bricks", ModBlockSetTypes.MUD_BRICKS, SoundType.MUD_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType BASALT = ModWoodTypes.register(new WoodType(
                    "basalt", ModBlockSetTypes.BASALT, SoundType.BASALT, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType RESIN = ModWoodTypes.register(new WoodType(
                    "resin", ModBlockSetTypes.RESIN, SoundType.RESIN_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType REDSTONE = ModWoodTypes.register(new WoodType(
                    "redstone", ModBlockSetTypes.REDSTONE, SoundType.METAL, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType OBSIDIAN = ModWoodTypes.register(new WoodType(
                    "obsidian", ModBlockSetTypes.OBSIDIAN, SoundType.STONE, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType AMETHYST = ModWoodTypes.register(new WoodType(
            "amethyst", ModBlockSetTypes.AMETHYST, SoundType.AMETHYST, SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType BONE = ModWoodTypes.register(new WoodType(
            "bone", ModBlockSetTypes.BONE, SoundType.BONE_BLOCK, SoundType.BAMBOO_WOOD_HANGING_SIGN, SoundEvents.BAMBOO_WOOD_FENCE_GATE_CLOSE, SoundEvents.BAMBOO_WOOD_FENCE_GATE_OPEN
    ));
}
