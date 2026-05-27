package winterstern.stonewall.init.various;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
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
            "nether_bricks", ModBlockSetTypes.NETHER_BRICKS, SoundType.NETHER_BRICKS, SoundType.CHERRY_WOOD_HANGING_SIGN, ModSoundEvents.BRICK_FENCE_GATE_CLOSE.get(), ModSoundEvents.BRICK_FENCE_GATE_OPEN.get()
            )
    );
    public static final WoodType STONE = ModWoodTypes.register(new WoodType(
                    "stone", ModBlockSetTypes.STONES, SoundType.STONE, SoundType.CHERRY_WOOD_HANGING_SIGN, ModSoundEvents.STONE_FENCE_GATE_CLOSE.get(), ModSoundEvents.STONE_FENCE_GATE_OPEN.get()
            )
    );
}
