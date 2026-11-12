package winterstern.stonewall.init.various;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import org.jspecify.annotations.NonNull;

import java.util.function.Supplier;

public class LazySoundType extends SoundType {
    private final Supplier<SoundType> delegate;

    public LazySoundType(Supplier<SoundType> delegate) {
        // dummy values for the super constructor; never actually used if everything functions correctly
        super(1.0F, 1.0F,
                SoundEvents.STONE_BREAK, SoundEvents.STONE_STEP,
                SoundEvents.STONE_PLACE, SoundEvents.STONE_HIT,
                SoundEvents.STONE_FALL);
        this.delegate = delegate;
    }

    private SoundType delegated() {
        return delegate.get();
    }

    @Override public @NonNull SoundEvent getBreakSound() { return delegated().getBreakSound(); }
    @Override public @NonNull SoundEvent getStepSound()  { return delegated().getStepSound(); }
    @Override public @NonNull SoundEvent getPlaceSound() { return delegated().getPlaceSound(); }
    @Override public @NonNull SoundEvent getHitSound()   { return delegated().getHitSound(); }
    @Override public @NonNull SoundEvent getFallSound()  { return delegated().getFallSound(); }
    @Override public float getVolume()          { return delegated().getVolume(); }
    @Override public float getPitch()           { return delegated().getPitch(); }
}

