package winterstern.stonewall.init.various;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import winterstern.stonewall.init.registry.ModSoundEvents;

import java.util.Map;

public record ModBlockSetTypes() {
    private static final Map<String, BlockSetType> TYPES = new Object2ObjectArrayMap<>();

    private static BlockSetType register(BlockSetType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static final BlockSetType NETHER_BRICKS = ModBlockSetTypes.register(
            new BlockSetType(
                    "nether_bricks", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.NETHER_BRICKS,
                    ModSoundEvents.BRICK_DOOR_CLOSE.get(), ModSoundEvents.BRICK_DOOR_OPEN.get(), ModSoundEvents.BRICK_TRAPDOOR_CLOSE.get(), ModSoundEvents.BRICK_TRAPDOOR_OPEN.get(),
                    ModSoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, ModSoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, ModSoundEvents.STONE_BUTTON_CLICK_OFF, ModSoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType STONES = ModBlockSetTypes.register(
            new BlockSetType(
                    "nether_bricks", true, false, false, BlockSetType.PressurePlateSensitivity.MOBS, SoundType.STONE,
                    ModSoundEvents.STONE_DOOR_CLOSE.get(), ModSoundEvents.STONE_DOOR_OPEN.get(), ModSoundEvents.STONE_TRAPDOOR_CLOSE.get(), ModSoundEvents.STONE_TRAPDOOR_OPEN.get(),
                    ModSoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, ModSoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, ModSoundEvents.STONE_BUTTON_CLICK_OFF, ModSoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
}
