package masons_dream.registry.compat.DropsBackport;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.rebel459.drops_backport.sound.DBSoundTypes;
import masons_dream.various.MDLazySoundType;

import java.util.Map;
import java.util.stream.Stream;

public record MDCompatDBWoodTypes() {
    private static final Map<String, WoodType> TYPES = new Object2ObjectArrayMap<>();

    private static WoodType register(WoodType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static Stream<WoodType> values() {
        return TYPES.values().stream();
    }

    public static final WoodType SULFUR = MDCompatDBWoodTypes.register(new WoodType(
                    "sulfur", MDCompatDBBlockSetTypes.SULFUR, new MDLazySoundType(DBSoundTypes.SULFUR), SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType CINNABAR = MDCompatDBWoodTypes.register(new WoodType(
                    "cinnabar", MDCompatDBBlockSetTypes.CINNABAR, new MDLazySoundType(DBSoundTypes.CINNABAR), SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
}
