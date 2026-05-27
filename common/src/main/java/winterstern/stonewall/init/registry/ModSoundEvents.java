package winterstern.stonewall.init.registry;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import winterstern.stonewall.services.Services;
import winterstern.stonewall.services.util.RegistryHandle;

public class ModSoundEvents extends SoundEvents {
    private ModSoundEvents() {
        throw new UnsupportedOperationException("this class is a registry class");
    }


    public static final RegistryHandle<SoundEvent> BRICK_DOOR_CLOSE = Services.REGISTRY.registerSoundEvent("block.brick_door_close");
    public static final RegistryHandle<SoundEvent> BRICK_DOOR_OPEN = Services.REGISTRY.registerSoundEvent("block.brick_door_open");
    public static final RegistryHandle<SoundEvent> BRICK_TRAPDOOR_CLOSE = Services.REGISTRY.registerSoundEvent("block.brick_trapdoor_close");
    public static final RegistryHandle<SoundEvent> BRICK_TRAPDOOR_OPEN = Services.REGISTRY.registerSoundEvent("block.brick_trapdoor_open");
    public static final RegistryHandle<SoundEvent> BRICK_FENCE_GATE_CLOSE = Services.REGISTRY.registerSoundEvent("block.brick_fence_gate_close");
    public static final RegistryHandle<SoundEvent> BRICK_FENCE_GATE_OPEN = Services.REGISTRY.registerSoundEvent("block.brick_fence_gate_open");
    public static final RegistryHandle<SoundEvent> STONE_DOOR_CLOSE = Services.REGISTRY.registerSoundEvent("block.stone_door_close");
    public static final RegistryHandle<SoundEvent> STONE_DOOR_OPEN = Services.REGISTRY.registerSoundEvent("block.stone_door_open");
    public static final RegistryHandle<SoundEvent> STONE_TRAPDOOR_CLOSE = Services.REGISTRY.registerSoundEvent("block.stone_trapdoor_close");
    public static final RegistryHandle<SoundEvent> STONE_TRAPDOOR_OPEN = Services.REGISTRY.registerSoundEvent("block.stone_trapdoor_open");
    public static final RegistryHandle<SoundEvent> STONE_FENCE_GATE_CLOSE = Services.REGISTRY.registerSoundEvent("block.stone_fence_gate_close");
    public static final RegistryHandle<SoundEvent> STONE_FENCE_GATE_OPEN = Services.REGISTRY.registerSoundEvent("block.stone_fence_gate_open");

    public static void load() {
    }
}
