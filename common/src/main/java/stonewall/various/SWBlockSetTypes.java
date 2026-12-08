package stonewall.various;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.Map;

public record SWBlockSetTypes() {
    @SuppressWarnings("MismatchedQueryAndUpdateOfCollection")
    private static final Map<String, BlockSetType> TYPES = new Object2ObjectArrayMap<>();

    private static BlockSetType register(BlockSetType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static final BlockSetType NETHER_BRICKS = SWBlockSetTypes.register(
            new BlockSetType(
                    "nether_bricks", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.NETHER_BRICKS,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType DEEPSLATE = SWBlockSetTypes.register(
            new BlockSetType(
                    "deepslate_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.POLISHED_DEEPSLATE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType GILDED_BLACKSTONE = SWBlockSetTypes.register(
            new BlockSetType(
                    "gilded_blackstone_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.GILDED_BLACKSTONE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType TUFF = SWBlockSetTypes.register(
            new BlockSetType(
                    "tuff_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.POLISHED_TUFF,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType DRIPSTONE = SWBlockSetTypes.register(
            new BlockSetType(
                    "dripstone_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.DRIPSTONE_BLOCK,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType CALCITE = SWBlockSetTypes.register(
            new BlockSetType(
                    "calcite_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.CALCITE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType STONES = SWBlockSetTypes.register(
            new BlockSetType(
                    "stones_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.STONE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType NETHERRACK = SWBlockSetTypes.register(
            new BlockSetType(
                    "netherrack_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.NETHERRACK,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType MUD_BRICKS = SWBlockSetTypes.register(
            new BlockSetType(
                    "mud_bricks_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.MUD_BRICKS,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType BASALT = SWBlockSetTypes.register(
            new BlockSetType(
                    "basalt_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.BASALT,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType RESIN = SWBlockSetTypes.register(
            new BlockSetType(
                    "resin_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.RESIN_BRICKS,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType REDSTONE = SWBlockSetTypes.register(
            new BlockSetType(
                    "redstone_", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.METAL,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType OBSIDIAN = SWBlockSetTypes.register(
            new BlockSetType(
                    "obsidian", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.STONE,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType AMETHYST = SWBlockSetTypes.register(
            new BlockSetType(
                    "amethyst", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.AMETHYST,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType GLASS = SWBlockSetTypes.register(
            new BlockSetType(
                    "glass", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.GLASS,
                    SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType BONE = SWBlockSetTypes.register(
            new BlockSetType(
                    "bone", true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.BONE_BLOCK,
                    SoundEvents.BAMBOO_WOOD_DOOR_CLOSE, SoundEvents.BAMBOO_WOOD_DOOR_OPEN, SoundEvents.BAMBOO_WOOD_TRAPDOOR_CLOSE, SoundEvents.BAMBOO_WOOD_TRAPDOOR_OPEN,
                    SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_OFF, SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_ON
            )
    );
}
