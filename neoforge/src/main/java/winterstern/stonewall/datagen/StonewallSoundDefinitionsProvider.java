package winterstern.stonewall.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.ModSoundEvents;

public class StonewallSoundDefinitionsProvider extends SoundDefinitionsProvider {
    public StonewallSoundDefinitionsProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @Override
    public void registerSounds() { // Currently unused
        add(ModSoundEvents.BRICK_DOOR_CLOSE.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/brick_door/close", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.door_close"));
        add(ModSoundEvents.BRICK_DOOR_OPEN.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/brick_door/open", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.door_open"));
        add(ModSoundEvents.BRICK_TRAPDOOR_CLOSE.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/brick_trapdoor/close", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.trapdoor_close"));
        add(ModSoundEvents.BRICK_TRAPDOOR_OPEN.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/brick_trapdoor/open", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.trapdoor_open"));
        add(ModSoundEvents.BRICK_FENCE_GATE_CLOSE.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/brick_fence_gate/close", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.fence_gate_close"));
        add(ModSoundEvents.BRICK_FENCE_GATE_OPEN.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/brick_fence_gate/open", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.fence_gate_open"));
        add(ModSoundEvents.STONE_DOOR_CLOSE.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/stone_door/close", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.door_close"));
        add(ModSoundEvents.STONE_DOOR_OPEN.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/stone_door/open", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.door_open"));
        add(ModSoundEvents.STONE_TRAPDOOR_CLOSE.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/stone_trapdoor/close", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.trapdoor_close"));
        add(ModSoundEvents.STONE_TRAPDOOR_OPEN.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/stone_trapdoor/open", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.trapdoor_open"));
        add(ModSoundEvents.STONE_FENCE_GATE_CLOSE.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/stone_fence_gate/close", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.fence_gate_close"));
        add(ModSoundEvents.STONE_FENCE_GATE_OPEN.get(), SoundDefinition.definition()
                .with(sound("stonewall:blocks/stone_fence/gate_open", SoundDefinition.SoundType.SOUND))
                .subtitle("subtitles.block.fence_gate_open"));
    }
}
