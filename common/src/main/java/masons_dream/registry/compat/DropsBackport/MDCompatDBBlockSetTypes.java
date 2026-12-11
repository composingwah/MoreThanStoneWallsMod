package masons_dream.registry.compat.DropsBackport;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.rebel459.drops_backport.sound.DBSoundTypes;
import masons_dream.various.MDLazySoundType;

import java.util.Map;

public record MDCompatDBBlockSetTypes() {
    @SuppressWarnings("MismatchedQueryAndUpdateOfCollection")
    private static final Map<String, BlockSetType> TYPES = new Object2ObjectArrayMap<>();

    private static BlockSetType register(BlockSetType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static final BlockSetType SULFUR = MDCompatDBBlockSetTypes.register(
            new BlockSetType(
                    "sulfur", true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, new MDLazySoundType(DBSoundTypes.SULFUR),
                    SoundEvents.BAMBOO_WOOD_DOOR_CLOSE, SoundEvents.BAMBOO_WOOD_DOOR_OPEN, SoundEvents.BAMBOO_WOOD_TRAPDOOR_CLOSE, SoundEvents.BAMBOO_WOOD_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
    public static final BlockSetType CINNABAR = MDCompatDBBlockSetTypes.register(
            new BlockSetType(
                    "cinnabar", true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, new MDLazySoundType(DBSoundTypes.CINNABAR),
                    SoundEvents.BAMBOO_WOOD_DOOR_CLOSE, SoundEvents.BAMBOO_WOOD_DOOR_OPEN, SoundEvents.BAMBOO_WOOD_TRAPDOOR_CLOSE, SoundEvents.BAMBOO_WOOD_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );
}
