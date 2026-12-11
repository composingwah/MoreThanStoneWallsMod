package masons_dream.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import masons_dream.config.MDConfigAccess;

@SuppressWarnings("NullableProblems")
public record EnablePrismarineGeodeCondition() implements ICondition {
    public static final MapCodec<EnablePrismarineGeodeCondition> CODEC = MapCodec.unit(new EnablePrismarineGeodeCondition());

    @Override
    public boolean test(IContext context) {
        return MDConfigAccess.prismarineGeodeGeneration();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
