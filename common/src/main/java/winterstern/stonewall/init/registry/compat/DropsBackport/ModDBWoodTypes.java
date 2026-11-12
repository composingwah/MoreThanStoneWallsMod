package winterstern.stonewall.init.registry.compat.DropsBackport;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.rebel459.drops_backport.sound.DBSoundTypes;
import winterstern.stonewall.init.various.LazySoundType;

import java.util.Map;
import java.util.stream.Stream;

public record ModDBWoodTypes() {
    private static final Map<String, WoodType> TYPES = new Object2ObjectArrayMap<>();

    private static WoodType register(WoodType type) {
        TYPES.put(type.name(), type);
        return type;
    }
    public static Stream<WoodType> values() {
        return TYPES.values().stream();
    }

    public static final WoodType SULFUR = ModDBWoodTypes.register(new WoodType(
                    "sulfur", ModDBBlockSetTypes.SULFUR, new LazySoundType(DBSoundTypes.SULFUR), SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
    public static final WoodType CINNABAR = ModDBWoodTypes.register(new WoodType(
                    "cinnabar", ModDBBlockSetTypes.CINNABAR, new LazySoundType(DBSoundTypes.CINNABAR), SoundType.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
            )
    );
}
